package com.example.githubexplorerapp.ui.search

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import dagger.hilt.android.AndroidEntryPoint
import android.content.Intent
import androidx.lifecycle.asLiveData
import com.example.githubexplorerapp.databinding.FragmentSearchBinding
import com.example.githubexplorerapp.model.RepositoryDto
import com.example.githubexplorerapp.ui.detail.DetailActivity
import com.example.githubexplorerapp.util.NetworkResult

@AndroidEntryPoint
class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SearchViewModel by viewModels()
    private val adapter = RepoAdapter { repo -> openDetail(repo) }

  /*  override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.rvRepos.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRepos.adapter = adapter

        binding.etSearch.doOnTextChanged { text, _, _, _ ->
            viewModel.searchRepos(text.toString())
        }

        viewModel.searchResult.asLiveData().observe(viewLifecycleOwner) { result ->
            when (result) {
                is NetworkResult.Loading -> binding.tvStatus.text = "Loading..."
                is NetworkResult.Success -> {
                    val list = result.data ?: emptyList()
                    if (list.isEmpty()) binding.tvStatus.text = "No results found"
                    else binding.tvStatus.text = ""
                    adapter.setItems(list)
                }
                is NetworkResult.Error -> binding.tvStatus.text = result.message
            }
        }
    }

    private fun openDetail(repo: RepositoryDto) {
        val intent = Intent(requireContext(), DetailActivity::class.java)
        intent.putExtra("repo", repo)
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}*/
  override fun onCreateView(
      inflater: LayoutInflater, container: ViewGroup?,
      savedInstanceState: Bundle?
  ): View {
      _binding = FragmentSearchBinding.inflate(inflater, container, false)
      return binding.root
  }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        setupRecyclerView()
        setupSearchListener()
        observeSearchResults()
    }

    private fun setupRecyclerView() {
        binding.rvRepos.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRepos.adapter = adapter
    }

    private fun setupSearchListener() {
        binding.etSearch.doOnTextChanged { text, _, _, _ ->
            viewModel.searchRepos(text.toString())
        }
    }

    private fun observeSearchResults() {
        viewModel.searchResult.asLiveData().observe(viewLifecycleOwner) { result ->
            when (result) {
                is NetworkResult.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.tvStatus.visibility = View.GONE
                }
                is NetworkResult.Success -> {
                    binding.progressBar.visibility = View.GONE
                    val list = result.data ?: emptyList()
                    adapter.setItems(list)
                    binding.tvStatus.apply {
                        visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
                        text = if (list.isEmpty()) "No results found" else ""
                    }
                }
                is NetworkResult.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.tvStatus.apply {
                        visibility = View.VISIBLE
                        text = result.message
                    }
                }
            }
        }
    }

    private fun openDetail(repo: RepositoryDto) {
        val intent = Intent(requireContext(), DetailActivity::class.java)
        intent.putExtra("repo", repo)
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}