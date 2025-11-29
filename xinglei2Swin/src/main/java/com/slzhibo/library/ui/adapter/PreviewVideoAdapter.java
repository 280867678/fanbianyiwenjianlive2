package com.slzhibo.library.ui.adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.ui.activity.shelf.VodPlayerFragment;
import com.slzhibo.library.ui.fragment.ml.MLImagePreviewFragment;
import java.util.ArrayList;
import java.util.List;

public class PreviewVideoAdapter extends FragmentPagerAdapter {
    private boolean isImagePreviewMode;
    private boolean isMLPreviewMode;
    private boolean isOnlinePreviewMode;
    private List<HJProductContentEntity> mItems;
    private OnPrimaryItemSetListener mListener;

    interface OnPrimaryItemSetListener {
        void onPrimaryItemSet(int i);
    }

    public PreviewVideoAdapter(FragmentManager fragmentManager, boolean z, OnPrimaryItemSetListener onPrimaryItemSetListener) {
        this(fragmentManager, z, true, false, onPrimaryItemSetListener);
    }

    public PreviewVideoAdapter(FragmentManager fragmentManager, boolean z, boolean z2, boolean z3, OnPrimaryItemSetListener onPrimaryItemSetListener) {
        super(fragmentManager);
        this.mItems = new ArrayList();
        this.isImagePreviewMode = z;
        this.isOnlinePreviewMode = z2;
        this.isMLPreviewMode = z3;
        this.mListener = onPrimaryItemSetListener;
    }

    public Fragment getItem(int i) {
        return this.isImagePreviewMode ? MLImagePreviewFragment.newInstance((HJProductContentEntity) this.mItems.get(i), this.isOnlinePreviewMode ^ 1) : VodPlayerFragment.newInstance(this.isMLPreviewMode, (HJProductContentEntity) this.mItems.get(i));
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

    public HJProductContentEntity getMediaItem(int i) {
        return (HJProductContentEntity) this.mItems.get(i);
    }

    public void addAll(List<HJProductContentEntity> list) {
        this.mItems.addAll(list);
    }
}
