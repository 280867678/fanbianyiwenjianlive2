package com.flurry.sdk;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class ao {

    /* renamed from: a  reason: collision with root package name */
    public final a f1494a;

    /* renamed from: b  reason: collision with root package name */
    public final Bundle f1495b;

    /* loaded from: classes.dex */
    public enum a {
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

    public ao(a aVar, Bundle bundle) {
        this.f1494a = aVar;
        this.f1495b = bundle;
    }
}
