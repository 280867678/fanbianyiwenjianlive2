package com.amap.api.p213a.p214a;

import android.content.Context;
import java.util.Map;

/* renamed from: com.amap.api.a.a.ky */
/* loaded from: classes.dex */
public final class LocationRequest extends BinaryRequest {

    /* renamed from: f */
    Map<String, String> f10549f = null;

    /* renamed from: n */
    private String f10557n = "";

    /* renamed from: g */
    String f10550g = "";

    /* renamed from: h */
    byte[] f10551h = null;

    /* renamed from: i */
    byte[] f10552i = null;

    /* renamed from: j */
    boolean f10553j = false;

    /* renamed from: k */
    String f10554k = null;

    /* renamed from: l */
    Map<String, String> f10555l = null;

    /* renamed from: m */
    boolean f10556m = false;

    public LocationRequest(Context context, SDKInfo glVar) {
        super(context, glVar);
    }

    /* renamed from: a */
    public final void m14152a() {
        this.f10553j = true;
    }

    /* renamed from: a */
    public final void m14151a(String str) {
        this.f10554k = str;
    }

    /* renamed from: a */
    public final void m14150a(Map<String, String> map) {
        this.f10555l = map;
    }

    /* renamed from: b */
    public final void m14149b(String str) {
        this.f10550g = str;
    }

    /* renamed from: b */
    public final void m14148b(Map<String, String> map) {
        this.f10549f = map;
    }

    /* renamed from: b */
    public final void m14147b(byte[] bArr) {
        this.f10551h = bArr;
    }

    @Override // com.amap.api.p213a.p214a.BinaryRequest
    /* renamed from: d */
    public final byte[] mo14146d() {
        return this.f10551h;
    }

    @Override // com.amap.api.p213a.p214a.BinaryRequest
    /* renamed from: e */
    public final byte[] mo14145e() {
        return this.f10552i;
    }

    @Override // com.amap.api.p213a.p214a.BinaryRequest
    /* renamed from: g */
    public final boolean mo14144g() {
        return this.f10553j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public final String getIPDNSName() {
        return this.f10557n;
    }

    @Override // com.amap.api.p213a.p214a.BinaryRequest, com.amap.api.p213a.p214a.AbstractC2158ja
    public final Map<String, String> getParams() {
        return this.f10555l;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public final Map<String, String> getRequestHead() {
        return this.f10549f;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public final String getURL() {
        return this.f10550g;
    }

    @Override // com.amap.api.p213a.p214a.BinaryRequest
    /* renamed from: i */
    public final String mo14143i() {
        return this.f10554k;
    }

    @Override // com.amap.api.p213a.p214a.BinaryRequest
    /* renamed from: j */
    protected final boolean mo14142j() {
        return this.f10556m;
    }

    /* renamed from: k */
    public final void m14141k() {
        this.f10556m = true;
    }
}
