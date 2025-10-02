package co.nz.tsb.interview.bankrecmatchmaker;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;

import androidx.annotation.Nullable;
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

        public void bind(MatchItem matchItem, OnCheckedItemChangedListener mListener) {
            mainText.setText(matchItem.getPaidTo());
            total.setText(Float.toString(matchItem.getTotal()));
            subtextLeft.setText(matchItem.getTransactionDate());
            subtextRight.setText(matchItem.getDocType());
        }

    }

    private List<MatchItem> matchItems;
    private final OnCheckedItemChangedListener mListener;
    public MatchAdapter(List<MatchItem> matchItems, OnCheckedItemChangedListener listener) {
        this.matchItems = matchItems;
        this.mListener = listener;
    }

    public MatchAdapter(OnCheckedItemChangedListener listener) {
        this.mListener = listener;
    }


    public void setUpMatchedItems(@Nullable List<MatchItem> matchItems) {
        this.matchItems = matchItems;
        notifyDataSetChanged();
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
        holder.bind(matchItem, mListener);

        holder.mCheckbox.setOnCheckedChangeListener(null);
        if (matchItem.isChecked()) {
            holder.mCheckbox.setChecked(true);
        } else {
            holder.mCheckbox.setChecked(false);
        }

        holder.mCheckbox.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
                        matchItem.setChecked(checked);
                        mListener.onCheckedChanged(matchItem, checked);
                    }
                }
        );


        Log.d("will", "onBindViewHolder"+ matchItem.isChecked());
    }

    @Override
    public int getItemCount() {
        return matchItems.size();
    }

}