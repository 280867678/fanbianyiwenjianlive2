package com.googlecode.mp4parser.authoring;

import com.googlecode.mp4parser.p254f.C7477l;
import java.util.Date;

/* renamed from: com.googlecode.mp4parser.authoring.i */
/* loaded from: classes4.dex */
public class C7260i implements Cloneable {

    /* renamed from: a */
    int f23959a;

    /* renamed from: c */
    private long f23961c;

    /* renamed from: g */
    private double f23965g;

    /* renamed from: h */
    private double f23966h;

    /* renamed from: i */
    private float f23967i;

    /* renamed from: b */
    private String f23960b = "eng";

    /* renamed from: d */
    private Date f23962d = new Date();

    /* renamed from: e */
    private Date f23963e = new Date();

    /* renamed from: f */
    private C7477l f23964f = C7477l.f24951j;

    /* renamed from: j */
    private long f23968j = 1;

    /* renamed from: k */
    private int f23969k = 0;

    /* renamed from: a */
    public String m45871a() {
        return this.f23960b;
    }

    /* renamed from: a */
    public void m45865a(String str) {
        this.f23960b = str;
    }

    /* renamed from: b */
    public long m45863b() {
        return this.f23961c;
    }

    /* renamed from: a */
    public void m45867a(long j) {
        this.f23961c = j;
    }

    /* renamed from: c */
    public Date m45858c() {
        return this.f23962d;
    }

    /* renamed from: a */
    public void m45864a(Date date) {
        this.f23962d = date;
    }

    /* renamed from: d */
    public Date m45857d() {
        return this.f23963e;
    }

    /* renamed from: b */
    public void m45859b(Date date) {
        this.f23963e = date;
    }

    /* renamed from: e */
    public double m45856e() {
        return this.f23965g;
    }

    /* renamed from: a */
    public void m45870a(double d) {
        this.f23965g = d;
    }

    /* renamed from: f */
    public double m45855f() {
        return this.f23966h;
    }

    /* renamed from: b */
    public void m45862b(double d) {
        this.f23966h = d;
    }

    /* renamed from: g */
    public long m45854g() {
        return this.f23968j;
    }

    /* renamed from: b */
    public void m45860b(long j) {
        this.f23968j = j;
    }

    /* renamed from: h */
    public int m45853h() {
        return this.f23959a;
    }

    /* renamed from: a */
    public void m45868a(int i) {
        this.f23959a = i;
    }

    /* renamed from: i */
    public float m45852i() {
        return this.f23967i;
    }

    /* renamed from: a */
    public void m45869a(float f) {
        this.f23967i = f;
    }

    /* renamed from: j */
    public int m45851j() {
        return this.f23969k;
    }

    /* renamed from: b */
    public void m45861b(int i) {
        this.f23969k = i;
    }

    /* renamed from: k */
    public C7477l m45850k() {
        return this.f23964f;
    }

    /* renamed from: a */
    public void m45866a(C7477l lVar) {
        this.f23964f = lVar;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }
}
