package com.one.cucumber.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.one.cucumber.C8607R;
import com.one.cucumber.p280d.C8930b;
import com.zhouwei.mzbanner.p458a.AbstractC17442b;

/* renamed from: com.one.cucumber.adapter.f */
/* loaded from: classes4.dex */
public class C8778f implements AbstractC17442b<String> {

    /* renamed from: a */
    public ImageView f28555a;

    /* renamed from: b */
    public View.OnClickListener f28556b;

    @Override // com.zhouwei.mzbanner.p458a.AbstractC17442b
    /* renamed from: a */
    public View mo18247a(Context context) {
        View inflate = LayoutInflater.from(context).inflate(C8607R.C8611layout.old_feature_banner_item, (ViewGroup) null);
        this.f28555a = (ImageView) inflate.findViewById(C8607R.C8610id.banner_image);
        View.OnClickListener onClickListener = this.f28556b;
        if (onClickListener != null) {
            this.f28555a.setOnClickListener(onClickListener);
        }
        return inflate;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo18246a(Context context, int i, String str) {
        C8930b.m41340a(this.f28555a, str, C8930b.m41352a(10));
    }
}
