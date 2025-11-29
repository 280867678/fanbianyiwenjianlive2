package p067e.p170j.p171a.p172a;

import com.google.android.exoplayer2.source.TrackGroupArray;
import p067e.p170j.p171a.p172a.p214t0.TrackSelectionArray;
import p067e.p170j.p171a.p172a.p217v0.Allocator;

/* renamed from: e.j.a.a.p */
/* loaded from: classes.dex */
public interface LoadControl {
    /* renamed from: a */
    void mo7718a(Renderer[] a0VarArr, TrackGroupArray trackGroupArray, TrackSelectionArray gVar);

    /* renamed from: a */
    boolean mo7721a();

    /* renamed from: a */
    boolean mo7720a(long j, float f);

    /* renamed from: a */
    boolean mo7719a(long j, float f, boolean z);

    /* renamed from: b */
    long mo7717b();

    /* renamed from: c */
    void mo7716c();

    /* renamed from: d */
    Allocator mo7715d();

    /* renamed from: e */
    void mo7714e();

    void onPrepared();
}
