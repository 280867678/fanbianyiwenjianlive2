package com.tencent.beacon.c;

import java.util.Map;
import java.util.Set;

/* compiled from: ModuleStrategyBean.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public final int f6095a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6096b = false;

    /* renamed from: c  reason: collision with root package name */
    public String f6097c = "";

    /* renamed from: d  reason: collision with root package name */
    public Map<String, String> f6098d = null;

    /* renamed from: e  reason: collision with root package name */
    public Set<String> f6099e = null;

    /* renamed from: f  reason: collision with root package name */
    public Set<String> f6100f = null;

    public d(int i2) {
        this.f6095a = i2;
    }

    public void a(boolean z) {
        this.f6096b = z;
    }

    public boolean b() {
        return this.f6096b;
    }

    public void a(Map<String, String> map) {
        this.f6098d = map;
    }

    public void b(Set<String> set) {
        this.f6100f = set;
    }

    public void a(Set<String> set) {
        this.f6099e = set;
    }

    public int a() {
        return this.f6095a;
    }
}
