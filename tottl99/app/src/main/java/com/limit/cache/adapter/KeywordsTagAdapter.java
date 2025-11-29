package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.KeyWords;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class KeywordsTagAdapter extends BaseQuickAdapter<KeyWords, BaseViewHolder> {
    public KeywordsTagAdapter(int i, List<KeyWords> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, KeyWords keyWords) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(keyWords, "item");
        baseViewHolder.setText(R.id.tvTag, keyWords.getKeywords());
    }
}
