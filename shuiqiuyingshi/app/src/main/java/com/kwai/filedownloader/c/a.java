package com.kwai.filedownloader.c;

import android.content.ContentValues;
import com.kwai.filedownloader.e.f;
import java.util.List;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private int f3847a;

    /* renamed from: b  reason: collision with root package name */
    private int f3848b;
    private long c;
    private long d;
    private long e;

    public static long a(List<a> list) {
        long j = 0;
        for (a aVar : list) {
            j += aVar.d() - aVar.c();
        }
        return j;
    }

    public final int a() {
        return this.f3847a;
    }

    public final void a(int i) {
        this.f3847a = i;
    }

    public final void a(long j) {
        this.c = j;
    }

    public final int b() {
        return this.f3848b;
    }

    public final void b(int i) {
        this.f3848b = i;
    }

    public final void b(long j) {
        this.d = j;
    }

    public final long c() {
        return this.c;
    }

    public final void c(long j) {
        this.e = j;
    }

    public final long d() {
        return this.d;
    }

    public final long e() {
        return this.e;
    }

    public final ContentValues f() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(this.f3847a));
        contentValues.put("connectionIndex", Integer.valueOf(this.f3848b));
        contentValues.put("startOffset", Long.valueOf(this.c));
        contentValues.put("currentOffset", Long.valueOf(this.d));
        contentValues.put("endOffset", Long.valueOf(this.e));
        return contentValues;
    }

    public final String toString() {
        return f.a("id[%d] index[%d] range[%d, %d) current offset(%d)", Integer.valueOf(this.f3847a), Integer.valueOf(this.f3848b), Long.valueOf(this.c), Long.valueOf(this.e), Long.valueOf(this.d));
    }
}
