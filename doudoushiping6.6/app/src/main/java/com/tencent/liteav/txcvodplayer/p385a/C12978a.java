package com.tencent.liteav.txcvodplayer.p385a;

import com.tencent.ijk.media.player.IjkMediaMeta;

/* renamed from: com.tencent.liteav.txcvodplayer.a.a */
/* loaded from: classes5.dex */
public class C12978a {

    /* renamed from: a */
    String f45364a;

    /* renamed from: b */
    String f45365b;

    /* renamed from: c */
    String f45366c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C12978a(String str, String str2, String str3) {
        this.f45364a = str2;
        this.f45365b = str;
        this.f45366c = str3;
    }

    /* renamed from: a */
    public String m27680a() {
        if ("mp4".equals(this.f45366c)) {
            return m27675c();
        }
        return null;
    }

    /* renamed from: b */
    public String m27676b() {
        if (IjkMediaMeta.IJKM_KEY_M3U8.equals(this.f45366c)) {
            return m27675c();
        }
        return null;
    }

    /* renamed from: c */
    public String m27675c() {
        return this.f45364a + "/" + this.f45365b;
    }

    /* renamed from: d */
    public String m27674d() {
        return this.f45365b;
    }
}
