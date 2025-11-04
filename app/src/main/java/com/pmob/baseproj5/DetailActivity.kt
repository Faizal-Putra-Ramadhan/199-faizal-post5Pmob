package com.pmob.baseproj5

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.pmob.baseproj5.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding
    private lateinit var appExecutors: AppExecutor
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        appExecutors = AppExecutor()
        val usersId = intent.getIntExtra("users_id", -1)
        if (usersId != -1) {
            appExecutors.diskIO.execute {
                val dao = DatabaseUsers.getDatabase(this@DetailActivity).usersDao()
                val selectedUsers = dao.getUsersById(usersId)
                binding.apply {
                    etNama.setText(selectedUsers.nama)
                    etJenis.setText(selectedUsers.jenis)
//                    etharga.setText(selectedBarang.harga.toString())
                    btnUpdate.setOnClickListener {
                        val updatedUsers = selectedUsers.copy(
                            nama = etNama.text.toString(),
                            jenis = etJenis.text.toString(),
//                            harga = etharga.text.toString().toInt()
                        )
                        appExecutors.diskIO.execute {
                            dao.update(updatedUsers)

                        }
                    }
                    btnDelete.setOnClickListener {
                        appExecutors.diskIO.execute {
                            dao.delete(selectedUsers)

                            finish()
                        }
                    }
                }
            }
        }
    }
}