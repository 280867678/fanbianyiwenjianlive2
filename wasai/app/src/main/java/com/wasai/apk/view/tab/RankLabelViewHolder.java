package com.wasai.apk.view.tab;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.widget.TextView;
import com.wasai.apk.R;

/* renamed from: com.wasai.apk.view.tab.g */
/* loaded from: classes2.dex */
public class RankLabelViewHolder extends TabPagerViewHolder {
    public RankLabelViewHolder(TabPagerLayout tabPagerLayout) {
        super(LayoutInflater.from(tabPagerLayout.getContext()).inflate(R.layout.item_rank_label_holder, tabPagerLayout.getViewGroup(), false));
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
        TextView textView = (TextView) this.f23486a;
        textView.setTextSize(2, 19.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.view.tab.TabPagerViewHolder
    /* renamed from: b */
    public void mo3421b() {
        TextView textView = (TextView) this.f23486a;
        textView.setTextSize(2, 15.0f);
        textView.setTypeface(Typeface.DEFAULT);
    }
}
