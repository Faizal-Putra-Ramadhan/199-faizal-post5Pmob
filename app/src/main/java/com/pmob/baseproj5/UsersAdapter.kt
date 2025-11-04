package com.pmob.baseproj5

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.widget.PopupMenu
import androidx.recyclerview.widget.RecyclerView
import com.pmob.baseproj5.databinding.ItemUsersBinding

class UsersAdapter(
    private val usersList: List<Users>,
    private val mainActivity: MainActivity
) : RecyclerView.Adapter<UsersAdapter.UsersViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UsersViewHolder {
        val binding = ItemUsersBinding.inflate(LayoutInflater.from(parent.context), parent, false)

        return UsersViewHolder(binding, mainActivity)
    }

    override fun onBindViewHolder(holder: UsersViewHolder, position: Int) {
        val barang = usersList[position]
        holder.bind(barang, position)
    }

    override fun getItemCount(): Int = usersList.size

    class UsersViewHolder(
        private val binding: ItemUsersBinding,
        private val mainActivity: MainActivity
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(users: Users, position: Int) {
            binding.apply {

                ivMore.setOnClickListener {
                    val popupMenu = PopupMenu(itemView.context, it)
                    popupMenu.menuInflater.inflate(R.menu.menu_item_options, popupMenu.menu)
                    popupMenu.setOnMenuItemClickListener { menuItem ->
                        when (menuItem.itemId) {
                            R.id.action_edit -> {
                                mainActivity.showEditDialog(users)
                                true
                            }
                            R.id.action_delete -> {
                                mainActivity.showDeleteDialog(users)
                                true
                            }
                            else -> false
                        }
                    }
                    popupMenu.show()
                }


                tvNama.text = users.nama
                tvJenis.text = users.jenis

                val context = itemView.context
                val totalGambar = 5
                val indexGambar = (position % totalGambar) + 1


                if (!users.imageUri.isNullOrEmpty()) {
                    try {
                        ivGambar.setImageURI(Uri.parse(users.imageUri))
                    } catch (e: Exception) {
                        ivGambar.setImageResource(R.drawable.ic_launcher_background)
                    }
                } else {
                    val resId = context.resources.getIdentifier(
                        "gambar_$indexGambar",
                        "drawable",
                        context.packageName
                    )
                    ivGambar.setImageResource(if (resId != 0) resId else R.drawable.ic_launcher_background)
                }


                val resIdProfile = context.resources.getIdentifier(
                    "profil_$indexGambar",
                    "drawable",
                    context.packageName
                )
                ivProfile.setImageResource(if (resIdProfile != 0) resIdProfile else R.drawable.ic_launcher_background)


                itemView.setOnClickListener {
                    val intent = Intent(it.context, DetailActivity::class.java)
                    intent.putExtra("users_id", users.id)
                    it.context.startActivity(intent)
                }


            }
        }
    }
}
