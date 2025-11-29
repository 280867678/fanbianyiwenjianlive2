package com.seven.movie.agent.mvp.adapter;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.seven.movie.agent.C3715R;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.wallet.bean.GameCenterListp;
import com.seven.movie.commonservice.wallet.bean.Gamep;

/* loaded from: classes9.dex */
public class GameTitleAdapter extends HLWBaseAdapter<GameCenterListp, HLWBaseViewHolder> {
    public GameTitleAdapter() {
        super(C3715R.C3722layout.item_game_title);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, GameCenterListp gameCenterListp) {
        TextView textView = (TextView) hLWBaseViewHolder.getView(C3715R.C3720id.tv_game_title);
        textView.setText(getTitle(gameCenterListp.getBookmarkName()));
        textView.setTextColor(ContextCompat.getColor(this.mContext, gameCenterListp.isSelect() ? C3715R.C3718color.color_main : C3715R.C3718color.color_333));
        textView.setTypeface(gameCenterListp.isSelect() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        if (!TextUtils.isEmpty(gameCenterListp.getBookmarkIconUrl())) {
            hLWBaseViewHolder.getmHImageConfig().loadImg((ImageView) hLWBaseViewHolder.getView(C3715R.C3720id.iv_icon), gameCenterListp.getBookmarkIconUrl());
        } else if (Gamep.HISTORY.equals(StringUtils.emptyString(gameCenterListp.getPlatformCode()))) {
            hLWBaseViewHolder.setImageResource(C3715R.C3720id.iv_icon, C3715R.mipmap.game_list_history);
        } else if (Gamep.GAME_AD.equals(StringUtils.emptyString(gameCenterListp.getPlatformCode()))) {
            hLWBaseViewHolder.setImageResource(C3715R.C3720id.iv_icon, C3715R.mipmap.game_list_activity);
        } else {
            hLWBaseViewHolder.setImageResource(C3715R.C3720id.iv_icon, C3715R.C3719drawable.iv_my_grey_bg);
        }
        ((LinearLayout) hLWBaseViewHolder.getView(C3715R.C3720id.ll_bg)).setBackgroundResource(gameCenterListp.isSelect() ? C3715R.mipmap.game_list_bg_sel : C3715R.mipmap.game_list_bg_nor);
    }

    public String getTitle(String str) {
        if (StringUtils.emptyString(str).length() <= 4) {
            return StringUtils.emptyString(str);
        }
        return str.substring(0, 4) + "...";
    }
}
