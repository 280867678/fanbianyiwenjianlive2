package com.huawei.hms.p329g;

import java.util.List;
import java.util.Map;

/* renamed from: com.huawei.hms.g.s */
/* loaded from: classes.dex */
public class C3399s implements AbstractRunnableC3403w {

    /* renamed from: a */
    private byte[] f15973a;

    /* renamed from: b */
    private String f15974b;

    /* renamed from: c */
    private String f15975c;

    /* renamed from: d */
    private String f15976d;

    /* renamed from: e */
    private String f15977e;

    /* renamed from: f */
    private List<C3376bq> f15978f;

    public C3399s(byte[] bArr, String str, String str2, String str3, String str4, List<C3376bq> list) {
        this.f15973a = (byte[]) bArr.clone();
        this.f15974b = str;
        this.f15975c = str2;
        this.f15977e = str3;
        this.f15976d = str4;
        this.f15978f = list;
    }

    /* renamed from: a */
    private C3390k m8349a(Map<String, String> map) {
        return AbstractC3388j.m8400a(this.f15974b, this.f15973a, map);
    }

    /* renamed from: a */
    private Map<String, String> m8350a() {
        return C3340am.m8670c(this.f15975c, this.f15977e, this.f15976d);
    }

    /* renamed from: b */
    private void m8348b() {
        C3404x.m8345a().m8344a(new C3402v(this.f15978f, this.f15975c, this.f15976d, this.f15977e));
    }

    @Override // java.lang.Runnable
    public void run() {
        C3385g.m8415b("DataSendTask", "send data running");
        int a = m8349a(m8350a()).m8396a();
        if (a != 200) {
            m8348b();
            return;
        }
        C3385g.m8417a("DataSendTask", "events PostRequest sendevent TYPE : %s, TAG : %s, resultCode: %d ,reqID:" + this.f15976d, this.f15977e, this.f15975c, Integer.valueOf(a));
    }
}
