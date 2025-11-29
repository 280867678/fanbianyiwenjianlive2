package com.success.wtsecret.base;

import java.io.Closeable;
import java.io.IOException;

/* renamed from: com.success.wtsecret.base.c */
/* loaded from: classes3.dex */
public class C11998c {
    /* renamed from: a */
    public static void m31840a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
