package com.tencent.beacon.a.c;

import android.content.Context;
import android.support.annotation.NonNull;
import com.tencent.beacon.module.BeaconModule;
import com.tencent.beacon.module.ModuleName;

/* compiled from: BeaconInfo.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static volatile c f5940a;

    /* renamed from: b  reason: collision with root package name */
    public Context f5941b;

    /* renamed from: c  reason: collision with root package name */
    public byte f5942c;

    /* renamed from: d  reason: collision with root package name */
    public String f5943d;

    /* renamed from: f  reason: collision with root package name */
    public String f5945f;

    /* renamed from: g  reason: collision with root package name */
    public long f5946g;

    /* renamed from: e  reason: collision with root package name */
    public String f5944e = "";

    /* renamed from: h  reason: collision with root package name */
    public String f5947h = "";

    /* renamed from: i  reason: collision with root package name */
    public String f5948i = "";
    public String j = "";
    public String k = "";
    public boolean l = true;

    public c() {
        this.f5942c = (byte) -1;
        this.f5943d = "";
        this.f5945f = "";
        this.f5942c = (byte) 1;
        this.f5943d = "beacon";
        this.f5945f = "unknown";
    }

    public static c d() {
        if (f5940a == null) {
            synchronized (c.class) {
                if (f5940a == null) {
                    f5940a = new c();
                }
            }
        }
        return f5940a;
    }

    public synchronized void a(long j) {
        this.f5946g = j;
    }

    public synchronized String b() {
        return this.f5945f;
    }

    public synchronized Context c() {
        return this.f5941b;
    }

    public String e() {
        return this.k;
    }

    @NonNull
    public String f() {
        return this.f5947h;
    }

    public synchronized byte g() {
        return this.f5942c;
    }

    public synchronized String h() {
        return this.f5943d;
    }

    public String i() {
        return "4.1.13";
    }

    public synchronized long j() {
        return this.f5946g;
    }

    public String k() {
        return this.j;
    }

    public synchronized void a(Context context) {
        if (this.f5941b == null) {
            this.f5941b = context.getApplicationContext();
        }
    }

    public void b(String str) {
        this.f5945f = str;
    }

    public void c(String str) {
        this.f5947h = str;
    }

    public void a(String str) {
        this.f5948i = str;
    }

    public String a() {
        return this.f5948i;
    }

    public BeaconModule a(ModuleName moduleName) {
        return BeaconModule.f6207a.get(moduleName);
    }

    public void a(boolean z) {
        this.l = z;
    }
}
