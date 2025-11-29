package b.b.a.a.n;

import android.view.View;
import b.b.a.a.n.f;
import java.util.Calendar;

/* loaded from: classes.dex */
public class x implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2203b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ y f2204c;

    public x(y yVar, int i) {
        this.f2204c = yVar;
        this.f2203b = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i = this.f2203b;
        int i2 = this.f2204c.f2205c.Z.f2184d;
        Calendar d2 = w.d();
        d2.set(1, i);
        d2.set(2, i2);
        o oVar = new o(d2);
        a aVar = this.f2204c.f2205c.Y;
        if (oVar.compareTo(aVar.f2141b) < 0) {
            oVar = aVar.f2141b;
        } else if (oVar.compareTo(aVar.f2142c) > 0) {
            oVar = aVar.f2142c;
        }
        this.f2204c.f2205c.e0(oVar);
        this.f2204c.f2205c.f0(f.e.DAY);
    }
}
