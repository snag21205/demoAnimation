package com.example.demoamt

import android.graphics.drawable.AnimationDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.demoamt.databinding.FragmentDrawableAnimationBinding

class DrawableAnimationFragment : Fragment() {

    private var _binding: FragmentDrawableAnimationBinding? = null
    private val binding get() = _binding!!
    private var frameAnimation: AnimationDrawable? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDrawableAnimationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAnimation()
        setupButtons()
    }

    private fun setupAnimation() {
        binding.ivDrawableTarget.setBackgroundResource(R.drawable.frame_animation)
        frameAnimation = binding.ivDrawableTarget.background as? AnimationDrawable
    }

    private fun setupButtons() {
        binding.btnStartDrawable.setOnClickListener {
            frameAnimation?.start()
        }

        binding.btnStopDrawable.setOnClickListener {
            frameAnimation?.stop()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        frameAnimation?.stop()
        _binding = null
    }
}

