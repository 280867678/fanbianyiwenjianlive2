package com.tencent.liteav.videoediter.p386a;

import android.annotation.TargetApi;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import com.tencent.liteav.basic.log.TXCLog;
import java.io.IOException;
import java.util.HashMap;

@TargetApi(16)
/* renamed from: com.tencent.liteav.videoediter.a.b */
/* loaded from: classes5.dex */
public class C12992b {

    /* renamed from: a */
    private MediaExtractor f45450a;

    /* renamed from: b */
    private MediaExtractor f45451b;

    /* renamed from: d */
    private MediaFormat f45453d;

    /* renamed from: e */
    private MediaFormat f45454e;

    /* renamed from: c */
    private HashMap<Integer, MediaFormat> f45452c = new HashMap<>();

    /* renamed from: f */
    private long f45455f = 0;

    /* renamed from: g */
    private boolean f45456g = true;

    /* renamed from: h */
    private boolean f45457h = true;

    /* renamed from: a */
    public synchronized void m27572a(String str) throws IOException {
        m27569f();
        this.f45450a = new MediaExtractor();
        this.f45450a.setDataSource(str);
        int trackCount = this.f45450a.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            MediaFormat trackFormat = this.f45450a.getTrackFormat(i);
            if (trackFormat != null) {
                this.f45452c.put(Integer.valueOf(i), trackFormat);
                String string = trackFormat.getString("mime");
                if (string != null && string.startsWith("video")) {
                    this.f45453d = trackFormat;
                    this.f45450a.selectTrack(i);
                    this.f45456g = false;
                } else if (string != null && string.startsWith("audio")) {
                    this.f45454e = trackFormat;
                    this.f45451b = new MediaExtractor();
                    this.f45451b.setDataSource(str);
                    this.f45451b.selectTrack(i);
                    this.f45457h = false;
                }
                TXCLog.m29917d("TXMediaExtractor", "track index: " + i + ", format: " + trackFormat);
                long j = trackFormat.getLong("durationUs");
                if (this.f45455f < j) {
                    this.f45455f = j;
                }
            }
        }
    }

    /* renamed from: a */
    public synchronized MediaFormat m27573a() {
        return this.f45453d;
    }

    /* renamed from: b */
    public synchronized MediaFormat m27571b() {
        return this.f45454e;
    }

    /* renamed from: c */
    public synchronized long mo27559c() {
        return this.f45455f;
    }

    /* renamed from: a */
    public synchronized void mo27562a(long j) {
        if (this.f45450a != null) {
            this.f45450a.seekTo(j, 0);
            this.f45456g = false;
        }
        if (!(this.f45451b == null || this.f45450a == null)) {
            this.f45451b.seekTo(this.f45450a.getSampleTime(), 0);
            this.f45457h = false;
        }
    }

    /* renamed from: d */
    public synchronized long m27570d() {
        long j;
        j = 0;
        if (this.f45450a != null) {
            j = this.f45450a.getSampleTime();
        }
        if (this.f45451b != null && j > this.f45451b.getSampleTime()) {
            j = this.f45451b.getSampleTime();
        }
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b5, code lost:
        return r4;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized int mo27561a(com.tencent.liteav.p373d.C12586e r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            r0 = -1
            r1 = 4
            r2 = 0
            if (r9 == 0) goto Lb6
            java.nio.ByteBuffer r3 = r9.m29340b()     // Catch: java.lang.Throwable -> Lcd
            if (r3 != 0) goto Le
            goto Lb6
        Le:
            r3 = 0
            boolean r4 = r8.f45456g     // Catch: java.lang.Throwable -> Lcd
            if (r4 == 0) goto L16
            android.media.MediaExtractor r3 = r8.f45451b     // Catch: java.lang.Throwable -> Lcd
            goto L3a
        L16:
            boolean r4 = r8.f45457h     // Catch: java.lang.Throwable -> Lcd
            if (r4 == 0) goto L1d
            android.media.MediaExtractor r3 = r8.f45450a     // Catch: java.lang.Throwable -> Lcd
            goto L3a
        L1d:
            android.media.MediaExtractor r4 = r8.f45450a     // Catch: java.lang.Throwable -> Lcd
            if (r4 == 0) goto L3a
            android.media.MediaExtractor r4 = r8.f45451b     // Catch: java.lang.Throwable -> Lcd
            if (r4 == 0) goto L3a
            android.media.MediaExtractor r3 = r8.f45450a     // Catch: java.lang.Throwable -> Lcd
            long r3 = r3.getSampleTime()     // Catch: java.lang.Throwable -> Lcd
            android.media.MediaExtractor r5 = r8.f45451b     // Catch: java.lang.Throwable -> Lcd
            long r5 = r5.getSampleTime()     // Catch: java.lang.Throwable -> Lcd
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 <= 0) goto L38
            android.media.MediaExtractor r3 = r8.f45451b     // Catch: java.lang.Throwable -> Lcd
            goto L3a
        L38:
            android.media.MediaExtractor r3 = r8.f45450a     // Catch: java.lang.Throwable -> Lcd
        L3a:
            if (r3 != 0) goto L53
            java.lang.String r3 = "TXMediaExtractor"
            java.lang.String r4 = "extractor = null!"
            com.tencent.liteav.basic.log.TXCLog.m29913w(r3, r4)     // Catch: java.lang.Throwable -> Lcd
            if (r9 == 0) goto L51
            java.nio.ByteBuffer r3 = r9.m29340b()     // Catch: java.lang.Throwable -> Lcd
            if (r3 == 0) goto L51
            r9.m29333d(r2)     // Catch: java.lang.Throwable -> Lcd
            r9.m29336c(r1)     // Catch: java.lang.Throwable -> Lcd
        L51:
            monitor-exit(r8)
            return r0
        L53:
            java.nio.ByteBuffer r4 = r9.m29340b()     // Catch: java.lang.Throwable -> Lcd
            int r4 = r3.readSampleData(r4, r2)     // Catch: java.lang.Throwable -> Lcd
            if (r4 >= 0) goto L76
            android.media.MediaExtractor r5 = r8.f45450a     // Catch: java.lang.Throwable -> Lcd
            r6 = 1
            if (r3 != r5) goto L65
            r8.f45456g = r6     // Catch: java.lang.Throwable -> Lcd
            goto L67
        L65:
            r8.f45457h = r6     // Catch: java.lang.Throwable -> Lcd
        L67:
            boolean r3 = r8.f45456g     // Catch: java.lang.Throwable -> Lcd
            if (r3 == 0) goto Le
            boolean r3 = r8.f45457h     // Catch: java.lang.Throwable -> Lcd
            if (r3 == 0) goto Le
            r9.m29333d(r2)     // Catch: java.lang.Throwable -> Lcd
            r9.m29336c(r1)     // Catch: java.lang.Throwable -> Lcd
            goto Lb4
        L76:
            long r0 = r3.getSampleTime()     // Catch: java.lang.Throwable -> Lcd
            int r5 = r3.getSampleFlags()     // Catch: java.lang.Throwable -> Lcd
            int r6 = r3.getSampleTrackIndex()     // Catch: java.lang.Throwable -> Lcd
            java.util.HashMap<java.lang.Integer, android.media.MediaFormat> r7 = r8.f45452c     // Catch: java.lang.Throwable -> Lcd
            int r7 = r7.size()     // Catch: java.lang.Throwable -> Lcd
            if (r6 >= r7) goto La1
            java.util.HashMap<java.lang.Integer, android.media.MediaFormat> r7 = r8.f45452c     // Catch: java.lang.Throwable -> Lcd
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> Lcd
            java.lang.Object r6 = r7.get(r6)     // Catch: java.lang.Throwable -> Lcd
            android.media.MediaFormat r6 = (android.media.MediaFormat) r6     // Catch: java.lang.Throwable -> Lcd
            if (r6 == 0) goto La1
            java.lang.String r7 = "mime"
            java.lang.String r6 = r6.getString(r7)     // Catch: java.lang.Throwable -> Lcd
            r9.m29344a(r6)     // Catch: java.lang.Throwable -> Lcd
        La1:
            r9.m29345a(r0)     // Catch: java.lang.Throwable -> Lcd
            r9.m29336c(r5)     // Catch: java.lang.Throwable -> Lcd
            r9.m29333d(r4)     // Catch: java.lang.Throwable -> Lcd
            java.nio.ByteBuffer r9 = r9.m29340b()     // Catch: java.lang.Throwable -> Lcd
            r9.position(r2)     // Catch: java.lang.Throwable -> Lcd
            r3.advance()     // Catch: java.lang.Throwable -> Lcd
        Lb4:
            monitor-exit(r8)
            return r4
        Lb6:
            java.lang.String r3 = "TXMediaExtractor"
            java.lang.String r4 = "frame input is invalid"
            com.tencent.liteav.basic.log.TXCLog.m29916e(r3, r4)     // Catch: java.lang.Throwable -> Lcd
            if (r9 == 0) goto Lcb
            java.nio.ByteBuffer r3 = r9.m29340b()     // Catch: java.lang.Throwable -> Lcd
            if (r3 == 0) goto Lcb
            r9.m29333d(r2)     // Catch: java.lang.Throwable -> Lcd
            r9.m29336c(r1)     // Catch: java.lang.Throwable -> Lcd
        Lcb:
            monitor-exit(r8)
            return r0
        Lcd:
            r9 = move-exception
            monitor-exit(r8)
            goto Ld1
        Ld0:
            throw r9
        Ld1:
            goto Ld0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videoediter.p386a.C12992b.mo27561a(com.tencent.liteav.d.e):int");
    }

    /* renamed from: f */
    private synchronized void m27569f() {
        if (this.f45450a != null) {
            this.f45450a.release();
            this.f45450a = null;
        }
        if (this.f45451b != null) {
            this.f45451b.release();
            this.f45451b = null;
        }
        this.f45452c.clear();
        this.f45453d = null;
        this.f45454e = null;
        this.f45455f = 0L;
        this.f45456g = true;
        this.f45457h = true;
    }

    /* renamed from: e */
    public synchronized void mo27558e() {
        m27569f();
    }
}
