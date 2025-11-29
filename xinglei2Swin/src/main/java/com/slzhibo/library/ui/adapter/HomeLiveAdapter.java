package com.slzhibo.library.ui.adapter;

import androidx.fragment.app.Fragment;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.live.HomeLiveAdapterUtils;

public class HomeLiveAdapter extends BaseQuickAdapter<LiveEntity, BaseViewHolder> {
    private Fragment fragment = 0;

    public HomeLiveAdapter(int i) {
        super(i);
    }

    public HomeLiveAdapter(Fragment fragment, int i) {
        super(i);
        this.fragment = fragment;
    }

    protected void convert(BaseViewHolder baseViewHolder, LiveEntity liveEntity) {
        HomeLiveAdapterUtils.convert(this.mContext, baseViewHolder, liveEntity, null);
    }
}
