package org1.greenrobot.greendao;

import org1.greenrobot.greendao.query.WhereCondition;

/* renamed from: h.a.b.f */
/* loaded from: classes2.dex */
public class Property {

    /* renamed from: a */
    public final int f21015a;

    /* renamed from: b */
    public final Class<?> f21016b;

    /* renamed from: c */
    public final String f21017c;

    /* renamed from: d */
    public final boolean f21018d;

    /* renamed from: e */
    public final String f21019e;

    public Property(int i, Class<?> cls, String str, boolean z, String str2) {
        this.f21015a = i;
        this.f21016b = cls;
        this.f21017c = str;
        this.f21018d = z;
        this.f21019e = str2;
    }

    /* renamed from: a */
    public WhereCondition m234a(Object obj) {
        return new WhereCondition.C6272b(this, "=?", obj);
    }
}
