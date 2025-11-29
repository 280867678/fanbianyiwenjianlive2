package com.huawei.hms.p318e.p319a;

import com.huawei.hms.p318e.p319a.p320a.Packed;
import java.util.List;

/* compiled from: RequestHeader.java */
/* renamed from: com.huawei.hms.e.a.c */
/* loaded from: classes.dex */
public class C3265c implements IMessageEntity {
    @Packed

    /* renamed from: a */
    private String f15565a;
    @Packed

    /* renamed from: b */
    private String f15566b;
    @Packed

    /* renamed from: c */
    private int f15567c;
    @Packed

    /* renamed from: d */
    private String f15568d;
    @Packed

    /* renamed from: e */
    private List<String> f15569e;
    @Packed

    /* renamed from: f */
    private int f15570f;

    /* renamed from: a */
    public void m9040a(String str) {
        this.f15565a = str;
    }

    /* renamed from: a */
    public void m9041a(int i) {
        this.f15570f = i;
    }

    /* renamed from: b */
    public void m9037b(String str) {
        this.f15566b = str;
    }

    /* renamed from: b */
    public void m9038b(int i) {
        this.f15567c = i;
    }

    /* renamed from: c */
    public void m9036c(String str) {
        this.f15568d = str;
    }

    /* renamed from: a */
    public void m9039a(List<String> list) {
        this.f15569e = list;
    }
}
