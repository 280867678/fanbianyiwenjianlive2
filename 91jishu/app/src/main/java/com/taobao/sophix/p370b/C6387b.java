package com.taobao.sophix.p370b;

import android.annotation.SuppressLint;
import android.app.Application;
import com.taobao.sophix.listener.PatchLoadStatusListener;
import com.taobao.sophix.p379e.C6407e;
import com.taobao.sophix.p379e.C6413j;
import java.io.File;

/* renamed from: com.taobao.sophix.b.b */
/* loaded from: classes.dex */
public class C6387b {

    /* renamed from: a */
    public static volatile int f25670a;
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: b */
    public static Application f25671b;

    /* renamed from: c */
    public static File f25672c;

    /* renamed from: d */
    public static File f25673d;

    /* renamed from: e */
    public static File f25674e;

    /* renamed from: f */
    public static boolean f25675f;

    /* renamed from: g */
    public static PatchLoadStatusListener f25676g;

    /* renamed from: a */
    public static void m4706a(int i) {
        f25670a = i;
        C6413j.m4592b(f25671b, "hpatch_version", f25670a);
        C6407e.m4614c("GlobalProperty", "addPatch", "update patch version", Integer.valueOf(f25670a));
    }
}
