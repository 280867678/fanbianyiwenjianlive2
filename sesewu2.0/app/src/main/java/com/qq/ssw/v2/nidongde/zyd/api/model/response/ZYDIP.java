package com.qq.ssw.v2.nidongde.zyd.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: ZYDIP.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDIP */
/* loaded from: classes.dex */
public final class ZYDIP {

    /* renamed from: ip */
    private final String f3097ip;

    public ZYDIP(String str) {
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
        this.f3097ip = str;
    }

    public static /* synthetic */ ZYDIP copy$default(ZYDIP zydip, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zydip.f3097ip;
        }
        return zydip.copy(str);
    }

    public final String component1() {
        return this.f3097ip;
    }

    public final ZYDIP copy(String str) {
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
        return new ZYDIP(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDIP) && C5964j.m2157a(this.f3097ip, ((ZYDIP) obj).f3097ip);
    }

    public final String getIp() {
        return this.f3097ip;
    }

    public int hashCode() {
        return this.f3097ip.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("ZYDIP(ip="), this.f3097ip, ')');
    }
}
