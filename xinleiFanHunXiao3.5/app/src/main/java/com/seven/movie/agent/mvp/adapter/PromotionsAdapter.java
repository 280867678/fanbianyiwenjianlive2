package com.seven.movie.agent.mvp.adapter;

import android.widget.ImageView;
import com.seven.movie.agent.C3715R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.game.bean.GameGiftp;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/agent/mvp/adapter/PromotionsAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/game/bean/GameGiftp;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "module_agent_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class PromotionsAdapter extends HLWBaseAdapter<GameGiftp, HLWBaseViewHolder> {
    public PromotionsAdapter() {
        super(C3715R.C3722layout.item_promotions);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable GameGiftp gameGiftp) {
        String str;
        String str2;
        ImageView imageView = hLWBaseViewHolder != null ? (ImageView) hLWBaseViewHolder.getView(C3715R.C3720id.iv_bg) : null;
        HImageConfig hImageConfig = new HImageConfig(this.mContext);
        hImageConfig.providerPlaceholderPosterHorizontal();
        if (imageView != null) {
            if (gameGiftp == null || (str2 = gameGiftp.getImgUrl()) == null) {
                str2 = "";
            }
            hImageConfig.loadImg(imageView, str2);
        }
        if (hLWBaseViewHolder != null) {
            int i = C3715R.C3720id.tv_time;
            if (gameGiftp == null || (str = gameGiftp.getSubtitle()) == null) {
                str = "";
            }
            hLWBaseViewHolder.setText(i, str);
        }
    }
}
