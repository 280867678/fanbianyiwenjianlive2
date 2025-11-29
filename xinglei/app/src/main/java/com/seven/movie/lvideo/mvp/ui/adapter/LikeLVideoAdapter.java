package com.seven.movie.lvideo.mvp.ui.adapter;

import android.content.Context;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.R;

/* loaded from: classes14.dex */
public class LikeLVideoAdapter extends HLWBaseAdapter<LVideoPage, HLWBaseViewHolder> {
    Context mContext;

    public LikeLVideoAdapter(Context context) {
        super(R.layout.adapter_like_video);
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, LVideoPage lVideoPage) {
        hLWBaseViewHolder.addOnClickListener(R.id.rl_video);
        if (lVideoPage.getShowState() == 0) {
            hLWBaseViewHolder.getView(R.id.layout_info).setVisibility(8);
            hLWBaseViewHolder.getView(R.id.layout_del).setVisibility(0);
            return;
        }
        hLWBaseViewHolder.getView(R.id.layout_info).setVisibility(0);
        hLWBaseViewHolder.getView(R.id.layout_del).setVisibility(8);
        hLWBaseViewHolder.getmHImageConfig().providerMyGreyColorBg();
        hLWBaseViewHolder.setImageUrl(R.id.iv_video, lVideoPage.getCoverAddr());
        hLWBaseViewHolder.setText(R.id.tv_like_num, NumberUtils.formatNumberToW(lVideoPage.getLikeCount()));
    }
}
