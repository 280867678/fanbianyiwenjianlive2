package com.niming.weipa.p274ui.search.p283a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.HotWord;
import com.niming.weipa.p274ui.search.view.SimpleResultItemView;

/* renamed from: com.niming.weipa.ui.search.a.g */
/* loaded from: classes2.dex */
public class SearchResultAdapter extends BaseAdapter<HotWord> {

    /* renamed from: a */
    SimpleResultItemView.AbstractC5353a f28515a;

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
            simpleResultItemView.setSimpleResultItemViewListener(this.f28515a);
        }
    }

    /* renamed from: a */
    public void m7088a(SimpleResultItemView.AbstractC5353a aVar) {
        this.f28515a = aVar;
    }
}
