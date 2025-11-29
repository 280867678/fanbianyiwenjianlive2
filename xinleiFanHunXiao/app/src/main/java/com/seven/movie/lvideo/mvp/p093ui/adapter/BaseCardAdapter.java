package com.seven.movie.lvideo.mvp.p093ui.adapter;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.lvideo.C4721R;
import pl.droidsonroids.gif.GifImageView;

/* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.BaseCardAdapter */
/* loaded from: classes14.dex */
public class BaseCardAdapter extends HLWBaseAdapter<LVideoPage, HLWBaseViewHolder> {
    public static final int TYPE_THREE = 3;
    public static final int TYPE_TWO = 2;
    boolean isFromInfo;
    boolean showPrice;
    int showType;

    public BaseCardAdapter() {
        super(C4721R.C4728layout.item_card_base);
        this.showType = 3;
        this.showPrice = false;
        this.isFromInfo = false;
    }

    public BaseCardAdapter(int i) {
        super(C4721R.C4728layout.item_card_base);
        this.showType = 3;
        this.showPrice = false;
        this.isFromInfo = false;
        this.showType = i;
    }

    public BaseCardAdapter(int i, boolean z) {
        super(C4721R.C4728layout.item_card_base);
        this.showType = 3;
        this.showPrice = false;
        this.isFromInfo = false;
        this.showType = i;
        this.showPrice = z;
    }

    public BaseCardAdapter(int i, boolean z, boolean z2) {
        super(C4721R.C4728layout.item_card_base);
        this.showType = 3;
        this.showPrice = false;
        this.isFromInfo = false;
        this.showType = i;
        this.showPrice = z;
        this.isFromInfo = z2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, LVideoPage lVideoPage) {
        hLWBaseViewHolder.addOnClickListener(C4721R.C4726id.layout_main);
        if (lVideoPage.getShowState() == 0) {
            hLWBaseViewHolder.getView(C4721R.C4726id.layout_all).setVisibility(8);
            hLWBaseViewHolder.getView(C4721R.C4726id.layout_del).setVisibility(0);
            if (this.showType == 2) {
                ImageView imageView = (ImageView) hLWBaseViewHolder.getView(C4721R.C4726id.img_del);
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.width = (int) DeviceUtils.dpToPixel(imageView.getContext(), 72.0f);
                layoutParams.height = (int) DeviceUtils.dpToPixel(imageView.getContext(), 72.0f);
                imageView.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        hLWBaseViewHolder.getView(C4721R.C4726id.layout_all).setVisibility(0);
        hLWBaseViewHolder.getView(C4721R.C4726id.layout_del).setVisibility(8);
        GifImageView gifImageView = (GifImageView) hLWBaseViewHolder.getView(C4721R.C4726id.img_view);
        if (lVideoPage.getpBootADs() != null) {
            PBootADs pBootADs = lVideoPage.getpBootADs();
            hLWBaseViewHolder.setImageUrl((ImageView) gifImageView, pBootADs.getVideoCover());
            hLWBaseViewHolder.setText(C4721R.C4726id.text_title, StringUtils.emptyString(pBootADs.getContent()));
            hLWBaseViewHolder.setText(C4721R.C4726id.text_like, "1.8w");
            hLWBaseViewHolder.setGone(C4721R.C4726id.fl_ad, true);
            return;
        }
        hLWBaseViewHolder.setGone(C4721R.C4726id.fl_ad, false);
        if (this.isFromInfo) {
            hLWBaseViewHolder.setGone(C4721R.C4726id.iv_top, lVideoPage.isTop());
        } else {
            hLWBaseViewHolder.setGone(C4721R.C4726id.iv_top, false);
        }
        if (this.showType == 2) {
            hLWBaseViewHolder.setText(C4721R.C4726id.text_title, lVideoPage.getTitle());
        }
        if (!lVideoPage.isShowPrice() || !this.showPrice) {
            hLWBaseViewHolder.setText(C4721R.C4726id.tv_price, "");
        } else {
            int i = C4721R.C4726id.tv_price;
            hLWBaseViewHolder.setText(i, "¥ " + SessionManager.getDefault().getSessionUser().getBuyRealPriceForSVideo(lVideoPage.getPrice()));
        }
        hLWBaseViewHolder.setImageUrl((ImageView) gifImageView, lVideoPage.getCoverAddr());
        hLWBaseViewHolder.setText(C4721R.C4726id.text_like, NumberUtils.formatNumberToW(lVideoPage.getLikeCount()));
    }

    /* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.BaseCardAdapter$VideoGridInset */
    /* loaded from: classes14.dex */
    public static class VideoGridInset extends RecyclerView.ItemDecoration {
        int height;
        int showType;
        int space;

        public VideoGridInset(int i, int i2, Context context) {
            this.space = (int) DeviceUtils.dpToPixel(context, i);
            this.showType = i2;
            int screenWidth = (((int) DeviceUtils.getScreenWidth(context)) - (i * (i2 - 1))) / i2;
            if (i2 == 2) {
                this.height = (screenWidth * 300) / 187;
            } else if (i2 == 3) {
                this.height = (screenWidth * 165) / 124;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int i = this.showType;
            if (i == 3) {
                if (recyclerView.getChildLayoutPosition(view) % 3 == 0) {
                    rect.right = (this.space / 3) * 2;
                } else if (recyclerView.getChildLayoutPosition(view) % 3 == 1) {
                    int i2 = this.space;
                    rect.left = i2 / 3;
                    rect.right = i2 / 3;
                } else if (recyclerView.getChildLayoutPosition(view) % 3 == 2) {
                    rect.left = (this.space / 3) * 2;
                }
            } else if (i == 2) {
                if (recyclerView.getChildLayoutPosition(view) % 2 == 0) {
                    rect.right = this.space / 2;
                } else if (recyclerView.getChildLayoutPosition(view) % 2 == 1) {
                    rect.left = this.space / 2;
                }
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.height;
            view.setLayoutParams(layoutParams);
        }
    }
}
