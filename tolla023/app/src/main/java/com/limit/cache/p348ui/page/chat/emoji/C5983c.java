package com.limit.cache.p348ui.page.chat.emoji;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.AbstractC0842a;
import java.util.List;

/* renamed from: com.limit.cache.ui.page.chat.emoji.c */
/* loaded from: classes.dex */
public class C5983c extends AbstractC0842a {

    /* renamed from: c */
    private List<View> f24263c;

    public C5983c(List<View> list) {
        this.f24263c = list;
    }

    @Override // androidx.viewpager.widget.AbstractC0842a
    /* renamed from: b */
    public void mo4975b(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView(this.f24263c.get(i));
    }

    @Override // androidx.viewpager.widget.AbstractC0842a
    /* renamed from: e */
    public int mo4974e() {
        List<View> list = this.f24263c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.viewpager.widget.AbstractC0842a
    /* renamed from: j */
    public Object mo4972j(ViewGroup viewGroup, int i) {
        viewGroup.addView(this.f24263c.get(i));
        return this.f24263c.get(i);
    }

    @Override // androidx.viewpager.widget.AbstractC0842a
    /* renamed from: k */
    public boolean mo4971k(View view, Object obj) {
        return view == obj;
    }
}
