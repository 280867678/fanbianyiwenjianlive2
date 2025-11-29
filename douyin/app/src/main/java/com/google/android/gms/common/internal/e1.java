package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;

/* loaded from: classes.dex */
public final class e1 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f5990a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final String f5991b;

    /* renamed from: c  reason: collision with root package name */
    private final int f5992c = TsExtractor.x;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f5993d;

    public e1(@NonNull String str, @NonNull String str2, boolean z, int i) {
        this.f5991b = str;
        this.f5990a = str2;
        this.f5993d = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public final String a() {
        return this.f5991b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int b() {
        return this.f5992c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public final String c() {
        return this.f5990a;
    }
}
