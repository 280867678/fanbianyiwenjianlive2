package d.l.a.a.a;

import android.util.Log;

/* loaded from: classes.dex */
public class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private String f9981a = "xiaomi";

    @Override // d.l.a.a.a.a
    public void a(String str) {
        this.f9981a = str;
    }

    @Override // d.l.a.a.a.a
    public void a(String str, Throwable th) {
        Log.v(this.f9981a, str, th);
    }

    @Override // d.l.a.a.a.a
    public void b(String str) {
        Log.v(this.f9981a, str);
    }
}
