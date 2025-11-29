package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public abstract class i60 implements Runnable {
    public final String OooO0Oo;

    public i60(String str, Object... objArr) {
        this.OooO0Oo = j60.OooOOOo(str, objArr);
    }

    public abstract void OooOO0O();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.OooO0Oo);
        try {
            OooOO0O();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
