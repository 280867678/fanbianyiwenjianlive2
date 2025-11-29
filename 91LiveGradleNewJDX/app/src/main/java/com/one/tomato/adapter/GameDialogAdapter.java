package com.one.tomato.adapter;

import android.support.v4.content.ContextCompat;
import android.support.v7.widget.CardView;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.db.SubGamesBean;
import com.one.tomato.utils.DisplayMetricsUtils;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;

/* compiled from: GameDialogAdapter.kt */
/* loaded from: classes3.dex */
public final class GameDialogAdapter extends BaseQuickAdapter<SubGamesBean, BaseViewHolder> {
    private int gameType = 1;

    public GameDialogAdapter() {
        super((int) R.layout.game_dialog_item);
    }

    public final void setGameType(int i) {
        this.gameType = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, SubGamesBean subGamesBean) {
        TextView textView;
        RelativeLayout relativeLayout;
        CardView cardView;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        String str;
        ImageView imageView = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.image_game) : null;
        if (baseViewHolder != null) {
            textView = (TextView) baseViewHolder.getView(R.id.text_game);
        } else {
            textView = null;
        }
        if (baseViewHolder != null) {
            relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.card_image_game);
        } else {
            relativeLayout = null;
        }
        if (baseViewHolder != null) {
            cardView = (CardView) baseViewHolder.getView(R.id.card_image);
        } else {
            cardView = null;
        }
        ImageLoaderUtil.loadRecyclerThumbImage(this.mContext, imageView, new ImageBean(subGamesBean != null ? subGamesBean.getAdArticleAvatarSec() : null));
        if (textView != null) {
            if (subGamesBean == null || (str = subGamesBean.getAdName()) == null) {
                str = "";
            }
            textView.setText(str);
        }
        if (this.gameType == 1) {
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (cardView != null) {
                layoutParams2 = cardView.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 != null) {
                layoutParams2.width = (int) DisplayMetricsUtils.dp2px(50.0f);
            }
            if (layoutParams2 != null) {
                layoutParams2.height = (int) DisplayMetricsUtils.dp2px(50.0f);
            }
            if (cardView != null) {
                cardView.setLayoutParams(layoutParams2);
            }
            if (textView != null) {
                layoutParams3 = textView.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            if (layoutParams3 != null) {
                layoutParams3.width = (int) DisplayMetricsUtils.dp2px(50.0f);
            }
            if (textView != null) {
                textView.setLayoutParams(layoutParams3);
            }
        } else {
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (cardView != null) {
                layoutParams = cardView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.width = (int) DisplayMetricsUtils.dp2px(40.0f);
            }
            if (layoutParams != null) {
                layoutParams.height = (int) DisplayMetricsUtils.dp2px(40.0f);
            }
            if (cardView != null) {
                cardView.setLayoutParams(layoutParams);
            }
        }
        if (subGamesBean == null || !subGamesBean.isSelector()) {
            if (relativeLayout != null) {
                relativeLayout.setBackground(null);
            }
        } else if (relativeLayout != null) {
            relativeLayout.setBackground(ContextCompat.getDrawable(this.mContext, R.drawable.common_shape_stroke_corner6_fc4c7b));
        }
    }
}
