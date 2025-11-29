package com.zhihu.matisse.p451a;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import java.io.File;

/* renamed from: com.zhihu.matisse.a.b */
/* loaded from: classes5.dex */
public class C17376b {

    /* renamed from: a */
    private static volatile C17376b f55195a;

    /* renamed from: b */
    private Context f55196b;

    /* renamed from: c */
    private float f55197c;

    /* renamed from: d */
    private float f55198d;

    /* renamed from: e */
    private Bitmap.CompressFormat f55199e;

    /* renamed from: f */
    private Bitmap.Config f55200f;

    /* renamed from: g */
    private int f55201g;

    /* renamed from: h */
    private String f55202h;

    /* renamed from: i */
    private String f55203i;

    /* renamed from: j */
    private String f55204j;

    /* renamed from: a */
    public static C17376b m18591a(Context context) {
        if (f55195a == null) {
            synchronized (C17376b.class) {
                if (f55195a == null) {
                    f55195a = new C17376b(context);
                }
            }
        }
        return f55195a;
    }

    private C17376b(Context context) {
        this.f55197c = 720.0f;
        this.f55198d = 960.0f;
        this.f55199e = Bitmap.CompressFormat.JPEG;
        this.f55200f = Bitmap.Config.ARGB_8888;
        this.f55201g = 80;
        this.f55196b = context;
        this.f55202h = context.getCacheDir().getPath() + File.pathSeparator + "CompressHelper";
    }

    /* renamed from: a */
    public File m18585a(File file) {
        return C17375a.m18595a(this.f55196b, Uri.fromFile(file), this.f55197c, this.f55198d, this.f55199e, this.f55200f, this.f55201g, this.f55202h, this.f55203i, this.f55204j);
    }

    /* renamed from: b */
    public Bitmap m18582b(File file) {
        return C17375a.m18594a(this.f55196b, Uri.fromFile(file), this.f55197c, this.f55198d, this.f55200f);
    }

    /* renamed from: com.zhihu.matisse.a.b$a */
    /* loaded from: classes5.dex */
    public static class C17378a {

        /* renamed from: a */
        private C17376b f55205a;

        public C17378a(Context context) {
            this.f55205a = new C17376b(context);
        }

        /* renamed from: a */
        public C17378a m18579a(float f) {
            this.f55205a.f55197c = f;
            return this;
        }

        /* renamed from: b */
        public C17378a m18574b(float f) {
            this.f55205a.f55198d = f;
            return this;
        }

        /* renamed from: a */
        public C17378a m18577a(Bitmap.CompressFormat compressFormat) {
            this.f55205a.f55199e = compressFormat;
            return this;
        }

        /* renamed from: a */
        public C17378a m18576a(Bitmap.Config config) {
            this.f55205a.f55200f = config;
            return this;
        }

        /* renamed from: a */
        public C17378a m18578a(int i) {
            this.f55205a.f55201g = i;
            return this;
        }

        /* renamed from: a */
        public C17378a m18575a(String str) {
            this.f55205a.f55202h = str;
            return this;
        }

        /* renamed from: b */
        public C17378a m18573b(String str) {
            this.f55205a.f55203i = str;
            return this;
        }

        /* renamed from: c */
        public C17378a m18572c(String str) {
            this.f55205a.f55204j = str;
            return this;
        }

        /* renamed from: a */
        public C17376b m18580a() {
            return this.f55205a;
        }
    }
}
