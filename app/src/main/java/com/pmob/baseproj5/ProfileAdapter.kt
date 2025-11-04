package com.pmob.baseproj5

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.pmob.baseproj5.databinding.ItemProfileBinding

class ProfileAdapter(private val usersList: List<Users>) :
    RecyclerView.Adapter<ProfileAdapter.ProfileViewHolder>() {

    class ProfileViewHolder(private val binding: ItemProfileBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(users: Users) {
            val context = itemView.context


            val resId = context.resources.getIdentifier(
                "profil_${users.id % 5 + 1}",
                "drawable",
                context.packageName
            )
            binding.ivProfile.setImageResource(if (resId != 0) resId else R.drawable.ic_launcher_background)


            binding.tvUsername.text = users.nama
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProfileViewHolder {
        val binding = ItemProfileBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProfileViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProfileViewHolder, position: Int) {
        val users = usersList[position]
        holder.bind(users)
    }

    override fun getItemCount(): Int = usersList.size
}

