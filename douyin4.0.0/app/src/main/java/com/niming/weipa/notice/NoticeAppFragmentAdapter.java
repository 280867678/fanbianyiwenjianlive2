package com.niming.weipa.notice;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.niming.weipa.model.NoticeMessage;
import java.util.List;

/* renamed from: com.niming.weipa.notice.a */
/* loaded from: classes2.dex */
public class NoticeAppFragmentAdapter extends FragmentStatePagerAdapter {

    /* renamed from: e */
    private List<NoticeMessage> f29415e;

    public NoticeAppFragmentAdapter(FragmentManager gVar, List<NoticeMessage> list) {
        super(gVar);
        this.f29415e = list;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    /* renamed from: a */
    public Fragment mo6675a(int i) {
        return NoticeMessageFragment.m11058a(this.f29415e.get(i));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo6275b() {
        return this.f29415e.size();
    }
}
