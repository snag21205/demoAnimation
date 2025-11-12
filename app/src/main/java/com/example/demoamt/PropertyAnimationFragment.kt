package com.example.demoamt

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AccelerateDecelerateInterpolator
import androidx.fragment.app.Fragment
import com.example.demoamt.databinding.FragmentPropertyAnimationBinding

class PropertyAnimationFragment : Fragment() {

    private var _binding: FragmentPropertyAnimationBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPropertyAnimationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupButtons()
    }

    private fun setupButtons() {
        // Rotation Animation
        binding.btnRotate.setOnClickListener {
            ObjectAnimator.ofFloat(binding.ivTarget, "rotation", 0f, 360f).apply {
                duration = 1000
                start()
            }
        }

        // Translation Animation
        binding.btnTranslate.setOnClickListener {
            val currentX = binding.ivTarget.translationX
            ObjectAnimator.ofFloat(
                binding.ivTarget,
                "translationX",
                currentX,
                if (currentX == 0f) 200f else 0f
            ).apply {
                duration = 500
                start()
            }
        }

        // Scale Animation
        binding.btnScale.setOnClickListener {
            val scaleX = if (binding.ivTarget.scaleX == 1f) 1.5f else 1f
            val scaleY = if (binding.ivTarget.scaleY == 1f) 1.5f else 1f

            val animX = ObjectAnimator.ofFloat(binding.ivTarget, "scaleX", scaleX)
            val animY = ObjectAnimator.ofFloat(binding.ivTarget, "scaleY", scaleY)

            AnimatorSet().apply {
                playTogether(animX, animY)
                duration = 500
                start()
            }
        }

        // Alpha Animation
        binding.btnAlpha.setOnClickListener {
            val alpha = if (binding.ivTarget.alpha == 1f) 0.3f else 1f
            ObjectAnimator.ofFloat(binding.ivTarget, "alpha", alpha).apply {
                duration = 500
                start()
            }
        }

        // Combined Animation
        binding.btnCombined.setOnClickListener {
            val rotation = ObjectAnimator.ofFloat(binding.ivTarget, "rotation", 0f, 360f)
            val scaleX = ObjectAnimator.ofFloat(binding.ivTarget, "scaleX", 1f, 1.5f, 1f)
            val scaleY = ObjectAnimator.ofFloat(binding.ivTarget, "scaleY", 1f, 1.5f, 1f)
            val alpha = ObjectAnimator.ofFloat(binding.ivTarget, "alpha", 1f, 0.5f, 1f)

            AnimatorSet().apply {
                playTogether(rotation, scaleX, scaleY, alpha)
                duration = 1500
                interpolator = AccelerateDecelerateInterpolator()
                start()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

