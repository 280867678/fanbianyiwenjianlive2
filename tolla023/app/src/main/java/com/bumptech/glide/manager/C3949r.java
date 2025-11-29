package com.bumptech.glide.manager;

import android.util.Log;
import com.bumptech.glide.p296r.AbstractC3981c;
import com.bumptech.glide.p300t.C4030k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.bumptech.glide.manager.r */
/* loaded from: classes.dex */
public class C3949r {

    /* renamed from: a */
    private final Set<AbstractC3981c> f14910a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    private final List<AbstractC3981c> f14911b = new ArrayList();

    /* renamed from: c */
    private boolean f14912c;

    /* renamed from: a */
    public boolean m14178a(AbstractC3981c abstractC3981c) {
        boolean z = true;
        if (abstractC3981c == null) {
            return true;
        }
        boolean remove = this.f14910a.remove(abstractC3981c);
        if (!this.f14911b.remove(abstractC3981c) && !remove) {
            z = false;
        }
        if (z) {
            abstractC3981c.clear();
        }
        return z;
    }

    /* renamed from: b */
    public void m14177b() {
        for (AbstractC3981c abstractC3981c : C4030k.m13861j(this.f14910a)) {
            m14178a(abstractC3981c);
        }
        this.f14911b.clear();
    }

    /* renamed from: c */
    public boolean m14176c() {
        return this.f14912c;
    }

    /* renamed from: d */
    public void m14175d() {
        this.f14912c = true;
        for (AbstractC3981c abstractC3981c : C4030k.m13861j(this.f14910a)) {
            if (abstractC3981c.isRunning() || abstractC3981c.isComplete()) {
                abstractC3981c.clear();
                this.f14911b.add(abstractC3981c);
            }
        }
    }

    /* renamed from: e */
    public void m14174e() {
        this.f14912c = true;
        for (AbstractC3981c abstractC3981c : C4030k.m13861j(this.f14910a)) {
            if (abstractC3981c.isRunning()) {
                abstractC3981c.pause();
                this.f14911b.add(abstractC3981c);
            }
        }
    }

    /* renamed from: f */
    public void m14173f() {
        for (AbstractC3981c abstractC3981c : C4030k.m13861j(this.f14910a)) {
            if (!abstractC3981c.isComplete() && !abstractC3981c.mo13964f()) {
                abstractC3981c.clear();
                if (!this.f14912c) {
                    abstractC3981c.mo13962h();
                } else {
                    this.f14911b.add(abstractC3981c);
                }
            }
        }
    }

    /* renamed from: g */
    public void m14172g() {
        this.f14912c = false;
        for (AbstractC3981c abstractC3981c : C4030k.m13861j(this.f14910a)) {
            if (!abstractC3981c.isComplete() && !abstractC3981c.isRunning()) {
                abstractC3981c.mo13962h();
            }
        }
        this.f14911b.clear();
    }

    /* renamed from: h */
    public void m14171h(AbstractC3981c abstractC3981c) {
        this.f14910a.add(abstractC3981c);
        if (!this.f14912c) {
            abstractC3981c.mo13962h();
            return;
        }
        abstractC3981c.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f14911b.add(abstractC3981c);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f14910a.size() + ", isPaused=" + this.f14912c + "}";
    }
}
