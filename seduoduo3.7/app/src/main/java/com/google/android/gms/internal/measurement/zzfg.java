package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfg extends zzfs<T> {

    /* renamed from: a */
    public boolean f20468a;

    /* renamed from: b */
    public final /* synthetic */ Object f20469b;

    public zzfg(Object obj) {
        this.f20469b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f20468a;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    @Override // java.util.Iterator
    public final T next() {
        if (!this.f20468a) {
            this.f20468a = true;
            return this.f20469b;
        }
        throw new NoSuchElementException();
    }
}
