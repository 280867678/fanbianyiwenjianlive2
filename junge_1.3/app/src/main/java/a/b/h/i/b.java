package a.b.h.i;

import a.b.h.i.m;
import android.content.Context;
import android.view.LayoutInflater;

/* loaded from: classes.dex */
public abstract class b implements m {

    /* renamed from: b  reason: collision with root package name */
    public Context f205b;

    /* renamed from: c  reason: collision with root package name */
    public Context f206c;

    /* renamed from: d  reason: collision with root package name */
    public g f207d;

    /* renamed from: e  reason: collision with root package name */
    public LayoutInflater f208e;

    /* renamed from: f  reason: collision with root package name */
    public m.a f209f;

    /* renamed from: g  reason: collision with root package name */
    public int f210g;
    public int h;
    public n i;
    public int j;

    public b(Context context, int i, int i2) {
        this.f205b = context;
        this.f208e = LayoutInflater.from(context);
        this.f210g = i;
        this.h = i2;
    }

    @Override // a.b.h.i.m
    public int c() {
        return this.j;
    }

    @Override // a.b.h.i.m
    public boolean i(g gVar, i iVar) {
        return false;
    }

    @Override // a.b.h.i.m
    public boolean j(g gVar, i iVar) {
        return false;
    }

    @Override // a.b.h.i.m
    public void l(m.a aVar) {
        this.f209f = aVar;
    }
}
