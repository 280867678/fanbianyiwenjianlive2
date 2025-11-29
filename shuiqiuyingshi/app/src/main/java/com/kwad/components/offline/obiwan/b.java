package com.kwad.components.offline.obiwan;

import com.kwad.components.offline.api.obiwan.IObiwanLogcat;

/* loaded from: classes6.dex */
public final class b implements com.kwad.sdk.core.d.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private final IObiwanLogcat f3020a;

    public b(IObiwanLogcat iObiwanLogcat) {
        this.f3020a = iObiwanLogcat;
    }

    @Override // com.kwad.sdk.core.d.kwai.a
    public final void a(String str, String str2) {
        this.f3020a.v(str, str2);
    }

    @Override // com.kwad.sdk.core.d.kwai.a
    public final void a(String str, String str2, boolean z) {
        this.f3020a.v(str, str2, true);
    }

    @Override // com.kwad.sdk.core.d.kwai.a
    public final void a(Throwable th) {
        this.f3020a.printStackTraceOnly(th);
    }

    @Override // com.kwad.sdk.core.d.kwai.a
    public final void b(String str, String str2) {
        this.f3020a.d(str, str2);
    }

    @Override // com.kwad.sdk.core.d.kwai.a
    public final void b(String str, String str2, boolean z) {
        this.f3020a.w(str, str2, z);
    }

    @Override // com.kwad.sdk.core.d.kwai.a
    public final void c(String str, String str2) {
        this.f3020a.i(str, str2);
    }

    @Override // com.kwad.sdk.core.d.kwai.a
    public final void d(String str, String str2) {
        this.f3020a.w(str, str2);
    }

    @Override // com.kwad.sdk.core.d.kwai.a
    public final void e(String str, String str2) {
        this.f3020a.e(str, str2);
    }
}
