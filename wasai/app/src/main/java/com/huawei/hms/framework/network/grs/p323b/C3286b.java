package com.huawei.hms.framework.network.grs.p323b;

import android.content.Context;
import android.net.Uri;
import java.util.concurrent.Callable;

/* renamed from: com.huawei.hms.framework.network.grs.b.b */
/* loaded from: classes.dex */
public class C3286b {

    /* renamed from: a */
    protected C3293d f15671a;

    /* renamed from: b */
    private String f15672b;

    /* renamed from: c */
    private AbstractC3284a f15673c;

    /* renamed from: d */
    private int f15674d;

    /* renamed from: e */
    private Context f15675e;

    /* renamed from: f */
    private String f15676f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.huawei.hms.framework.network.grs.b.b$a */
    /* loaded from: classes.dex */
    public enum EnumC3287a {
        GRSPOST,
        GRSGET,
        GRSDEFAULT
    }

    public C3286b(String str, int i, AbstractC3284a aVar, Context context, String str2) {
        this.f15672b = str;
        this.f15673c = aVar;
        this.f15674d = i;
        this.f15675e = context;
        this.f15676f = str2;
    }

    /* renamed from: a */
    private String m8916a(String str) {
        return Uri.parse(str).getPath();
    }

    /* renamed from: g */
    private EnumC3287a m8910g() {
        if (this.f15672b.isEmpty()) {
            return EnumC3287a.GRSDEFAULT;
        }
        String a = m8916a(this.f15672b);
        return a.contains("1.0") ? EnumC3287a.GRSGET : a.contains("2.0") ? EnumC3287a.GRSPOST : EnumC3287a.GRSDEFAULT;
    }

    /* renamed from: a */
    public String m8917a() {
        return this.f15672b;
    }

    /* renamed from: b */
    public AbstractC3284a m8915b() {
        return this.f15673c;
    }

    /* renamed from: c */
    public int m8914c() {
        return this.f15674d;
    }

    /* renamed from: d */
    public Context m8913d() {
        return this.f15675e;
    }

    /* renamed from: e */
    public String m8912e() {
        return this.f15676f;
    }

    /* renamed from: f */
    public Callable<C3293d> m8911f() {
        if (EnumC3287a.GRSDEFAULT.equals(m8910g())) {
            return null;
        }
        return EnumC3287a.GRSGET.equals(m8910g()) ? new CallableC3296f(this.f15672b, this.f15674d, this.f15673c, this.f15675e, this.f15676f) : new CallableC3297g(this.f15672b, this.f15674d, this.f15673c, this.f15675e, this.f15676f);
    }
}
