package org1.greenrobot.greendao.p532j;

import org1.greenrobot.greendao.p530h.Database;
import org1.greenrobot.greendao.p530h.DatabaseStatement;

/* renamed from: h.a.b.j.e */
/* loaded from: classes2.dex */
public class TableStatements {

    /* renamed from: a */
    public final Database f21048a;

    /* renamed from: b */
    public final String f21049b;

    /* renamed from: c */
    public final String[] f21050c;

    /* renamed from: d */
    public final String[] f21051d;

    /* renamed from: e */
    public DatabaseStatement f21052e;

    /* renamed from: f */
    public DatabaseStatement f21053f;

    /* renamed from: g */
    public DatabaseStatement f21054g;

    public TableStatements(Database aVar, String str, String[] strArr, String[] strArr2) {
        this.f21048a = aVar;
        this.f21049b = str;
        this.f21050c = strArr;
        this.f21051d = strArr2;
    }

    /* renamed from: a */
    public DatabaseStatement m184a() {
        if (this.f21054g == null) {
            DatabaseStatement b = this.f21048a.mo225b(SqlUtils.m194a(this.f21049b, this.f21051d));
            synchronized (this) {
                if (this.f21054g == null) {
                    this.f21054g = b;
                }
            }
            if (this.f21054g != b) {
                b.close();
            }
        }
        return this.f21054g;
    }

    /* renamed from: b */
    public DatabaseStatement m183b() {
        if (this.f21052e == null) {
            DatabaseStatement b = this.f21048a.mo225b(SqlUtils.m196a("INSERT INTO ", this.f21049b, this.f21050c));
            synchronized (this) {
                if (this.f21052e == null) {
                    this.f21052e = b;
                }
            }
            if (this.f21052e != b) {
                b.close();
            }
        }
        return this.f21052e;
    }

    /* renamed from: c */
    public DatabaseStatement m182c() {
        if (this.f21053f == null) {
            DatabaseStatement b = this.f21048a.mo225b(SqlUtils.m193a(this.f21049b, this.f21050c, this.f21051d));
            synchronized (this) {
                if (this.f21053f == null) {
                    this.f21053f = b;
                }
            }
            if (this.f21053f != b) {
                b.close();
            }
        }
        return this.f21053f;
    }
}
