package com.seven.movie.search.mvp.ui.adapter;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutParams;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.content.bean.VodImgRsBean;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.commonservice.svideo.bean.SearchLongResultRep;
import com.seven.movie.search.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/seven/movie/search/mvp/ui/adapter/SearchApplyLongMovieAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/svideo/bean/SearchLongResultRep;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "helper", "data", "onBindViewHolder", "holder", "position", "", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SearchApplyLongMovieAdapter extends HLWBaseAdapter<SearchLongResultRep, HLWBaseViewHolder> {
    public SearchApplyLongMovieAdapter() {
        super(R.layout.item_l_video);
    }

    public void onBindViewHolder(@NotNull HLWBaseViewHolder hLWBaseViewHolder, int i) {
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "holder");
        super.onBindViewHolder(hLWBaseViewHolder, i);
        RecyclerView recyclerView = getRecyclerView();
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
            hLWBaseViewHolder = hLWBaseViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(hLWBaseViewHolder, "holder.itemView");
            hLWBaseViewHolder = hLWBaseViewHolder.getLayoutParams();
            if (hLWBaseViewHolder != null) {
                LayoutParams layoutParams = (LayoutParams) hLWBaseViewHolder;
                if (i % 2 == 0) {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, 12.0f));
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, 2.5f));
                    return;
                }
                layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, 2.5f));
                layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, 12.0f));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        }
    }

    protected void convert(@NotNull HLWBaseViewHolder hLWBaseViewHolder, @Nullable SearchLongResultRep searchLongResultRep) {
        int intValue;
        RankDataHelper rankDataHelper;
        RankDataHelper rankDataHelper2;
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "helper");
        hLWBaseViewHolder.getmHImageConfig().providerSmallAvatar();
        Integer num = null;
        hLWBaseViewHolder.setText(R.id.tv_card_title, StringUtils.emptyString(searchLongResultRep != null ? searchLongResultRep.getName() : null));
        int i = 0;
        hLWBaseViewHolder.setGone(R.id.tv_error_info, searchLongResultRep != null ? searchLongResultRep.isErrorId() : false);
        View view = hLWBaseViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "helper.itemView");
        view.setEnabled((searchLongResultRep != null ? searchLongResultRep.isErrorId() : 0) ^ 1);
        hLWBaseViewHolder.setGone(R.id.rl_av_mask, searchLongResultRep != null ? searchLongResultRep.getSelect() : false);
        ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.iv_card_image);
        if (searchLongResultRep != null) {
            VodImgRsBean vodImgRs = searchLongResultRep.getVodImgRs();
            if (vodImgRs != null) {
                String horizontalLarge = vodImgRs.getHorizontalLarge();
                if (horizontalLarge != null) {
                    hLWBaseViewHolder.setImageUrl(imageView, horizontalLarge, false);
                }
            }
        }
        if (searchLongResultRep != null) {
            Integer duration = searchLongResultRep.getDuration();
            if (duration != null) {
                intValue = duration.intValue();
                hLWBaseViewHolder.setText(R.id.tv_poster_video_duration, TimeUtils.stringForTime(intValue * 1000));
                intValue = R.id.tv_play_num;
                rankDataHelper = RankDataHelper.INSTANCE;
                if (searchLongResultRep != null) {
                    i = searchLongResultRep.getPlayNum();
                }
                hLWBaseViewHolder.setText(intValue, rankDataHelper.formatCount(Integer.valueOf(i)));
                intValue = R.id.tv_good;
                rankDataHelper2 = RankDataHelper.INSTANCE;
                if (searchLongResultRep != null) {
                    num = Integer.valueOf(searchLongResultRep.getLikeNum());
                }
                hLWBaseViewHolder.setText(intValue, rankDataHelper2.formatCount(num));
            }
        }
        intValue = 0;
        hLWBaseViewHolder.setText(R.id.tv_poster_video_duration, TimeUtils.stringForTime(intValue * 1000));
        intValue = R.id.tv_play_num;
        rankDataHelper = RankDataHelper.INSTANCE;
        if (searchLongResultRep != null) {
            i = searchLongResultRep.getPlayNum();
        }
        hLWBaseViewHolder.setText(intValue, rankDataHelper.formatCount(Integer.valueOf(i)));
        intValue = R.id.tv_good;
        rankDataHelper2 = RankDataHelper.INSTANCE;
        if (searchLongResultRep != null) {
            num = Integer.valueOf(searchLongResultRep.getLikeNum());
        }
        hLWBaseViewHolder.setText(intValue, rankDataHelper2.formatCount(num));
    }
}
