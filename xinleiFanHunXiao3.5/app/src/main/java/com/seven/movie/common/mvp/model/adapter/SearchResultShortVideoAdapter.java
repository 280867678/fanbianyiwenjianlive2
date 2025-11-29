package com.seven.movie.common.mvp.model.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.C3954R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.utils.MoneyUtils;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Deprecated(message = "已经合并 MultiSearchResultAdapter")
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, m104d2 = {"Lcom/seven/movie/common/mvp/model/adapter/SearchResultShortVideoAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/content/bean/LVideoPage;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "item", "onBindViewHolder", "position", "", "Common_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class SearchResultShortVideoAdapter extends HLWBaseAdapter<LVideoPage, HLWBaseViewHolder> {
    public SearchResultShortVideoAdapter() {
        super(C3954R.C3961layout.item_search_result_short_video);
    }

    public void onBindViewHolder(@NotNull HLWBaseViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder((SearchResultShortVideoAdapter) holder, i);
        int headerLayoutCount = i - getHeaderLayoutCount();
        RecyclerView recyclerView = getRecyclerView();
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
            View view = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                int i2 = headerLayoutCount % 2;
                if (i2 == 0) {
                    layoutParams2.setMargins(0, 0, (int) DeviceUtils.dpToPixel(this.mContext, 1.0f), (int) DeviceUtils.dpToPixel(this.mContext, 1.0f));
                } else if (i2 == 1) {
                    layoutParams2.setMargins(0, 0, 0, (int) DeviceUtils.dpToPixel(this.mContext, 1.0f));
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable LVideoPage lVideoPage) {
        String str;
        Integer valueOf;
        Integer num = null;
        ImageView imageView = hLWBaseViewHolder != null ? (ImageView) hLWBaseViewHolder.getView(C3954R.C3959id.img_view) : null;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C3954R.C3959id.text_title, lVideoPage != null ? lVideoPage.getTitle() : null);
        }
        if (lVideoPage == null || lVideoPage.getPrice() != 0) {
            if (hLWBaseViewHolder != null) {
                int i = C3954R.C3959id.tv_price;
                StringBuilder sb = new StringBuilder();
                sb.append("¥ ");
                Intrinsics.checkNotNull(lVideoPage != null ? Integer.valueOf(lVideoPage.getPrice()) : null);
                sb.append(MoneyUtils.getRealMoneyCorner(valueOf.intValue()));
                hLWBaseViewHolder.setText(i, sb.toString());
            }
        } else if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C3954R.C3959id.tv_price, "");
        }
        if (hLWBaseViewHolder != null) {
            if (lVideoPage != null) {
                str = lVideoPage.getCoverAddr();
            } else {
                str = null;
            }
            hLWBaseViewHolder.setImageUrl(imageView, HImageConfig.getImgUrlOutside(str));
        }
        if (hLWBaseViewHolder != null) {
            int i2 = C3954R.C3959id.text_like;
            if (lVideoPage != null) {
                num = Integer.valueOf(lVideoPage.getLikeCount());
            }
            Intrinsics.checkNotNull(num);
            hLWBaseViewHolder.setText(i2, NumberUtils.formatNumberToW(num.intValue()));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(C3954R.C3959id.layout_main);
        }
    }
}
