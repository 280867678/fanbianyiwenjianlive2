package d.b.a.r;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.w0;
import android.util.Log;
import d.b.a.u.c;
import d.b.a.w.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: RequestTracker.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: d  reason: collision with root package name */
    private static final String f7118d = "RequestTracker";

    /* renamed from: a  reason: collision with root package name */
    private final Set<c> f7119a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b  reason: collision with root package name */
    private final List<c> f7120b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private boolean f7121c;

    @w0
    void a(c cVar) {
        this.f7119a.add(cVar);
    }

    public boolean b(@h0 c cVar) {
        return a(cVar, true);
    }

    public void c(@g0 c cVar) {
        this.f7119a.add(cVar);
        if (!this.f7121c) {
            cVar.g();
            return;
        }
        if (Log.isLoggable(f7118d, 2)) {
            Log.v(f7118d, "Paused, delaying request");
        }
        this.f7120b.add(cVar);
    }

    public void d() {
        this.f7121c = true;
        for (c cVar : l.a(this.f7119a)) {
            if (cVar.isRunning()) {
                cVar.pause();
                this.f7120b.add(cVar);
            }
        }
    }

    public void e() {
        for (c cVar : l.a(this.f7119a)) {
            if (!cVar.h() && !cVar.isCancelled()) {
                cVar.pause();
                if (!this.f7121c) {
                    cVar.g();
                } else {
                    this.f7120b.add(cVar);
                }
            }
        }
    }

    public void f() {
        this.f7121c = false;
        for (c cVar : l.a(this.f7119a)) {
            if (!cVar.h() && !cVar.isCancelled() && !cVar.isRunning()) {
                cVar.g();
            }
        }
        this.f7120b.clear();
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f7119a.size() + ", isPaused=" + this.f7121c + "}";
    }

    private boolean a(@h0 c cVar, boolean z) {
        boolean z2 = true;
        if (cVar == null) {
            return true;
        }
        boolean remove = this.f7119a.remove(cVar);
        if (!this.f7120b.remove(cVar) && !remove) {
            z2 = false;
        }
        if (z2) {
            cVar.clear();
            if (z) {
                cVar.a();
            }
        }
        return z2;
    }

    public boolean b() {
        return this.f7121c;
    }

    public void a() {
        for (c cVar : l.a(this.f7119a)) {
            a(cVar, false);
        }
        this.f7120b.clear();
    }

    public void c() {
        this.f7121c = true;
        for (c cVar : l.a(this.f7119a)) {
            if (cVar.isRunning() || cVar.h()) {
                cVar.pause();
                this.f7120b.add(cVar);
            }
        }
    }
}
