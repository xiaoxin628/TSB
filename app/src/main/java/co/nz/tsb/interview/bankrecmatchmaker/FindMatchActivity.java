package co.nz.tsb.interview.bankrecmatchmaker;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class FindMatchActivity extends AppCompatActivity implements OnCheckedItemChangedListener {

    public static final String TARGET_MATCH_VALUE = "co.nz.tsb.interview.target_match_value";
    public static final String TAG = "FindMatchActivity";
    public float remainingTotal = 411.35f;
    public List<MatchItem> mDataSournce = new ArrayList<>();;
    private  TextView matchText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_find_match);

        Toolbar toolbar = findViewById(R.id.toolbar);
        matchText = findViewById(R.id.match_text);
        RecyclerView recyclerView = findViewById(R.id.recycler_view);

        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle(R.string.title_find_match);


        float target = getIntent().getFloatExtra(TARGET_MATCH_VALUE, remainingTotal);
        matchText.setText(getString(R.string.select_matches, (int) target));

        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        buildMockData();
        final MatchAdapter adapter = new MatchAdapter(mDataSournce, this, remainingTotal);

        recyclerView.setAdapter(adapter);
    }

    private List<MatchItem> buildMockData() {
        mDataSournce = new ArrayList<>();
        mDataSournce.add(new MatchItem("City Limousines", "30 Aug", 249.00f, "Sales Invoice"));
        mDataSournce.add(new MatchItem("Ridgeway University", "12 Sep", 618.50f, "Sales Invoice"));
        mDataSournce.add(new MatchItem("Cube Land", "22 Sep", 495.00f, "Sales Invoice"));
        mDataSournce.add(new MatchItem("Bayside Club", "23 Sep", 234.00f, "Sales Invoice"));
        mDataSournce.add(new MatchItem("SMART Agency", "12 Sep", 250f, "Sales Invoice"));
        mDataSournce.add(new MatchItem("PowerDirect", "11 Sep", 108.60f, "Sales Invoice"));
        mDataSournce.add(new MatchItem("PC Complete", "17 Sep", 216.99f, "Sales Invoice"));
        mDataSournce.add(new MatchItem("Truxton Properties", "17 Sep", 181.25f, "Sales Invoice"));
        mDataSournce.add(new MatchItem("MCO Cleaning Services", "17 Sep", 170.50f, "Sales Invoice"));
        mDataSournce.add(new MatchItem("Gateway Motors", "18 Sep", 411.35f, "Sales Invoice"));
        return mDataSournce;
    }

    @Override
    public void onCheckedChanged(MatchItem matchItem, boolean isChecked) {
        Log.d(TAG, "test on activity"+matchItem.getTotal());
        checkBalance(matchItem.getTotal(), isChecked);
    }

    public void checkBalance(float number, boolean isChecked) {
        if (isChecked) {
            remainingTotal -= number;
        } else {
            remainingTotal += number;
        }

        Log.d(TAG, "Total Remaining"+ remainingTotal);
        matchText.setText(getString(R.string.select_matches, (int) remainingTotal));
    }


    static boolean isSubsetSum(float set[], int n, float sum)
    {
        // Base Cases
        if (sum == 0)
            return true;
        if (n == 0)
            return false;

        // If last element is greater than
        // sum, then ignore it
        if (set[n - 1] > sum)
            return isSubsetSum(set, n - 1, sum);

        // Else, check if sum can be obtained
        // by any of the following
        // (a) including the last element
        // (b) excluding the last element
        return isSubsetSum(set, n - 1, sum)
                || isSubsetSum(set, n - 1, sum - set[n - 1]);
    }
}