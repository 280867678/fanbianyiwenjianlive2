package com.kwad.sdk.core.d;

import android.util.Log;

/* loaded from: classes6.dex */
final class a implements com.kwad.sdk.core.d.kwai.a {
    @Override // com.kwad.sdk.core.d.kwai.a
    public final void a(String str, String str2) {
        if (!b.f3185a || !com.kwad.kwai.kwai.a.f3032a.booleanValue()) {
            return;
        }
        Log.v(str, str2);
    }

    @Override // com.kwad.sdk.core.d.kwai.a
    public final void a(String str, String str2, boolean z) {
        Log.v(str, str2);
    }

    @Override // com.kwad.sdk.core.d.kwai.a
    public final void a(Throwable th) {
        if (!b.f3185a || !com.kwad.kwai.kwai.a.f3032a.booleanValue() || th == null) {
            return;
        }
        th.printStackTrace();
    }

    @Override // com.kwad.sdk.core.d.kwai.a
    public final void b(String str, String str2) {
        if (!b.f3185a || !com.kwad.kwai.kwai.a.f3032a.booleanValue()) {
            return;
        }
        Log.d(str, str2);
    }

    @Override // com.kwad.sdk.core.d.kwai.a
    public final void b(String str, String str2, boolean z) {
        if (z) {
            Log.w(str, str2);
        }
    }

    @Override // com.kwad.sdk.core.d.kwai.a
    public final void c(String str, String str2) {
        if (b.f3185a) {
            Log.i(str, str2);
        }
    }

    @Override // com.kwad.sdk.core.d.kwai.a
    public final void d(String str, String str2) {
        if (b.f3185a) {
            Log.w(str, str2);
        }
    }

    @Override // com.kwad.sdk.core.d.kwai.a
    public final void e(String str, String str2) {
        if (b.f3185a) {
            Log.e(str, str2);
        }
    }
}
