package com.example.demoamt

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.fragment.app.Fragment
import com.example.demoamt.databinding.FragmentViewAnimationBinding

class ViewAnimationFragment : Fragment() {

    private var _binding: FragmentViewAnimationBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentViewAnimationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupButtons()
    }

    private fun setupButtons() {
        // Slide In from Right
        binding.btnSlideIn.setOnClickListener {
            val animation = AnimationUtils.loadAnimation(context, R.anim.slide_in_right)
            binding.ivViewTarget.startAnimation(animation)
        }

        // Slide Out to Left
        binding.btnSlideOut.setOnClickListener {
            val animation = AnimationUtils.loadAnimation(context, R.anim.slide_out_left)
            binding.ivViewTarget.startAnimation(animation)
        }

        // Rotate
        binding.btnRotateView.setOnClickListener {
            val animation = AnimationUtils.loadAnimation(context, R.anim.rotate)
            binding.ivViewTarget.startAnimation(animation)
        }

        // Zoom In
        binding.btnZoomIn.setOnClickListener {
            val animation = AnimationUtils.loadAnimation(context, R.anim.zoom_in)
            binding.ivViewTarget.startAnimation(animation)
        }

        // Bounce
        binding.btnBounce.setOnClickListener {
            val animation = AnimationUtils.loadAnimation(context, R.anim.bounce)
            binding.ivViewTarget.startAnimation(animation)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

