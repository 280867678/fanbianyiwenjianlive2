package com.qq.ssw.v2.nidongde.lutube.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: LTHostsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.model.LTDomain */
/* loaded from: classes.dex */
public final class LTDomain {
    private final String mode;
    private final String url;

    public LTDomain(String str, String str2) {
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.url = str;
        this.mode = str2;
    }

    public static /* synthetic */ LTDomain copy$default(LTDomain lTDomain, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lTDomain.url;
        }
        if ((i & 2) != 0) {
            str2 = lTDomain.mode;
        }
        return lTDomain.copy(str, str2);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.mode;
    }

    public final LTDomain copy(String str, String str2) {
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new LTDomain(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTDomain)) {
            return false;
        }
        LTDomain lTDomain = (LTDomain) obj;
        return C5964j.m2157a(this.url, lTDomain.url) && C5964j.m2157a(this.mode, lTDomain.mode);
    }

    public final String getMode() {
        return this.mode;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int hashCode = this.url.hashCode() * 31;
        String str = this.mode;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LTDomain(url=");
        T.append(this.url);
        T.append(", mode=");
        T.append((Object) this.mode);
        T.append(')');
        return T.toString();
    }
}
