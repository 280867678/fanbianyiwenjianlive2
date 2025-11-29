package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DefaultAllocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.lody.virtual.p369os.VUserHandle;
import com.lody.virtual.remote.VParceledListSlice;
import com.tencent.smtt.sdk.TbsReaderView;

/* loaded from: classes.dex */
public class DefaultLoadControl implements LoadControl {

    /* renamed from: a */
    public final DefaultAllocator f13762a;

    /* renamed from: b */
    public final long f13763b;

    /* renamed from: c */
    public final long f13764c;

    /* renamed from: d */
    public final long f13765d;

    /* renamed from: e */
    public final long f13766e;

    /* renamed from: f */
    public final int f13767f;

    /* renamed from: g */
    public final boolean f13768g;

    /* renamed from: h */
    public final long f13769h;

    /* renamed from: i */
    public final boolean f13770i;

    /* renamed from: j */
    public int f13771j;

    /* renamed from: k */
    public boolean f13772k;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public int f13773a = VUserHandle.FIRST_SHARED_APPLICATION_GID;

        /* renamed from: b */
        public int f13774b = VUserHandle.FIRST_SHARED_APPLICATION_GID;

        /* renamed from: c */
        public int f13775c = 2500;

        /* renamed from: d */
        public int f13776d = TbsReaderView.ReaderCallback.GET_BAR_ANIMATING;

        /* renamed from: e */
        public int f13777e = -1;

        /* renamed from: f */
        public boolean f13778f = false;

        /* renamed from: g */
        public int f13779g = 0;

        /* renamed from: h */
        public boolean f13780h = false;
    }

    public DefaultLoadControl() {
        this(new DefaultAllocator(true, 65536), VUserHandle.FIRST_SHARED_APPLICATION_GID, VUserHandle.FIRST_SHARED_APPLICATION_GID, 2500, TbsReaderView.ReaderCallback.GET_BAR_ANIMATING, -1, false, 0, false);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: a */
    public void mo30464a(Renderer[] rendererArr, TrackGroupArray trackGroupArray, ExoTrackSelection[] exoTrackSelectionArr) {
        int i = this.f13767f;
        if (i == -1) {
            i = m30746a(rendererArr, exoTrackSelectionArr);
        }
        this.f13771j = i;
        this.f13762a.m25996a(this.f13771j);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: b */
    public long mo30463b() {
        return this.f13769h;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: c */
    public Allocator mo30462c() {
        return this.f13762a;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: d */
    public void mo30461d() {
        m30747a(true);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: e */
    public void mo30460e() {
        m30747a(true);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void onPrepared() {
        m30747a(false);
    }

    public DefaultLoadControl(DefaultAllocator defaultAllocator, int i, int i2, int i3, int i4, int i5, boolean z, int i6, boolean z2) {
        m30748a(i3, 0, "bufferForPlaybackMs", "0");
        m30748a(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m30748a(i, i3, "minBufferMs", "bufferForPlaybackMs");
        m30748a(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m30748a(i2, i, "maxBufferMs", "minBufferMs");
        m30748a(i6, 0, "backBufferDurationMs", "0");
        this.f13762a = defaultAllocator;
        this.f13763b = C2980C.m30775a(i);
        this.f13764c = C2980C.m30775a(i2);
        this.f13765d = C2980C.m30775a(i3);
        this.f13766e = C2980C.m30775a(i4);
        this.f13767f = i5;
        int i7 = this.f13767f;
        this.f13771j = i7 == -1 ? 13107200 : i7;
        this.f13768g = z;
        this.f13769h = C2980C.m30775a(i6);
        this.f13770i = z2;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: a */
    public boolean mo30467a() {
        return this.f13770i;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: a */
    public boolean mo30465a(long j, long j2, float f) {
        boolean z = true;
        boolean z2 = this.f13762a.m25991d() >= this.f13771j;
        long j3 = this.f13763b;
        if (f > 1.0f) {
            j3 = Math.min(Util.m25359a(j3, f), this.f13764c);
        }
        if (j2 < Math.max(j3, 500000L)) {
            if (!this.f13768g && z2) {
                z = false;
            }
            this.f13772k = z;
            if (!this.f13772k && j2 < 500000) {
                Log.m25592d("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j2 >= this.f13764c || z2) {
            this.f13772k = false;
        }
        return this.f13772k;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: a */
    public boolean mo30466a(long j, float f, boolean z, long j2) {
        long b = Util.m25304b(j, f);
        long j3 = z ? this.f13766e : this.f13765d;
        if (j2 != -9223372036854775807L) {
            j3 = Math.min(j2 / 2, j3);
        }
        return j3 <= 0 || b >= j3 || (!this.f13768g && this.f13762a.m25991d() >= this.f13771j);
    }

    /* renamed from: a */
    public int m30746a(Renderer[] rendererArr, ExoTrackSelection[] exoTrackSelectionArr) {
        int i = 0;
        for (int i2 = 0; i2 < rendererArr.length; i2++) {
            if (exoTrackSelectionArr[i2] != null) {
                i += m30749a(rendererArr[i2].getTrackType());
            }
        }
        return Math.max(13107200, i);
    }

    /* renamed from: a */
    public final void m30747a(boolean z) {
        int i = this.f13767f;
        if (i == -1) {
            i = 13107200;
        }
        this.f13771j = i;
        this.f13772k = false;
        if (z) {
            this.f13762a.m25990e();
        }
    }

    /* renamed from: a */
    public static int m30749a(int i) {
        if (i == 0) {
            return 144310272;
        }
        if (i == 1) {
            return 13107200;
        }
        if (i == 2) {
            return 131072000;
        }
        if (i == 3 || i == 5 || i == 6) {
            return VParceledListSlice.MAX_FIRST_IPC_SIZE;
        }
        if (i == 7) {
            return 0;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public static void m30748a(int i, int i2, String str, String str2) {
        boolean z = i >= i2;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(" cannot be less than ");
        sb.append(str2);
        Assertions.m25713a(z, sb.toString());
    }
}
