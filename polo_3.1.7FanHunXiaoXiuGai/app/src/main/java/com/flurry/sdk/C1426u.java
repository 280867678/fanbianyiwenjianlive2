package com.flurry.sdk;

import android.support.annotation.NonNull;
import com.flurry.android.Consent;

/* renamed from: com.flurry.sdk.u */
/* loaded from: classes.dex */
public final class C1426u extends C1409m<Consent> {

    /* renamed from: a */
    public Consent f3220a = null;

    public C1426u() {
        super("ConsentProvider");
    }

    /* renamed from: a */
    public final void m19291a(@NonNull Consent consent) {
        this.f3220a = consent;
        notifyObservers(consent);
    }
}
