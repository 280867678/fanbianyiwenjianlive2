package com.crashlytics.android.core;

import java.io.File;
import java.util.Map;

/* loaded from: classes.dex */
interface Report {

    /* loaded from: classes.dex */
    public enum Type {
        JAVA,
        NATIVE
    }

    Map<String, String> a();

    Type b();

    File c();

    File[] d();

    String e();

    String getIdentifier();

    void remove();
}
