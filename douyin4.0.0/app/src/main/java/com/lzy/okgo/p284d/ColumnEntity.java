package com.lzy.okgo.p284d;

/* renamed from: com.lzy.okgo.d.c */
/* loaded from: classes2.dex */
public class ColumnEntity {

    /* renamed from: a */
    public String f28326a;

    /* renamed from: b */
    public String f28327b;

    /* renamed from: c */
    public String[] f28328c;

    /* renamed from: d */
    public boolean f28329d;

    /* renamed from: e */
    public boolean f28330e;

    /* renamed from: f */
    public boolean f28331f;

    public ColumnEntity(String... strArr) {
        this.f28328c = strArr;
    }

    public ColumnEntity(String str, String str2) {
        this(str, str2, false, false, false);
    }

    public ColumnEntity(String str, String str2, boolean z, boolean z2) {
        this(str, str2, z, z2, false);
    }

    public ColumnEntity(String str, String str2, boolean z, boolean z2, boolean z3) {
        this.f28326a = str;
        this.f28327b = str2;
        this.f28329d = z;
        this.f28330e = z2;
        this.f28331f = z3;
    }
}
