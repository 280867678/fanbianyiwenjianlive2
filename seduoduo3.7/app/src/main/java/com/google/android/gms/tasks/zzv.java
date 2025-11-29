package com.google.android.gms.tasks;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class zzv implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzu f22108a;

    /* renamed from: b */
    public final /* synthetic */ Callable f22109b;

    public zzv(zzu zzuVar, Callable callable) {
        this.f22108a = zzuVar;
        this.f22109b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f22108a.m21849a((zzu) this.f22109b.call());
        } catch (Exception e) {
            this.f22108a.m21850a(e);
        }
    }
}
