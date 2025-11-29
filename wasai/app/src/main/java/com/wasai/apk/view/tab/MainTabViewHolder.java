package com.wasai.apk.view.tab;

import android.view.LayoutInflater;
import android.widget.TextView;
import com.wasai.apk.R;

/* renamed from: com.wasai.apk.view.tab.f */
/* loaded from: classes2.dex */
public class MainTabViewHolder extends TabPagerViewHolder {

    /* renamed from: b */
    private int f23467b;

    public MainTabViewHolder(TabPagerLayout tabPagerLayout, int i) {
        super(LayoutInflater.from(tabPagerLayout.getContext()).inflate(R.layout.item_tab_holder, tabPagerLayout.getViewGroup(), false));
        this.f23467b = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.view.tab.TabPagerViewHolder
    /* renamed from: a */
    public void mo3422a(String str) {
        TextView textView = (TextView) this.f23486a;
        textView.setText(str);
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, this.f23467b, 0, 0);
    }
}
