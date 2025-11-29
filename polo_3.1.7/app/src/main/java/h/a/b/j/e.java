package h.a.b.j;

import h.a.b.h.a;
import h.a.b.h.c;

/* compiled from: TableStatements.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public final a f14750a;

    /* renamed from: b  reason: collision with root package name */
    public final String f14751b;

    /* renamed from: c  reason: collision with root package name */
    public final String[] f14752c;

    /* renamed from: d  reason: collision with root package name */
    public final String[] f14753d;

    /* renamed from: e  reason: collision with root package name */
    public c f14754e;

    /* renamed from: f  reason: collision with root package name */
    public c f14755f;

    /* renamed from: g  reason: collision with root package name */
    public c f14756g;

    public e(a aVar, String str, String[] strArr, String[] strArr2) {
        this.f14750a = aVar;
        this.f14751b = str;
        this.f14752c = strArr;
        this.f14753d = strArr2;
    }

    public c a() {
        if (this.f14756g == null) {
            c b2 = this.f14750a.b(d.a(this.f14751b, this.f14753d));
            synchronized (this) {
                if (this.f14756g == null) {
                    this.f14756g = b2;
                }
            }
            if (this.f14756g != b2) {
                b2.close();
            }
        }
        return this.f14756g;
    }

    public c b() {
        if (this.f14754e == null) {
            c b2 = this.f14750a.b(d.a("INSERT INTO ", this.f14751b, this.f14752c));
            synchronized (this) {
                if (this.f14754e == null) {
                    this.f14754e = b2;
                }
            }
            if (this.f14754e != b2) {
                b2.close();
            }
        }
        return this.f14754e;
    }

    public c c() {
        if (this.f14755f == null) {
            c b2 = this.f14750a.b(d.a(this.f14751b, this.f14752c, this.f14753d));
            synchronized (this) {
                if (this.f14755f == null) {
                    this.f14755f = b2;
                }
            }
            if (this.f14755f != b2) {
                b2.close();
            }
        }
        return this.f14755f;
    }
}
