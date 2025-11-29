package com.eclipsesource.p157v8.utils;

import com.eclipsesource.p157v8.C4580V8;

/* renamed from: com.eclipsesource.v8.utils.ConcurrentV8 */
/* loaded from: classes2.dex */
public final class ConcurrentV8 {

    /* renamed from: v8 */
    private C4580V8 f13311v8;

    public ConcurrentV8() {
        this.f13311v8 = null;
        this.f13311v8 = C4580V8.createV8Runtime();
        this.f13311v8.getLocker().release();
    }

    public C4580V8 getV8() {
        return this.f13311v8;
    }

    public synchronized void run(V8Runnable v8Runnable) {
        this.f13311v8.getLocker().acquire();
        v8Runnable.run(this.f13311v8);
        if (!(this.f13311v8 == null || this.f13311v8.getLocker() == null || !this.f13311v8.getLocker().hasLock())) {
            this.f13311v8.getLocker().release();
        }
    }

    public void release() {
        C4580V8 v8 = this.f13311v8;
        if (v8 != null && !v8.isReleased()) {
            run(new V8Runnable() { // from class: com.eclipsesource.v8.utils.ConcurrentV8.1
                @Override // com.eclipsesource.p157v8.utils.V8Runnable
                public void run(C4580V8 v82) {
                    if (v82 != null && !v82.isReleased()) {
                        v82.close();
                    }
                }
            });
        }
    }
}
