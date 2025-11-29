package com.tencent.liteav.g;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.videoediter.ffmpeg.a;

/* compiled from: TXMediaRetriever.java */
/* loaded from: classes3.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private MediaMetadataRetriever f1128a = new MediaMetadataRetriever();

    /* renamed from: b  reason: collision with root package name */
    private a f1129b = new a();

    public void a(String str) {
        try {
            this.f1128a.setDataSource(str);
        } catch (IllegalArgumentException e) {
            TXCLog.e("MediaMetadataRetrieverW", "set data source error , path = " + str);
            e.printStackTrace();
        }
        this.f1129b.a(str);
    }

    public long a() {
        String extractMetadata = this.f1128a.extractMetadata(9);
        if (!TextUtils.isEmpty(extractMetadata)) {
            return Long.parseLong(extractMetadata);
        }
        TXCLog.e("MediaMetadataRetrieverW", "getDuration error: duration is empty,use ff to get!");
        return c() > b() ? c() : b();
    }

    public long b() {
        return this.f1129b.h();
    }

    public long c() {
        return this.f1129b.f();
    }

    public int d() {
        String extractMetadata = this.f1128a.extractMetadata(24);
        if (!TextUtils.isEmpty(extractMetadata)) {
            return Integer.parseInt(extractMetadata);
        }
        TXCLog.e("MediaMetadataRetrieverW", "getRotation error: rotation is empty,use ff to get!");
        return this.f1129b.a();
    }

    public int e() {
        String extractMetadata = this.f1128a.extractMetadata(19);
        if (!TextUtils.isEmpty(extractMetadata)) {
            return Integer.parseInt(extractMetadata);
        }
        TXCLog.e("MediaMetadataRetrieverW", "getHeight error: height is empty,use ff to get!");
        return this.f1129b.c();
    }

    public int f() {
        String extractMetadata = this.f1128a.extractMetadata(18);
        if (!TextUtils.isEmpty(extractMetadata)) {
            return Integer.parseInt(extractMetadata);
        }
        TXCLog.e("MediaMetadataRetrieverW", "getHeight error: height is empty,use ff to get!");
        return this.f1129b.b();
    }

    public float g() {
        return this.f1129b.d();
    }

    public long h() {
        return this.f1129b.e();
    }

    public int i() {
        return this.f1129b.g();
    }

    public Bitmap a(long j) {
        return this.f1128a.getFrameAtTime(j, 3);
    }

    public Bitmap j() {
        return this.f1128a.getFrameAtTime();
    }

    public void k() {
        this.f1128a.release();
    }
}
