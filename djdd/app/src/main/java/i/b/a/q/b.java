package i.b.a.q;

import android.content.res.Resources;
import android.util.Log;
import i.b.a.c;

/* compiled from: ErrorDialogConfig.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    final Resources f12687a;

    /* renamed from: b  reason: collision with root package name */
    final int f12688b;

    /* renamed from: c  reason: collision with root package name */
    final int f12689c;

    /* renamed from: e  reason: collision with root package name */
    c f12691e;

    /* renamed from: g  reason: collision with root package name */
    String f12693g;

    /* renamed from: h  reason: collision with root package name */
    int f12694h;

    /* renamed from: i  reason: collision with root package name */
    Class<?> f12695i;

    /* renamed from: f  reason: collision with root package name */
    boolean f12692f = true;

    /* renamed from: d  reason: collision with root package name */
    final f f12690d = new f();

    public b(Resources resources, int i2, int i3) {
        this.f12687a = resources;
        this.f12688b = i2;
        this.f12689c = i3;
    }

    public b a(Class<? extends Throwable> cls, int i2) {
        this.f12690d.a(cls, i2);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c b() {
        c cVar = this.f12691e;
        return cVar != null ? cVar : c.e();
    }

    public int a(Throwable th) {
        Integer a2 = this.f12690d.a(th);
        if (a2 != null) {
            return a2.intValue();
        }
        String str = c.TAG;
        Log.d(str, "No specific message ressource ID found for " + th);
        return this.f12689c;
    }

    public void a(int i2) {
        this.f12694h = i2;
    }

    public void a(Class<?> cls) {
        this.f12695i = cls;
    }

    public void a() {
        this.f12692f = false;
    }

    public void a(String str) {
        this.f12693g = str;
    }

    public void a(c cVar) {
        this.f12691e = cVar;
    }
}
