package com.seven.movie.common.mvp.model.adapter;

import com.common.use.util.StringUtils;
import com.seven.movie.common.C3954R;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.hview.PosterView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.content.bean.PVideoPage;

/* loaded from: classes10.dex */
public class BaseMovieAdapter extends HLWBaseAdapter<PVideoPage, HLWBaseViewHolder> {
    boolean isFilter;
    int playType;

    public BaseMovieAdapter() {
        super(C3954R.C3961layout.item_movie_base);
    }

    public BaseMovieAdapter(int i) {
        super(C3954R.C3961layout.item_movie_base);
        this.playType = i;
    }

    public BaseMovieAdapter(boolean z) {
        super(C3954R.C3961layout.item_movie_base);
        this.isFilter = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, PVideoPage pVideoPage) {
        PosterView posterView = (PosterView) hLWBaseViewHolder.getView(C3954R.C3959id.pv_movie);
        int layoutPosition = hLWBaseViewHolder.getLayoutPosition() - getHeaderLayoutCount();
        posterView.setHorizontalPaddingDP(12);
        if (layoutPosition >= 0) {
            posterView.showPosterType(2, layoutPosition + 1);
        } else {
            posterView.showPosterType(2);
        }
        posterView.posterViewHelper().bindHorizontalPoster(pVideoPage.getHorizontalLargeUrl(), StringUtils.emptyString(pVideoPage.getPreviewGif()), pVideoPage.getId(), pVideoPage.isIsFree(), pVideoPage.getFilmTimeOrDoubanScoreOrTvNum(), pVideoPage.isDBScore(), pVideoPage.isPaoMain(), pVideoPage.getSubTitle(1, ChannelInfoMgr.getShowPlayNum()), StringUtils.emptyString(pVideoPage.getName()), this.isFilter, pVideoPage.getGoods(), pVideoPage.getStringPlayNum(), pVideoPage.getHorizontalLabelUrl(), this.playType);
    }
}
