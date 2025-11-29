package f.c.j;

import java.io.Serializable;

/* compiled from: Result.java */
/* loaded from: classes.dex */
public class i<T> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private boolean f11654a;

    /* renamed from: b  reason: collision with root package name */
    private T f11655b;

    /* renamed from: c  reason: collision with root package name */
    private String f11656c;

    /* renamed from: d  reason: collision with root package name */
    private String f11657d;

    /* renamed from: e  reason: collision with root package name */
    private String f11658e;

    /* renamed from: f  reason: collision with root package name */
    private int f11659f;

    public i(T t) {
        this.f11654a = true;
        this.f11655b = t;
    }

    public void a(T t) {
        this.f11655b = t;
    }

    public String b() {
        return this.f11658e;
    }

    public String c() {
        return this.f11656c;
    }

    public T d() {
        return this.f11655b;
    }

    public int e() {
        return this.f11659f;
    }

    public boolean f() {
        return this.f11654a;
    }

    public String a() {
        return this.f11657d;
    }

    public void b(String str) {
        this.f11658e = str;
    }

    public void c(String str) {
        this.f11656c = str;
    }

    public void a(String str) {
        this.f11657d = str;
    }

    public i() {
        this.f11654a = true;
    }

    public void a(boolean z) {
        this.f11654a = z;
    }

    public void a(int i2) {
        this.f11659f = i2;
    }

    public i(boolean z, String str, String str2) {
        this(z, null, str, str2);
    }

    public i(boolean z, String str, String str2, String str3) {
        this.f11654a = true;
        this.f11654a = z;
        this.f11656c = str;
        this.f11657d = str2;
        this.f11658e = str3;
    }
}
