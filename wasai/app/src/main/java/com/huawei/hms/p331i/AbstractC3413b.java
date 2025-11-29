package com.huawei.hms.p331i;

import java.io.File;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: FileUtil.java */
/* renamed from: com.huawei.hms.i.b */
/* loaded from: classes.dex */
public abstract class AbstractC3413b {

    /* renamed from: a */
    private static boolean f16012a = false;

    /* renamed from: b */
    private static ScheduledExecutorService f16013b = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: a */
    public static boolean m8300a(String str, File file) {
        byte[] a = SHA256.m8235a(file);
        return a != null && HEX.m8290b(a, true).equalsIgnoreCase(str);
    }
}
