package com.bumptech.glide.manager;

import android.util.Log;
import com.bumptech.glide.p237e.AbstractC2707d;
import com.bumptech.glide.p241g.C2726k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.bumptech.glide.manager.m */
/* loaded from: classes.dex */
public class RequestTracker {

    /* renamed from: a */
    private final Set<AbstractC2707d> f14381a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    private final List<AbstractC2707d> f14382b = new ArrayList();

    /* renamed from: c */
    private boolean f14383c;

    /* renamed from: a */
    public void m10419a(AbstractC2707d dVar) {
        this.f14381a.add(dVar);
        if (!this.f14383c) {
            dVar.mo11285a();
            return;
        }
        dVar.mo11282b();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f14382b.add(dVar);
    }

    /* renamed from: b */
    public boolean m10416b(AbstractC2707d dVar) {
        return m10418a(dVar, true);
    }

    /* renamed from: a */
    private boolean m10418a(AbstractC2707d dVar, boolean z) {
        boolean z2 = true;
        if (dVar == null) {
            return true;
        }
        boolean remove = this.f14381a.remove(dVar);
        if (!this.f14382b.remove(dVar) && !remove) {
            z2 = false;
        }
        if (z2) {
            dVar.mo11282b();
            if (z) {
                dVar.mo11271h();
            }
        }
        return z2;
    }

    /* renamed from: a */
    public void m10420a() {
        this.f14383c = true;
        for (AbstractC2707d dVar : C2726k.m11199a(this.f14381a)) {
            if (dVar.mo11280c()) {
                dVar.mo11282b();
                this.f14382b.add(dVar);
            }
        }
    }

    /* renamed from: b */
    public void m10417b() {
        this.f14383c = false;
        for (AbstractC2707d dVar : C2726k.m11199a(this.f14381a)) {
            if (!dVar.mo11278d() && !dVar.mo11280c()) {
                dVar.mo11285a();
            }
        }
        this.f14382b.clear();
    }

    /* renamed from: c */
    public void m10415c() {
        for (AbstractC2707d dVar : C2726k.m11199a(this.f14381a)) {
            m10418a(dVar, false);
        }
        this.f14382b.clear();
    }

    /* renamed from: d */
    public void m10414d() {
        for (AbstractC2707d dVar : C2726k.m11199a(this.f14381a)) {
            if (!dVar.mo11278d() && !dVar.mo11274f()) {
                dVar.mo11282b();
                if (!this.f14383c) {
                    dVar.mo11285a();
                } else {
                    this.f14382b.add(dVar);
                }
            }
        }
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f14381a.size() + ", isPaused=" + this.f14383c + "}";
    }
}
