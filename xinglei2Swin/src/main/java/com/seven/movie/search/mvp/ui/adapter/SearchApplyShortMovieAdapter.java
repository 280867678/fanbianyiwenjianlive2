package com.seven.movie.search.mvp.ui.adapter;

import android.view.View;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.search.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pl.droidsonroids.gif.GifImageView;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0007\b\u0016¢\u0006\u0002\u0010\u0007B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/seven/movie/search/mvp/ui/adapter/SearchApplyShortMovieAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/content/bean/LVideoPage;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "showType", "", "(I)V", "()V", "resId", "(II)V", "getShowType", "()I", "setShowType", "convert", "", "holder", "item", "Companion", "VideoGridInset", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SearchApplyShortMovieAdapter extends HLWBaseAdapter<LVideoPage, HLWBaseViewHolder> {
    public static final SearchApplyShortMovieAdapter$Companion Companion = new SearchApplyShortMovieAdapter$Companion(null);
    public static final int TYPE_THREE = 3;
    public static final int TYPE_TWO = 2;
    private int showType;

    public SearchApplyShortMovieAdapter(int i, int i2) {
        super(i2);
        this.showType = 2;
    }

    public final int getShowType() {
        return this.showType;
    }

    public final void setShowType(int i) {
        this.showType = i;
    }

    public SearchApplyShortMovieAdapter(int i) {
        this(i, R.layout.item_s_video);
        this.showType = i;
    }

    public SearchApplyShortMovieAdapter() {
        this(2, R.layout.item_s_video);
    }

    protected void convert(@NotNull HLWBaseViewHolder hLWBaseViewHolder, @Nullable LVideoPage lVideoPage) {
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "holder");
        super.convert(hLWBaseViewHolder, lVideoPage);
        View view = hLWBaseViewHolder.getView(R.id.img_view);
        Intrinsics.checkNotNull(view);
        GifImageView gifImageView = (GifImageView) view;
        String str = null;
        if (this.showType == 2) {
            hLWBaseViewHolder.setText(R.id.text_title, lVideoPage != null ? lVideoPage.getTitle() : null);
        }
        boolean z = false;
        hLWBaseViewHolder.setGone(R.id.tv_error_info, lVideoPage != null ? lVideoPage.isErrorId() : false);
        View view2 = hLWBaseViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view2, "holder.itemView");
        view2.setEnabled((lVideoPage != null ? lVideoPage.isErrorId() : 0) ^ true);
        if (lVideoPage == null || !lVideoPage.isShowPrice()) {
            hLWBaseViewHolder.setText(R.id.tv_price, "");
        } else {
            int i = R.id.tv_price;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("¥ ");
            ISessionUser iSessionUser = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
            SessionUser sessionUser = iSessionUser.getSessionUser();
            if (sessionUser != null) {
                str = sessionUser.getBuyRealPriceForSVideo((double) lVideoPage.getPrice());
            }
            stringBuilder.append(str);
            hLWBaseViewHolder.setText(i, stringBuilder.toString());
        }
        if (lVideoPage != null) {
            String coverAddr = lVideoPage.getCoverAddr();
            if (coverAddr != null) {
                hLWBaseViewHolder.setImageUrl(gifImageView, coverAddr);
            }
        }
        if (lVideoPage != null) {
            hLWBaseViewHolder.setText(R.id.text_like, RankDataHelper.INSTANCE.formatCount(Integer.valueOf(lVideoPage.getLikeCount())));
        }
        int i2 = R.id.rl_av_mask;
        if (lVideoPage != null) {
            z = lVideoPage.isSelect();
        }
        hLWBaseViewHolder.setGone(i2, z);
    }
}
