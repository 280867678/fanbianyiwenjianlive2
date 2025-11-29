package com.slzhibo.library.p018ui.adapter;

import android.support.p001v4.app.FragmentManager;
import android.support.p001v4.app.FragmentStatePagerAdapter;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.adapter.HomeMenuTagAdapter */
/* loaded from: classes2.dex */
public class HomeMenuTagAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a */
    public List<BaseFragment> f5680a;

    /* renamed from: b */
    public List<LabelEntity> f5681b;

    public HomeMenuTagAdapter(List<BaseFragment> list, List<LabelEntity> list2, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.f5680a = list;
        this.f5681b = list2;
    }

    @Override // android.support.p001v4.view.PagerAdapter
    public int getCount() {
        return this.f5680a.size();
    }

    @Override // android.support.p001v4.view.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return this.f5681b.get(i).name;
    }

    @Override // android.support.p001v4.app.FragmentStatePagerAdapter
    public BaseFragment getItem(int i) {
        return this.f5680a.get(i);
    }
}
