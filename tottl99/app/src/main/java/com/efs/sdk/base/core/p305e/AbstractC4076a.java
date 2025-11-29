package com.efs.sdk.base.core.p305e;

import com.efs.sdk.base.core.p304d.C4073b;
import com.efs.sdk.base.core.p305e.p306a.AbstractC4077a;
import com.efs.sdk.base.core.util.Log;

/* renamed from: com.efs.sdk.base.core.e.a */
/* loaded from: classes.dex */
public abstract class AbstractC4076a {

    /* renamed from: a */
    private AbstractC4077a f15252a;

    /* renamed from: a */
    public abstract AbstractC4077a mo14490a();

    /* renamed from: a */
    public final void mo14491a(C4073b c4073b) {
        try {
            if (this.f15252a == null) {
                synchronized (this) {
                    if (this.f15252a == null) {
                        AbstractC4077a mo14490a = mo14490a();
                        this.f15252a = mo14490a;
                        if (mo14490a == null) {
                            return;
                        }
                    }
                }
            }
            this.f15252a.mo14492a(c4073b);
        } catch (Throwable th) {
            Log.m17861e("efs.processor", "log handle error", th);
        }
    }
}
