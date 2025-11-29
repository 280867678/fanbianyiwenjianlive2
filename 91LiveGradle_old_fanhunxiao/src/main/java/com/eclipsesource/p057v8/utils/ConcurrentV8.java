package com.eclipsesource.p057v8.utils;

import com.eclipsesource.p057v8.C1274V8;

/* renamed from: com.eclipsesource.v8.utils.ConcurrentV8 */
public final class ConcurrentV8 {

    /* renamed from: v8 */
    private C1274V8 f1321v8;

    public ConcurrentV8() {
        this.f1321v8 = null;
        this.f1321v8 = C1274V8.createV8Runtime();
        this.f1321v8.getLocker().release();
    }

    public C1274V8 getV8() {
        return this.f1321v8;
    }

    /* JADX INFO: finally extract failed */
    public synchronized void run(V8Runnable v8Runnable) {
        try {
            this.f1321v8.getLocker().acquire();
            v8Runnable.run(this.f1321v8);
            if (!(this.f1321v8 == null || this.f1321v8.getLocker() == null || !this.f1321v8.getLocker().hasLock())) {
                this.f1321v8.getLocker().release();
            }
        } catch (Throwable th) {
            if (!(this.f1321v8 == null || this.f1321v8.getLocker() == null || !this.f1321v8.getLocker().hasLock())) {
                this.f1321v8.getLocker().release();
            }
            throw th;
        }
    }

    public void release() {
        C1274V8 v8 = this.f1321v8;
        if (v8 != null && !v8.isReleased()) {
            run(new V8Runnable() {
                /* class com.eclipsesource.p057v8.utils.ConcurrentV8.C12781 */

                @Override // com.eclipsesource.p057v8.utils.V8Runnable
                public void run(C1274V8 v8) {
                    if (v8 != null && !v8.isReleased()) {
                        v8.close();
                    }
                }
            });
        }
    }
}
