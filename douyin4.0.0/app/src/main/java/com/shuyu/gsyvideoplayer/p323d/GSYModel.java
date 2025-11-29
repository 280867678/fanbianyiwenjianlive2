package com.shuyu.gsyvideoplayer.p323d;

import java.io.File;
import java.util.Map;

/* renamed from: com.shuyu.gsyvideoplayer.d.a */
/* loaded from: classes2.dex */
public class GSYModel {

    /* renamed from: a */
    String f33716a;

    /* renamed from: b */
    File f33717b;

    /* renamed from: c */
    Map<String, String> f33718c;

    /* renamed from: d */
    float f33719d;

    /* renamed from: e */
    boolean f33720e;

    /* renamed from: f */
    boolean f33721f;

    public GSYModel(String str, Map<String, String> map, boolean z, float f, boolean z2, File file) {
        this.f33719d = 1.0f;
        this.f33716a = str;
        this.f33718c = map;
        this.f33720e = z;
        this.f33719d = f;
        this.f33721f = z2;
        this.f33717b = file;
    }

    /* renamed from: a */
    public String m5578a() {
        return this.f33716a;
    }

    /* renamed from: a */
    public void m5575a(String str) {
        this.f33716a = str;
    }

    /* renamed from: b */
    public Map<String, String> m5572b() {
        return this.f33718c;
    }

    /* renamed from: a */
    public void m5574a(Map<String, String> map) {
        this.f33718c = map;
    }

    /* renamed from: c */
    public boolean m5570c() {
        return this.f33720e;
    }

    /* renamed from: a */
    public void m5573a(boolean z) {
        this.f33720e = z;
    }

    /* renamed from: d */
    public float m5569d() {
        return this.f33719d;
    }

    /* renamed from: a */
    public void m5577a(float f) {
        this.f33719d = f;
    }

    /* renamed from: e */
    public boolean m5568e() {
        return this.f33721f;
    }

    /* renamed from: b */
    public void m5571b(boolean z) {
        this.f33721f = z;
    }

    /* renamed from: f */
    public File m5567f() {
        return this.f33717b;
    }

    /* renamed from: a */
    public void m5576a(File file) {
        this.f33717b = file;
    }
}
