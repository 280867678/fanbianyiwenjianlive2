package com.gen.mh.webapp_extensions.matisse.internal.ui.adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.gen.mh.webapp_extensions.matisse.internal.entity.Item;
import com.gen.mh.webapp_extensions.matisse.internal.ui.PreviewItemFragment;
import java.util.ArrayList;
import java.util.List;

public class PreviewPagerAdapter extends FragmentPagerAdapter {
    private ArrayList<Item> mItems = new ArrayList();
    private PreviewPagerAdapter$OnPrimaryItemSetListener mListener;

    public PreviewPagerAdapter(FragmentManager fragmentManager, PreviewPagerAdapter$OnPrimaryItemSetListener previewPagerAdapter$OnPrimaryItemSetListener) {
        super(fragmentManager);
        this.mListener = previewPagerAdapter$OnPrimaryItemSetListener;
    }

    public Fragment getItem(int i) {
        return PreviewItemFragment.newInstance((Item) this.mItems.get(i));
    }

    public int getCount() {
        return this.mItems.size();
    }

    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        super.setPrimaryItem(viewGroup, i, obj);
        viewGroup = this.mListener;
        if (viewGroup != null) {
            viewGroup.onPrimaryItemSet(i);
        }
    }

    public Item getMediaItem(int i) {
        return (Item) this.mItems.get(i);
    }

    public void addAll(List<Item> list) {
        this.mItems.addAll(list);
    }
}
