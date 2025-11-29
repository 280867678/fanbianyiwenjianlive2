package com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.adapter;

import android.support.p001v4.app.Fragment;
import android.support.p001v4.app.FragmentManager;
import android.support.p001v4.app.FragmentPagerAdapter;
import android.view.ViewGroup;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.PreviewItemFragment;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.PreviewPagerAdapter */
/* loaded from: classes2.dex */
public class PreviewPagerAdapter extends FragmentPagerAdapter {

    /* renamed from: a */
    public ArrayList<Item> f8939a = new ArrayList<>();

    /* renamed from: b */
    public AbstractC2933a f8940b;

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.PreviewPagerAdapter$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2933a {
        /* renamed from: a */
        void m13742a(int i);
    }

    public PreviewPagerAdapter(FragmentManager fragmentManager, AbstractC2933a aVar) {
        super(fragmentManager);
        this.f8940b = aVar;
    }

    /* renamed from: a */
    public Item m13744a(int i) {
        return this.f8939a.get(i);
    }

    @Override // android.support.p001v4.view.PagerAdapter
    public int getCount() {
        return this.f8939a.size();
    }

    @Override // android.support.p001v4.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return PreviewItemFragment.m13756a(this.f8939a.get(i));
    }

    @Override // android.support.p001v4.app.FragmentPagerAdapter, android.support.p001v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        super.setPrimaryItem(viewGroup, i, obj);
        AbstractC2933a aVar = this.f8940b;
        if (aVar != null) {
            aVar.m13742a(i);
        }
    }

    /* renamed from: a */
    public void m13743a(List<Item> list) {
        this.f8939a.addAll(list);
    }
}
