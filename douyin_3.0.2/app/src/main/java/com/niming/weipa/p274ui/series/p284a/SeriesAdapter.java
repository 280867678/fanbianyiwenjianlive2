package com.niming.weipa.p274ui.series.p284a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.SeriesType;
import com.niming.weipa.p274ui.series.widget.SeriesItemView;

/* renamed from: com.niming.weipa.ui.series.a.a */
/* loaded from: classes2.dex */
public class SeriesAdapter extends BaseAdapter<SeriesType> {
    public SeriesAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new SeriesItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, SeriesType seriesType) {
        if (view instanceof SeriesItemView) {
            SeriesItemView seriesItemView = (SeriesItemView) view;
            seriesItemView.setPosition(i);
            seriesItemView.setData(seriesType);
        }
    }
}
