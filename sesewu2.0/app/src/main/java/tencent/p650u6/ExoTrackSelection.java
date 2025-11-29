package tencent.p650u6;

import java.util.List;
import tencent.p057b6.Chunk;
import tencent.p057b6.MediaChunk;
import tencent.p057b6.MediaChunkIterator;
import tencent.p679v4.Format;
import tencent.p804z5.TrackGroup;

/* renamed from: tencent.u6.g */
/* loaded from: classes.dex */
public interface ExoTrackSelection extends TrackSelection {

    /* compiled from: ExoTrackSelection.java */
    /* renamed from: tencent.u6.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC5577b {
    }

    /* renamed from: a */
    boolean mo3105a(int i, long j);

    /* renamed from: b */
    default boolean m3104b(long j, Chunk fVar, List<? extends MediaChunk> list) {
        return false;
    }

    /* renamed from: c */
    default void m3103c(boolean z) {
    }

    /* renamed from: e */
    void mo3102e();

    /* renamed from: f */
    void mo3101f();

    /* renamed from: h */
    int mo3100h(long j, List<? extends MediaChunk> list);

    /* renamed from: j */
    void mo3094j(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] oVarArr);

    /* renamed from: k */
    int mo3099k();

    /* renamed from: m */
    Format mo3098m();

    /* renamed from: n */
    int mo3093n();

    /* renamed from: o */
    int mo3092o();

    /* renamed from: p */
    void mo3097p(float f);

    /* renamed from: q */
    Object mo3091q();

    /* renamed from: r */
    default void m3096r() {
    }

    /* renamed from: s */
    default void m3095s() {
    }

    /* compiled from: ExoTrackSelection.java */
    /* renamed from: tencent.u6.g$a */
    /* loaded from: classes.dex */
    public static final class C5576a {

        /* renamed from: a */
        public final TrackGroup f21178a;

        /* renamed from: b */
        public final int[] f21179b;

        /* renamed from: c */
        public final int f21180c;

        public C5576a(TrackGroup q0Var, int... iArr) {
            this.f21178a = q0Var;
            this.f21179b = iArr;
            this.f21180c = 0;
        }

        public C5576a(TrackGroup q0Var, int[] iArr, int i) {
            this.f21178a = q0Var;
            this.f21179b = iArr;
            this.f21180c = i;
        }
    }
}
