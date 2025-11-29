package d.e.d.v0.a;

import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import d.e.d.v0.a.c.c;
import java.util.List;

/* compiled from: CommonAdapter.java */
/* loaded from: classes.dex */
public abstract class a<T> extends b<T> {

    /* renamed from: g  reason: collision with root package name */
    protected int f9170g;

    /* renamed from: h  reason: collision with root package name */
    protected LayoutInflater f9171h;

    /* compiled from: CommonAdapter.java */
    /* renamed from: d.e.d.v0.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0258a implements d.e.d.v0.a.c.a<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9172a;

        C0258a(int i2) {
            this.f9172a = i2;
        }

        @Override // d.e.d.v0.a.c.a
        public int a() {
            return this.f9172a;
        }

        @Override // d.e.d.v0.a.c.a
        public boolean a(T t, int i2) {
            return true;
        }

        @Override // d.e.d.v0.a.c.a
        public void a(c cVar, T t, int i2) {
            a.this.a(cVar, (c) t, i2);
        }
    }

    public a(FragmentActivity fragmentActivity, int i2, List<T> list) {
        super(fragmentActivity, list);
        this.f9171h = LayoutInflater.from(fragmentActivity);
        this.f9170g = i2;
        a(new C0258a(i2));
    }

    protected abstract void a(c cVar, T t, int i2);
}
