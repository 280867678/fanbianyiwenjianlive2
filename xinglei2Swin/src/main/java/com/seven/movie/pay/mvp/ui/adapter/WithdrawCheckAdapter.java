package com.seven.movie.pay.mvp.ui.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.seven.movie.pay.R;
import java.util.List;

public class WithdrawCheckAdapter extends ArrayAdapter<String> {
    int layoutResourceId;

    public WithdrawCheckAdapter(Context context, int i, List<String> list) {
        super(context, i, list);
        this.layoutResourceId = i;
    }

    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = ((Activity) getContext()).getLayoutInflater().inflate(this.layoutResourceId, viewGroup, false);
            viewGroup = (TextView) view.findViewById(R.id.tv_value);
        } else {
            viewGroup = (TextView) view.findViewById(R.id.tv_value);
        }
        if ("未完成".equals(getItem(i))) {
            viewGroup.setTextColor(ContextCompat.getColor(getContext(), R.color.red));
        } else {
            viewGroup.setTextColor(ContextCompat.getColor(getContext(), R.color.text_33));
        }
        viewGroup.setText((CharSequence) getItem(i));
        return view;
    }
}
