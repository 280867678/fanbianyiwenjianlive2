package com.qq.ssw.v2.nidongde.zyd.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: ZYDLoginRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDLoginRequest */
/* loaded from: classes.dex */
public final class ZYDLoginRequest extends ZYDBaseRequest {
    private final String devices_uuid;

    /* renamed from: ip */
    private final String f3095ip;
    private final String signName;
    private final String type;

    public /* synthetic */ ZYDLoginRequest(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker fVar) {
        this(str, str2, (i & 4) != 0 ? "111" : str3, (i & 8) != 0 ? "android" : str4);
    }

    public static /* synthetic */ ZYDLoginRequest copy$default(ZYDLoginRequest zYDLoginRequest, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDLoginRequest.devices_uuid;
        }
        if ((i & 2) != 0) {
            str2 = zYDLoginRequest.f3095ip;
        }
        if ((i & 4) != 0) {
            str3 = zYDLoginRequest.signName;
        }
        if ((i & 8) != 0) {
            str4 = zYDLoginRequest.type;
        }
        return zYDLoginRequest.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.devices_uuid;
    }

    public final String component2() {
        return this.f3095ip;
    }

    public final String component3() {
        return this.signName;
    }

    public final String component4() {
        return this.type;
    }

    public final ZYDLoginRequest copy(String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "devices_uuid");
        C5964j.m2153e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
        C5964j.m2153e(str3, "signName");
        C5964j.m2153e(str4, "type");
        return new ZYDLoginRequest(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZYDLoginRequest)) {
            return false;
        }
        ZYDLoginRequest zYDLoginRequest = (ZYDLoginRequest) obj;
        return C5964j.m2157a(this.devices_uuid, zYDLoginRequest.devices_uuid) && C5964j.m2157a(this.f3095ip, zYDLoginRequest.f3095ip) && C5964j.m2157a(this.signName, zYDLoginRequest.signName) && C5964j.m2157a(this.type, zYDLoginRequest.type);
    }

    public final String getDevices_uuid() {
        return this.devices_uuid;
    }

    public final String getIp() {
        return this.f3095ip;
    }

    public final String getSignName() {
        return this.signName;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode() + outline.m3647S(this.signName, outline.m3647S(this.f3095ip, this.devices_uuid.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ZYDLoginRequest(devices_uuid=");
        T.append(this.devices_uuid);
        T.append(", ip=");
        T.append(this.f3095ip);
        T.append(", signName=");
        T.append(this.signName);
        T.append(", type=");
        return outline.m3654L(T, this.type, ')');
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZYDLoginRequest(String str, String str2, String str3, String str4) {
        super(null, 1, null);
        outline.m3608p0(str, "devices_uuid", str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, str3, "signName", str4, "type");
        this.devices_uuid = str;
        this.f3095ip = str2;
        this.signName = str3;
        this.type = str4;
    }
}
