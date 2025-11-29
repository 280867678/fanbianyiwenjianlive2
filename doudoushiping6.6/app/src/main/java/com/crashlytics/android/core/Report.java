package com.crashlytics.android.core;

import java.io.File;
import java.util.Map;

/* loaded from: classes2.dex */
interface Report {

    /* loaded from: classes2.dex */
    public enum Type {
        JAVA,
        NATIVE
    }

    /* renamed from: a */
    String mo56513a();

    /* renamed from: b */
    String mo56512b();

    /* renamed from: c */
    File mo56511c();

    /* renamed from: d */
    File[] mo56510d();

    /* renamed from: e */
    Map<String, String> mo56509e();

    /* renamed from: f */
    void mo56508f();

    /* renamed from: g */
    Type mo56507g();
}
