package com.flurry.sdk;

import android.support.annotation.NonNull;
import com.flurry.android.Consent;

/* loaded from: classes.dex */
public final class u extends m<Consent> {

    /* renamed from: a  reason: collision with root package name */
    public Consent f2352a = null;

    public u() {
        super("ConsentProvider");
    }

    public final void a(@NonNull Consent consent) {
        this.f2352a = consent;
        notifyObservers(consent);
    }
}
