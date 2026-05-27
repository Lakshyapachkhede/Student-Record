package com.pachkhede.studentrecord

import android.health.connect.datatypes.Record
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class ViewPagerAdapter(activity: HomeActivity) : FragmentStateAdapter(activity) {
    override fun createFragment(position: Int): Fragment {
        return when(position) {
            0 -> FormFragment()
            1 -> SearchFragment()
            2 -> RecordFragment()
            else -> FormFragment()
        }
    }

    override fun getItemCount(): Int = 3


}