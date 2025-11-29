package com.qq.ssw.v2.nidongde.zyd.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: ZYDAddAgentRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDAddAgentRequest */
/* loaded from: classes.dex */
public final class ZYDAddAgentRequest extends ZYDBaseRequest {

    /* renamed from: ip */
    private final String f3094ip;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZYDAddAgentRequest(String str) {
        super(null, 1, null);
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
        this.f3094ip = str;
    }

    public static /* synthetic */ ZYDAddAgentRequest copy$default(ZYDAddAgentRequest zYDAddAgentRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDAddAgentRequest.f3094ip;
        }
        return zYDAddAgentRequest.copy(str);
    }

    public final String component1() {
        return this.f3094ip;
    }

    public final ZYDAddAgentRequest copy(String str) {
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
        return new ZYDAddAgentRequest(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDAddAgentRequest) && C5964j.m2157a(this.f3094ip, ((ZYDAddAgentRequest) obj).f3094ip);
    }

    public final String getIp() {
        return this.f3094ip;
    }

    public int hashCode() {
        return this.f3094ip.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("ZYDAddAgentRequest(ip="), this.f3094ip, ')');
    }
}
