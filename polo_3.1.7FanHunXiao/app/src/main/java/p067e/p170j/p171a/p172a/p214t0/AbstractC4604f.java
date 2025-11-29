package p067e.p170j.p171a.p172a.p214t0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import java.util.List;
import p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunk;
import p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunkIterator;
import p067e.p170j.p171a.p172a.p217v0.BandwidthMeter;

/* compiled from: TrackSelection.java */
/* renamed from: e.j.a.a.t0.f */
/* loaded from: classes.dex */
public interface AbstractC4604f {

    /* compiled from: TrackSelection.java */
    /* renamed from: e.j.a.a.t0.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC4605a {
        /* renamed from: a */
        AbstractC4604f mo6637a(TrackGroup trackGroup, BandwidthMeter eVar, int... iArr);
    }

    /* renamed from: a */
    int mo6648a(long j, List<? extends MediaChunk> list);

    /* renamed from: a */
    int mo6647a(Format format);

    /* renamed from: a */
    Format mo6652a(int i);

    /* renamed from: a */
    TrackGroup mo6654a();

    /* renamed from: a */
    void mo6653a(float f);

    @Deprecated
    /* renamed from: a */
    void mo6650a(long j, long j2, long j3);

    /* renamed from: a */
    void mo6649a(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mVarArr);

    /* renamed from: a */
    boolean mo6651a(int i, long j);

    /* renamed from: b */
    int mo6646b();

    /* renamed from: b */
    int mo6645b(int i);

    /* renamed from: c */
    int mo6643c(int i);

    /* renamed from: c */
    void mo6644c();

    /* renamed from: d */
    void mo6642d();

    /* renamed from: e */
    int mo6641e();

    /* renamed from: f */
    Format mo6640f();

    /* renamed from: g */
    int mo6639g();

    @Nullable
    /* renamed from: h */
    Object mo6638h();

    int length();
}
