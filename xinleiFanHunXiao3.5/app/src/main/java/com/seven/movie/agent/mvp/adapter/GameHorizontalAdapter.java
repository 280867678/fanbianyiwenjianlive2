package com.seven.movie.agent.mvp.adapter;

import android.widget.RelativeLayout;
import com.common.use.util.StringUtils;
import com.seven.movie.agent.C3715R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes9.dex */
public class GameHorizontalAdapter extends HLWBaseAdapter<Gamep, HLWBaseViewHolder> {
    public GameHorizontalAdapter() {
        super(C3715R.C3722layout.item_game_horizontal);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, Gamep gamep) {
        HImageConfig hImageConfig = hLWBaseViewHolder.getmHImageConfig();
        hImageConfig.providerGameCenterBg();
        hImageConfig.loadGifImg((CircleImageView) hLWBaseViewHolder.getView(C3715R.C3720id.cv_game_icon), StringUtils.emptyString(gamep.getNewIconUrl()));
        hLWBaseViewHolder.setGone(C3715R.C3720id.iv_select, gamep.isSelect());
        hLWBaseViewHolder.setGone(C3715R.C3720id.tv_tag, gamep.isSelect());
        hLWBaseViewHolder.setText(C3715R.C3720id.tv_tag, gamep.getPlatformName());
        hLWBaseViewHolder.setText(C3715R.C3720id.tv_name, StringUtils.emptyString(gamep.getGameName()));
        RelativeLayout relativeLayout = (RelativeLayout) hLWBaseViewHolder.getView(C3715R.C3720id.rl_bg);
        if (gamep.isSelect()) {
            relativeLayout.setScaleX(1.2f);
            relativeLayout.setScaleY(1.2f);
            return;
        }
        relativeLayout.setScaleX(1.0f);
        relativeLayout.setScaleY(1.0f);
    }
}
