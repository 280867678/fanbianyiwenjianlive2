package com.liulishuo.filedownloader.model;

import android.content.ContentValues;
import com.liulishuo.filedownloader.n0.h;
import java.util.List;

/* compiled from: ConnectionModel.java */
/* loaded from: classes2.dex */
public class a {
    public static final String f = "id";
    public static final String g = "connectionIndex";
    public static final String h = "startOffset";
    public static final String i = "currentOffset";
    public static final String j = "endOffset";

    /* renamed from: a  reason: collision with root package name */
    private int f7954a;

    /* renamed from: b  reason: collision with root package name */
    private int f7955b;

    /* renamed from: c  reason: collision with root package name */
    private long f7956c;

    /* renamed from: d  reason: collision with root package name */
    private long f7957d;
    private long e;

    public void a(int i2) {
        this.f7954a = i2;
    }

    public void b(int i2) {
        this.f7955b = i2;
    }

    public int c() {
        return this.f7954a;
    }

    public int d() {
        return this.f7955b;
    }

    public long e() {
        return this.f7956c;
    }

    public ContentValues f() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(this.f7954a));
        contentValues.put(g, Integer.valueOf(this.f7955b));
        contentValues.put(h, Long.valueOf(this.f7956c));
        contentValues.put(i, Long.valueOf(this.f7957d));
        contentValues.put(j, Long.valueOf(this.e));
        return contentValues;
    }

    public String toString() {
        return h.a("id[%d] index[%d] range[%d, %d) current offset(%d)", Integer.valueOf(this.f7954a), Integer.valueOf(this.f7955b), Long.valueOf(this.f7956c), Long.valueOf(this.e), Long.valueOf(this.f7957d));
    }

    public long a() {
        return this.f7957d;
    }

    public long b() {
        return this.e;
    }

    public void c(long j2) {
        this.f7956c = j2;
    }

    public void a(long j2) {
        this.f7957d = j2;
    }

    public void b(long j2) {
        this.e = j2;
    }

    public static long a(List<a> list) {
        long j2 = 0;
        for (a aVar : list) {
            j2 += aVar.a() - aVar.e();
        }
        return j2;
    }
}
