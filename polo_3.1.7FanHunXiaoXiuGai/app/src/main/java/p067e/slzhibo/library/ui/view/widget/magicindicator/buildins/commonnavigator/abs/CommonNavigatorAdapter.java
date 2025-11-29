package p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs;
import android.content.Context;
import android.database.DataSetObservable;
import android.database.DataSetObserver;

/* compiled from: CommonNavigatorAdapter.java */
/* renamed from: e.t.a.h.f.k.u.e.c.a.a */
/* loaded from: classes2.dex */
public abstract class CommonNavigatorAdapter {          //CommonNavigatorAdapter

    /* renamed from: a */
    public final DataSetObservable f19683a = new DataSetObservable();

    /* renamed from: a */
    public abstract int mo2074a();

    /* renamed from: a */
    public abstract IPagerIndicator mo2073a(Context context);

    /* renamed from: a */
    public abstract IPagerTitleView mo2072a(Context context, int i);

    /* renamed from: a */
    public final void m2071a(DataSetObserver dataSetObserver) {
        this.f19683a.registerObserver(dataSetObserver);
    }

    /* renamed from: b */
    public float m2069b(Context context, int i) {
        return 1.0f;
    }

    /* renamed from: b */
    public final void m2068b(DataSetObserver dataSetObserver) {
        this.f19683a.unregisterObserver(dataSetObserver);
    }

    /* renamed from: b */
    public final void m2070b() {
        this.f19683a.notifyChanged();
    }
}
