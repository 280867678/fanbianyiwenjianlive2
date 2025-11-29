package com.seven.movie.pay.mvp.p097ui.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.seven.movie.pay.C5080R;
import java.util.List;

/* renamed from: com.seven.movie.pay.mvp.ui.adapter.WithdrawCheckAdapter */
/* loaded from: classes2.dex */
public class WithdrawCheckAdapter extends ArrayAdapter<String> {
    int layoutResourceId;

    public WithdrawCheckAdapter(Context context, int i, List<String> list) {
        super(context, i, list);
        this.layoutResourceId = i;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView;
        if (view == null) {
            view = ((Activity) getContext()).getLayoutInflater().inflate(this.layoutResourceId, viewGroup, false);
            textView = (TextView) view.findViewById(C5080R.C5085id.tv_value);
        } else {
            textView = (TextView) view.findViewById(C5080R.C5085id.tv_value);
        }
        if ("未完成".equals(getItem(i))) {
            textView.setTextColor(ContextCompat.getColor(getContext(), C5080R.C5083color.red));
        } else {
            textView.setTextColor(ContextCompat.getColor(getContext(), C5080R.C5083color.text_33));
        }
        textView.setText(getItem(i));
        return view;
    }
}
