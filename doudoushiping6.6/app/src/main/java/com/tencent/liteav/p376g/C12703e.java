package com.tencent.liteav.p376g;

import android.annotation.TargetApi;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.videoediter.ffmpeg.C13006a;
import com.tencent.ugc.TXVideoEditConstants;
import java.io.IOException;

@TargetApi(16)
/* renamed from: com.tencent.liteav.g.e */
/* loaded from: classes5.dex */
public class C12703e {

    /* renamed from: g */
    private static int f44048g;

    /* renamed from: h */
    private static int f44049h;

    /* renamed from: a */
    private C13006a f44050a;

    /* renamed from: b */
    private MediaExtractor f44051b;

    /* renamed from: c */
    private MediaExtractor f44052c;

    /* renamed from: d */
    private MediaFormat f44053d;

    /* renamed from: e */
    private MediaFormat f44054e;

    /* renamed from: f */
    private long f44055f;

    /* renamed from: i */
    private int f44056i;

    /* renamed from: j */
    private long f44057j;

    /* renamed from: k */
    private String f44058k;

    /* renamed from: l */
    private boolean f44059l;

    /* renamed from: m */
    private int f44060m;

    /* renamed from: n */
    private int f44061n;

    /* renamed from: o */
    private int f44062o;

    /* renamed from: p */
    private int f44063p;

    /* renamed from: q */
    private int f44064q;

    /* renamed from: r */
    private int f44065r;

    public C12703e() {
        this.f44055f = -1L;
        this.f44059l = false;
        this.f44050a = new C13006a();
    }

    public C12703e(boolean z) {
        this.f44055f = -1L;
        this.f44059l = z;
        this.f44050a = new C13006a();
    }

    /* renamed from: a */
    public int m28746a(String str) throws IOException {
        this.f44058k = str;
        MediaExtractor mediaExtractor = this.f44051b;
        if (mediaExtractor != null) {
            mediaExtractor.release();
        }
        MediaExtractor mediaExtractor2 = this.f44052c;
        if (mediaExtractor2 != null) {
            mediaExtractor2.release();
        }
        if (this.f44059l) {
            this.f44052c = new MediaExtractor();
            this.f44052c.setDataSource(str);
        } else {
            this.f44052c = new MediaExtractor();
            this.f44051b = new MediaExtractor();
            this.f44051b.setDataSource(str);
            this.f44052c.setDataSource(str);
        }
        this.f44050a.m27500a(str);
        return m28723s();
    }

    /* renamed from: s */
    private int m28723s() {
        int trackCount = this.f44052c.getTrackCount();
        if (trackCount == 0) {
            TXCLog.m29915i("MediaExtractorWrapper", "prepareMediaFileInfo count == 0");
            return TXVideoEditConstants.ERR_UNSUPPORT_VIDEO_FORMAT;
        }
        TXCLog.m29915i("MediaExtractorWrapper", " trackCount = " + trackCount);
        for (int i = 0; i < trackCount; i++) {
            MediaFormat trackFormat = this.f44052c.getTrackFormat(i);
            TXCLog.m29915i("MediaExtractorWrapper", "prepareMediaFileInfo :" + trackFormat.toString());
            String string = trackFormat.getString("mime");
            if (string.startsWith("video")) {
                f44048g = i;
                this.f44053d = trackFormat;
                MediaExtractor mediaExtractor = this.f44051b;
                if (mediaExtractor != null) {
                    mediaExtractor.selectTrack(i);
                }
            } else if (string.startsWith("audio")) {
                f44049h = i;
                this.f44054e = trackFormat;
                this.f44052c.selectTrack(i);
                int integer = trackFormat.getInteger("channel-count");
                if (integer > 2 || integer < 1) {
                    return -1004;
                }
            } else {
                continue;
            }
        }
        this.f44056i = m28735g();
        if (this.f44053d != null) {
            int b = m28745b();
            int c = m28742c();
            if ((b > c ? c : b) > 1080) {
                TXCLog.m29915i("MediaExtractorWrapper", "prepareMediaFileInfo W:" + b + ",H:" + c);
            }
        }
        return 0;
    }

    /* renamed from: a */
    public long m28749a() {
        MediaFormat mediaFormat = this.f44053d;
        if (mediaFormat == null) {
            return 0L;
        }
        if (this.f44054e == null) {
            try {
                if (this.f44057j == 0) {
                    this.f44057j = mediaFormat.getLong("durationUs");
                    TXCLog.m29917d("MediaExtractorWrapper", "mDuration = " + this.f44057j);
                }
                return this.f44057j;
            } catch (NullPointerException unused) {
                TXCLog.m29917d("MediaExtractorWrapper", "空指针异常");
                return 0L;
            }
        } else {
            try {
                if (this.f44057j == 0) {
                    long j = mediaFormat.getLong("durationUs");
                    long j2 = this.f44054e.getLong("durationUs");
                    if (j <= j2) {
                        j = j2;
                    }
                    this.f44057j = j;
                    TXCLog.m29917d("MediaExtractorWrapper", "mDuration = " + this.f44057j);
                }
                return this.f44057j;
            } catch (NullPointerException unused2) {
                TXCLog.m29917d("MediaExtractorWrapper", "空指针异常");
                return 0L;
            }
        }
    }

    /* renamed from: b */
    public int m28745b() {
        int i = this.f44065r;
        if (i != 0) {
            return i;
        }
        try {
            if (this.f44053d == null) {
                return 0;
            }
            this.f44065r = this.f44053d.getInteger("width");
            return this.f44065r;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    /* renamed from: c */
    public int m28742c() {
        int i = this.f44064q;
        if (i != 0) {
            return i;
        }
        try {
            if (this.f44053d == null) {
                return 0;
            }
            this.f44064q = this.f44053d.getInteger("height");
            return this.f44064q;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    /* renamed from: d */
    public int m28739d() {
        int i = this.f44063p;
        if (i != 0) {
            return i;
        }
        try {
            if (this.f44053d == null) {
                return 0;
            }
            this.f44063p = this.f44053d.getInteger("i-frame-interval");
            return this.f44063p;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    /* renamed from: e */
    public int m28737e() {
        int i = this.f44062o;
        if (i != 0) {
            return i;
        }
        int i2 = 0;
        try {
            try {
                if (this.f44053d != null) {
                    i2 = this.f44053d.getInteger("frame-rate");
                }
            } catch (NullPointerException unused) {
                i2 = 20;
            }
        } catch (NullPointerException unused2) {
            i2 = this.f44053d.getInteger("video-framerate");
        }
        this.f44062o = i2;
        return this.f44062o;
    }

    /* renamed from: f */
    public int m28736f() {
        return this.f44056i;
    }

    /* renamed from: g */
    public int m28735g() {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(this.f44058k);
        String extractMetadata = mediaMetadataRetriever.extractMetadata(24);
        if (TextUtils.isEmpty(extractMetadata)) {
            TXCLog.m29916e("MediaExtractorWrapper", "getRotation error: rotation is empty,rotation have been reset to zero");
            i = 0;
        } else {
            i = Integer.parseInt(extractMetadata);
        }
        mediaMetadataRetriever.release();
        this.f44056i = i;
        TXCLog.m29917d("MediaExtractorWrapper", "mRotation=" + this.f44056i + ",rotation=" + i);
        return i;
    }

    /* renamed from: h */
    public int m28734h() {
        int i = this.f44061n;
        if (i != 0) {
            return i;
        }
        try {
            if (this.f44054e == null) {
                return 0;
            }
            this.f44061n = this.f44054e.getInteger("sample-rate");
            return this.f44061n;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    /* renamed from: i */
    public int m28733i() {
        int i = this.f44060m;
        if (i != 0) {
            return i;
        }
        try {
            if (this.f44054e == null) {
                return 0;
            }
            this.f44060m = this.f44054e.getInteger("channel-count");
            return this.f44060m;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    /* renamed from: j */
    public long m28732j() {
        MediaFormat mediaFormat = this.f44053d;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getLong("durationUs");
            } catch (Exception unused) {
            }
        }
        return 0L;
    }

    /* renamed from: k */
    public long m28731k() {
        MediaFormat mediaFormat = this.f44054e;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getLong("durationUs");
            } catch (Exception unused) {
            }
        }
        return 0L;
    }

    /* renamed from: a */
    public C12586e m28747a(C12586e eVar) {
        eVar.m29345a(this.f44051b.getSampleTime());
        int sampleTrackIndex = this.f44051b.getSampleTrackIndex();
        eVar.m29346a(sampleTrackIndex);
        eVar.m29336c(this.f44051b.getSampleFlags());
        eVar.m29333d(this.f44051b.readSampleData(eVar.m29340b(), 0));
        eVar.m29340b().position(0);
        eVar.m29328f(m28737e());
        eVar.m29330e(m28736f());
        eVar.m29326g(m28734h());
        eVar.m29324h(m28733i());
        eVar.m29320j(m28745b());
        eVar.m29318k(m28742c());
        eVar.m29341a(false);
        if (this.f44055f == -1 && sampleTrackIndex == m28728n()) {
            this.f44055f = eVar.m29331e();
        }
        if (eVar.m29327g() <= 0) {
            eVar.m29333d(0);
            eVar.m29345a(0L);
            eVar.m29336c(4);
        }
        return eVar;
    }

    /* renamed from: b */
    public C12586e m28743b(C12586e eVar) {
        eVar.m29345a(this.f44052c.getSampleTime());
        int sampleTrackIndex = this.f44052c.getSampleTrackIndex();
        eVar.m29346a(sampleTrackIndex);
        eVar.m29336c(this.f44052c.getSampleFlags());
        eVar.m29333d(this.f44052c.readSampleData(eVar.m29340b(), 0));
        eVar.m29340b().position(0);
        eVar.m29330e(m28736f());
        eVar.m29326g(m28734h());
        eVar.m29324h(m28733i());
        eVar.m29320j(m28745b());
        eVar.m29318k(m28742c());
        eVar.m29341a(false);
        if (this.f44055f == -1 && sampleTrackIndex == m28728n()) {
            this.f44055f = eVar.m29331e();
        }
        if (eVar.m29327g() <= 0) {
            eVar.m29333d(0);
            eVar.m29345a(0L);
            eVar.m29336c(4);
        }
        return eVar;
    }

    /* renamed from: l */
    public MediaFormat m28730l() {
        return this.f44053d;
    }

    /* renamed from: m */
    public MediaFormat m28729m() {
        return this.f44054e;
    }

    /* renamed from: n */
    public int m28728n() {
        return f44048g;
    }

    /* renamed from: c */
    public boolean m28740c(C12586e eVar) {
        if (eVar.m29329f() == 4) {
            return true;
        }
        this.f44051b.advance();
        return false;
    }

    /* renamed from: d */
    public boolean m28738d(C12586e eVar) {
        if (eVar.m29329f() == 4) {
            return true;
        }
        this.f44052c.advance();
        return false;
    }

    /* renamed from: a */
    public void m28748a(long j) {
        this.f44051b.seekTo(j, 0);
    }

    /* renamed from: b */
    public void m28744b(long j) {
        this.f44051b.seekTo(j, 1);
    }

    /* renamed from: c */
    public void m28741c(long j) {
        this.f44052c.seekTo(j, 0);
    }

    /* renamed from: o */
    public void m28727o() {
        MediaExtractor mediaExtractor = this.f44051b;
        if (mediaExtractor != null) {
            mediaExtractor.release();
        }
        MediaExtractor mediaExtractor2 = this.f44052c;
        if (mediaExtractor2 != null) {
            mediaExtractor2.release();
        }
    }

    /* renamed from: p */
    public long m28726p() {
        return this.f44051b.getSampleTime();
    }

    /* renamed from: q */
    public long m28725q() {
        return this.f44052c.getSampleTime();
    }

    /* renamed from: r */
    public long m28724r() {
        return this.f44051b.getSampleTime();
    }
}
