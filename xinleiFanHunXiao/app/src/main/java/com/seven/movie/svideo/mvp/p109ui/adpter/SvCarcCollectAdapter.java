package com.seven.movie.svideo.mvp.p109ui.adpter;

import com.seven.movie.common.hview.PosterView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.svideo.C5609R;

/* renamed from: com.seven.movie.svideo.mvp.ui.adpter.SvCarcCollectAdapter */
/* loaded from: classes5.dex */
public class SvCarcCollectAdapter extends HLWBaseAdapter<PVideoPage, HLWBaseViewHolder> {
    public SvCarcCollectAdapter() {
        super(C5609R.C5616layout.item_movie_base);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, PVideoPage pVideoPage) {
        ((PosterView) hLWBaseViewHolder.getView(C5609R.C5614id.pv_movie)).showPosterType(2);
    }
}
