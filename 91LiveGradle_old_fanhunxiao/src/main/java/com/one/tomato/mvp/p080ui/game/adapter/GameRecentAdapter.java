package com.one.tomato.mvp.p080ui.game.adapter;

import android.content.Context;
import android.support.p005v7.widget.RecyclerView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.p079db.SubGamesBean;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.thirdpart.roundimage.RoundedImageView;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.adapter.GameRecentAdapter */
/* compiled from: GameRecentAdapter.kt */
public final class GameRecentAdapter extends BaseRecyclerViewAdapter<SubGamesBean> {
    public GameRecentAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.game_recent_item, recyclerView);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, SubGamesBean subGamesBean) {
        String str;
        super.convert(baseViewHolder, (Object) subGamesBean);
        String str2 = null;
        RoundedImageView roundedImageView = baseViewHolder != null ? (RoundedImageView) baseViewHolder.getView(R.id.round_view_recent) : null;
        TextView textView = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_recent_title) : null;
        Context context = this.mContext;
        if (context != null) {
            if (subGamesBean != null) {
                str2 = subGamesBean.getImageUrlSec();
            }
            ImageLoaderUtil.loadRecyclerThumbSamllImage(context, roundedImageView, new ImageBean(str2));
            if (textView != null) {
                if (subGamesBean == null || (str = subGamesBean.getAdName()) == null) {
                    str = "";
                }
                textView.setText(str);
                return;
            }
            return;
        }
        Intrinsics.throwNpe();
        throw null;
    }
}
