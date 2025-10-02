package co.nz.tsb.interview.bankrecmatchmaker;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class FindMatchActivity extends AppCompatActivity implements OnCheckedItemChangedListener {

    public static final String TARGET_MATCH_VALUE = "co.nz.tsb.interview.target_match_value";
    public static final String TAG = "FindMatchActivity";
    private MatchAdapter mAdapter;
    private TextView matchText;
    private FindMatchViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_find_match);

        Toolbar toolbar = findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle(R.string.title_find_match);
//        float target = getIntent().getFloatExtra(TARGET_MATCH_VALUE, remainingTotal);

        setUpViews();
        setUpViewModel();
    }

    private void setUpViewModel() {
        //viewModel
        viewModel = new ViewModelProvider(this).get(FindMatchViewModel.class);

//        observers
        viewModel.getBalance().observe(this, balance -> {
            matchText.setText(getString(R.string.select_matches, balance.intValue()));
        });

        viewModel.getDataSource().observe(this, matchItems -> mAdapter.setUpMatchedItems(matchItems));

//        match single record
        if (!viewModel.matchRecord()) {
//            match multi records
            viewModel.matchRecords();
        }


    }

    private void setUpViews() {
        matchText = findViewById(R.id.match_text);

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        mAdapter = new MatchAdapter(this);
        recyclerView.setAdapter(mAdapter);
    }

    @Override
    public void onCheckedChanged(MatchItem matchItem, boolean isChecked) {
        Log.d(TAG, "onCheckedChanged" + matchItem.getTotal());
        viewModel.checkBalance(matchItem.getTotal(), isChecked);
    }

    @Override
    protected void onDestroy() {
        if (myRecyclerView != null) {
            myRecyclerView.setAdapter(null);
        }
        super.onDestroy();
    }
}