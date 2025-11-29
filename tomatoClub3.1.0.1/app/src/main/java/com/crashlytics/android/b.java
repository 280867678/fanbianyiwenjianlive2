package com.crashlytics.android;

import android.content.Context;
import com.crashlytics.android.CrashlyticsInitProvider;
import io.fabric.sdk.android.services.common.k;

/* compiled from: ManifestEnabledCheckStrategy.java */
/* loaded from: classes.dex */
class b implements CrashlyticsInitProvider.a {
    @Override // com.crashlytics.android.CrashlyticsInitProvider.a
    public boolean a(Context context) {
        return k.a(context).b();
    }
}
