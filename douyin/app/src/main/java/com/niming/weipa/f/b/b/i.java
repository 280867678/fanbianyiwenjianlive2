package com.niming.weipa.f.b.b;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.a;
import com.niming.weipa.model.HotWord;
import com.niming.weipa.ui.search.view.SimpleResultItemView;

/* compiled from: SearchResultAdapter.java */
/* loaded from: classes2.dex */
public class i extends a<HotWord> {
    SimpleResultItemView.b o0;

    public i(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, HotWord hotWord) {
        if (view instanceof SimpleResultItemView) {
            SimpleResultItemView simpleResultItemView = (SimpleResultItemView) view;
            simpleResultItemView.setData(hotWord);
            simpleResultItemView.setSimpleResultItemViewListener(this.o0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new SimpleResultItemView(context);
    }

    public void a(SimpleResultItemView.b bVar) {
        this.o0 = bVar;
    }
}
