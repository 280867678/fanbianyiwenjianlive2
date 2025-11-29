package com.google.android.exoplayer2.drm;

import android.os.ConditionVariable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.MediaSource;
import p013c.p017b.p018a.p019a.p023d.DrmSessionEventListener;

/* loaded from: classes.dex */
public final class OfflineLicenseHelper {

    /* renamed from: a */
    public static final Format f14997a = new Format.Builder().m30526a(new DrmInitData(new DrmInitData.SchemeData[0])).m30531a();

    /* renamed from: b */
    public final ConditionVariable f14998b;

    /* renamed from: com.google.android.exoplayer2.drm.OfflineLicenseHelper$1 */
    /* loaded from: classes.dex */
    public class C30141 implements DrmSessionEventListener {
        public final /* synthetic */ OfflineLicenseHelper this$0;

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: a */
        public /* synthetic */ void mo28251a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, int i2) {
            DrmSessionEventListener.m35967a(this, i, mediaPeriodId, i2);
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: a */
        public void mo28250a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
            this.this$0.f14998b.open();
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        @Deprecated
        /* renamed from: b */
        public /* synthetic */ void mo28248b(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            DrmSessionEventListener.m35968a(this, i, mediaPeriodId);
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: c */
        public void mo28247c(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            this.this$0.f14998b.open();
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: d */
        public /* synthetic */ void mo28246d(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            DrmSessionEventListener.m35966b(this, i, mediaPeriodId);
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: e */
        public void mo28245e(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            this.this$0.f14998b.open();
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* renamed from: a */
        public void mo28252a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            this.this$0.f14998b.open();
        }
    }
}
