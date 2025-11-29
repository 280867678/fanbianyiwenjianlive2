package com.tencent.beacon.base.net.adapter;

import com.tencent.beacon.base.net.BResponse;
import com.tencent.beacon.base.net.p031a.Callback;
import com.tencent.beacon.base.net.p031a.HttpRequestEntity;
import com.tencent.beacon.base.net.p031a.JceRequestEntity;

/* renamed from: com.tencent.beacon.base.net.adapter.c */
/* loaded from: classes2.dex */
public abstract class NetAdapter {
    /* renamed from: a */
    public abstract void mo12827a(HttpRequestEntity fVar, Callback<BResponse> bVar);

    /* renamed from: a */
    public abstract void mo12826a(JceRequestEntity kVar, Callback<byte[]> bVar);
}
