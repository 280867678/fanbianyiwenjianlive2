package tencent.p552r1;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: tencent.r1.a */
/* loaded from: classes.dex */
public abstract class PagerAdapter {

    /* renamed from: a */
    public final DataSetObservable f18483a = new DataSetObservable();

    /* renamed from: a */
    public void mo4450a(ViewGroup viewGroup, int i, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    /* renamed from: b */
    public abstract int mo4449b();

    /* renamed from: c */
    public int mo4448c(Object obj) {
        return -1;
    }

    /* renamed from: d */
    public Object mo4447d(ViewGroup viewGroup, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    /* renamed from: e */
    public abstract boolean mo4446e(View view, Object obj);

    /* renamed from: f */
    public void mo4445f(DataSetObserver dataSetObserver) {
        this.f18483a.registerObserver(dataSetObserver);
    }
}
