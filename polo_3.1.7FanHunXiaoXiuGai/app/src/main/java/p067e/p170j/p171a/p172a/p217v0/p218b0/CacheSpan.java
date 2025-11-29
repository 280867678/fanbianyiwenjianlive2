package p067e.p170j.p171a.p172a.p217v0.p218b0;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import java.io.File;

/* renamed from: e.j.a.a.v0.b0.g */
/* loaded from: classes.dex */
public class CacheSpan implements Comparable<CacheSpan> {

    /* renamed from: b */
    public final String f16238b;

    /* renamed from: c */
    public final long f16239c;

    /* renamed from: d */
    public final long f16240d;

    /* renamed from: e */
    public final boolean f16241e;
    @Nullable

    /* renamed from: f */
    public final File f16242f;

    /* renamed from: g */
    public final long f16243g;

    public CacheSpan(String str, long j, long j2, long j3, @Nullable File file) {
        this.f16238b = str;
        this.f16239c = j;
        this.f16240d = j2;
        this.f16241e = file != null;
        this.f16242f = file;
        this.f16243g = j3;
    }

    /* renamed from: a */
    public boolean m6571a() {
        return !this.f16241e;
    }

    /* renamed from: b */
    public boolean m6569b() {
        return this.f16240d == -1;
    }

    /* renamed from: a */
    public int compareTo(@NonNull CacheSpan gVar) {
        if (!this.f16238b.equals(gVar.f16238b)) {
            return this.f16238b.compareTo(gVar.f16238b);
        }
        long j = this.f16239c - gVar.f16239c;
        if (j == 0) {
            return 0;
        }
        return j < 0 ? -1 : 1;
    }
}
