package com.equipe.appcalculadora

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.equipe.appcalculadora.databinding.FragmentMemberListBinding

class MemberListFragment : Fragment(), MemberAdapter.OnMemberClickListener {

    private var _binding: FragmentMemberListBinding? = null
    private val binding get() = _binding!!
    private lateinit var memberAdapter: MemberAdapter
    private lateinit var memberList: MutableList<Member>

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMemberListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.memberRecyclerView.layoutManager = LinearLayoutManager(context)

        memberList = ArrayList()
        // Adicionar membros da equipe
        memberList.add(Member("Leonardo Estevão Alves", "R.A: 00250458-1", "Estudante de desenvolvimento Android."))
        memberList.add(Member("Vinicius Correia De Andrade", "R.A: 251953-1", "Estudante de desenvolvimento Android."))

        memberAdapter = MemberAdapter(memberList, this)
        binding.memberRecyclerView.adapter = memberAdapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onMemberClick(member: Member) {
        val intent = Intent(activity, MemberDetailActivity::class.java)
        intent.putExtra("member", member)
        startActivity(intent)
    }
}
