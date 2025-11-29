package com.wasai.apk.view.tab;

import android.view.LayoutInflater;
import android.widget.TextView;
import com.wasai.apk.R;

/* renamed from: com.wasai.apk.view.tab.d */
/* loaded from: classes2.dex */
public class MainMineTabViewHolder extends TabPagerViewHolder {
    public MainMineTabViewHolder(TabPagerLayout tabPagerLayout) {
        super(LayoutInflater.from(tabPagerLayout.getContext()).inflate(R.layout.item_mine_tab_holder, tabPagerLayout.getViewGroup(), false));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.view.tab.TabPagerViewHolder
    /* renamed from: a */
    public void mo3422a(String str) {
        ((TextView) this.f23486a.findViewById(R.id.title_tv)).setText(str);
        m3444a(false);
    }

    /* renamed from: a */
    public final void m3444a(boolean z) {
        this.f23486a.findViewById(R.id.red_small_iv).setVisibility(z ? 0 : 8);
    }
}
