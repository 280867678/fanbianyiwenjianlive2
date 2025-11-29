package com.google.android.exoplayer2.p338ui;

import android.view.View;
import androidx.annotation.Nullable;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.google.android.exoplayer2.ui.AdOverlayInfo */
/* loaded from: classes.dex */
public final class AdOverlayInfo {

    /* renamed from: a */
    public final View f18670a;

    /* renamed from: b */
    public final int f18671b;
    @Nullable

    /* renamed from: c */
    public final String f18672c;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.ui.AdOverlayInfo$Purpose */
    /* loaded from: classes.dex */
    public @interface Purpose {
    }

    public AdOverlayInfo(View view, int i) {
        this(view, i, null);
    }

    public AdOverlayInfo(View view, int i, @Nullable String str) {
        this.f18670a = view;
        this.f18671b = i;
        this.f18672c = str;
    }
}
