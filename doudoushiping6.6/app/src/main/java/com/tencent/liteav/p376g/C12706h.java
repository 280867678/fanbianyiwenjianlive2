package com.tencent.liteav.p376g;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.videoediter.ffmpeg.C13006a;

/* renamed from: com.tencent.liteav.g.h */
/* loaded from: classes5.dex */
public class C12706h {

    /* renamed from: a */
    private MediaMetadataRetriever f44075a = new MediaMetadataRetriever();

    /* renamed from: b */
    private C13006a f44076b = new C13006a();

    /* renamed from: a */
    public void m28716a(String str) {
        try {
            this.f44075a.setDataSource(str);
        } catch (IllegalArgumentException e) {
            TXCLog.m29916e("MediaMetadataRetrieverW", "set data source error , path = " + str);
            e.printStackTrace();
        }
        this.f44076b.m27500a(str);
    }

    /* renamed from: a */
    public long m28718a() {
        String extractMetadata = this.f44075a.extractMetadata(9);
        if (!TextUtils.isEmpty(extractMetadata)) {
            return Long.parseLong(extractMetadata);
        }
        TXCLog.m29916e("MediaMetadataRetrieverW", "getDuration error: duration is empty,use ff to get!");
        return m28714c() > m28715b() ? m28714c() : m28715b();
    }

    /* renamed from: b */
    public long m28715b() {
        return this.f44076b.m27493h();
    }

    /* renamed from: c */
    public long m28714c() {
        return this.f44076b.m27495f();
    }

    /* renamed from: d */
    public int m28713d() {
        String extractMetadata = this.f44075a.extractMetadata(24);
        if (!TextUtils.isEmpty(extractMetadata)) {
            return Integer.parseInt(extractMetadata);
        }
        TXCLog.m29916e("MediaMetadataRetrieverW", "getRotation error: rotation is empty,use ff to get!");
        return this.f44076b.m27501a();
    }

    /* renamed from: e */
    public int m28712e() {
        String extractMetadata = this.f44075a.extractMetadata(19);
        if (!TextUtils.isEmpty(extractMetadata)) {
            return Integer.parseInt(extractMetadata);
        }
        TXCLog.m29916e("MediaMetadataRetrieverW", "getHeight error: height is empty,use ff to get!");
        return this.f44076b.m27498c();
    }

    /* renamed from: f */
    public int m28711f() {
        String extractMetadata = this.f44075a.extractMetadata(18);
        if (!TextUtils.isEmpty(extractMetadata)) {
            return Integer.parseInt(extractMetadata);
        }
        TXCLog.m29916e("MediaMetadataRetrieverW", "getHeight error: height is empty,use ff to get!");
        return this.f44076b.m27499b();
    }

    /* renamed from: g */
    public float m28710g() {
        return this.f44076b.m27497d();
    }

    /* renamed from: h */
    public long m28709h() {
        return this.f44076b.m27496e();
    }

    /* renamed from: i */
    public int m28708i() {
        return this.f44076b.m27494g();
    }

    /* renamed from: a */
    public Bitmap m28717a(long j) {
        return this.f44075a.getFrameAtTime(j, 3);
    }

    /* renamed from: j */
    public Bitmap m28707j() {
        return this.f44075a.getFrameAtTime();
    }

    /* renamed from: k */
    public void m28706k() {
        this.f44075a.release();
    }
}
