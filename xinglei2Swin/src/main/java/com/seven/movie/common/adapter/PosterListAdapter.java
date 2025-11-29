package com.seven.movie.common.adapter;

import com.seven.movie.common.R;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;

public class PosterListAdapter extends HLWBaseAdapter<PosterInfo, HLWBaseViewHolder> {
    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, PosterInfo posterInfo) {
    }

    public PosterListAdapter() {
        super(R.layout.item_post_view);
    }
}
