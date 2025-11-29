package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.viewpager.widget.a */
/* loaded from: classes.dex */
public abstract class AbstractC0842a {

    /* renamed from: a */
    private final DataSetObservable f4129a = new DataSetObservable();

    /* renamed from: b */
    private DataSetObserver f4130b;

    @Deprecated
    /* renamed from: a */
    public void m23886a(View view, int i, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    /* renamed from: b */
    public void mo4975b(ViewGroup viewGroup, int i, Object obj) {
        m23886a(viewGroup, i, obj);
    }

    @Deprecated
    /* renamed from: c */
    public void m23885c(View view) {
    }

    /* renamed from: d */
    public void mo23884d(ViewGroup viewGroup) {
        m23885c(viewGroup);
    }

    /* renamed from: e */
    public abstract int mo4974e();

    /* renamed from: f */
    public int mo4973f(Object obj) {
        return -1;
    }

    /* renamed from: g */
    public CharSequence mo5493g(int i) {
        return null;
    }

    /* renamed from: h */
    public float m23883h(int i) {
        return 1.0f;
    }

    @Deprecated
    /* renamed from: i */
    public Object m23882i(View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    /* renamed from: j */
    public Object mo4972j(ViewGroup viewGroup, int i) {
        return m23882i(viewGroup, i);
    }

    /* renamed from: k */
    public abstract boolean mo4971k(View view, Object obj);

    /* renamed from: l */
    public void m23881l() {
        synchronized (this) {
            DataSetObserver dataSetObserver = this.f4130b;
            if (dataSetObserver != null) {
                dataSetObserver.onChanged();
            }
        }
        this.f4129a.notifyChanged();
    }

    /* renamed from: m */
    public void m23880m(DataSetObserver dataSetObserver) {
        this.f4129a.registerObserver(dataSetObserver);
    }

    /* renamed from: n */
    public void mo23879n(Parcelable parcelable, ClassLoader classLoader) {
    }

    /* renamed from: o */
    public Parcelable mo23878o() {
        return null;
    }

    @Deprecated
    /* renamed from: p */
    public void m23877p(View view, int i, Object obj) {
    }

    /* renamed from: q */
    public void mo23876q(ViewGroup viewGroup, int i, Object obj) {
        m23877p(viewGroup, i, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void m23875r(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f4130b = dataSetObserver;
        }
    }

    @Deprecated
    /* renamed from: s */
    public void m23874s(View view) {
    }

    /* renamed from: t */
    public void mo23873t(ViewGroup viewGroup) {
        m23874s(viewGroup);
    }

    /* renamed from: u */
    public void m23872u(DataSetObserver dataSetObserver) {
        this.f4129a.unregisterObserver(dataSetObserver);
    }
}
