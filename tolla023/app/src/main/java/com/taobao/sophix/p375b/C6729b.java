package com.taobao.sophix.p375b;

import android.annotation.SuppressLint;
import android.app.Application;
import com.taobao.sophix.listener.PatchLoadStatusListener;
import com.taobao.sophix.p384e.C6749e;
import com.taobao.sophix.p384e.C6755j;
import java.io.File;

/* renamed from: com.taobao.sophix.b.b */
/* loaded from: classes.dex */
public class C6729b {

    /* renamed from: a */
    public static volatile int f26428a;
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: b */
    public static Application f26429b;

    /* renamed from: c */
    public static File f26430c;

    /* renamed from: d */
    public static File f26431d;

    /* renamed from: e */
    public static File f26432e;

    /* renamed from: f */
    public static boolean f26433f;

    /* renamed from: g */
    public static PatchLoadStatusListener f26434g;

    /* renamed from: a */
    public static void m4835a(int i) {
        f26428a = i;
        C6755j.m4721b(f26429b, "hpatch_version", f26428a);
        C6749e.m4743c("GlobalProperty", "addPatch", "update patch version", Integer.valueOf(f26428a));
    }
}
