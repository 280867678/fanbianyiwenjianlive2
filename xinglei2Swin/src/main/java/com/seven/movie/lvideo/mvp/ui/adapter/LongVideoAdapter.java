package com.seven.movie.lvideo.mvp.ui.adapter;

import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.seven.movie.common.hview.PosterView;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.lvideo.R;

public class LongVideoAdapter extends HLWBaseAdapter<PosterInfo, HLWBaseViewHolder> {
    public LongVideoAdapter() {
        super(R.layout.item_movie_base);
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, PosterInfo posterInfo) {
        PosterView posterView = (PosterView) hLWBaseViewHolder.getView(R.id.pv_movie);
        posterView.setHorizontalPaddingDP(12);
        posterView.showPosterType(2, (hLWBaseViewHolder.getLayoutPosition() - getHeaderLayoutCount()) + 1);
        posterView.posterViewHelper().bindHorizontalPoster(posterInfo.getPosterUrl(), TimeUtils.stringForTime(posterInfo.getDuration() * 1000), StringUtils.emptyString(posterInfo.getName()), posterInfo.getId(), posterInfo.getStringPlayNum(), posterInfo.getGoods(), posterInfo.getLobelUrl());
    }
}
