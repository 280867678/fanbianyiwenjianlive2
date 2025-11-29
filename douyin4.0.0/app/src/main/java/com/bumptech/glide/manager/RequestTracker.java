package com.bumptech.glide.manager;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.alipay.sdk.util.C1705g;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.C2281l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.bumptech.glide.manager.m */
/* loaded from: classes.dex */
public class RequestTracker {

    /* renamed from: a */
    private static final String f14108a = "RequestTracker";

    /* renamed from: b */
    private final Set<Request> f14109b = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: c */
    private final List<Request> f14110c = new ArrayList();

    /* renamed from: d */
    private boolean f14111d;

    /* renamed from: a */
    public void m27612a(@NonNull Request dVar) {
        this.f14109b.add(dVar);
        if (!this.f14111d) {
            dVar.mo27404a();
            return;
        }
        dVar.mo27401b();
        if (Log.isLoggable(f14108a, 2)) {
            Log.v(f14108a, "Paused, delaying request");
        }
        this.f14110c.add(dVar);
    }

    @VisibleForTesting
    /* renamed from: b */
    void m27610b(Request dVar) {
        this.f14109b.add(dVar);
    }

    /* renamed from: c */
    public boolean m27608c(@Nullable Request dVar) {
        boolean z = true;
        if (dVar == null) {
            return true;
        }
        boolean remove = this.f14109b.remove(dVar);
        if (!this.f14110c.remove(dVar) && !remove) {
            z = false;
        }
        if (z) {
            dVar.mo27401b();
        }
        return z;
    }

    /* renamed from: a */
    public boolean m27613a() {
        return this.f14111d;
    }

    /* renamed from: b */
    public void m27611b() {
        this.f14111d = true;
        for (Request dVar : C2281l.m27307a(this.f14109b)) {
            if (dVar.mo27397d()) {
                dVar.mo27399c();
                this.f14110c.add(dVar);
            }
        }
    }

    /* renamed from: c */
    public void m27609c() {
        this.f14111d = true;
        for (Request dVar : C2281l.m27307a(this.f14109b)) {
            if (dVar.mo27397d() || dVar.mo27395e()) {
                dVar.mo27401b();
                this.f14110c.add(dVar);
            }
        }
    }

    /* renamed from: d */
    public void m27607d() {
        this.f14111d = false;
        for (Request dVar : C2281l.m27307a(this.f14109b)) {
            if (!dVar.mo27395e() && !dVar.mo27397d()) {
                dVar.mo27404a();
            }
        }
        this.f14110c.clear();
    }

    /* renamed from: e */
    public void m27606e() {
        for (Request dVar : C2281l.m27307a(this.f14109b)) {
            m27608c(dVar);
        }
        this.f14110c.clear();
    }

    /* renamed from: f */
    public void m27605f() {
        for (Request dVar : C2281l.m27307a(this.f14109b)) {
            if (!dVar.mo27395e() && !dVar.mo27393f()) {
                dVar.mo27401b();
                if (!this.f14111d) {
                    dVar.mo27404a();
                } else {
                    this.f14110c.add(dVar);
                }
            }
        }
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f14109b.size() + ", isPaused=" + this.f14111d + C1705g.f11538d;
    }
}
