package com.one.tomato.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.fq.ad.R;
import com.one.tomato.entity.Tag;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* compiled from: PostTagAdapter.java */
/* loaded from: classes.dex */
public class d extends a {
    private LayoutInflater d;
    private FlowLayout e;
    private boolean g;
    private ArrayList<Tag> f = new ArrayList<>();
    private int h = 12;
    private Set<Integer> i = new HashSet();

    public d(Context context, FlowLayout flowLayout, ArrayList<Tag> arrayList) {
        super(arrayList);
        this.e = flowLayout;
        if (arrayList != null) {
            this.f.addAll(arrayList);
        }
        this.d = LayoutInflater.from(context);
    }

    public void b(int i) {
        this.h = i;
    }

    @Override // com.zhy.view.flowlayout.a
    public int a() {
        return this.f.size();
    }

    @Override // com.zhy.view.flowlayout.a
    public Tag a(int i) {
        return this.f.get(i);
    }

    @Override // com.zhy.view.flowlayout.a
    public View a(FlowLayout flowLayout, int i, Object obj) {
        View inflate = this.d.inflate(R.layout.item_post_tag_flow, (ViewGroup) this.e, false);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_content);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.iv_clear);
        textView.setTextSize(2, this.h);
        if (obj instanceof Tag) {
            textView.setText(((Tag) obj).getTagName());
        }
        if (this.g) {
            imageView.setVisibility(0);
        }
        if (this.i.contains(Integer.valueOf(i))) {
            textView.setBackgroundResource(R.drawable.common_shape_stroke_corner30_coloraccent);
            textView.setTextColor(inflate.getResources().getColor(R.color.colorAccent));
        } else {
            textView.setBackgroundResource(R.drawable.common_shape_stroke_corner30_divider);
            textView.setTextColor(inflate.getResources().getColor(R.color.text_middle));
        }
        return inflate;
    }

    public void a(ArrayList<Tag> arrayList) {
        if (arrayList != null) {
            this.f.clear();
            this.f.addAll(arrayList);
            c();
        }
    }

    public void a(boolean z) {
        this.g = z;
    }

    public void a(boolean z, int i) {
        if (z) {
            if (!this.i.contains(Integer.valueOf(i))) {
                this.i.add(Integer.valueOf(i));
            }
        } else if (this.i.contains(Integer.valueOf(i))) {
            this.i.remove(Integer.valueOf(i));
        }
        c();
    }

    public void a(Set<Integer> set) {
        this.i.clear();
        this.i.addAll(set);
    }
}
