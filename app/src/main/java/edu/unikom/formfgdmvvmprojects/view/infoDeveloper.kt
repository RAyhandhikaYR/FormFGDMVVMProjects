package edu.unikom.formfgdmvvmprojects.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import edu.unikom.formfgdmvvmprojects.R

class infoDeveloper : BottomSheetDialogFragment() {
    override fun onCreateView(
        inflate: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ) : View? {
        return inflate.inflate(R.layout.fragment_info_developer, container, false)
    }
}