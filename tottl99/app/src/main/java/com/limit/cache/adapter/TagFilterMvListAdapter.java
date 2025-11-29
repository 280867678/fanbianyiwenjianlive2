package com.limit.cache.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.limit.cache.bean.MoviesAndTag;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.p337d.C5358m;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1444i;

/* loaded from: classes.dex */
public class TagFilterMvListAdapter extends BaseQuickAdapter<MoviesAndTag, BaseViewHolder> {
    public TagFilterMvListAdapter(int i, List<MoviesAndTag> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MoviesAndTag moviesAndTag) {
        C1444i.m7378k(moviesAndTag.getTitle(), (TextView) baseViewHolder.getView(R.id.tv_title));
        C1444i.m7378k(moviesAndTag.getScore(), (TextView) baseViewHolder.getView(R.id.tvNum));
        C1427c.m7326c((ImageView) baseViewHolder.getView(R.id.iv_cover), moviesAndTag.getCover());
        List<VideoTag> tags = moviesAndTag.getTags();
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R.id.tagFlowLayout);
        if (tags == null || tags.size() == 0) {
            recyclerView.setVisibility(4);
        } else {
            recyclerView.setVisibility(0);
            recyclerView.setLayoutManager(new FlexboxLayoutManager(this.mContext));
            new FlowTagAdapter(R.layout.item_tag_flow, tags).bindToRecyclerView(recyclerView);
        }
        C5358m.m23905m(baseViewHolder, this.mContext, moviesAndTag.getPrice(), moviesAndTag.getType(), moviesAndTag.getIs_buy());
    }
}
