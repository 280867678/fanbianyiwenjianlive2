package com.niming.weipa.p298ui.search.p311a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.HotWord;
import com.niming.weipa.p298ui.search.view.SimpleResultItemView;

/* renamed from: com.niming.weipa.ui.search.a.i */
/* loaded from: classes2.dex */
public class SearchResultAdapter extends BaseAdapter<HotWord> {

    /* renamed from: a */
    SimpleResultItemView.AbstractC6363a f31927a;

    public SearchResultAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new SimpleResultItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, HotWord hotWord) {
        if (view instanceof SimpleResultItemView) {
            SimpleResultItemView simpleResultItemView = (SimpleResultItemView) view;
            simpleResultItemView.setData(hotWord);
            simpleResultItemView.setSimpleResultItemViewListener(this.f31927a);
        }
    }

    /* renamed from: a */
    public void m7425a(SimpleResultItemView.AbstractC6363a aVar) {
        this.f31927a = aVar;
    }
}
