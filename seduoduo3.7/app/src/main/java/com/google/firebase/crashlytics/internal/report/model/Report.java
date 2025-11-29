package com.google.firebase.crashlytics.internal.report.model;

import java.io.File;
import java.util.Map;

/* loaded from: classes2.dex */
public interface Report {

    /* loaded from: classes2.dex */
    public enum Type {
        JAVA,
        NATIVE
    }

    /* renamed from: a */
    Map<String, String> mo15721a();

    /* renamed from: b */
    String mo15720b();

    /* renamed from: c */
    File mo15719c();

    /* renamed from: d */
    File[] mo15718d();

    String getFileName();

    Type getType();

    void remove();
}
