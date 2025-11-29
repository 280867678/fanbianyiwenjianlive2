package com.zhihu.matisse.internal.p456ui.adapter;

import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.view.ViewGroup;
import com.zhihu.matisse.internal.entity.Item;
import com.zhihu.matisse.internal.p456ui.PreviewItemFragment;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.zhihu.matisse.internal.ui.adapter.PreviewPagerAdapter */
/* loaded from: classes5.dex */
public class PreviewPagerAdapter extends FragmentPagerAdapter {

    /* renamed from: a */
    private ArrayList<Item> f55358a = new ArrayList<>();

    /* renamed from: b */
    private AbstractC17417a f55359b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.zhihu.matisse.internal.ui.adapter.PreviewPagerAdapter$a */
    /* loaded from: classes5.dex */
    public interface AbstractC17417a {
        /* renamed from: a */
        void m18347a(int i);
    }

    public PreviewPagerAdapter(FragmentManager fragmentManager, AbstractC17417a aVar) {
        super(fragmentManager);
        this.f55359b = aVar;
    }

    @Override // android.support.p019v4.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return PreviewItemFragment.m18360a(this.f55358a.get(i));
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public int getCount() {
        return this.f55358a.size();
    }

    @Override // android.support.p019v4.app.FragmentPagerAdapter, android.support.p019v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        super.setPrimaryItem(viewGroup, i, obj);
        AbstractC17417a aVar = this.f55359b;
        if (aVar != null) {
            aVar.m18347a(i);
        }
    }

    /* renamed from: a */
    public Item m18349a(int i) {
        return this.f55358a.get(i);
    }

    /* renamed from: a */
    public void m18348a(List<Item> list) {
        this.f55358a.addAll(list);
    }
}
