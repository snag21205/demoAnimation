package com.example.demoamt

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class AnimationPagerAdapter(fragmentActivity: FragmentActivity) :
    FragmentStateAdapter(fragmentActivity) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> PropertyAnimationFragment()
            1 -> ViewAnimationFragment()
            2 -> DrawableAnimationFragment()
            else -> PropertyAnimationFragment()
        }
    }
}

