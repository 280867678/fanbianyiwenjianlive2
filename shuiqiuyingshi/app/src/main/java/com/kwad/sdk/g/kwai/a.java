package com.kwad.sdk.g.kwai;

import android.content.Context;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class a implements c {

    /* renamed from: a  reason: collision with root package name */
    protected boolean f3622a;

    /* renamed from: b  reason: collision with root package name */
    protected List<c> f3623b;

    public a() {
        this.f3622a = true;
    }

    public a(boolean z) {
        this.f3622a = z;
    }

    private List<c> a() {
        return this.f3623b;
    }

    @Override // com.kwad.sdk.g.kwai.c
    public final boolean a(Context context) {
        if (!this.f3622a) {
            return false;
        }
        List<c> a2 = a();
        if (a2 == null || a2.size() <= 0) {
            try {
                return b(context);
            } catch (Throwable unused) {
                return false;
            }
        }
        for (c cVar : a2) {
            if (cVar.a(context)) {
                return true;
            }
        }
        return false;
    }

    protected boolean b(Context context) {
        return false;
    }
}
