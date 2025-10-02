package co.nz.tsb.interview.bankrecmatchmaker;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;

import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MatchAdapter extends RecyclerView.Adapter<MatchAdapter.ViewHolder> {

    public static class ViewHolder extends RecyclerView.ViewHolder {

        private TextView mainText;
        private TextView total;
        private TextView subtextLeft;
        private TextView subtextRight;
        private AppCompatCheckBox mCheckbox;

        public ViewHolder(View itemView) {
            super(itemView);
            mainText = itemView.findViewById(R.id.text_main);
            total = itemView.findViewById(R.id.text_total);
            subtextLeft = itemView.findViewById(R.id.text_sub_left);
            subtextRight = itemView.findViewById(R.id.text_sub_right);
            mCheckbox = itemView.findViewById(R.id.checkbox);
        }

        public void bind(MatchItem matchItem, OnCheckedItemChangedListener mListener, float remainingTotal) {
            mainText.setText(matchItem.getPaidTo());
            total.setText(Float.toString(matchItem.getTotal()));
            subtextLeft.setText(matchItem.getTransactionDate());
            subtextRight.setText(matchItem.getDocType());
            mCheckbox.setOnCheckedChangeListener(
                    new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
                            Log.d("will", "oncheckedChanged");
                            mListener.onCheckedChanged(matchItem, checked);
                        }
                    }
            );

            if (matchItem.getTotal() == remainingTotal) {
                mCheckbox.setChecked(true);
            }
        }

    }

    private List<MatchItem> matchItems;
    private final OnCheckedItemChangedListener mListener;
    private float mRemainingTotal =0f;

    public MatchAdapter(List<MatchItem> matchItems, OnCheckedItemChangedListener listener, float remainingTotal) {
        this.matchItems = matchItems;
        this.mListener = listener;
        this.mRemainingTotal = remainingTotal;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        CheckedListItem listItem = (CheckedListItem) layoutInflater.inflate(R.layout.list_item_match, parent, false);
        return new ViewHolder(listItem);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        MatchItem matchItem = matchItems.get(position);
        holder.bind(matchItem, mListener, mRemainingTotal);
    }

    @Override
    public int getItemCount() {
        return matchItems.size();
    }

}