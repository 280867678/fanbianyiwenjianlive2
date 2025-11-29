package com.niming.weipa.f.b.b;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.a;
import com.niming.weipa.model.SeriesType;
import com.niming.weipa.ui.search.view.EmptyResultItemView;

/* compiled from: EmptySearchAdapter.java */
/* loaded from: classes2.dex */
public class b extends a<SeriesType> {
    EmptyResultItemView.b o0;

    public b(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, SeriesType seriesType) {
        if (view instanceof EmptyResultItemView) {
            EmptyResultItemView emptyResultItemView = (EmptyResultItemView) view;
            emptyResultItemView.setPosition(i);
            emptyResultItemView.setEmptyResultItemViewListener(this.o0);
            emptyResultItemView.setData(seriesType);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new EmptyResultItemView(context);
    }

    public void a(EmptyResultItemView.b bVar) {
        this.o0 = bVar;
    }
}
