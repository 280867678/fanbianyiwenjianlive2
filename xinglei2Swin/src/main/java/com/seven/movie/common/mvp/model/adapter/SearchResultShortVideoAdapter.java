package com.seven.movie.common.mvp.model.adapter;

import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutParams;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.R;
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

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/seven/movie/common/mvp/model/adapter/SearchResultShortVideoAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/content/bean/LVideoPage;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "item", "onBindViewHolder", "position", "", "Common_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Deprecated(message = "已经合并 MultiSearchResultAdapter")
public final class SearchResultShortVideoAdapter extends HLWBaseAdapter<LVideoPage, HLWBaseViewHolder> {
    public SearchResultShortVideoAdapter() {
        super(R.layout.item_search_result_short_video);
    }

    public void onBindViewHolder(@NotNull HLWBaseViewHolder hLWBaseViewHolder, int i) {
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "holder");
        super.onBindViewHolder((BaseViewHolder) hLWBaseViewHolder, i);
        i -= getHeaderLayoutCount();
        RecyclerView recyclerView = getRecyclerView();
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
            hLWBaseViewHolder = hLWBaseViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(hLWBaseViewHolder, "holder.itemView");
            hLWBaseViewHolder = hLWBaseViewHolder.getLayoutParams();
            if (hLWBaseViewHolder != null) {
                LayoutParams layoutParams = (LayoutParams) hLWBaseViewHolder;
                i %= 2;
                if (i == 0) {
                    layoutParams.setMargins(0, 0, (int) DeviceUtils.dpToPixel(this.mContext, 1.0f), (int) DeviceUtils.dpToPixel(this.mContext, 1.0f));
                    return;
                } else if (i == 1) {
                    layoutParams.setMargins(0, 0, 0, (int) DeviceUtils.dpToPixel(this.mContext, 1.0f));
                    return;
                } else {
                    return;
                }
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        }
    }

    protected void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable LVideoPage lVideoPage) {
        Integer num = null;
        ImageView imageView = hLWBaseViewHolder != null ? (ImageView) hLWBaseViewHolder.getView(R.id.img_view) : null;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(R.id.text_title, lVideoPage != null ? lVideoPage.getTitle() : null);
        }
        if (lVideoPage != null) {
            if (lVideoPage.getPrice() == 0) {
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setText(R.id.tv_price, "");
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setImageUrl(imageView, HImageConfig.getImgUrlOutside(lVideoPage == null ? lVideoPage.getCoverAddr() : null));
                }
                if (hLWBaseViewHolder != null) {
                    int i = R.id.text_like;
                    if (lVideoPage != null) {
                        num = Integer.valueOf(lVideoPage.getLikeCount());
                    }
                    Intrinsics.checkNotNull(num);
                    hLWBaseViewHolder.setText(i, NumberUtils.formatNumberToW(num.intValue()));
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.layout_main});
                }
            }
        }
        if (hLWBaseViewHolder != null) {
            int i2 = R.id.tv_price;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("¥ ");
            Integer valueOf = lVideoPage != null ? Integer.valueOf(lVideoPage.getPrice()) : null;
            Intrinsics.checkNotNull(valueOf);
            stringBuilder.append(MoneyUtils.getRealMoneyCorner((long) valueOf.intValue()));
            hLWBaseViewHolder.setText(i2, stringBuilder.toString());
        }
        if (hLWBaseViewHolder != null) {
            if (lVideoPage == null) {
            }
            hLWBaseViewHolder.setImageUrl(imageView, HImageConfig.getImgUrlOutside(lVideoPage == null ? lVideoPage.getCoverAddr() : null));
        }
        if (hLWBaseViewHolder != null) {
            int i3 = R.id.text_like;
            if (lVideoPage != null) {
                num = Integer.valueOf(lVideoPage.getLikeCount());
            }
            Intrinsics.checkNotNull(num);
            hLWBaseViewHolder.setText(i3, NumberUtils.formatNumberToW(num.intValue()));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.layout_main});
        }
    }
}
