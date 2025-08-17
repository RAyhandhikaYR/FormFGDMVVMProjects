package edu.unikom.formfgdmvvmprojects.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import edu.unikom.formfgdmvvmprojects.model.AttendanceModel

class AttandanceViewModel : ViewModel() {

    private val _attendanceData = MutableLiveData<AttendanceModel>()
    val attendanceData: LiveData<AttendanceModel> get() = _attendanceData
    //fungsi penyimpanan
    fun setAttendanceData(model: AttendanceModel) {
        _attendanceData.value = model
    }


}