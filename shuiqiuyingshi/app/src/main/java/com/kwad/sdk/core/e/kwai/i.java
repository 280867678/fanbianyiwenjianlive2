package com.kwad.sdk.core.e.kwai;

import android.content.Context;
import com.kwad.sdk.utils.q;

/* loaded from: classes6.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private Context f3293a;

    public i(Context context) {
        this.f3293a = context;
    }

    public final String a() {
        try {
            String str = (String) q.a(q.a("com.android.id.impl.IdProviderImpl", new Object[0]), "getOAID", this.f3293a);
            try {
                new StringBuilder("getOAID oaid:").append(str);
                return str;
            } catch (Exception unused) {
                return str;
            }
        } catch (Exception unused2) {
            return "";
        }
    }
}
