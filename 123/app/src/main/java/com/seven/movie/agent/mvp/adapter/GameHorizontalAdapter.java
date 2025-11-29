package com.seven.movie.agent.mvp.adapter;

import android.widget.RelativeLayout;
import com.common.use.util.StringUtils;
import com.seven.movie.agent.R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes9.dex */
public class GameHorizontalAdapter extends HLWBaseAdapter<Gamep, HLWBaseViewHolder> {
    public GameHorizontalAdapter() {
        super(R.layout.item_game_horizontal);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, Gamep gamep) {
        HImageConfig hImageConfig = hLWBaseViewHolder.getmHImageConfig();
        hImageConfig.providerGameCenterBg();
        hImageConfig.loadGifImg((CircleImageView) hLWBaseViewHolder.getView(R.id.cv_game_icon), StringUtils.emptyString(gamep.getNewIconUrl()));
        hLWBaseViewHolder.setGone(R.id.iv_select, gamep.isSelect());
        hLWBaseViewHolder.setGone(R.id.tv_tag, gamep.isSelect());
        hLWBaseViewHolder.setText(R.id.tv_tag, gamep.getPlatformName());
        hLWBaseViewHolder.setText(R.id.tv_name, StringUtils.emptyString(gamep.getGameName()));
        RelativeLayout relativeLayout = (RelativeLayout) hLWBaseViewHolder.getView(R.id.rl_bg);
        if (gamep.isSelect()) {
            relativeLayout.setScaleX(1.2f);
            relativeLayout.setScaleY(1.2f);
            return;
        }
        relativeLayout.setScaleX(1.0f);
        relativeLayout.setScaleY(1.0f);
    }
}
