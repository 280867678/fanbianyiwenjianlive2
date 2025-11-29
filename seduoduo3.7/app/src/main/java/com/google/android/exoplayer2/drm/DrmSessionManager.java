package com.google.android.exoplayer2.drm;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import p013c.p017b.p018a.p019a.p023d.C0865m;

/* loaded from: classes.dex */
public interface DrmSessionManager {

    /* renamed from: a */
    public static final DrmSessionManager f14970a = new DrmSessionManager() { // from class: com.google.android.exoplayer2.drm.DrmSessionManager.1
        @Override // com.google.android.exoplayer2.drm.DrmSessionManager
        @Nullable
        /* renamed from: a */
        public DrmSession mo29468a(Looper looper, @Nullable DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
            if (format.f13935o == null) {
                return null;
            }
            return new ErrorStateDrmSession(new DrmSession.DrmSessionException(new UnsupportedDrmException(1)));
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionManager
        /* renamed from: b */
        public /* synthetic */ DrmSessionReference mo29466b(Looper looper, @Nullable DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
            return p013c.p017b.p018a.p019a.p023d.DrmSessionManager.m35964a(this, looper, eventDispatcher, format);
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionManager
        public /* synthetic */ void prepare() {
            p013c.p017b.p018a.p019a.p023d.DrmSessionManager.m35965a(this);
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionManager
        public /* synthetic */ void release() {
            p013c.p017b.p018a.p019a.p023d.DrmSessionManager.m35963b(this);
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionManager
        @Nullable
        /* renamed from: a */
        public Class<UnsupportedMediaCrypto> mo29467a(Format format) {
            if (format.f13935o != null) {
                return UnsupportedMediaCrypto.class;
            }
            return null;
        }
    };
    @Deprecated

    /* renamed from: b */
    public static final DrmSessionManager f14971b = f14970a;

    /* loaded from: classes.dex */
    public interface DrmSessionReference {

        /* renamed from: a */
        public static final DrmSessionReference f14972a = C0865m.f6748a;

        void release();
    }

    @Nullable
    /* renamed from: a */
    DrmSession mo29468a(Looper looper, @Nullable DrmSessionEventListener.EventDispatcher eventDispatcher, Format format);

    @Nullable
    /* renamed from: a */
    Class<? extends ExoMediaCrypto> mo29467a(Format format);

    /* renamed from: b */
    DrmSessionReference mo29466b(Looper looper, @Nullable DrmSessionEventListener.EventDispatcher eventDispatcher, Format format);

    void prepare();

    void release();
}
