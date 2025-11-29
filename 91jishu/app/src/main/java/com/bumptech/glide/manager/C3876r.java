package com.bumptech.glide.manager;

import android.util.Log;
import com.bumptech.glide.p291r.AbstractC3908c;
import com.bumptech.glide.p295t.C3957k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.bumptech.glide.manager.r */
/* loaded from: classes.dex */
public class C3876r {

    /* renamed from: a */
    private final Set<AbstractC3908c> f14737a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    private final List<AbstractC3908c> f14738b = new ArrayList();

    /* renamed from: c */
    private boolean f14739c;

    /* renamed from: a */
    public boolean m13267a(AbstractC3908c abstractC3908c) {
        boolean z = true;
        if (abstractC3908c == null) {
            return true;
        }
        boolean remove = this.f14737a.remove(abstractC3908c);
        if (!this.f14738b.remove(abstractC3908c) && !remove) {
            z = false;
        }
        if (z) {
            abstractC3908c.clear();
        }
        return z;
    }

    /* renamed from: b */
    public void m13266b() {
        for (AbstractC3908c abstractC3908c : C3957k.m12950j(this.f14737a)) {
            m13267a(abstractC3908c);
        }
        this.f14738b.clear();
    }

    /* renamed from: c */
    public boolean m13265c() {
        return this.f14739c;
    }

    /* renamed from: d */
    public void m13264d() {
        this.f14739c = true;
        for (AbstractC3908c abstractC3908c : C3957k.m12950j(this.f14737a)) {
            if (abstractC3908c.isRunning() || abstractC3908c.isComplete()) {
                abstractC3908c.clear();
                this.f14738b.add(abstractC3908c);
            }
        }
    }

    /* renamed from: e */
    public void m13263e() {
        this.f14739c = true;
        for (AbstractC3908c abstractC3908c : C3957k.m12950j(this.f14737a)) {
            if (abstractC3908c.isRunning()) {
                abstractC3908c.pause();
                this.f14738b.add(abstractC3908c);
            }
        }
    }

    /* renamed from: f */
    public void m13262f() {
        for (AbstractC3908c abstractC3908c : C3957k.m12950j(this.f14737a)) {
            if (!abstractC3908c.isComplete() && !abstractC3908c.mo13053f()) {
                abstractC3908c.clear();
                if (!this.f14739c) {
                    abstractC3908c.mo13051h();
                } else {
                    this.f14738b.add(abstractC3908c);
                }
            }
        }
    }

    /* renamed from: g */
    public void m13261g() {
        this.f14739c = false;
        for (AbstractC3908c abstractC3908c : C3957k.m12950j(this.f14737a)) {
            if (!abstractC3908c.isComplete() && !abstractC3908c.isRunning()) {
                abstractC3908c.mo13051h();
            }
        }
        this.f14738b.clear();
    }

    /* renamed from: h */
    public void m13260h(AbstractC3908c abstractC3908c) {
        this.f14737a.add(abstractC3908c);
        if (!this.f14739c) {
            abstractC3908c.mo13051h();
            return;
        }
        abstractC3908c.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f14738b.add(abstractC3908c);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f14737a.size() + ", isPaused=" + this.f14739c + "}";
    }
}
