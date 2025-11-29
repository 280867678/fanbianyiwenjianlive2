package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.viewpager.widget.a */
/* loaded from: classes.dex */
public abstract class AbstractC0834a {

    /* renamed from: a */
    private final DataSetObservable f4144a = new DataSetObservable();

    /* renamed from: b */
    private DataSetObserver f4145b;

    @Deprecated
    /* renamed from: a */
    public void m22841a(View view, int i, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    /* renamed from: b */
    public void mo4848b(ViewGroup viewGroup, int i, Object obj) {
        m22841a(viewGroup, i, obj);
    }

    @Deprecated
    /* renamed from: c */
    public void m22840c(View view) {
    }

    /* renamed from: d */
    public void mo22839d(ViewGroup viewGroup) {
        m22840c(viewGroup);
    }

    /* renamed from: e */
    public abstract int mo4847e();

    /* renamed from: f */
    public int mo4846f(Object obj) {
        return -1;
    }

    /* renamed from: g */
    public CharSequence mo5362g(int i) {
        return null;
    }

    /* renamed from: h */
    public float m22838h(int i) {
        return 1.0f;
    }

    @Deprecated
    /* renamed from: i */
    public Object m22837i(View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    /* renamed from: j */
    public Object mo4845j(ViewGroup viewGroup, int i) {
        return m22837i(viewGroup, i);
    }

    /* renamed from: k */
    public abstract boolean mo4844k(View view, Object obj);

    /* renamed from: l */
    public void m22836l() {
        synchronized (this) {
            DataSetObserver dataSetObserver = this.f4145b;
            if (dataSetObserver != null) {
                dataSetObserver.onChanged();
            }
        }
        this.f4144a.notifyChanged();
    }

    /* renamed from: m */
    public void m22835m(DataSetObserver dataSetObserver) {
        this.f4144a.registerObserver(dataSetObserver);
    }

    /* renamed from: n */
    public void mo22834n(Parcelable parcelable, ClassLoader classLoader) {
    }

    /* renamed from: o */
    public Parcelable mo22833o() {
        return null;
    }

    @Deprecated
    /* renamed from: p */
    public void m22832p(View view, int i, Object obj) {
    }

    /* renamed from: q */
    public void mo22831q(ViewGroup viewGroup, int i, Object obj) {
        m22832p(viewGroup, i, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void m22830r(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f4145b = dataSetObserver;
        }
    }

    @Deprecated
    /* renamed from: s */
    public void m22829s(View view) {
    }

    /* renamed from: t */
    public void mo22828t(ViewGroup viewGroup) {
        m22829s(viewGroup);
    }

    /* renamed from: u */
    public void m22827u(DataSetObserver dataSetObserver) {
        this.f4144a.unregisterObserver(dataSetObserver);
    }
}
