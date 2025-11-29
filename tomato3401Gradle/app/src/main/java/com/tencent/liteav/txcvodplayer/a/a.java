package com.tencent.liteav.txcvodplayer.a;

import com.tencent.ijk.media.player.IjkMediaMeta;

/* compiled from: TXCVodCacheInfo.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    String f1481a;

    /* renamed from: b  reason: collision with root package name */
    String f1482b;
    String c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str, String str2, String str3) {
        this.f1481a = str2;
        this.f1482b = str;
        this.c = str3;
    }

    public String a() {
        if ("mp4".equals(this.c)) {
            return c();
        }
        return null;
    }

    public String b() {
        if (IjkMediaMeta.IJKM_KEY_M3U8.equals(this.c)) {
            return c();
        }
        return null;
    }

    public String c() {
        return this.f1481a + "/" + this.f1482b;
    }

    public String d() {
        return this.f1482b;
    }
}
