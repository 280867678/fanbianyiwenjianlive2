package com.bumptech.glide.manager;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class RequestTracker {

    /* renamed from: a */
    public final Set<Request> f12143a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    public final List<Request> f12144b = new ArrayList();

    /* renamed from: c */
    public boolean f12145c;

    /* renamed from: a */
    public boolean m32323a(@Nullable Request request) {
        boolean z = true;
        if (request == null) {
            return true;
        }
        boolean remove = this.f12143a.remove(request);
        if (!this.f12144b.remove(request) && !remove) {
            z = false;
        }
        if (z) {
            request.clear();
        }
        return z;
    }

    /* renamed from: b */
    public void m32321b(@NonNull Request request) {
        this.f12143a.add(request);
        if (!this.f12145c) {
            request.mo32192e();
            return;
        }
        request.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f12144b.add(request);
    }

    /* renamed from: c */
    public void m32320c() {
        this.f12145c = true;
        for (Request request : Util.m32065a(this.f12143a)) {
            if (request.isRunning()) {
                request.pause();
                this.f12144b.add(request);
            }
        }
    }

    /* renamed from: d */
    public void m32319d() {
        for (Request request : Util.m32065a(this.f12143a)) {
            if (!request.mo32198b() && !request.mo32194d()) {
                request.clear();
                if (!this.f12145c) {
                    request.mo32192e();
                } else {
                    this.f12144b.add(request);
                }
            }
        }
    }

    /* renamed from: e */
    public void m32318e() {
        this.f12145c = false;
        for (Request request : Util.m32065a(this.f12143a)) {
            if (!request.mo32198b() && !request.isRunning()) {
                request.mo32192e();
            }
        }
        this.f12144b.clear();
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f12143a.size() + ", isPaused=" + this.f12145c + "}";
    }

    /* renamed from: a */
    public void m32324a() {
        for (Request request : Util.m32065a(this.f12143a)) {
            m32323a(request);
        }
        this.f12144b.clear();
    }

    /* renamed from: b */
    public void m32322b() {
        this.f12145c = true;
        for (Request request : Util.m32065a(this.f12143a)) {
            if (request.isRunning() || request.mo32198b()) {
                request.clear();
                this.f12144b.add(request);
            }
        }
    }
}
