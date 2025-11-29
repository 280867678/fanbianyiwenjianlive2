package com.seven.movie.common.mvp.model.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.util.StringUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.common.C3954R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/common/mvp/model/adapter/ShortVideoSearchItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "item", "p2", "", TtmlNode.TAG_LAYOUT, "viewType", "Common_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class ShortVideoSearchItemProvider extends BaseItemProvider<MultiSearchItem, HLWBaseViewHolder> {
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 2;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C3954R.C3961layout.item_search_result_short_video;
    }

    public void convert(@NotNull HLWBaseViewHolder holder, @NotNull MultiSearchItem item, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.addOnClickListener(C3954R.C3959id.layout_all);
        ImageView imageView = (ImageView) holder.getView(C3954R.C3959id.img_view);
        LVideoPage videoPage = item.getVideoPage();
        Integer num = null;
        if ((videoPage != null ? videoPage.getpBootADs() : null) != null) {
            PBootADs pBootADs = videoPage.getpBootADs();
            Intrinsics.checkNotNullExpressionValue(pBootADs, "model.getpBootADs()");
            holder.setImageUrl(imageView, pBootADs.getVideoCover());
            holder.setText(C3954R.C3959id.text_title, StringUtils.emptyString(pBootADs.getContent()));
            holder.setText(C3954R.C3959id.text_like, "1.8w");
            holder.setGone(C3954R.C3959id.fl_ad, true);
            return;
        }
        holder.setGone(C3954R.C3959id.fl_ad, false);
        holder.setText(C3954R.C3959id.text_title, videoPage != null ? videoPage.getTitle() : null);
        Boolean valueOf = videoPage != null ? Boolean.valueOf(videoPage.isShowPrice()) : null;
        Intrinsics.checkNotNull(valueOf);
        if (valueOf.booleanValue()) {
            int i2 = C3954R.C3959id.tv_price;
            StringBuilder sb = new StringBuilder();
            sb.append("¥ ");
            SessionManager sessionManager = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
            SessionUser sessionUser = sessionManager.getSessionUser();
            sb.append(sessionUser != null ? sessionUser.getBuyRealPriceForSVideo(videoPage.getPrice()) : null);
            holder.setText(i2, sb.toString());
        } else {
            holder.setText(C3954R.C3959id.tv_price, "");
        }
        holder.setImageUrl(imageView, HImageConfig.getImgUrlOutside(videoPage != null ? videoPage.getCoverAddr() : null));
        int i3 = C3954R.C3959id.text_like;
        if (videoPage != null) {
            num = Integer.valueOf(videoPage.getLikeCount());
        }
        Intrinsics.checkNotNull(num);
        holder.setText(i3, NumberUtils.formatNumberToW(num.intValue()));
    }
}
