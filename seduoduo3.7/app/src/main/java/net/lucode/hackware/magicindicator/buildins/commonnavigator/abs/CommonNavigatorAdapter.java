package net.lucode.hackware.magicindicator.buildins.commonnavigator.abs;

import android.content.Context;
import android.database.DataSetObservable;
import android.database.DataSetObserver;

/* loaded from: classes.dex */
public abstract class CommonNavigatorAdapter {

    /* renamed from: a */
    public final DataSetObservable f41166a = new DataSetObservable();

    /* renamed from: a */
    public abstract int mo3472a();

    /* renamed from: a */
    public abstract IPagerIndicator mo3471a(Context context);

    /* renamed from: a */
    public abstract IPagerTitleView mo3470a(Context context, int i);

    /* renamed from: a */
    public final void m3469a(DataSetObserver dataSetObserver) {
        this.f41166a.registerObserver(dataSetObserver);
    }

    /* renamed from: b */
    public float m3467b(Context context, int i) {
        return 1.0f;
    }

    /* renamed from: b */
    public final void m3466b(DataSetObserver dataSetObserver) {
        this.f41166a.unregisterObserver(dataSetObserver);
    }

    /* renamed from: b */
    public final void m3468b() {
        this.f41166a.notifyChanged();
    }
}
