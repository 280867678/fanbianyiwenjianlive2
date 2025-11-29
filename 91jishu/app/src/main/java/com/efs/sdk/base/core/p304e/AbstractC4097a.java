package com.efs.sdk.base.core.p304e;

import com.efs.sdk.base.core.p303d.C4094b;
import com.efs.sdk.base.core.p304e.p305a.AbstractC4098a;
import com.efs.sdk.base.core.util.Log;

/* renamed from: com.efs.sdk.base.core.e.a */
/* loaded from: classes.dex */
public abstract class AbstractC4097a {

    /* renamed from: a */
    private AbstractC4098a f15263a;

    /* renamed from: a */
    public abstract AbstractC4098a mo12595a();

    /* renamed from: a */
    public final void m12599a(C4094b c4094b) {
        try {
            if (this.f15263a == null) {
                synchronized (this) {
                    if (this.f15263a == null) {
                        AbstractC4098a mo12595a = mo12595a();
                        this.f15263a = mo12595a;
                        if (mo12595a == null) {
                            return;
                        }
                    }
                }
            }
            this.f15263a.mo12596a(c4094b);
        } catch (Throwable th) {
            Log.m12574e("efs.processor", "log handle error", th);
        }
    }
}
