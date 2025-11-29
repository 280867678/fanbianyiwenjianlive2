package com.lzy.okgo.p260d;

/* renamed from: com.lzy.okgo.d.c */
/* loaded from: classes2.dex */
public class ColumnEntity {

    /* renamed from: a */
    public String f26142a;

    /* renamed from: b */
    public String f26143b;

    /* renamed from: c */
    public String[] f26144c;

    /* renamed from: d */
    public boolean f26145d;

    /* renamed from: e */
    public boolean f26146e;

    /* renamed from: f */
    public boolean f26147f;

    public ColumnEntity(String... strArr) {
        this.f26144c = strArr;
    }

    public ColumnEntity(String str, String str2) {
        this(str, str2, false, false, false);
    }

    public ColumnEntity(String str, String str2, boolean z, boolean z2) {
        this(str, str2, z, z2, false);
    }

    public ColumnEntity(String str, String str2, boolean z, boolean z2, boolean z3) {
        this.f26142a = str;
        this.f26143b = str2;
        this.f26145d = z;
        this.f26146e = z2;
        this.f26147f = z3;
    }
}
