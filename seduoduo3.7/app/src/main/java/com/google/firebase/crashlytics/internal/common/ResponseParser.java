package com.google.firebase.crashlytics.internal.common;

/* loaded from: classes2.dex */
public class ResponseParser {
    /* renamed from: a */
    public static int m16254a(int i) {
        if (i >= 200 && i <= 299) {
            return 0;
        }
        if (i >= 300 && i <= 399) {
            return 1;
        }
        if (i >= 400 && i <= 499) {
            return 0;
        }
        if (i >= 500) {
        }
        return 1;
    }
}
