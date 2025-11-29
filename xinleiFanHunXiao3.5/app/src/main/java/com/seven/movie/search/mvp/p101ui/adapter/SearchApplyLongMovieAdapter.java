package com.seven.movie.search.mvp.p101ui.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.content.bean.VodImgRsBean;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.commonservice.svideo.bean.SearchLongResultRep;
import com.seven.movie.search.C5441R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/search/mvp/ui/adapter/SearchApplyLongMovieAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/svideo/bean/SearchLongResultRep;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "helper", "data", "onBindViewHolder", "holder", "position", "", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.search.mvp.ui.adapter.SearchApplyLongMovieAdapter */
/* loaded from: classes3.dex */
public final class SearchApplyLongMovieAdapter extends HLWBaseAdapter<SearchLongResultRep, HLWBaseViewHolder> {
    public SearchApplyLongMovieAdapter() {
        super(C5441R.C5448layout.item_l_video);
    }

    public void onBindViewHolder(@NotNull HLWBaseViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder((SearchApplyLongMovieAdapter) holder, i);
        RecyclerView recyclerView = getRecyclerView();
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
            View view = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                if (i % 2 == 0) {
                    layoutParams2.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, 12.0f));
                    layoutParams2.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, 2.5f));
                    return;
                }
                layoutParams2.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, 2.5f));
                layoutParams2.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, 12.0f));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@NotNull HLWBaseViewHolder helper, @Nullable SearchLongResultRep searchLongResultRep) {
        Integer duration;
        VodImgRsBean vodImgRs;
        String horizontalLarge;
        Intrinsics.checkNotNullParameter(helper, "helper");
        helper.getmHImageConfig().providerSmallAvatar();
        Integer num = null;
        helper.setText(C5441R.C5446id.tv_card_title, StringUtils.emptyString(searchLongResultRep != null ? searchLongResultRep.getName() : null));
        int i = 0;
        helper.setGone(C5441R.C5446id.tv_error_info, searchLongResultRep != null ? searchLongResultRep.isErrorId() : false);
        View view = helper.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "helper.itemView");
        view.setEnabled(!(searchLongResultRep != null ? searchLongResultRep.isErrorId() : false));
        helper.setGone(C5441R.C5446id.rl_av_mask, searchLongResultRep != null ? searchLongResultRep.getSelect() : false);
        ImageView imageView = (ImageView) helper.getView(C5441R.C5446id.iv_card_image);
        if (!(searchLongResultRep == null || (vodImgRs = searchLongResultRep.getVodImgRs()) == null || (horizontalLarge = vodImgRs.getHorizontalLarge()) == null)) {
            helper.setImageUrl(imageView, horizontalLarge, false);
        }
        helper.setText(C5441R.C5446id.tv_poster_video_duration, TimeUtils.stringForTime(((searchLongResultRep == null || (duration = searchLongResultRep.getDuration()) == null) ? 0 : duration.intValue()) * 1000));
        int i2 = C5441R.C5446id.tv_play_num;
        RankDataHelper rankDataHelper = RankDataHelper.INSTANCE;
        if (searchLongResultRep != null) {
            i = searchLongResultRep.getPlayNum();
        }
        helper.setText(i2, rankDataHelper.formatCount(Integer.valueOf(i)));
        int i3 = C5441R.C5446id.tv_good;
        RankDataHelper rankDataHelper2 = RankDataHelper.INSTANCE;
        if (searchLongResultRep != null) {
            num = Integer.valueOf(searchLongResultRep.getLikeNum());
        }
        helper.setText(i3, rankDataHelper2.formatCount(num));
    }
}
