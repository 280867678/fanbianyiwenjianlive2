package com.wasai.apk.view.tab;

import android.view.LayoutInflater;
import android.widget.TextView;
import com.wasai.apk.R;

/* renamed from: com.wasai.apk.view.tab.e */
/* loaded from: classes2.dex */
public class MainMsgTabViewHolder extends TabPagerViewHolder {
    public MainMsgTabViewHolder(TabPagerLayout tabPagerLayout) {
        super(LayoutInflater.from(tabPagerLayout.getContext()).inflate(R.layout.item_msg_tab_holder, tabPagerLayout.getViewGroup(), false));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.view.tab.TabPagerViewHolder
    /* renamed from: a */
    public void mo3422a(String str) {
        ((TextView) this.f23486a.findViewById(R.id.title_tv)).setText(str);
        m3443a(0);
    }

    /* renamed from: a */
    public final void m3443a(int i) {
        String str;
        TextView textView = (TextView) this.f23486a.findViewById(R.id.red_count_tv);
        textView.setVisibility(8);
        if (i > 0) {
            textView.setBackgroundResource(i <= 99 ? R.drawable.shape_unread_count_text_back : R.drawable.shape_unread_count_nine_nine_text_back);
            if (i <= 99) {
                str = i + "";
            } else {
                str = "99+";
            }
            textView.setText(str);
            textView.setVisibility(0);
        }
    }
}
