package com.cgfay.scan.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.cgfay.scan.fragment.PreviewFragment;
import com.cgfay.scan.model.MediaItem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class PreviewPagerAdapter extends FragmentPagerAdapter {
    private ArrayList<MediaItem> mMediaItems = new ArrayList<>();

    public PreviewPagerAdapter(FragmentManager fragmentManager) {
        super(fragmentManager);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return PreviewFragment.newInstance(this.mMediaItems.get(i));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.mMediaItems.size();
    }

    public MediaItem getMediaItem(int i) {
        return this.mMediaItems.get(i);
    }

    public void addMediaItems(List<MediaItem> list) {
        this.mMediaItems.addAll(list);
    }
}
