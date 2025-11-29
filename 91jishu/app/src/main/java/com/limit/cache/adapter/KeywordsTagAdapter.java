package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.KeyWords;
import com.p481cw.p482x173d658.R;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class KeywordsTagAdapter extends BaseQuickAdapter<KeyWords, BaseViewHolder> {
    public KeywordsTagAdapter(int i, List<KeyWords> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, KeyWords keyWords) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(keyWords, "item");
        baseViewHolder.setText(R.id.tvTag, keyWords.getKeywords());
    }
}
