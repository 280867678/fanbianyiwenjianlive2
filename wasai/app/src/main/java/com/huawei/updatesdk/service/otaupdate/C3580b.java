package com.huawei.updatesdk.service.otaupdate;

import java.util.List;

/* renamed from: com.huawei.updatesdk.service.otaupdate.b */
/* loaded from: classes.dex */
public class C3580b {

    /* renamed from: a */
    private String f16657a;

    /* renamed from: b */
    private String f16658b;

    /* renamed from: c */
    private String f16659c;

    /* renamed from: d */
    private boolean f16660d;

    /* renamed from: e */
    private int f16661e;

    /* renamed from: f */
    private boolean f16662f;

    /* renamed from: g */
    private List<String> f16663g;

    /* renamed from: com.huawei.updatesdk.service.otaupdate.b$a */
    /* loaded from: classes.dex */
    public static final class C3582a {

        /* renamed from: a */
        private String f16664a;

        /* renamed from: b */
        private String f16665b = "com.huawei.appmarket";

        /* renamed from: c */
        private String f16666c;

        /* renamed from: d */
        private boolean f16667d;

        /* renamed from: e */
        private int f16668e;

        /* renamed from: f */
        private boolean f16669f;

        /* renamed from: g */
        private List<String> f16670g;

        /* renamed from: a */
        public C3582a m7386a(String str) {
            this.f16666c = str;
            return this;
        }

        /* renamed from: a */
        public C3582a m7385a(boolean z) {
            this.f16669f = z;
            return this;
        }

        /* renamed from: a */
        public C3580b m7388a() {
            return new C3580b(this);
        }
    }

    private C3580b(C3582a aVar) {
        this.f16658b = "com.huawei.appmarket";
        this.f16660d = false;
        this.f16661e = 0;
        this.f16662f = false;
        this.f16657a = aVar.f16664a;
        this.f16658b = aVar.f16665b;
        this.f16659c = aVar.f16666c;
        this.f16660d = aVar.f16667d;
        this.f16661e = aVar.f16668e;
        this.f16662f = aVar.f16669f;
        this.f16663g = aVar.f16670g;
    }

    /* renamed from: a */
    public String m7394a() {
        return this.f16657a;
    }

    /* renamed from: b */
    public String m7393b() {
        return this.f16658b;
    }

    /* renamed from: c */
    public String m7392c() {
        return this.f16659c;
    }

    /* renamed from: d */
    public boolean m7391d() {
        return this.f16660d;
    }

    /* renamed from: e */
    public boolean m7390e() {
        return this.f16662f;
    }

    /* renamed from: f */
    public List<String> m7389f() {
        return this.f16663g;
    }
}
