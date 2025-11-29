package com.one.tomato.mvp.p080ui.cinema.adapter;

import android.content.Context;
import android.support.p005v7.widget.CardView;
import android.support.p005v7.widget.RecyclerView;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.CinemaBean;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.thirdpart.roundimage.RoundedImageView;
import com.one.tomato.utils.DisplayMetricsUtils;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.cinema.adapter.CinemaHotAdapter */
/* compiled from: CinemaHotAdapter.kt */
public final class CinemaHotAdapter extends BaseRecyclerViewAdapter<CinemaBean> {
    private String currentType = "";
    private int type;

    public CinemaHotAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.item_cinema_home_item, recyclerView);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, CinemaBean cinemaBean) {
        String str;
        String str2;
        super.convert(baseViewHolder, (Object) cinemaBean);
        String str3 = null;
        CardView cardView = baseViewHolder != null ? (CardView) baseViewHolder.getView(R.id.relate_hot_compilation) : null;
        ImageView imageView = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.hot_round) : null;
        TextView textView = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.hot_text_title) : null;
        RelativeLayout relativeLayout = baseViewHolder != null ? (RelativeLayout) baseViewHolder.getView(R.id.relate_peri) : null;
        RoundedImageView roundedImageView = baseViewHolder != null ? (RoundedImageView) baseViewHolder.getView(R.id.peri_round) : null;
        TextView textView2 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.peri_text) : null;
        if (cardView != null) {
            cardView.setVisibility(8);
        }
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = cardView != null ? cardView.getLayoutParams() : null;
        int i = this.type;
        if (i != 1) {
            if (i == 2 && layoutParams != null) {
                layoutParams.height = (int) DisplayMetricsUtils.dp2px(96.0f);
            }
        } else if (layoutParams != null) {
            layoutParams.height = (int) DisplayMetricsUtils.dp2px(63.0f);
        }
        String str4 = this.currentType;
        int hashCode = str4.hashCode();
        if (hashCode != -2141281128) {
            if (hashCode == -489691951 && str4.equals("hot_compilation")) {
                if (cardView != null) {
                    cardView.setVisibility(0);
                }
                Context context = this.mContext;
                if (cinemaBean != null) {
                    str3 = cinemaBean.getAlbumCover();
                }
                ImageLoaderUtil.loadRecyclerThumbImage(context, imageView, new ImageBean(str3));
                if (textView != null) {
                    if (cinemaBean == null || (str2 = cinemaBean.getAlbumName()) == null) {
                        str2 = "";
                    }
                    textView.setText(str2);
                }
            }
        } else if (str4.equals("item_peri")) {
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            Context context2 = this.mContext;
            if (cinemaBean != null) {
                str3 = cinemaBean.getImgUrl();
            }
            ImageLoaderUtil.loadRecyclerThumbImage(context2, roundedImageView, new ImageBean(str3));
            if (textView2 != null) {
                if (cinemaBean == null || (str = cinemaBean.getTitle()) == null) {
                    str = "";
                }
                textView2.setText(str);
            }
        }
    }

    public final void setCurrentType(String str) {
        Intrinsics.checkParameterIsNotNull(str, "currentType");
        this.currentType = str;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
