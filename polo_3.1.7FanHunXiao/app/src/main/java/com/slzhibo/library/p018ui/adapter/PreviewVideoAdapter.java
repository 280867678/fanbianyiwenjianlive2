package com.slzhibo.library.p018ui.adapter;

import android.support.p001v4.app.Fragment;
import android.support.p001v4.app.FragmentManager;
import android.support.p001v4.app.FragmentPagerAdapter;
import android.view.ViewGroup;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.p018ui.activity.shelf.VodPlayerFragment;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.adapter.PreviewVideoAdapter */
/* loaded from: classes2.dex */
public class PreviewVideoAdapter extends FragmentPagerAdapter {

    /* renamed from: a */
    public List<HJProductContentEntity> f5694a = new ArrayList();

    /* renamed from: b */
    public AbstractC2248a f5695b;

    /* renamed from: com.slzhibo.library.ui.adapter.PreviewVideoAdapter$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2248a {
        /* renamed from: a */
        void m16930a(int i);
    }

    public PreviewVideoAdapter(FragmentManager fragmentManager, AbstractC2248a aVar) {
        super(fragmentManager);
        this.f5695b = aVar;
    }

    /* renamed from: a */
    public HJProductContentEntity m16932a(int i) {
        return this.f5694a.get(i);
    }

    @Override // android.support.p001v4.view.PagerAdapter
    public int getCount() {
        return this.f5694a.size();
    }

    @Override // android.support.p001v4.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return VodPlayerFragment.m17099a(this.f5694a.get(i));
    }

    @Override // android.support.p001v4.app.FragmentPagerAdapter, android.support.p001v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        super.setPrimaryItem(viewGroup, i, obj);
        AbstractC2248a aVar = this.f5695b;
        if (aVar != null) {
            aVar.m16930a(i);
        }
    }

    /* renamed from: a */
    public void m16931a(List<HJProductContentEntity> list) {
        this.f5694a.addAll(list);
    }
}
