package com.shuyu.gsyvideoplayer.h;

import java.io.File;
import java.util.Map;

/* compiled from: GSYModel.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    String f9459a;

    /* renamed from: b  reason: collision with root package name */
    File f9460b;

    /* renamed from: c  reason: collision with root package name */
    Map<String, String> f9461c;

    /* renamed from: d  reason: collision with root package name */
    float f9462d;
    boolean e;
    boolean f;

    public a(String str, Map<String, String> map, boolean z, float f, boolean z2, File file) {
        this.f9462d = 1.0f;
        this.f9459a = str;
        this.f9461c = map;
        this.e = z;
        this.f9462d = f;
        this.f = z2;
        this.f9460b = file;
    }

    public void a(String str) {
        this.f9459a = str;
    }

    public Map<String, String> b() {
        return this.f9461c;
    }

    public float c() {
        return this.f9462d;
    }

    public String d() {
        return this.f9459a;
    }

    public boolean e() {
        return this.f;
    }

    public boolean f() {
        return this.e;
    }

    public void a(Map<String, String> map) {
        this.f9461c = map;
    }

    public void b(boolean z) {
        this.e = z;
    }

    public void a(float f) {
        this.f9462d = f;
    }

    public void a(boolean z) {
        this.f = z;
    }

    public File a() {
        return this.f9460b;
    }

    public void a(File file) {
        this.f9460b = file;
    }
}
