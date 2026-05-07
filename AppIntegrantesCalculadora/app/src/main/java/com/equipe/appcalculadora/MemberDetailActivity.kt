package com.equipe.appcalculadora

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.equipe.appcalculadora.databinding.ActivityMemberDetailBinding

class MemberDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMemberDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMemberDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Support action bar for back button
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.member_details)

        val member = intent.getSerializableExtra("member") as? Member

        member?.let {
            binding.detailMemberName.text = it.name
            binding.detailMemberRole.text = it.role
            binding.detailMemberDescription.text = it.description
        }

        binding.buttonBackToMenu.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
