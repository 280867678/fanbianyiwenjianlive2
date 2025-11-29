package com.google.firebase.platforminfo;

import androidx.annotation.Nullable;
import kotlin.KotlinVersion;

/* loaded from: classes2.dex */
public final class KotlinDetector {
    @Nullable
    /* renamed from: a */
    public static String m15465a() {
        try {
            return KotlinVersion.f40172a.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
