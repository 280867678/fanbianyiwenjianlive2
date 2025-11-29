package com.seven.movie.common.adapter.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.common.R;
import com.seven.movie.common.adapter.multi.MultiTypePoster;
import com.seven.movie.common.adapter.multi.MultiTypePosterHelper;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.hview.PosterView;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.ad.bean.PBootADs;

public class PosterViewItemProvider extends BaseItemProvider<MultiTypePoster, HLWBaseViewHolder> {
    private int playType;

    public int viewType() {
        return 3;
    }

    public PosterViewItemProvider(int i) {
        this.playType = i;
    }

    public int layout() {
        return R.layout.item_post_view;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypePoster multiTypePoster, int i) {
        if (multiTypePoster != null) {
            PosterView posterView = (PosterView) hLWBaseViewHolder.getView(R.id.poster_view);
            switch (multiTypePoster.getExtraType()) {
                case 10:
                    showMoviePoster(posterView, multiTypePoster.getPosterMovie(), multiTypePoster.getGroupCount());
                    break;
                case 11:
                    showAdTopPoster(posterView, multiTypePoster.getPosterAD());
                    break;
                case 12:
                    showGroupAdPoster(posterView, multiTypePoster.getPosterAD());
                    break;
                default:
                    break;
            }
        }
    }

    private void showMoviePoster(PosterView posterView, PosterInfo posterInfo, int i) {
        PosterViewItemProvider posterViewItemProvider = this;
        PosterInfo posterInfo2 = posterInfo;
        if (posterInfo2 != null) {
            int convertPosterType = MultiTypePosterHelper.convertPosterType(posterInfo.getCoverType());
            PosterView posterView2 = posterView;
            posterView.showPosterType(convertPosterType, i);
            String title = posterInfo.getTitle();
            int isIsFree = posterInfo.isIsFree();
            String posterUrl = posterInfo.getPosterUrl();
            int id = posterInfo.getId();
            String previewGif = posterInfo.getPreviewGif();
            posterInfo.getDuration();
            String subTitle = posterInfo2.getSubTitle(ChannelInfoMgr.getShowPlayNum());
            if (convertPosterType == 1) {
                posterView.posterViewHelper().bindVerticalPoster(posterUrl, id, isIsFree, posterInfo.getFilmTimeOrDoubanScoreOrTvNum(), posterInfo.isDBScore(), posterInfo.isPaoMain(), subTitle, title, posterInfo, posterViewItemProvider.playType);
            } else if (convertPosterType == 2 || convertPosterType == 4) {
                posterView.posterViewHelper().bindHorizontalPoster(posterUrl, previewGif, id, isIsFree, posterInfo.getFilmTimeOrDoubanScoreOrTvNum(), posterInfo.isDBScore(), posterInfo.isPaoMain(), subTitle, title, posterInfo, posterViewItemProvider.playType);
            }
        }
    }

    private void showAdTopPoster(PosterView posterView, PBootADs pBootADs) {
        if (pBootADs != null) {
            posterView.showPosterType(5);
            posterView.posterViewHelper().bindOnlyLargeADTop(pBootADs);
        }
    }

    private void showGroupAdPoster(PosterView posterView, PBootADs pBootADs) {
        if (pBootADs != null) {
            posterView.showPosterType(6);
            posterView.posterViewHelper().bindOnlyLargeADGroup(pBootADs);
        }
    }
}
