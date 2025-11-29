package com.slzhibo.library.ui.adapter;

import android.support.p001v4.app.FragmentManager;
import android.support.p001v4.app.FragmentStatePagerAdapter;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import java.util.List;
import p067e.slzhibo.library.utils.C5970b0;

/* renamed from: com.slzhibo.library.ui.adapter.GiftTagAdapter */
/* loaded from: classes2.dex */
public class GiftTagAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a */
    public List<BaseFragment> f5669a;

    /* renamed from: b */
    public List<GiftDownloadItemEntity> f5670b;

    public GiftTagAdapter(List<BaseFragment> list, List<GiftDownloadItemEntity> list2, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.f5669a = list;
        this.f5670b = list2;
    }

    @Override // android.support.p001v4.view.PagerAdapter
    public int getCount() {
        return this.f5669a.size();
    }

    @Override // android.support.p001v4.view.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return C5970b0.m1622a(this.f5670b.get(i).name, 4);
    }

    @Override // android.support.p001v4.app.FragmentStatePagerAdapter
    public BaseFragment getItem(int i) {
        return this.f5669a.get(i);
    }
}
