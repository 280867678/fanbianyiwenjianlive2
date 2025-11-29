package com.seven.movie.agent.mvp.adapter;

import android.widget.ImageView;
import com.common.use.util.StringUtils;
import com.seven.movie.agent.C3715R;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;

/* loaded from: classes9.dex */
public class GamePromotionAdapter extends HLWBaseAdapter<PBootADs, HLWBaseViewHolder> {
    public GamePromotionAdapter() {
        super(C3715R.C3722layout.item_game);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, PBootADs pBootADs) {
        hLWBaseViewHolder.setImageUrl((ImageView) hLWBaseViewHolder.getView(C3715R.C3720id.iv_pic), StringUtils.emptyString(pBootADs.getThumbnailUrl()));
        hLWBaseViewHolder.addOnClickListener(C3715R.C3720id.ll_ads);
    }
}
