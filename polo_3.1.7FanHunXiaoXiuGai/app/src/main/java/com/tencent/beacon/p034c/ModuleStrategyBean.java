package com.tencent.beacon.p034c;

import java.util.Map;
import java.util.Set;

/* renamed from: com.tencent.beacon.c.d */
/* loaded from: classes2.dex */
public class ModuleStrategyBean {

    /* renamed from: a */
    public final int f10026a;

    /* renamed from: b */
    public boolean f10027b = false;

    /* renamed from: c */
    public String f10028c = "";

    /* renamed from: d */
    public Map<String, String> f10029d = null;

    /* renamed from: e */
    public Set<String> f10030e = null;

    /* renamed from: f */
    public Set<String> f10031f = null;

    public ModuleStrategyBean(int i) {
        this.f10026a = i;
    }

    /* renamed from: a */
    public void m12725a(boolean z) {
        this.f10027b = z;
    }

    /* renamed from: b */
    public boolean m12724b() {
        return this.f10027b;
    }

    /* renamed from: a */
    public void m12727a(Map<String, String> map) {
        this.f10029d = map;
    }

    /* renamed from: b */
    public void m12723b(Set<String> set) {
        this.f10031f = set;
    }

    /* renamed from: a */
    public void m12726a(Set<String> set) {
        this.f10030e = set;
    }

    /* renamed from: a */
    public int m12728a() {
        return this.f10026a;
    }
}
