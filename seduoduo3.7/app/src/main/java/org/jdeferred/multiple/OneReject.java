package org.jdeferred.multiple;

import org.jdeferred.Promise;

/* loaded from: classes3.dex */
public class OneReject {

    /* renamed from: a */
    public final int f44407a;

    /* renamed from: b */
    public final Promise f44408b;

    /* renamed from: c */
    public final Object f44409c;

    public OneReject(int i, Promise promise, Object obj) {
        this.f44407a = i;
        this.f44408b = promise;
        this.f44409c = obj;
    }

    public String toString() {
        return "OneReject [index=" + this.f44407a + ", promise=" + this.f44408b + ", reject=" + this.f44409c + "]";
    }
}
