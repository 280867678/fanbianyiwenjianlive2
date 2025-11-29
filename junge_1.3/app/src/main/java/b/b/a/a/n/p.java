package b.b.a.a.n;

import android.widget.BaseAdapter;
import java.util.Calendar;

/* loaded from: classes.dex */
public class p extends BaseAdapter {

    /* renamed from: f  reason: collision with root package name */
    public static final int f2188f = w.d().getMaximum(4);

    /* renamed from: b  reason: collision with root package name */
    public final o f2189b;

    /* renamed from: c  reason: collision with root package name */
    public final d<?> f2190c;

    /* renamed from: d  reason: collision with root package name */
    public c f2191d;

    /* renamed from: e  reason: collision with root package name */
    public final a f2192e;

    public p(o oVar, d<?> dVar, a aVar) {
        this.f2189b = oVar;
        this.f2190c = dVar;
        this.f2192e = aVar;
    }

    public int a() {
        return this.f2189b.g();
    }

    /* renamed from: b */
    public Long getItem(int i) {
        if (i < this.f2189b.g() || i > c()) {
            return null;
        }
        o oVar = this.f2189b;
        Calendar a2 = w.a(oVar.f2182b);
        a2.set(5, (i - oVar.g()) + 1);
        return Long.valueOf(a2.getTimeInMillis());
    }

    public int c() {
        return (this.f2189b.g() + this.f2189b.f2187g) - 1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return a() + this.f2189b.f2187g;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.f2189b.f2186f;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x011a  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r11, android.view.View r12, android.view.ViewGroup r13) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.a.a.n.p.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }
}
