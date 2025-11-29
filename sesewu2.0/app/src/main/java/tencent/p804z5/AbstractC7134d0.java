package tencent.p804z5;

import android.os.Handler;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p679v4.MediaItem;
import tencent.p679v4.Timeline;
import tencent.p712w6.DefaultAllocator;
import tencent.p712w6.TransferListener;

/* compiled from: MediaSource.java */
/* renamed from: tencent.z5.d0 */
/* loaded from: classes.dex */
public interface AbstractC7134d0 {

    /* compiled from: MediaSource.java */
    /* renamed from: tencent.z5.d0$a */
    /* loaded from: classes.dex */
    public static final class C7135a extends MediaPeriodId {
        public C7135a(Object obj) {
            super(obj);
        }

        /* renamed from: b */
        public C7135a m358b(Object obj) {
            return new C7135a(this.f26999a.equals(obj) ? this : new MediaPeriodId(obj, this.f27000b, this.f27001c, this.f27002d, this.f27003e));
        }

        public C7135a(Object obj, long j, int i) {
            super(obj, j, i);
        }

        public C7135a(Object obj, int i, int i2, long j) {
            super(obj, i, i2, j);
        }

        public C7135a(MediaPeriodId c0Var) {
            super(c0Var);
        }
    }

    /* compiled from: MediaSource.java */
    /* renamed from: tencent.z5.d0$b */
    /* loaded from: classes.dex */
    public interface AbstractC7136b {
        /* renamed from: a */
        void mo357a(AbstractC7134d0 d0Var, Timeline z1Var);
    }

    /* renamed from: a */
    MediaItem mo202a();

    /* renamed from: b */
    void mo274b(Handler handler, DrmSessionEventListener wVar);

    /* renamed from: c */
    void mo273c(DrmSessionEventListener wVar);

    /* renamed from: d */
    void mo201d();

    /* renamed from: e */
    default boolean m360e() {
        return true;
    }

    /* renamed from: f */
    void mo200f(MediaPeriod b0Var);

    /* renamed from: g */
    default Timeline m359g() {
        return null;
    }

    /* renamed from: h */
    void mo272h(AbstractC7136b bVar, TransferListener d0Var);

    /* renamed from: i */
    void mo271i(AbstractC7136b bVar);

    /* renamed from: j */
    void mo270j(AbstractC7136b bVar);

    /* renamed from: m */
    void mo269m(Handler handler, MediaSourceEventListener e0Var);

    /* renamed from: n */
    void mo268n(MediaSourceEventListener e0Var);

    /* renamed from: o */
    MediaPeriod mo199o(C7135a aVar, DefaultAllocator nVar, long j);

    /* renamed from: q */
    void mo267q(AbstractC7136b bVar);
}
