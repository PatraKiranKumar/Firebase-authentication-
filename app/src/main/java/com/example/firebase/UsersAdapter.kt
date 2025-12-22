package com.example.firebase

import android.annotation.SuppressLint
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.firebase.databinding.UsersItemBinding

class UsersAdapter(@SuppressLint("RestrictedApi") var context: MainActivity,
                   var userList: ArrayList<Users>
):
    RecyclerView.Adapter<UsersAdapter.UsersViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UsersViewHolder {

        val binding = UsersItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return UsersViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: UsersViewHolder,
        position: Int
    ) {
       holder.adapterBinding.textViewName.text = userList[position].userName
       holder.adapterBinding.textViewAge.text = userList[position].userAge.toString()
       holder.adapterBinding.textViewEmail.text = userList[position].userEmail


        //Click listener to the linear layout
        holder.adapterBinding.linearLayout.setOnClickListener {
            val intent = Intent(context, UpdateUserActivity::class.java)
            intent.putExtra("id",userList[position].userId)
            intent.putExtra("name",userList[position].userName)
            intent.putExtra("age",userList[position].userAge)
            intent.putExtra("email",userList[position].userEmail)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return userList.size
    }

    fun getUserId(position: Int):String{
        return userList[position].userId
    }

    inner class UsersViewHolder(val adapterBinding : UsersItemBinding)
              : RecyclerView.ViewHolder(adapterBinding.root)

}