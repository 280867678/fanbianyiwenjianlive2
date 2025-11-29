package com.seven.movie.svideo.mvp.ui.adpter;

import com.seven.movie.common.hview.PosterView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.svideo.R;

/* loaded from: classes5.dex */
public class SvCarcCollectAdapter extends HLWBaseAdapter<PVideoPage, HLWBaseViewHolder> {
    public SvCarcCollectAdapter() {
        super(R.layout.item_movie_base);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, PVideoPage pVideoPage) {
        ((PosterView) hLWBaseViewHolder.getView(R.id.pv_movie)).showPosterType(2);
    }
}
