package com.tape.applet;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: com.tape.applet.b */
/* loaded from: classes3.dex */
public class C12144b {

    /* renamed from: a */
    public Context f41205a;

    /* renamed from: b */
    public String f41206b;

    /* renamed from: c */
    public String f41207c;

    /* renamed from: d */
    public String f41208d;

    /* renamed from: e */
    public String f41209e;

    public C12144b(Context context, String str, String str2, String str3, String str4) {
        this.f41205a = context;
        this.f41206b = str;
        this.f41207c = str2;
        this.f41208d = str3;
        this.f41209e = str4;
    }

    /* renamed from: a */
    public boolean m31168a() {
        return !TextUtils.isEmpty(this.f41207c) && !TextUtils.isEmpty(this.f41206b) && !TextUtils.isEmpty(this.f41208d) && !TextUtils.isEmpty(this.f41209e);
    }

    /* renamed from: com.tape.applet.b$a */
    /* loaded from: classes3.dex */
    public static class C12145a {

        /* renamed from: a */
        private Context f41210a;

        /* renamed from: b */
        private String f41211b = "";

        /* renamed from: c */
        private String f41212c = "";

        /* renamed from: d */
        private String f41213d = "";

        /* renamed from: e */
        private String f41214e = "";

        public C12145a(Context context) {
            this.f41210a = context;
        }

        /* renamed from: a */
        public C12145a m31166a(String str) {
            this.f41211b = str;
            return this;
        }

        /* renamed from: b */
        public C12145a m31165b(String str) {
            this.f41212c = str;
            return this;
        }

        /* renamed from: c */
        public C12145a m31164c(String str) {
            this.f41213d = str;
            return this;
        }

        /* renamed from: d */
        public C12145a m31163d(String str) {
            this.f41214e = str;
            return this;
        }

        /* renamed from: a */
        public C12144b m31167a() {
            return new C12144b(this.f41210a, this.f41211b, this.f41212c, this.f41213d, this.f41214e);
        }
    }
}
