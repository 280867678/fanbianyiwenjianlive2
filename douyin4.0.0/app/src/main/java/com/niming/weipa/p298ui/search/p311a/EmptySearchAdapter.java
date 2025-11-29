package com.niming.weipa.p298ui.search.p311a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.SeriesType;
import com.niming.weipa.p298ui.search.view.EmptyResultItemView;

/* renamed from: com.niming.weipa.ui.search.a.b */
/* loaded from: classes2.dex */
public class EmptySearchAdapter extends BaseAdapter<SeriesType> {

    /* renamed from: a */
    EmptyResultItemView.AbstractC6346a f31917a;

    public EmptySearchAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new EmptyResultItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, SeriesType seriesType) {
        if (view instanceof EmptyResultItemView) {
            EmptyResultItemView emptyResultItemView = (EmptyResultItemView) view;
            emptyResultItemView.setPosition(i);
            emptyResultItemView.setEmptyResultItemViewListener(this.f31917a);
            emptyResultItemView.setData(seriesType);
        }
    }

    /* renamed from: a */
    public void m7439a(EmptyResultItemView.AbstractC6346a aVar) {
        this.f31917a = aVar;
    }
}
