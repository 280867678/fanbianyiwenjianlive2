package com.huawei.updatesdk.service.p374d;

import com.huawei.updatesdk.service.p374d.C3539c;
import com.huawei.updatesdk.service.p377f.C3552a;
import java.io.Serializable;
import java.util.Comparator;

/* renamed from: com.huawei.updatesdk.service.d.b */
/* loaded from: classes.dex */
public class C3538b implements Serializable, Comparator<C3538b> {

    /* renamed from: a */
    private int f16563a;

    /* renamed from: d */
    private String f16566d;

    /* renamed from: e */
    private String f16567e;

    /* renamed from: b */
    private C3539c.EnumC3540a f16564b = C3539c.EnumC3540a.NOT_HANDLER;

    /* renamed from: c */
    private boolean f16565c = false;

    /* renamed from: f */
    private C3539c.EnumC3541b f16568f = C3539c.EnumC3541b.INSTALL;

    /* renamed from: g */
    private int f16569g = -1;

    protected C3538b() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public C3538b(String str, String str2) {
        m7511b(str2);
        m7515a(str);
    }

    /* renamed from: a */
    public int compare(C3538b bVar, C3538b bVar2) {
        return (!bVar.m7520a() && bVar.m7513b() > bVar2.m7513b()) ? 1 : -1;
    }

    /* renamed from: a */
    public void m7519a(int i) {
        this.f16563a = i;
    }

    /* renamed from: a */
    public void m7517a(C3539c.EnumC3540a aVar) {
        this.f16564b = (C3539c.EnumC3540a) C3552a.m7476a(aVar);
    }

    /* renamed from: a */
    public void m7516a(C3539c.EnumC3541b bVar) {
        this.f16568f = bVar;
    }

    /* renamed from: a */
    public void m7515a(String str) {
        this.f16566d = str;
    }

    /* renamed from: a */
    public void m7514a(boolean z) {
        this.f16565c = z;
    }

    /* renamed from: a */
    protected boolean m7520a() {
        return m7513b() == -1;
    }

    /* renamed from: b */
    public int m7513b() {
        return this.f16563a;
    }

    /* renamed from: b */
    public void m7512b(int i) {
        this.f16569g = i;
    }

    /* renamed from: b */
    public void m7511b(String str) {
        this.f16567e = str;
    }

    /* renamed from: c */
    public String m7510c() {
        return this.f16566d;
    }

    /* renamed from: d */
    public String m7509d() {
        return this.f16567e;
    }

    /* renamed from: e */
    public C3539c.EnumC3541b m7508e() {
        return this.f16568f;
    }

    /* renamed from: f */
    public int m7507f() {
        return this.f16569g;
    }
}
