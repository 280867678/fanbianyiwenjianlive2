package com.taobao.sophix.p371b;

import android.annotation.SuppressLint;
import android.app.Application;
import com.taobao.sophix.listener.PatchLoadStatusListener;
import com.taobao.sophix.p380e.C6380e;
import com.taobao.sophix.p380e.C6386j;
import java.io.File;

/* renamed from: com.taobao.sophix.b.b */
/* loaded from: classes.dex */
public class C6360b {

    /* renamed from: a */
    public static volatile int f23513a;
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: b */
    public static Application f23514b;

    /* renamed from: c */
    public static File f23515c;

    /* renamed from: d */
    public static File f23516d;

    /* renamed from: e */
    public static File f23517e;

    /* renamed from: f */
    public static boolean f23518f;

    /* renamed from: g */
    public static PatchLoadStatusListener f23519g;

    /* renamed from: a */
    public static void m27390a(int i) {
        f23513a = i;
        C6386j.m27512b(f23514b, "hpatch_version", f23513a);
        C6380e.m27490c("GlobalProperty", "addPatch", "update patch version", Integer.valueOf(f23513a));
    }
}
