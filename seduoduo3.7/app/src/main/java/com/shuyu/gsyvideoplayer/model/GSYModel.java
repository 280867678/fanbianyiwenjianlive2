package com.shuyu.gsyvideoplayer.model;

import java.io.File;
import java.util.Map;

/* loaded from: classes2.dex */
public class GSYModel {

    /* renamed from: a */
    public String f32952a;

    /* renamed from: b */
    public File f32953b;

    /* renamed from: c */
    public Map<String, String> f32954c;

    /* renamed from: d */
    public float f32955d;

    /* renamed from: e */
    public boolean f32956e;

    /* renamed from: f */
    public boolean f32957f;

    /* renamed from: g */
    public String f32958g;

    public GSYModel(String str, Map<String, String> map, boolean z, float f, boolean z2, File file, String str2) {
        this.f32955d = 1.0f;
        this.f32952a = str;
        this.f32954c = map;
        this.f32956e = z;
        this.f32955d = f;
        this.f32957f = z2;
        this.f32953b = file;
        this.f32958g = str2;
    }

    /* renamed from: a */
    public File m8420a() {
        return this.f32953b;
    }

    /* renamed from: b */
    public Map<String, String> m8419b() {
        return this.f32954c;
    }

    /* renamed from: c */
    public String m8418c() {
        return this.f32958g;
    }

    /* renamed from: d */
    public float m8417d() {
        return this.f32955d;
    }

    /* renamed from: e */
    public String m8416e() {
        return this.f32952a;
    }

    /* renamed from: f */
    public boolean m8415f() {
        return this.f32957f;
    }

    /* renamed from: g */
    public boolean m8414g() {
        return this.f32956e;
    }
}
