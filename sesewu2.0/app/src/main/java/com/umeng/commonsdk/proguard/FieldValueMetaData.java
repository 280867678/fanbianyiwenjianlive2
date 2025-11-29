package com.umeng.commonsdk.proguard;

import java.io.Serializable;

/* renamed from: com.umeng.commonsdk.proguard.v */
/* loaded from: classes.dex */
public class FieldValueMetaData implements Serializable {

    /* renamed from: a */
    private final boolean f4466a;

    /* renamed from: b */
    public final byte f4467b;

    /* renamed from: c */
    private final String f4468c;

    /* renamed from: d */
    private final boolean f4469d;

    public FieldValueMetaData(byte b, boolean z) {
        this.f4467b = b;
        this.f4466a = false;
        this.f4468c = null;
        this.f4469d = z;
    }

    /* renamed from: a */
    public boolean m10500a() {
        return this.f4466a;
    }

    /* renamed from: b */
    public String m10499b() {
        return this.f4468c;
    }

    /* renamed from: c */
    public boolean m10498c() {
        return this.f4467b == 12;
    }

    /* renamed from: d */
    public boolean m10497d() {
        byte b = this.f4467b;
        return b == 15 || b == 13 || b == 14;
    }

    /* renamed from: e */
    public boolean m10496e() {
        return this.f4469d;
    }

    public FieldValueMetaData(byte b) {
        this(b, false);
    }

    public FieldValueMetaData(byte b, String str) {
        this.f4467b = b;
        this.f4466a = true;
        this.f4468c = str;
        this.f4469d = false;
    }
}
