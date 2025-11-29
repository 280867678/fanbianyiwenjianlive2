package com.one.tomato.mvp.p080ui.game.adapter;

import android.content.Context;
import android.support.p005v7.widget.CardView;
import android.support.p005v7.widget.RecyclerView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.p079db.SubGamesBean;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.thirdpart.roundimage.RoundedImageView;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.adapter.GameTypeAllSubAdapter */
/* compiled from: GameTypeAllSubAdapter.kt */
public final class GameTypeAllSubAdapter extends BaseRecyclerViewAdapter<SubGamesBean> {
    private final void loadHeadImg(RoundedImageView roundedImageView, SubGamesBean subGamesBean) {
    }

    public GameTypeAllSubAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.game_type_sub_item, recyclerView);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, SubGamesBean subGamesBean) {
        String str;
        super.convert(baseViewHolder, (Object) subGamesBean);
        TextView textView = null;
        if (subGamesBean != null) {
            str = subGamesBean.getAdLogoType();
        } else {
            str = null;
        }
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != 49) {
                if (hashCode == 50 && str.equals("2")) {
                    CardView cardView = baseViewHolder != null ? (CardView) baseViewHolder.getView(R.id.center_cl_root) : null;
                    ImageView imageView = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.center_iv_cover) : null;
                    RoundedImageView roundedImageView = baseViewHolder != null ? (RoundedImageView) baseViewHolder.getView(R.id.center_iv_head) : null;
                    TextView textView2 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.center_tv_title) : null;
                    if (baseViewHolder != null) {
                        textView = (TextView) baseViewHolder.getView(R.id.center_tv_desc);
                    }
                    if (baseViewHolder != null) {
                        TextView textView3 = (TextView) baseViewHolder.getView(R.id.center_tv_new);
                    }
                    if (cardView != null) {
                        cardView.setVisibility(0);
                    }
                    loadCoverImg(imageView, subGamesBean);
                    loadHeadImg(roundedImageView, subGamesBean);
                    loadTitleStr(textView2, subGamesBean);
                    loadDescStr(textView, subGamesBean);
                }
            } else if (str.equals("1")) {
                RelativeLayout relativeLayout = baseViewHolder != null ? (RelativeLayout) baseViewHolder.getView(R.id.home_cl_root) : null;
                ImageView imageView2 = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.home_iv_cover) : null;
                if (baseViewHolder != null) {
                    textView = (TextView) baseViewHolder.getView(R.id.home_tv_title);
                }
                if (baseViewHolder != null) {
                    TextView textView4 = (TextView) baseViewHolder.getView(R.id.home_tv_new);
                }
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                loadTitleStr(textView, subGamesBean);
                loadCoverImg(imageView2, subGamesBean);
            }
        }
    }

    private final void loadCoverImg(ImageView imageView, SubGamesBean subGamesBean) {
        Context context = this.mContext;
        String str = null;
        if (context != null) {
            if (subGamesBean != null) {
                str = subGamesBean.getImageUrlSec();
            }
            ImageLoaderUtil.loadRecyclerThumbSamllImage(context, imageView, new ImageBean(str));
            return;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    private final void loadTitleStr(TextView textView, SubGamesBean subGamesBean) {
        if (textView != null) {
            textView.setText(subGamesBean != null ? subGamesBean.getAdName() : null);
        }
    }

    private final void loadDescStr(TextView textView, SubGamesBean subGamesBean) {
        if (textView != null) {
            textView.setText(subGamesBean != null ? subGamesBean.getAdDesc() : null);
        }
    }
}
