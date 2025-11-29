package com.tape.applet;

import android.text.TextUtils;

/* renamed from: com.tape.applet.d */
/* loaded from: classes3.dex */
public class C12147d {

    /* renamed from: a */
    public String f41221a;

    /* renamed from: b */
    public String f41222b;

    /* renamed from: c */
    public String f41223c;

    /* renamed from: d */
    public String f41224d;

    /* renamed from: e */
    public String f41225e;

    public C12147d(String str, String str2, String str3, String str4, String str5) {
        this.f41221a = str;
        this.f41222b = str2;
        this.f41223c = str3;
        this.f41224d = str4;
        this.f41225e = str5;
    }

    /* renamed from: a */
    public boolean m31162a() {
        return !TextUtils.isEmpty(this.f41221a) && !TextUtils.isEmpty(this.f41222b) && !TextUtils.isEmpty(this.f41223c) && !TextUtils.isEmpty(this.f41224d) && !TextUtils.isEmpty(this.f41225e);
    }

    /* renamed from: com.tape.applet.d$a */
    /* loaded from: classes3.dex */
    public static class C12148a {

        /* renamed from: a */
        private String f41226a = "";

        /* renamed from: b */
        private String f41227b = "";

        /* renamed from: c */
        private String f41228c = "";

        /* renamed from: d */
        private String f41229d = "";

        /* renamed from: e */
        private String f41230e = "";

        /* renamed from: a */
        public C12148a m31160a(String str) {
            this.f41226a = str;
            return this;
        }

        /* renamed from: b */
        public C12148a m31159b(String str) {
            this.f41227b = str;
            return this;
        }

        /* renamed from: c */
        public C12148a m31158c(String str) {
            this.f41228c = str;
            return this;
        }

        /* renamed from: d */
        public C12148a m31157d(String str) {
            this.f41229d = str;
            return this;
        }

        /* renamed from: e */
        public C12148a m31156e(String str) {
            this.f41230e = str;
            return this;
        }

        /* renamed from: a */
        public C12147d m31161a() {
            return new C12147d(this.f41226a, this.f41227b, this.f41228c, this.f41229d, this.f41230e);
        }
    }
}
