package com.efs.sdk.base.core.p309e;

import com.efs.sdk.base.core.p308d.C4167b;
import com.efs.sdk.base.core.p309e.p310a.AbstractC4171a;
import com.efs.sdk.base.core.util.Log;

/* renamed from: com.efs.sdk.base.core.e.a */
/* loaded from: classes.dex */
public abstract class AbstractC4170a {

    /* renamed from: a */
    private AbstractC4171a f15436a;

    /* renamed from: a */
    public abstract AbstractC4171a mo13506a();

    /* renamed from: a */
    public final void m13510a(C4167b c4167b) {
        try {
            if (this.f15436a == null) {
                synchronized (this) {
                    if (this.f15436a == null) {
                        AbstractC4171a mo13506a = mo13506a();
                        this.f15436a = mo13506a;
                        if (mo13506a == null) {
                            return;
                        }
                    }
                }
            }
            this.f15436a.mo13507a(c4167b);
        } catch (Throwable th) {
            Log.m13485e("efs.processor", "log handle error", th);
        }
    }
}
