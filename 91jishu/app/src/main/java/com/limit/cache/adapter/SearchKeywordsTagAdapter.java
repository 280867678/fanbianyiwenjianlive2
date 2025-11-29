package com.limit.cache.adapter;

import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.SearchLikeWordsItem;
import com.limit.cache.p340h.C5534k;
import com.p481cw.p482x173d658.R;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class SearchKeywordsTagAdapter extends BaseQuickAdapter<SearchLikeWordsItem, BaseViewHolder> {
    public SearchKeywordsTagAdapter(int i, List<SearchLikeWordsItem> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, SearchLikeWordsItem searchLikeWordsItem) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(searchLikeWordsItem, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.tvTag);
        textView.setBackgroundResource(0);
        textView.setTextColor(C5534k.m6985f(textView.getContext(), R.color.colorPrimary));
        baseViewHolder.setText(R.id.tvTag, C7261l.m1857k("#", searchLikeWordsItem.getTitle()));
    }
}
