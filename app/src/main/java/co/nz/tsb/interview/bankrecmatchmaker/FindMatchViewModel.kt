package co.nz.tsb.interview.bankrecmatchmaker

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import co.nz.tsb.interview.bankrecmatchmaker.subsetSumHelper.findSubsets


class FindMatchViewModel: ViewModel() {
    private val TAG = "FindMatchViewModel"
    private val _dataSource = MutableLiveData<List<MatchItem>>()
    val dataSource: LiveData<List<MatchItem>> get() = _dataSource
    //TODO: Task 1: subtracted from the remaining total
//    private val _balance: MutableLiveData<Float> =  MutableLiveData(8000f)
    //Task 2: Single match
//    private val _balance: MutableLiveData<Float> =  MutableLiveData(411.35f)
    //Task 3:  Multi match
    private val _balance: MutableLiveData<Float> =  MutableLiveData(601.75f)
    val balance: LiveData<Float> get() = _balance

    init {
        this.buildMockData()
    }

    private fun buildMockData(){
        val dataSource = ArrayList<MatchItem>()
        dataSource.add(MatchItem(1001, "City Limousines", "30 Aug", 618.50f, "Sales Invoice", false))
        dataSource.add(MatchItem(1002, "Ridgeway University", "12 Sep", 411.35f, "Sales Invoice", false))
        dataSource.add(MatchItem(1003, "Cube Land", "22 Sep", 495.00f, "Sales Invoice", false))
        dataSource.add(MatchItem(1004, "Bayside Club", "23 Sep", 234.00f, "Sales Invoice", false))
        dataSource.add(MatchItem(1005, "SMART Agency", "12 Sep", 250f, "Sales Invoice", false))
        dataSource.add(MatchItem(1006, "PowerDirect", "11 Sep", 108.60f, "Sales Invoice", false))
        dataSource.add(MatchItem(1007, "PC Complete", "17 Sep", 216.99f, "Sales Invoice", false))
        dataSource.add(MatchItem(1008, "Truxton Properties", "17 Sep", 181.25f, "Sales Invoice", false))
        dataSource.add(MatchItem(1009, "MCO Cleaning Services", "17 Sep", 170.50f, "Sales Invoice", false))
//        dataSource.add(MatchItem(1009, "MCO Cleaning Services", "17 Sep", 411.35f, "Sales Invoice", false))

        _dataSource.value = dataSource
    }

    fun setBalance(balance: Float) {
        _balance.value = balance;
    }

    fun updateBalance(number: Float, isChecked: Boolean) {
        if (isChecked) {
            _balance.value = _balance.value?.minus(number)
        } else {
            _balance.value = _balance.value?.plus(number)
        }
    }
    /*
     TODO: Can match records by date, paidto, docType
         1. Can be done through API - cross platforms.
         2. database -> query
         3. Cloud -> more resources.
         4. Pre Calculate -> scheduled tasks -> faster
     */

    //a single record that matches remaining total
    fun matchRecord() : Boolean{
        if (_dataSource.value!!.isNotEmpty()) {
//            check if it's duplicated
            if (_dataSource.value?.count {it.total == _balance.value} == 1) {
//                only one single record matches the remaining of Total
                val matchedRecord: MatchItem? = _dataSource.value?.find {it.total == _balance.value}
                if (matchedRecord != null) {
                    matchedRecord.isChecked = true;
                    updateBalance(matchedRecord.total, true)
                    return  true;
                }
            }
        }

        return false;
    }

    //multi records that matches remaining total
    fun matchRecords(){
        val subsets = findSubsets(_dataSource.value, _balance.value!!)
//        Only match the first subset if there is any
        if (subsets.isNotEmpty()) {
            val records = subsets.first()
            for (index in records.indices) {
                val matchedRecord: MatchItem = _dataSource.value!!.find {it.id == records[index].id} as MatchItem
                matchedRecord.isChecked = true;
                updateBalance(matchedRecord.total, true)
            }
        }
    }
}