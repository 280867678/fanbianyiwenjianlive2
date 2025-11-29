package org.jdeferred.multiple;

import org.jdeferred.Promise;

/* loaded from: classes3.dex */
public class OneProgress extends MasterProgress {

    /* renamed from: d */
    public final int f44404d;

    /* renamed from: e */
    public final Promise f44405e;

    /* renamed from: f */
    public final Object f44406f;

    public OneProgress(int i, int i2, int i3, int i4, Promise promise, Object obj) {
        super(i, i2, i3);
        this.f44404d = i4;
        this.f44405e = promise;
        this.f44406f = obj;
    }

    @Override // org.jdeferred.multiple.MasterProgress
    public String toString() {
        return "OneProgress [index=" + this.f44404d + ", promise=" + this.f44405e + ", progress=" + this.f44406f + ", getDone()=" + m311a() + ", getFail()=" + m310b() + ", getTotal()=" + m309c() + "]";
    }
}
