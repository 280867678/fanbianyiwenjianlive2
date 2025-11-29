package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.extractor.p168ts.TsExtractor;

/* renamed from: com.google.android.gms.common.internal.bc */
/* loaded from: classes.dex */
public final class C2839bc {
    @NonNull

    /* renamed from: a */
    private final String f19477a;
    @NonNull

    /* renamed from: b */
    private final String f19478b;

    /* renamed from: c */
    private final int f19479c = TsExtractor.f14778l;

    /* renamed from: d */
    private final boolean f19480d;

    public C2839bc(@NonNull String str, @NonNull String str2, boolean z, int i) {
        this.f19478b = str;
        this.f19477a = str2;
        this.f19480d = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public final String m19008a() {
        return this.f19477a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: b */
    public final String m19007b() {
        return this.f19478b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final int m19006c() {
        return this.f19479c;
    }
}
