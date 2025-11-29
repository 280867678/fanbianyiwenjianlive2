package org.jdeferred.multiple;

import org.jdeferred.Promise;

/* loaded from: classes3.dex */
public class OneResult {

    /* renamed from: a */
    public final int f44410a;

    /* renamed from: b */
    public final Promise f44411b;

    /* renamed from: c */
    public final Object f44412c;

    public OneResult(int i, Promise promise, Object obj) {
        this.f44410a = i;
        this.f44411b = promise;
        this.f44412c = obj;
    }

    public String toString() {
        return "OneResult [index=" + this.f44410a + ", promise=" + this.f44411b + ", result=" + this.f44412c + "]";
    }
}
