package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.viewpager.widget.a */
/* loaded from: classes.dex */
public abstract class AbstractC0817a {

    /* renamed from: a */
    private final DataSetObservable f4138a = new DataSetObservable();

    /* renamed from: b */
    private DataSetObserver f4139b;

    @Deprecated
    /* renamed from: a */
    public void mo4929a(View view, int i, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    /* renamed from: b */
    public void mo3440b(ViewGroup viewGroup, int i, Object obj) {
        mo4929a(viewGroup, i, obj);
    }

    @Deprecated
    /* renamed from: c */
    public void mo4930c(View view) {
    }

    /* renamed from: d */
    public void mo3441d(ViewGroup viewGroup) {
        mo4930c(viewGroup);
    }

    /* renamed from: e */
    public abstract int mo4931e();

    /* renamed from: f */
    public int mo4932f(Object obj) {
        return -1;
    }

    /* renamed from: g */
    public CharSequence mo4933g(int i) {
        return null;
    }

    /* renamed from: h */
    public float mo4934h(int i) {
        return 1.0f;
    }

    @Deprecated
    /* renamed from: i */
    public Object mo4935i(View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    /* renamed from: j */
    public Object mo3442j(ViewGroup viewGroup, int i) {
        return mo4935i(viewGroup, i);
    }

    /* renamed from: k */
    public abstract boolean mo3443k(View view, Object obj);

    /* renamed from: l */
    public void mo4936l() {
        synchronized (this) {
            DataSetObserver dataSetObserver = this.f4139b;
            if (dataSetObserver != null) {
                dataSetObserver.onChanged();
            }
        }
        this.f4138a.notifyChanged();
    }

    /* renamed from: m */
    public void mo4937m(DataSetObserver dataSetObserver) {
        this.f4138a.registerObserver(dataSetObserver);
    }

    /* renamed from: n */
    public void mo3444n(Parcelable parcelable, ClassLoader classLoader) {
    }

    /* renamed from: o */
    public Parcelable mo3445o() {
        return null;
    }

    @Deprecated
    /* renamed from: p */
    public void mo4938p(View view, int i, Object obj) {
    }

    /* renamed from: q */
    public void mo3446q(ViewGroup viewGroup, int i, Object obj) {
        mo4938p(viewGroup, i, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void mo4939r(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f4139b = dataSetObserver;
        }
    }

    @Deprecated
    /* renamed from: s */
    public void mo4940s(View view) {
    }

    /* renamed from: t */
    public void mo3447t(ViewGroup viewGroup) {
        mo4940s(viewGroup);
    }

    /* renamed from: u */
    public void mo4941u(DataSetObserver dataSetObserver) {
        this.f4138a.unregisterObserver(dataSetObserver);
    }
}
