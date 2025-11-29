package com.flurry.sdk;

import android.os.Bundle;

/* renamed from: com.flurry.sdk.ao */
/* loaded from: classes.dex */
public final class C1010ao {

    /* renamed from: a */
    public final EnumC1011a f2253a;

    /* renamed from: b */
    public final Bundle f2254b;

    /* renamed from: com.flurry.sdk.ao$a */
    /* loaded from: classes.dex */
    public enum EnumC1011a {
        CREATED,
        STARTED,
        RESUMED,
        PAUSED,
        STOPPED,
        DESTROYED,
        SAVE_STATE,
        APP_ORIENTATION_CHANGE,
        APP_BACKGROUND,
        TRIM_MEMORY
    }

    public C1010ao(EnumC1011a aVar, Bundle bundle) {
        this.f2253a = aVar;
        this.f2254b = bundle;
    }
}
