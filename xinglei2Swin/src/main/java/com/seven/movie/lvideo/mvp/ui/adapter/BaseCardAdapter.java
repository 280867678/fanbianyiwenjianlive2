package com.seven.movie.lvideo.mvp.ui.adapter;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.R;
import pl.droidsonroids.gif.GifImageView;

public class BaseCardAdapter extends HLWBaseAdapter<LVideoPage, HLWBaseViewHolder> {
    public static final int TYPE_THREE = 3;
    public static final int TYPE_TWO = 2;
    boolean isFromInfo = false;
    boolean showPrice = false;
    int showType = 3;

    public static class VideoGridInset extends ItemDecoration {
        int height;
        int showType;
        int space;

        public VideoGridInset(int i, int i2, Context context) {
            this.space = (int) DeviceUtils.dpToPixel(context, (float) i);
            this.showType = i2;
            context = (((int) DeviceUtils.getScreenWidth(context)) - (i * (i2 - 1))) / i2;
            if (i2 == 2) {
                this.height = (context * 300) / 187;
            } else if (i2 == 3) {
                this.height = (context * 165) / 124;
            }
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, State state) {
            state = this.showType;
            if (state == 3) {
                if (recyclerView.getChildLayoutPosition(view) % 3 == null) {
                    rect.right = (this.space / 3) * 2;
                } else if (recyclerView.getChildLayoutPosition(view) % 3 == 1) {
                    recyclerView = this.space;
                    rect.left = recyclerView / 3;
                    rect.right = recyclerView / 3;
                } else if (recyclerView.getChildLayoutPosition(view) % 3 == 2) {
                    rect.left = (this.space / 3) * 2;
                }
            } else if (state == 2) {
                if (recyclerView.getChildLayoutPosition(view) % 2 == null) {
                    rect.right = this.space / 2;
                } else if (recyclerView.getChildLayoutPosition(view) % 2 == 1) {
                    rect.left = this.space / 2;
                }
            }
            rect = view.getLayoutParams();
            rect.height = this.height;
            view.setLayoutParams(rect);
        }
    }

    public BaseCardAdapter() {
        super(R.layout.item_card_base);
    }

    public BaseCardAdapter(int i) {
        super(R.layout.item_card_base);
        this.showType = i;
    }

    public BaseCardAdapter(int i, boolean z) {
        super(R.layout.item_card_base);
        this.showType = i;
        this.showPrice = z;
    }

    public BaseCardAdapter(int i, boolean z, boolean z2) {
        super(R.layout.item_card_base);
        this.showType = i;
        this.showPrice = z;
        this.isFromInfo = z2;
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, LVideoPage lVideoPage) {
        hLWBaseViewHolder.addOnClickListener(new int[]{R.id.layout_main});
        if (lVideoPage.getShowState() == 0) {
            hLWBaseViewHolder.getView(R.id.layout_all).setVisibility(8);
            hLWBaseViewHolder.getView(R.id.layout_del).setVisibility(0);
            if (this.showType == 2) {
                ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.img_del);
                lVideoPage = imageView.getLayoutParams();
                lVideoPage.width = (int) DeviceUtils.dpToPixel(imageView.getContext(), 72.0f);
                lVideoPage.height = (int) DeviceUtils.dpToPixel(imageView.getContext(), 72.0f);
                imageView.setLayoutParams(lVideoPage);
            }
            return;
        }
        hLWBaseViewHolder.getView(R.id.layout_all).setVisibility(0);
        hLWBaseViewHolder.getView(R.id.layout_del).setVisibility(8);
        GifImageView gifImageView = (GifImageView) hLWBaseViewHolder.getView(R.id.img_view);
        if (lVideoPage.getpBootADs() != null) {
            lVideoPage = lVideoPage.getpBootADs();
            hLWBaseViewHolder.setImageUrl(gifImageView, lVideoPage.getVideoCover());
            hLWBaseViewHolder.setText(R.id.text_title, StringUtils.emptyString(lVideoPage.getContent()));
            hLWBaseViewHolder.setText(R.id.text_like, "1.8w");
            hLWBaseViewHolder.setGone(R.id.fl_ad, true);
            return;
        }
        hLWBaseViewHolder.setGone(R.id.fl_ad, false);
        if (this.isFromInfo) {
            hLWBaseViewHolder.setGone(R.id.iv_top, lVideoPage.isTop());
        } else {
            hLWBaseViewHolder.setGone(R.id.iv_top, false);
        }
        if (this.showType == 2) {
            hLWBaseViewHolder.setText(R.id.text_title, lVideoPage.getTitle());
        }
        if (lVideoPage.isShowPrice() && this.showPrice) {
            int i = R.id.tv_price;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("¥ ");
            stringBuilder.append(SessionManager.getDefault().getSessionUser().getBuyRealPriceForSVideo((double) lVideoPage.getPrice()));
            hLWBaseViewHolder.setText(i, stringBuilder.toString());
        } else {
            hLWBaseViewHolder.setText(R.id.tv_price, "");
        }
        hLWBaseViewHolder.setImageUrl(gifImageView, lVideoPage.getCoverAddr());
        hLWBaseViewHolder.setText(R.id.text_like, NumberUtils.formatNumberToW(lVideoPage.getLikeCount()));
    }
}
