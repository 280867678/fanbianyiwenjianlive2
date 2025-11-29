package com.huawei.updatesdk.p353a.p363b.p368d.p369a;

/* renamed from: com.huawei.updatesdk.a.b.d.a.d */
/* loaded from: classes.dex */
public class C3518d extends AbstractC3515b {

    /* renamed from: d */
    private String f16469d;

    /* renamed from: a */
    private int f16466a = 1;

    /* renamed from: b */
    private int f16467b = 0;

    /* renamed from: c */
    private EnumC3519a f16468c = EnumC3519a.NORMAL;

    /* renamed from: e */
    private int f16470e = 0;

    /* renamed from: com.huawei.updatesdk.a.b.d.a.d$a */
    /* loaded from: classes.dex */
    public enum EnumC3519a {
        NORMAL,
        NO_NETWORK,
        JSON_ERROR,
        PARAM_ERROR,
        IO_EXCEPTION,
        CONNECT_EXCEPTION,
        UNKNOWN_EXCEPTION,
        NO_PROGUARD
    }

    /* renamed from: a */
    public void m7637a(int i) {
        this.f16466a = i;
    }

    /* renamed from: a */
    public void m7636a(EnumC3519a aVar) {
        this.f16468c = aVar;
    }

    /* renamed from: a */
    public void m7635a(String str) {
        this.f16469d = str;
    }

    /* renamed from: b */
    public int m7634b() {
        return this.f16466a;
    }

    /* renamed from: b */
    public void m7633b(int i) {
        this.f16470e = i;
    }

    /* renamed from: c */
    public int m7632c() {
        return this.f16470e;
    }

    /* renamed from: d */
    public int m7631d() {
        return this.f16467b;
    }

    /* renamed from: e */
    public EnumC3519a m7630e() {
        return this.f16468c;
    }

    /* renamed from: f */
    public String m7629f() {
        return this.f16469d;
    }

    public String toString() {
        return getClass().getName() + " { \n\tresponseCode: " + m7634b() + "\n\trtnCode_: " + m7631d() + "\n\terrCause: " + m7630e() + "\n}";
    }
}
