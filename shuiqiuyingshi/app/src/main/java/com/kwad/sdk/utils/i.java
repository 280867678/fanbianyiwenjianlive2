package com.kwad.sdk.utils;

import android.content.Context;

/* loaded from: classes6.dex */
public abstract class i<T> {

    /* renamed from: a  reason: collision with root package name */
    protected boolean f3766a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f3767b = false;

    public i(boolean z) {
        this.f3766a = z;
    }

    public final T a(Context context) {
        if (this.f3766a && !this.f3767b) {
            try {
                return b(context);
            } catch (Throwable th) {
                com.kwad.sdk.core.d.b.b(th);
                return null;
            }
        }
        return null;
    }

    public final void a(boolean z) {
        this.f3766a = z;
    }

    protected abstract T b(Context context);
}
