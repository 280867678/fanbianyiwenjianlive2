package com.niming.weipa.notice;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.l;
import com.niming.weipa.model.NoticeMessage;
import java.util.List;

/* compiled from: NoticeAppFragmentAdapter.java */
/* loaded from: classes2.dex */
public class a extends l {
    private List<NoticeMessage> o;

    public a(g gVar, List<NoticeMessage> list) {
        super(gVar);
        this.o = list;
    }

    @Override // androidx.viewpager.widget.a
    public int a() {
        return this.o.size();
    }

    @Override // androidx.fragment.app.l
    public Fragment c(int i) {
        return b.a(this.o.get(i));
    }
}
