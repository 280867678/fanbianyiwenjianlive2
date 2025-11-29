package com.tencent.liteav.p372c;

import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.ugc.TXVideoEditConstants;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* renamed from: com.tencent.liteav.c.k */
/* loaded from: classes5.dex */
public class C12575k {

    /* renamed from: b */
    private static C12575k f43381b;

    /* renamed from: a */
    public String f43382a;

    /* renamed from: c */
    private int f43383c = 1;

    /* renamed from: d */
    private List<Bitmap> f43384d;

    /* renamed from: e */
    private int f43385e;

    /* renamed from: a */
    public static C12575k m29418a() {
        if (f43381b == null) {
            f43381b = new C12575k();
        }
        return f43381b;
    }

    private C12575k() {
    }

    /* renamed from: a */
    public void m29416a(List<Bitmap> list, int i) {
        this.f43384d = list;
        this.f43385e = i;
        this.f43383c = 2;
    }

    /* renamed from: b */
    public List<Bitmap> m29415b() {
        return this.f43384d;
    }

    /* renamed from: c */
    public int m29414c() {
        return this.f43385e;
    }

    /* renamed from: d */
    public int m29413d() {
        return this.f43383c;
    }

    /* renamed from: e */
    public int m29412e() {
        if (TextUtils.isEmpty(this.f43382a) || !new File(this.f43382a).exists()) {
            return TXVideoEditConstants.ERR_SOURCE_NO_FOUND;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            try {
                MediaExtractor mediaExtractor = new MediaExtractor();
                mediaExtractor.setDataSource(this.f43382a);
                int trackCount = mediaExtractor.getTrackCount();
                if (trackCount < 1) {
                    return TXVideoEditConstants.ERR_SOURCE_NO_TRACK;
                }
                for (int i = 0; i < trackCount; i++) {
                    MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
                    TXCLog.m29915i("VideoSourceConfig", "checkLegality :" + trackFormat.toString());
                    if (trackFormat.getString("mime").startsWith("audio") && trackFormat.containsKey("channel-count") && trackFormat.getInteger("channel-count") > 2) {
                        mediaExtractor.release();
                        return -1004;
                    }
                }
                mediaExtractor.release();
            } catch (Exception e) {
                TXCLog.m29916e("VideoSourceConfig", "Exception:" + e.toString());
                return TXVideoEditConstants.ERR_SOURCE_DAMAGED;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public int m29417a(String str) {
        if (!new File(str).exists()) {
            return TXVideoEditConstants.ERR_SOURCE_NO_FOUND;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            MediaExtractor mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(str);
                int trackCount = mediaExtractor.getTrackCount();
                for (int i = 0; i < trackCount; i++) {
                    MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
                    TXCLog.m29915i("VideoSourceConfig", "BGM checkLegality :" + trackFormat.toString());
                    if (trackFormat.getString("mime").startsWith("audio") && trackFormat.containsKey("channel-count") && trackFormat.getInteger("channel-count") > 2) {
                        return -1004;
                    }
                }
            } catch (Exception e) {
                TXCLog.m29916e("VideoSourceConfig", "Exception:" + e.toString());
                return TXVideoEditConstants.ERR_SOURCE_DAMAGED;
            }
        }
        return 0;
    }

    /* renamed from: f */
    public boolean m29411f() {
        if (Build.VERSION.SDK_INT < 16) {
            TXCLog.m29916e("VideoSourceConfig", "judgeFullIFrame SDK version is less:16");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            MediaExtractor mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(this.f43382a);
            } catch (IOException e) {
                e.printStackTrace();
            }
            for (int i = 0; i < mediaExtractor.getTrackCount(); i++) {
                if (mediaExtractor.getTrackFormat(i).getString("mime").startsWith("video/")) {
                    mediaExtractor.selectTrack(i);
                }
            }
            mediaExtractor.seekTo(0L, 0);
            int sampleFlags = mediaExtractor.getSampleFlags();
            mediaExtractor.advance();
            mediaExtractor.advance();
            mediaExtractor.advance();
            int sampleFlags2 = mediaExtractor.getSampleFlags();
            mediaExtractor.advance();
            mediaExtractor.advance();
            int sampleFlags3 = mediaExtractor.getSampleFlags();
            mediaExtractor.release();
            if (sampleFlags == sampleFlags2 && sampleFlags == sampleFlags3 && sampleFlags == 1) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public void m29410g() {
        this.f43383c = 1;
        this.f43382a = null;
        this.f43385e = 0;
        List<Bitmap> list = this.f43384d;
        if (list != null) {
            list.clear();
        }
    }
}
