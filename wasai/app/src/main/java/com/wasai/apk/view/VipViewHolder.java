package com.wasai.apk.view;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.view.tab.TabPagerLayout;
import com.wasai.apk.view.tab.TabPagerViewHolder;

/* renamed from: com.wasai.apk.view.a */
/* loaded from: classes2.dex */
public class VipViewHolder extends TabPagerViewHolder {
    public VipViewHolder(TabPagerLayout tabPagerLayout) {
        super(LayoutInflater.from(tabPagerLayout.getContext()).inflate(R.layout.item_label_holder_vip, tabPagerLayout.getViewGroup(), false));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.view.tab.TabPagerViewHolder
    /* renamed from: a */
    public void mo3422a(String str) {
        ((TextView) this.f23486a).setText(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.view.tab.TabPagerViewHolder
    /* renamed from: a */
    public void mo3423a() {
        ((TextView) this.f23486a).setTypeface(Typeface.DEFAULT_BOLD);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.view.tab.TabPagerViewHolder
    /* renamed from: b */
    public void mo3421b() {
        ((TextView) this.f23486a).setTypeface(Typeface.DEFAULT);
    }
}
