package com.tencent.qcloud.tim.uikit.modules.chat.layout.inputmore;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.qcloud.tim.uikit.C4267R;
import java.util.List;

/* loaded from: classes.dex */
public class ActionsGridViewAdapter extends BaseAdapter {
    private List<InputMoreActionUnit> baseActions;
    private Context context;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public ActionsGridViewAdapter(Context context, List<InputMoreActionUnit> list) {
        this.context = context;
        this.baseActions = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.baseActions.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.baseActions.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(this.context).inflate(C4267R.C4270layout.chat_input_layout_actoin, viewGroup, false);
        }
        InputMoreActionUnit inputMoreActionUnit = this.baseActions.get(i);
        if (inputMoreActionUnit.getIconResId() > 0) {
            ((ImageView) view.findViewById(C4267R.C4269id.imageView)).setImageResource(inputMoreActionUnit.getIconResId());
        }
        if (inputMoreActionUnit.getTitleId() > 0) {
            ((TextView) view.findViewById(C4267R.C4269id.textView)).setText(this.context.getString(inputMoreActionUnit.getTitleId()));
        }
        return view;
    }
}
