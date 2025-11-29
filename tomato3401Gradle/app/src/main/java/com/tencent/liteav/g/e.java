package com.tencent.liteav.g;

import android.annotation.TargetApi;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.videoediter.ffmpeg.a;
import com.tencent.ugc.TXVideoEditConstants;
import java.io.IOException;

/* compiled from: MediaExtractorWrapper.java */
@TargetApi(16)
/* loaded from: classes3.dex */
public class e {
    private static int g;
    private static int h;

    /* renamed from: a  reason: collision with root package name */
    private a f1122a;

    /* renamed from: b  reason: collision with root package name */
    private MediaExtractor f1123b;
    private MediaExtractor c;
    private MediaFormat d;
    private MediaFormat e;
    private long f;
    private int i;
    private long j;
    private String k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;

    public e() {
        this.f = -1L;
        this.l = false;
        this.f1122a = new a();
    }

    public e(boolean z) {
        this.f = -1L;
        this.l = z;
        this.f1122a = new a();
    }

    public int a(String str) throws IOException {
        this.k = str;
        MediaExtractor mediaExtractor = this.f1123b;
        if (mediaExtractor != null) {
            mediaExtractor.release();
        }
        MediaExtractor mediaExtractor2 = this.c;
        if (mediaExtractor2 != null) {
            mediaExtractor2.release();
        }
        if (this.l) {
            this.c = new MediaExtractor();
            this.c.setDataSource(str);
        } else {
            this.c = new MediaExtractor();
            this.f1123b = new MediaExtractor();
            this.f1123b.setDataSource(str);
            this.c.setDataSource(str);
        }
        this.f1122a.a(str);
        return s();
    }

    private int s() {
        int trackCount = this.c.getTrackCount();
        if (trackCount == 0) {
            TXCLog.i("MediaExtractorWrapper", "prepareMediaFileInfo count == 0");
            return TXVideoEditConstants.ERR_UNSUPPORT_VIDEO_FORMAT;
        }
        TXCLog.i("MediaExtractorWrapper", " trackCount = " + trackCount);
        for (int i = 0; i < trackCount; i++) {
            MediaFormat trackFormat = this.c.getTrackFormat(i);
            TXCLog.i("MediaExtractorWrapper", "prepareMediaFileInfo :" + trackFormat.toString());
            String string = trackFormat.getString("mime");
            if (string.startsWith("video")) {
                g = i;
                this.d = trackFormat;
                MediaExtractor mediaExtractor = this.f1123b;
                if (mediaExtractor != null) {
                    mediaExtractor.selectTrack(i);
                }
            } else if (string.startsWith("audio")) {
                h = i;
                this.e = trackFormat;
                this.c.selectTrack(i);
                int integer = trackFormat.getInteger("channel-count");
                if (integer > 2 || integer < 1) {
                    return -1004;
                }
            } else {
                continue;
            }
        }
        this.i = g();
        if (this.d != null) {
            int b2 = b();
            int c = c();
            if ((b2 > c ? c : b2) > 1080) {
                TXCLog.i("MediaExtractorWrapper", "prepareMediaFileInfo W:" + b2 + ",H:" + c);
            }
        }
        return 0;
    }

    public long a() {
        MediaFormat mediaFormat = this.d;
        if (mediaFormat == null) {
            return 0L;
        }
        if (this.e == null) {
            try {
                if (this.j == 0) {
                    this.j = mediaFormat.getLong("durationUs");
                    TXCLog.d("MediaExtractorWrapper", "mDuration = " + this.j);
                }
                return this.j;
            } catch (NullPointerException unused) {
                TXCLog.d("MediaExtractorWrapper", "空指针异常");
                return 0L;
            }
        } else {
            try {
                if (this.j == 0) {
                    long j = mediaFormat.getLong("durationUs");
                    long j2 = this.e.getLong("durationUs");
                    if (j <= j2) {
                        j = j2;
                    }
                    this.j = j;
                    TXCLog.d("MediaExtractorWrapper", "mDuration = " + this.j);
                }
                return this.j;
            } catch (NullPointerException unused2) {
                TXCLog.d("MediaExtractorWrapper", "空指针异常");
                return 0L;
            }
        }
    }

    public int b() {
        int i = this.r;
        if (i != 0) {
            return i;
        }
        try {
            if (this.d == null) {
                return 0;
            }
            this.r = this.d.getInteger("width");
            return this.r;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    public int c() {
        int i = this.q;
        if (i != 0) {
            return i;
        }
        try {
            if (this.d == null) {
                return 0;
            }
            this.q = this.d.getInteger("height");
            return this.q;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    public int d() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        try {
            if (this.d == null) {
                return 0;
            }
            this.p = this.d.getInteger("i-frame-interval");
            return this.p;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    public int e() {
        int i = this.o;
        if (i != 0) {
            return i;
        }
        int i2 = 0;
        try {
            try {
                if (this.d != null) {
                    i2 = this.d.getInteger("frame-rate");
                }
            } catch (NullPointerException unused) {
                i2 = 20;
            }
        } catch (NullPointerException unused2) {
            i2 = this.d.getInteger("video-framerate");
        }
        this.o = i2;
        return this.o;
    }

    public int f() {
        return this.i;
    }

    public int g() {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(this.k);
        String extractMetadata = mediaMetadataRetriever.extractMetadata(24);
        if (TextUtils.isEmpty(extractMetadata)) {
            TXCLog.e("MediaExtractorWrapper", "getRotation error: rotation is empty,rotation have been reset to zero");
            i = 0;
        } else {
            i = Integer.parseInt(extractMetadata);
        }
        mediaMetadataRetriever.release();
        this.i = i;
        TXCLog.d("MediaExtractorWrapper", "mRotation=" + this.i + ",rotation=" + i);
        return i;
    }

    public int h() {
        int i = this.n;
        if (i != 0) {
            return i;
        }
        try {
            if (this.e == null) {
                return 0;
            }
            this.n = this.e.getInteger("sample-rate");
            return this.n;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    public int i() {
        int i = this.m;
        if (i != 0) {
            return i;
        }
        try {
            if (this.e == null) {
                return 0;
            }
            this.m = this.e.getInteger("channel-count");
            return this.m;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    public long j() {
        MediaFormat mediaFormat = this.d;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getLong("durationUs");
            } catch (Exception unused) {
            }
        }
        return 0L;
    }

    public long k() {
        MediaFormat mediaFormat = this.e;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getLong("durationUs");
            } catch (Exception unused) {
            }
        }
        return 0L;
    }

    public com.tencent.liteav.d.e a(com.tencent.liteav.d.e eVar) {
        eVar.a(this.f1123b.getSampleTime());
        int sampleTrackIndex = this.f1123b.getSampleTrackIndex();
        eVar.a(sampleTrackIndex);
        eVar.c(this.f1123b.getSampleFlags());
        eVar.d(this.f1123b.readSampleData(eVar.b(), 0));
        eVar.b().position(0);
        eVar.f(e());
        eVar.e(f());
        eVar.g(h());
        eVar.h(i());
        eVar.j(b());
        eVar.k(c());
        eVar.a(false);
        if (this.f == -1 && sampleTrackIndex == n()) {
            this.f = eVar.e();
        }
        if (eVar.g() <= 0) {
            eVar.d(0);
            eVar.a(0L);
            eVar.c(4);
        }
        return eVar;
    }

    public com.tencent.liteav.d.e b(com.tencent.liteav.d.e eVar) {
        eVar.a(this.c.getSampleTime());
        int sampleTrackIndex = this.c.getSampleTrackIndex();
        eVar.a(sampleTrackIndex);
        eVar.c(this.c.getSampleFlags());
        eVar.d(this.c.readSampleData(eVar.b(), 0));
        eVar.b().position(0);
        eVar.e(f());
        eVar.g(h());
        eVar.h(i());
        eVar.j(b());
        eVar.k(c());
        eVar.a(false);
        if (this.f == -1 && sampleTrackIndex == n()) {
            this.f = eVar.e();
        }
        if (eVar.g() <= 0) {
            eVar.d(0);
            eVar.a(0L);
            eVar.c(4);
        }
        return eVar;
    }

    public MediaFormat l() {
        return this.d;
    }

    public MediaFormat m() {
        return this.e;
    }

    public int n() {
        return g;
    }

    public boolean c(com.tencent.liteav.d.e eVar) {
        if (eVar.f() == 4) {
            return true;
        }
        this.f1123b.advance();
        return false;
    }

    public boolean d(com.tencent.liteav.d.e eVar) {
        if (eVar.f() == 4) {
            return true;
        }
        this.c.advance();
        return false;
    }

    public void a(long j) {
        this.f1123b.seekTo(j, 0);
    }

    public void b(long j) {
        this.f1123b.seekTo(j, 1);
    }

    public void c(long j) {
        this.c.seekTo(j, 0);
    }

    public void o() {
        MediaExtractor mediaExtractor = this.f1123b;
        if (mediaExtractor != null) {
            mediaExtractor.release();
        }
        MediaExtractor mediaExtractor2 = this.c;
        if (mediaExtractor2 != null) {
            mediaExtractor2.release();
        }
    }

    public long p() {
        return this.f1123b.getSampleTime();
    }

    public long q() {
        return this.c.getSampleTime();
    }

    public long r() {
        return this.f1123b.getSampleTime();
    }
}
