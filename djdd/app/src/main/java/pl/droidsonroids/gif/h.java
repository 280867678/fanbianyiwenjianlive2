package pl.droidsonroids.gif;

import a.b.a.h0;
import a.b.a.x;
import pl.droidsonroids.gif.u.a;

/* compiled from: GifOptions.java */
@a
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    char f13194a;

    /* renamed from: b  reason: collision with root package name */
    boolean f13195b;

    public h() {
        a();
    }

    private void a() {
        this.f13194a = (char) 1;
        this.f13195b = false;
    }

    public void a(@x(from = 1, to = 65535) int i2) {
        if (i2 < 1 || i2 > 65535) {
            this.f13194a = (char) 1;
        } else {
            this.f13194a = (char) i2;
        }
    }

    public void a(boolean z) {
        this.f13195b = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@h0 h hVar) {
        if (hVar == null) {
            a();
            return;
        }
        this.f13195b = hVar.f13195b;
        this.f13194a = hVar.f13194a;
    }
}
