package com.seven.movie.lvideo.mvp.p093ui.adapter;

import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.seven.movie.common.hview.PosterView;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.lvideo.C4721R;

/* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.LongVideoAdapter */
/* loaded from: classes14.dex */
public class LongVideoAdapter extends HLWBaseAdapter<PosterInfo, HLWBaseViewHolder> {
    public LongVideoAdapter() {
        super(C4721R.C4728layout.item_movie_base);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, PosterInfo posterInfo) {
        PosterView posterView = (PosterView) hLWBaseViewHolder.getView(C4721R.C4726id.pv_movie);
        posterView.setHorizontalPaddingDP(12);
        posterView.showPosterType(2, (hLWBaseViewHolder.getLayoutPosition() - getHeaderLayoutCount()) + 1);
        posterView.posterViewHelper().bindHorizontalPoster(posterInfo.getPosterUrl(), TimeUtils.stringForTime(posterInfo.getDuration() * 1000), StringUtils.emptyString(posterInfo.getName()), posterInfo.getId(), posterInfo.getStringPlayNum(), posterInfo.getGoods(), posterInfo.getLobelUrl());
    }
}
