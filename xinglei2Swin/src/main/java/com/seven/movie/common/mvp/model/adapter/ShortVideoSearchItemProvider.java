package com.seven.movie.common.mvp.model.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.util.StringUtils;
import com.seven.movie.common.R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"Lcom/seven/movie/common/mvp/model/adapter/ShortVideoSearchItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "item", "p2", "", "layout", "viewType", "Common_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ShortVideoSearchItemProvider extends BaseItemProvider<MultiSearchItem, HLWBaseViewHolder> {
    public int viewType() {
        return 2;
    }

    public int layout() {
        return R.layout.item_search_result_short_video;
    }

    public void convert(@NotNull HLWBaseViewHolder hLWBaseViewHolder, @NotNull MultiSearchItem multiSearchItem, int i) {
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "holder");
        Intrinsics.checkNotNullParameter(multiSearchItem, "item");
        hLWBaseViewHolder.addOnClickListener(R.id.layout_all);
        ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.img_view);
        multiSearchItem = multiSearchItem.getVideoPage();
        Integer num = null;
        if ((multiSearchItem != null ? multiSearchItem.getpBootADs() : null) != null) {
            multiSearchItem = multiSearchItem.getpBootADs();
            Intrinsics.checkNotNullExpressionValue(multiSearchItem, "model.getpBootADs()");
            hLWBaseViewHolder.setImageUrl(imageView, multiSearchItem.getVideoCover());
            hLWBaseViewHolder.setText(R.id.text_title, StringUtils.emptyString(multiSearchItem.getContent()));
            hLWBaseViewHolder.setText(R.id.text_like, "1.8w");
            hLWBaseViewHolder.setGone(R.id.fl_ad, true);
            return;
        }
        hLWBaseViewHolder.setGone(R.id.fl_ad, false);
        hLWBaseViewHolder.setText(R.id.text_title, multiSearchItem != null ? multiSearchItem.getTitle() : null);
        i = multiSearchItem != null ? Boolean.valueOf(multiSearchItem.isShowPrice()) : 0;
        Intrinsics.checkNotNull(i);
        if (i.booleanValue() != 0) {
            i = R.id.tv_price;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("¥ ");
            ISessionUser iSessionUser = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
            SessionUser sessionUser = iSessionUser.getSessionUser();
            stringBuilder.append(sessionUser != null ? sessionUser.getBuyRealPriceForSVideo((double) multiSearchItem.getPrice()) : null);
            hLWBaseViewHolder.setText(i, stringBuilder.toString());
        } else {
            hLWBaseViewHolder.setText(R.id.tv_price, "");
        }
        hLWBaseViewHolder.setImageUrl(imageView, HImageConfig.getImgUrlOutside(multiSearchItem != null ? multiSearchItem.getCoverAddr() : 0));
        i = R.id.text_like;
        if (multiSearchItem != null) {
            num = Integer.valueOf(multiSearchItem.getLikeCount());
        }
        Intrinsics.checkNotNull(num);
        hLWBaseViewHolder.setText(i, NumberUtils.formatNumberToW(num.intValue()));
    }
}
