package com.equipe.appcalculadora

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.equipe.appcalculadora.databinding.ItemMemberBinding

class MemberAdapter(private val memberList: List<Member>, private val listener: OnMemberClickListener) :
    RecyclerView.Adapter<MemberAdapter.MemberViewHolder>() {

    interface OnMemberClickListener {
        fun onMemberClick(member: Member)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MemberViewHolder {
        val binding = ItemMemberBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MemberViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MemberViewHolder, position: Int) {
        val member = memberList[position]
        holder.bind(member, listener)
    }

    override fun getItemCount(): Int {
        return memberList.size
    }

    class MemberViewHolder(private val binding: ItemMemberBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(member: Member, listener: OnMemberClickListener) {
            binding.memberName.text = member.name
            binding.memberRole.text = member.role
            binding.root.setOnClickListener { listener.onMemberClick(member) }
        }
    }
}
