package com.bumptech.glide.manager;

import android.util.Log;
import com.bumptech.glide.p292r.AbstractC3890c;
import com.bumptech.glide.p296t.C3939k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.bumptech.glide.manager.r */
/* loaded from: classes.dex */
public class C3858r {

    /* renamed from: a */
    private final Set<AbstractC3890c> f14731a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    private final List<AbstractC3890c> f14732b = new ArrayList();

    /* renamed from: c */
    private boolean f14733c;

    /* renamed from: a */
    public boolean mo13536a(AbstractC3890c abstractC3890c) {
        boolean z = true;
        if (abstractC3890c == null) {
            return true;
        }
        boolean remove = this.f14731a.remove(abstractC3890c);
        if (!this.f14732b.remove(abstractC3890c) && !remove) {
            z = false;
        }
        if (z) {
            abstractC3890c.clear();
        }
        return z;
    }

    /* renamed from: b */
    public void mo13537b() {
        for (AbstractC3890c abstractC3890c : C3939k.m17450j(this.f14731a)) {
            mo13536a(abstractC3890c);
        }
        this.f14732b.clear();
    }

    /* renamed from: c */
    public boolean mo13538c() {
        return this.f14733c;
    }

    /* renamed from: d */
    public void mo13539d() {
        this.f14733c = true;
        for (AbstractC3890c abstractC3890c : C3939k.m17450j(this.f14731a)) {
            if (abstractC3890c.isRunning() || abstractC3890c.isComplete()) {
                abstractC3890c.clear();
                this.f14732b.add(abstractC3890c);
            }
        }
    }

    /* renamed from: e */
    public void mo13540e() {
        this.f14733c = true;
        for (AbstractC3890c abstractC3890c : C3939k.m17450j(this.f14731a)) {
            if (abstractC3890c.isRunning()) {
                abstractC3890c.pause();
                this.f14732b.add(abstractC3890c);
            }
        }
    }

    /* renamed from: f */
    public void mo13541f() {
        for (AbstractC3890c abstractC3890c : C3939k.m17450j(this.f14731a)) {
            if (!abstractC3890c.isComplete() && !abstractC3890c.mo13660f()) {
                abstractC3890c.clear();
                if (!this.f14733c) {
                    abstractC3890c.mo13662h();
                } else {
                    this.f14732b.add(abstractC3890c);
                }
            }
        }
    }

    /* renamed from: g */
    public void mo13542g() {
        this.f14733c = false;
        for (AbstractC3890c abstractC3890c : C3939k.m17450j(this.f14731a)) {
            if (!abstractC3890c.isComplete() && !abstractC3890c.isRunning()) {
                abstractC3890c.mo13662h();
            }
        }
        this.f14732b.clear();
    }

    /* renamed from: h */
    public void mo13543h(AbstractC3890c abstractC3890c) {
        this.f14731a.add(abstractC3890c);
        if (!this.f14733c) {
            abstractC3890c.mo13662h();
            return;
        }
        abstractC3890c.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f14732b.add(abstractC3890c);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f14731a.size() + ", isPaused=" + this.f14733c + "}";
    }
}
