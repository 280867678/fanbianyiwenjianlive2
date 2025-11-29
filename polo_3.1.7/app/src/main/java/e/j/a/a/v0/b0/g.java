package e.j.a.a.v0.b0;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import java.io.File;

/* compiled from: CacheSpan.java */
/* loaded from: classes.dex */
public class g implements Comparable<g> {

    /* renamed from: b  reason: collision with root package name */
    public final String f10694b;

    /* renamed from: c  reason: collision with root package name */
    public final long f10695c;

    /* renamed from: d  reason: collision with root package name */
    public final long f10696d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f10697e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public final File f10698f;

    /* renamed from: g  reason: collision with root package name */
    public final long f10699g;

    public g(String str, long j, long j2, long j3, @Nullable File file) {
        this.f10694b = str;
        this.f10695c = j;
        this.f10696d = j2;
        this.f10697e = file != null;
        this.f10698f = file;
        this.f10699g = j3;
    }

    public boolean a() {
        return !this.f10697e;
    }

    public boolean b() {
        return this.f10696d == -1;
    }

    /* renamed from: a */
    public int compareTo(@NonNull g gVar) {
        if (!this.f10694b.equals(gVar.f10694b)) {
            return this.f10694b.compareTo(gVar.f10694b);
        }
        long j = this.f10695c - gVar.f10695c;
        if (j == 0) {
            return 0;
        }
        return j < 0 ? -1 : 1;
    }
}
