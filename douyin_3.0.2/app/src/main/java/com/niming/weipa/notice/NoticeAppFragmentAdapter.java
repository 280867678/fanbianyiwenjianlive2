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
    private List<NoticeMessage> f27112e;

    public NoticeAppFragmentAdapter(FragmentManager gVar, List<NoticeMessage> list) {
        super(gVar);
        this.f27112e = list;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    /* renamed from: a */
    public Fragment mo6500a(int i) {
        return NoticeMessageFragment.m8763a(this.f27112e.get(i));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo4051b() {
        return this.f27112e.size();
    }
}
