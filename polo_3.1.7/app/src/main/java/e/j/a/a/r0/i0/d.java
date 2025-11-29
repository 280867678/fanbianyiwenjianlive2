package e.j.a.a.r0.i0;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.Loader;
import e.j.a.a.v0.j;
import e.j.a.a.v0.l;
import e.j.a.a.v0.y;
import e.j.a.a.w0.e;
import java.util.List;
import java.util.Map;

/* compiled from: Chunk.java */
/* loaded from: classes.dex */
public abstract class d implements Loader.e {

    /* renamed from: a  reason: collision with root package name */
    public final l f9922a;

    /* renamed from: b  reason: collision with root package name */
    public final int f9923b;

    /* renamed from: c  reason: collision with root package name */
    public final Format f9924c;

    /* renamed from: d  reason: collision with root package name */
    public final int f9925d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public final Object f9926e;

    /* renamed from: f  reason: collision with root package name */
    public final long f9927f;

    /* renamed from: g  reason: collision with root package name */
    public final long f9928g;

    /* renamed from: h  reason: collision with root package name */
    public final y f9929h;

    public d(j jVar, l lVar, int i2, Format format, int i3, @Nullable Object obj, long j, long j2) {
        this.f9929h = new y(jVar);
        e.a(lVar);
        this.f9922a = lVar;
        this.f9923b = i2;
        this.f9924c = format;
        this.f9925d = i3;
        this.f9926e = obj;
        this.f9927f = j;
        this.f9928g = j2;
    }

    public final long c() {
        return this.f9929h.c();
    }

    public final long d() {
        return this.f9928g - this.f9927f;
    }

    public final Map<String, List<String>> e() {
        return this.f9929h.e();
    }

    public final Uri f() {
        return this.f9929h.d();
    }
}
