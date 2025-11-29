package com.cgfay.scan.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.cgfay.scan.fragment.PreviewFragment;
import com.cgfay.scan.model.MediaItem;
import java.util.ArrayList;
import java.util.List;

public class PreviewPagerAdapter extends FragmentPagerAdapter {
    private ArrayList<MediaItem> mMediaItems = new ArrayList();

    public PreviewPagerAdapter(FragmentManager fragmentManager) {
        super(fragmentManager);
    }

    public Fragment getItem(int i) {
        return PreviewFragment.newInstance((MediaItem) this.mMediaItems.get(i));
    }

    public int getCount() {
        return this.mMediaItems.size();
    }

    public MediaItem getMediaItem(int i) {
        return (MediaItem) this.mMediaItems.get(i);
    }

    public void addMediaItems(List<MediaItem> list) {
        this.mMediaItems.addAll(list);
    }
}
