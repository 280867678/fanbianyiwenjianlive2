package com.ogaclejapan.smarttablayout.utils.v4;

import android.view.ViewGroup;
import androidx.collection.SparseArrayCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import java.lang.ref.WeakReference;

public class FragmentStatePagerItemAdapter extends FragmentStatePagerAdapter {
    private final SparseArrayCompat<WeakReference<Fragment>> holder;
    private final FragmentPagerItems pages;

    public FragmentStatePagerItemAdapter(FragmentManager fragmentManager, FragmentPagerItems fragmentPagerItems) {
        super(fragmentManager);
        this.pages = fragmentPagerItems;
        this.holder = new SparseArrayCompat(fragmentPagerItems.size());
    }

    public int getCount() {
        return this.pages.size();
    }

    public Fragment getItem(int i) {
        return getPagerItem(i).instantiate(this.pages.getContext(), i);
    }

    public Object instantiateItem(ViewGroup viewGroup, int i) {
        viewGroup = super.instantiateItem(viewGroup, i);
        if (viewGroup instanceof Fragment) {
            this.holder.put(i, new WeakReference((Fragment) viewGroup));
        }
        return viewGroup;
    }

    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        this.holder.remove(i);
        super.destroyItem(viewGroup, i, obj);
    }

    public CharSequence getPageTitle(int i) {
        return getPagerItem(i).getTitle();
    }

    public float getPageWidth(int i) {
        return getPagerItem(i).getWidth();
    }

    public Fragment getPage(int i) {
        WeakReference weakReference = (WeakReference) this.holder.get(i);
        return weakReference != null ? (Fragment) weakReference.get() : 0;
    }

    protected FragmentPagerItem getPagerItem(int i) {
        return (FragmentPagerItem) this.pages.get(i);
    }
}
