package com.one.tomato.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.one.fq.ad.R;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.a;
import java.util.List;

/* compiled from: PostSearchTagAdapter.java */
/* loaded from: classes.dex */
public class c extends a {
    private LayoutInflater d;
    private FlowLayout e;
    private List<String> f;

    public c(Context context, FlowLayout flowLayout, List<String> list) {
        super(list);
        this.e = flowLayout;
        this.f = list;
        this.d = LayoutInflater.from(context);
    }

    @Override // com.zhy.view.flowlayout.a
    public String a(int i) {
        return this.f.get(i);
    }

    @Override // com.zhy.view.flowlayout.a
    public View a(FlowLayout flowLayout, int i, Object obj) {
        TextView textView = (TextView) this.d.inflate(R.layout.item_post_search_tag_flow, (ViewGroup) this.e, false);
        textView.setText(this.f.get(i));
        return textView;
    }
}
