package com.google.android.gms.common.util;

import android.annotation.SuppressLint;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.lang.reflect.Method;

@KeepForSdk
/* loaded from: classes.dex */
public class WorkSourceUtil {

    /* renamed from: a */
    public static final int f20094a = Process.myUid();

    /* renamed from: b */
    public static final Method f20095b = m24727e();

    /* renamed from: c */
    public static final Method f20096c = m24726f();

    /* renamed from: d */
    public static final Method f20097d = m24725g();

    /* renamed from: e */
    public static final Method f20098e = m24731a();

    /* renamed from: f */
    public static final Method f20099f = m24730b();

    /* renamed from: g */
    public static final Method f20100g = m24729c();

    /* renamed from: h */
    public static final Method f20101h = m24728d();

    /* renamed from: a */
    public static Method m24731a() {
        try {
            return WorkSource.class.getMethod("get", Integer.TYPE);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static Method m24730b() {
        if (PlatformVersion.m24744b()) {
            try {
                return WorkSource.class.getMethod("getName", Integer.TYPE);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: c */
    public static final Method m24729c() {
        if (PlatformVersion.m24738h()) {
            try {
                return WorkSource.class.getMethod("createWorkChain", new Class[0]);
            } catch (Exception e) {
                Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", e);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: d */
    public static final Method m24728d() {
        if (PlatformVersion.m24738h()) {
            try {
                return Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", Integer.TYPE, String.class);
            } catch (Exception e) {
                Log.w("WorkSourceUtil", "Missing WorkChain class", e);
            }
        }
        return null;
    }

    /* renamed from: e */
    public static Method m24727e() {
        try {
            return WorkSource.class.getMethod("add", Integer.TYPE);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static Method m24726f() {
        if (PlatformVersion.m24744b()) {
            try {
                return WorkSource.class.getMethod("add", Integer.TYPE, String.class);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: g */
    public static Method m24725g() {
        try {
            return WorkSource.class.getMethod("size", new Class[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
