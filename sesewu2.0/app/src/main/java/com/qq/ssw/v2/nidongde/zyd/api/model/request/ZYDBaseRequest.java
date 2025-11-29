package com.qq.ssw.v2.nidongde.zyd.api.model.request;

import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: ZYDBaseRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDBaseRequest */
/* loaded from: classes.dex */
public class ZYDBaseRequest {
    private final String time;

    public ZYDBaseRequest() {
        this(null, 1, null);
    }

    public ZYDBaseRequest(String str) {
        C5964j.m2153e(str, "time");
        this.time = str;
    }

    public final String getTime() {
        return this.time;
    }

    public /* synthetic */ ZYDBaseRequest(String str, int i, DefaultConstructorMarker fVar) {
        this((i & 1) != 0 ? String.valueOf(System.currentTimeMillis() / ((long) IjkMediaCodecInfo.RANK_MAX)) : str);
    }
}
