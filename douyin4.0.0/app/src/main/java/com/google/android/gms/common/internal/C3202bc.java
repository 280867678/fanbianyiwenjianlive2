package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;

/* renamed from: com.google.android.gms.common.internal.bc */
/* loaded from: classes.dex */
public final class C3202bc {
    @NonNull

    /* renamed from: a */
    private final String f21503a;
    @NonNull

    /* renamed from: b */
    private final String f21504b;

    /* renamed from: c */
    private final int f21505c = TsExtractor.f16804l;

    /* renamed from: d */
    private final boolean f21506d;

    public C3202bc(@NonNull String str, @NonNull String str2, boolean z, int i) {
        this.f21504b = str;
        this.f21503a = str2;
        this.f21506d = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public final String m21593a() {
        return this.f21503a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: b */
    public final String m21592b() {
        return this.f21504b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final int m21591c() {
        return this.f21505c;
    }
}
