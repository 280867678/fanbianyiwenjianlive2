package com.bumptech.glide.manager;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.alipay.sdk.util.C1493g;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.C1996l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.bumptech.glide.manager.m */
/* loaded from: classes.dex */
public class RequestTracker {

    /* renamed from: a */
    private static final String f12364a = "RequestTracker";

    /* renamed from: b */
    private final Set<Request> f12365b = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: c */
    private final List<Request> f12366c = new ArrayList();

    /* renamed from: d */
    private boolean f12367d;

    /* renamed from: a */
    public void m24479a(@NonNull Request dVar) {
        this.f12365b.add(dVar);
        if (!this.f12367d) {
            dVar.mo24271a();
            return;
        }
        dVar.mo24268b();
        if (Log.isLoggable(f12364a, 2)) {
            Log.v(f12364a, "Paused, delaying request");
        }
        this.f12366c.add(dVar);
    }

    @VisibleForTesting
    /* renamed from: b */
    void m24477b(Request dVar) {
        this.f12365b.add(dVar);
    }

    /* renamed from: c */
    public boolean m24475c(@Nullable Request dVar) {
        boolean z = true;
        if (dVar == null) {
            return true;
        }
        boolean remove = this.f12365b.remove(dVar);
        if (!this.f12366c.remove(dVar) && !remove) {
            z = false;
        }
        if (z) {
            dVar.mo24268b();
        }
        return z;
    }

    /* renamed from: a */
    public boolean m24480a() {
        return this.f12367d;
    }

    /* renamed from: b */
    public void m24478b() {
        this.f12367d = true;
        for (Request dVar : C1996l.m24174a(this.f12365b)) {
            if (dVar.mo24264d()) {
                dVar.mo24266c();
                this.f12366c.add(dVar);
            }
        }
    }

    /* renamed from: c */
    public void m24476c() {
        this.f12367d = true;
        for (Request dVar : C1996l.m24174a(this.f12365b)) {
            if (dVar.mo24264d() || dVar.mo24262e()) {
                dVar.mo24268b();
                this.f12366c.add(dVar);
            }
        }
    }

    /* renamed from: d */
    public void m24474d() {
        this.f12367d = false;
        for (Request dVar : C1996l.m24174a(this.f12365b)) {
            if (!dVar.mo24262e() && !dVar.mo24264d()) {
                dVar.mo24271a();
            }
        }
        this.f12366c.clear();
    }

    /* renamed from: e */
    public void m24473e() {
        for (Request dVar : C1996l.m24174a(this.f12365b)) {
            m24475c(dVar);
        }
        this.f12366c.clear();
    }

    /* renamed from: f */
    public void m24472f() {
        for (Request dVar : C1996l.m24174a(this.f12365b)) {
            if (!dVar.mo24262e() && !dVar.mo24260f()) {
                dVar.mo24268b();
                if (!this.f12367d) {
                    dVar.mo24271a();
                } else {
                    this.f12366c.add(dVar);
                }
            }
        }
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f12365b.size() + ", isPaused=" + this.f12367d + C1493g.f10008d;
    }
}
