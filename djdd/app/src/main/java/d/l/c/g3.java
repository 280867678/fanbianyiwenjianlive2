package d.l.c;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public class g3 extends b3 {

    /* renamed from: e  reason: collision with root package name */
    private SharedPreferences f10234e;

    public g3(Context context, int i2) {
        super(context, i2);
        this.f10234e = context.getSharedPreferences("mipush_extra", 0);
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a */
    public int mo6002a() {
        return 9;
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a  reason: collision with other method in class */
    public q6 mo6002a() {
        return q6.TopApp;
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a */
    public String mo6002a() {
        return null;
    }
}
