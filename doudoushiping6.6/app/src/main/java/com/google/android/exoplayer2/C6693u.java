package com.google.android.exoplayer2;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.C6692i;

/* renamed from: com.google.android.exoplayer2.u */
/* loaded from: classes4.dex */
final class C6693u {

    /* renamed from: a */
    public final AbstractC5959af f21847a;
    @AbstractC0209ag

    /* renamed from: b */
    public final Object f21848b;

    /* renamed from: c */
    public final AbstractC6541s.C6542a f21849c;

    /* renamed from: d */
    public final long f21850d;

    /* renamed from: e */
    public final long f21851e;

    /* renamed from: f */
    public final int f21852f;

    /* renamed from: g */
    public final boolean f21853g;

    /* renamed from: h */
    public final TrackGroupArray f21854h;

    /* renamed from: i */
    public final C6692i f21855i;

    /* renamed from: j */
    public volatile long f21856j;

    /* renamed from: k */
    public volatile long f21857k;

    public C6693u(AbstractC5959af afVar, long j, TrackGroupArray trackGroupArray, C6692i iVar) {
        this(afVar, null, new AbstractC6541s.C6542a(0), j, C6011c.f17743b, 1, false, trackGroupArray, iVar);
    }

    public C6693u(AbstractC5959af afVar, @AbstractC0209ag Object obj, AbstractC6541s.C6542a aVar, long j, long j2, int i, boolean z, TrackGroupArray trackGroupArray, C6692i iVar) {
        this.f21847a = afVar;
        this.f21848b = obj;
        this.f21849c = aVar;
        this.f21850d = j;
        this.f21851e = j2;
        this.f21856j = j;
        this.f21857k = j;
        this.f21852f = i;
        this.f21853g = z;
        this.f21854h = trackGroupArray;
        this.f21855i = iVar;
    }

    /* renamed from: a */
    public C6693u m48308a(AbstractC6541s.C6542a aVar, long j, long j2) {
        return new C6693u(this.f21847a, this.f21848b, aVar, j, aVar.m48972a() ? j2 : C6011c.f17743b, this.f21852f, this.f21853g, this.f21854h, this.f21855i);
    }

    /* renamed from: a */
    public C6693u m48311a(int i) {
        C6693u uVar = new C6693u(this.f21847a, this.f21848b, this.f21849c.m48971a(i), this.f21850d, this.f21851e, this.f21852f, this.f21853g, this.f21854h, this.f21855i);
        m48307a(this, uVar);
        return uVar;
    }

    /* renamed from: a */
    public C6693u m48310a(AbstractC5959af afVar, Object obj) {
        C6693u uVar = new C6693u(afVar, obj, this.f21849c, this.f21850d, this.f21851e, this.f21852f, this.f21853g, this.f21854h, this.f21855i);
        m48307a(this, uVar);
        return uVar;
    }

    /* renamed from: b */
    public C6693u m48305b(int i) {
        C6693u uVar = new C6693u(this.f21847a, this.f21848b, this.f21849c, this.f21850d, this.f21851e, i, this.f21853g, this.f21854h, this.f21855i);
        m48307a(this, uVar);
        return uVar;
    }

    /* renamed from: a */
    public C6693u m48306a(boolean z) {
        C6693u uVar = new C6693u(this.f21847a, this.f21848b, this.f21849c, this.f21850d, this.f21851e, this.f21852f, z, this.f21854h, this.f21855i);
        m48307a(this, uVar);
        return uVar;
    }

    /* renamed from: a */
    public C6693u m48309a(TrackGroupArray trackGroupArray, C6692i iVar) {
        C6693u uVar = new C6693u(this.f21847a, this.f21848b, this.f21849c, this.f21850d, this.f21851e, this.f21852f, this.f21853g, trackGroupArray, iVar);
        m48307a(this, uVar);
        return uVar;
    }

    /* renamed from: a */
    private static void m48307a(C6693u uVar, C6693u uVar2) {
        uVar2.f21856j = uVar.f21856j;
        uVar2.f21857k = uVar.f21857k;
    }
}
