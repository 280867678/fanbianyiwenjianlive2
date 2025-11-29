package com.wilbur.clingdemo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import org.fourthline.cling.model.meta.Device;

/* renamed from: com.wilbur.clingdemo.c */
/* loaded from: classes5.dex */
public class C16610c extends ArrayAdapter<Device> {

    /* renamed from: a */
    private LayoutInflater f52194a;

    public C16610c(Context context) {
        super(context, 0);
        this.f52194a = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f52194a.inflate(C16589R.C16593layout.devices_items, (ViewGroup) null);
        }
        Device item = getItem(i);
        if (!(item == null || item == null)) {
            ((ImageView) view.findViewById(C16589R.C16592id.listview_item_image)).setBackgroundResource(C16589R.C16591drawable.ic_action_dock);
            ((TextView) view.findViewById(C16589R.C16592id.listview_item_line_one)).setText(item.getDetails().getFriendlyName());
        }
        return view;
    }
}
