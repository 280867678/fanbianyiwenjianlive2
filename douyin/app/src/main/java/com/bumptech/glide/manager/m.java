package com.bumptech.glide.manager;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.alipay.sdk.util.g;
import com.bumptech.glide.request.d;
import com.bumptech.glide.util.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: RequestTracker.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: d  reason: collision with root package name */
    private static final String f4166d = "RequestTracker";

    /* renamed from: a  reason: collision with root package name */
    private final Set<d> f4167a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b  reason: collision with root package name */
    private final List<d> f4168b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private boolean f4169c;

    @VisibleForTesting
    void a(d dVar) {
        this.f4167a.add(dVar);
    }

    public boolean b(@Nullable d dVar) {
        boolean z = true;
        if (dVar == null) {
            return true;
        }
        boolean remove = this.f4167a.remove(dVar);
        if (!this.f4168b.remove(dVar) && !remove) {
            z = false;
        }
        if (z) {
            dVar.clear();
        }
        return z;
    }

    public void c(@NonNull d dVar) {
        this.f4167a.add(dVar);
        if (!this.f4169c) {
            dVar.a();
            return;
        }
        dVar.clear();
        if (Log.isLoggable(f4166d, 2)) {
            Log.v(f4166d, "Paused, delaying request");
        }
        this.f4168b.add(dVar);
    }

    public void d() {
        this.f4169c = true;
        for (d dVar : l.a(this.f4167a)) {
            if (dVar.isRunning()) {
                dVar.pause();
                this.f4168b.add(dVar);
            }
        }
    }

    public void e() {
        for (d dVar : l.a(this.f4167a)) {
            if (!dVar.d() && !dVar.c()) {
                dVar.clear();
                if (!this.f4169c) {
                    dVar.a();
                } else {
                    this.f4168b.add(dVar);
                }
            }
        }
    }

    public void f() {
        this.f4169c = false;
        for (d dVar : l.a(this.f4167a)) {
            if (!dVar.d() && !dVar.isRunning()) {
                dVar.a();
            }
        }
        this.f4168b.clear();
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f4167a.size() + ", isPaused=" + this.f4169c + g.f3195d;
    }

    public void a() {
        for (d dVar : l.a(this.f4167a)) {
            b(dVar);
        }
        this.f4168b.clear();
    }

    public boolean b() {
        return this.f4169c;
    }

    public void c() {
        this.f4169c = true;
        for (d dVar : l.a(this.f4167a)) {
            if (dVar.isRunning() || dVar.d()) {
                dVar.clear();
                this.f4168b.add(dVar);
            }
        }
    }
}
