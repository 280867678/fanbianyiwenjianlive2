package com.google.firebase.crashlytics.internal.common;

import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes2.dex */
public final /* synthetic */ class CrashlyticsController$$Lambda$1 implements FilenameFilter {

    /* renamed from: a */
    public static final CrashlyticsController$$Lambda$1 f26975a = new CrashlyticsController$$Lambda$1();

    /* renamed from: a */
    public static FilenameFilter m16350a() {
        return f26975a;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        boolean startsWith;
        startsWith = str.startsWith(".ae");
        return startsWith;
    }
}
