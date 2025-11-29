package com.one.cucumber.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.one.cucumber.C8607R;
import com.one.cucumber.p280d.C8930b;
import com.zhouwei.mzbanner.p458a.AbstractC17442b;

/* renamed from: com.one.cucumber.adapter.j */
/* loaded from: classes4.dex */
public class C8782j implements AbstractC17442b<String> {

    /* renamed from: a */
    private ImageView f28567a;

    @Override // com.zhouwei.mzbanner.p458a.AbstractC17442b
    /* renamed from: a */
    public View mo18247a(Context context) {
        View inflate = LayoutInflater.from(context).inflate(C8607R.C8611layout.zhuanlan_banner_item, (ViewGroup) null);
        this.f28567a = (ImageView) inflate.findViewById(C8607R.C8610id.banner_image);
        return inflate;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo18246a(Context context, int i, String str) {
        C8930b.m41336b(this.f28567a, str);
    }
}
