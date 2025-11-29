package com.limit.cache.adapter;

import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.SearchLikeWordsItem;
import com.limit.cache.p346h.C5677p;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class SearchKeywordsTagAdapter extends BaseQuickAdapter<SearchLikeWordsItem, BaseViewHolder> {
    public SearchKeywordsTagAdapter(int i, List<SearchLikeWordsItem> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, SearchLikeWordsItem searchLikeWordsItem) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(searchLikeWordsItem, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.tvTag);
        textView.setBackgroundResource(0);
        textView.setTextColor(C5677p.m7640f(textView.getContext(), R.color.colorPrimary));
        baseViewHolder.setText(R.id.tvTag, C7603l.m1974k("#", searchLikeWordsItem.getTitle()));
    }
}
