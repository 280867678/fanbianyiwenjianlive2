package com.umeng.commonsdk.proguard;

import java.io.Serializable;

/* renamed from: com.umeng.commonsdk.proguard.v */
/* loaded from: classes2.dex */
public class FieldValueMetaData implements Serializable {

    /* renamed from: a */
    public final byte f34616a;

    /* renamed from: b */
    public final boolean f34617b;

    /* renamed from: c */
    public final String f34618c;

    /* renamed from: d */
    public final boolean f34619d;

    public FieldValueMetaData(byte b, boolean z) {
        this.f34616a = b;
        this.f34617b = false;
        this.f34618c = null;
        this.f34619d = z;
    }

    public FieldValueMetaData(byte b) {
        this(b, false);
    }
}
