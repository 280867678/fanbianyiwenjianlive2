package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.KeyWords;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class KeywordsTagAdapter extends BaseQuickAdapter<KeyWords, BaseViewHolder> {
    public KeywordsTagAdapter(int i, List<KeyWords> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, KeyWords keyWords) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(keyWords, "item");
        baseViewHolder.setText(R.id.tvTag, keyWords.getKeywords());
    }
}
