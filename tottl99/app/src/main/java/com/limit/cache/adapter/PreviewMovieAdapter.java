package com.limit.cache.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MoviesPreview;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1427c;

/* loaded from: classes.dex */
public class PreviewMovieAdapter extends BaseQuickAdapter<MoviesPreview, BaseViewHolder> {
    public PreviewMovieAdapter(int i, List<MoviesPreview> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MoviesPreview moviesPreview) {
        baseViewHolder.setText(R.id.tv_time, moviesPreview.getHot_time());
        C1427c.m7326c((ImageView) baseViewHolder.getView(R.id.iv_cover), moviesPreview.getHot_pic());
    }
}
