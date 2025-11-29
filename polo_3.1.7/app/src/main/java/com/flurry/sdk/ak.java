package com.flurry.sdk;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class ak {

    /* renamed from: a  reason: collision with root package name */
    public Map<al, String> f1472a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1473b;

    public ak() {
        this.f1472a = new HashMap();
    }

    public final void a(al alVar, String str) {
        this.f1472a.put(alVar, str);
    }

    public final ak b() {
        return new ak(Collections.unmodifiableMap(this.f1472a), this.f1473b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1472a);
        sb.append(this.f1473b);
        return sb.toString();
    }

    public final Map<al, String> a() {
        return this.f1472a;
    }

    public ak(Map<al, String> map, boolean z) {
        this.f1472a = map;
        this.f1473b = z;
    }
}
