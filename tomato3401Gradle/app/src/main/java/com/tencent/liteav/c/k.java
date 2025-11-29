package com.tencent.liteav.c;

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

/* compiled from: VideoSourceConfig.java */
/* loaded from: classes3.dex */
public class k {

    /* renamed from: b  reason: collision with root package name */
    private static k f978b;

    /* renamed from: a  reason: collision with root package name */
    public String f979a;
    private int c = 1;
    private List<Bitmap> d;
    private int e;

    public static k a() {
        if (f978b == null) {
            f978b = new k();
        }
        return f978b;
    }

    private k() {
    }

    public void a(List<Bitmap> list, int i) {
        this.d = list;
        this.e = i;
        this.c = 2;
    }

    public List<Bitmap> b() {
        return this.d;
    }

    public int c() {
        return this.e;
    }

    public int d() {
        return this.c;
    }

    public int e() {
        if (TextUtils.isEmpty(this.f979a) || !new File(this.f979a).exists()) {
            return TXVideoEditConstants.ERR_SOURCE_NO_FOUND;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            try {
                MediaExtractor mediaExtractor = new MediaExtractor();
                mediaExtractor.setDataSource(this.f979a);
                int trackCount = mediaExtractor.getTrackCount();
                if (trackCount < 1) {
                    return TXVideoEditConstants.ERR_SOURCE_NO_TRACK;
                }
                for (int i = 0; i < trackCount; i++) {
                    MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
                    TXCLog.i("VideoSourceConfig", "checkLegality :" + trackFormat.toString());
                    if (trackFormat.getString("mime").startsWith("audio") && trackFormat.containsKey("channel-count") && trackFormat.getInteger("channel-count") > 2) {
                        mediaExtractor.release();
                        return -1004;
                    }
                }
                mediaExtractor.release();
            } catch (Exception e) {
                TXCLog.e("VideoSourceConfig", "Exception:" + e.toString());
                return TXVideoEditConstants.ERR_SOURCE_DAMAGED;
            }
        }
        return 0;
    }

    public int a(String str) {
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
                    TXCLog.i("VideoSourceConfig", "BGM checkLegality :" + trackFormat.toString());
                    if (trackFormat.getString("mime").startsWith("audio") && trackFormat.containsKey("channel-count") && trackFormat.getInteger("channel-count") > 2) {
                        return -1004;
                    }
                }
            } catch (Exception e) {
                TXCLog.e("VideoSourceConfig", "Exception:" + e.toString());
                return TXVideoEditConstants.ERR_SOURCE_DAMAGED;
            }
        }
        return 0;
    }

    public boolean f() {
        int i = Build.VERSION.SDK_INT;
        if (i < 16) {
            TXCLog.e("VideoSourceConfig", "judgeFullIFrame SDK version is less:16");
            return false;
        }
        if (i >= 16) {
            MediaExtractor mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(this.f979a);
            } catch (IOException e) {
                e.printStackTrace();
            }
            for (int i2 = 0; i2 < mediaExtractor.getTrackCount(); i2++) {
                if (mediaExtractor.getTrackFormat(i2).getString("mime").startsWith("video/")) {
                    mediaExtractor.selectTrack(i2);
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

    public void g() {
        this.c = 1;
        this.f979a = null;
        this.e = 0;
        List<Bitmap> list = this.d;
        if (list != null) {
            list.clear();
        }
    }
}
