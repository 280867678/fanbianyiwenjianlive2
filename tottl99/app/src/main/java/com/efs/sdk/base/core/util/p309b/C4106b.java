package com.efs.sdk.base.core.util.p309b;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p308a.AbstractC4100c;
import com.efs.sdk.base.http.HttpEnv;
import com.efs.sdk.base.http.HttpResponse;
import java.io.File;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.util.b.b */
/* loaded from: classes.dex */
public final class C4106b implements AbstractC4100c<HttpResponse> {

    /* renamed from: a */
    String f15290a;

    /* renamed from: b */
    Map<String, String> f15291b;

    /* renamed from: c */
    public byte[] f15292c;

    /* renamed from: d */
    public File f15293d;

    /* renamed from: e */
    public String f15294e;

    /* renamed from: f */
    public Map<String, String> f15295f;

    /* renamed from: g */
    public boolean f15296g = false;

    @Override // com.efs.sdk.base.core.util.p308a.AbstractC4100c
    /* renamed from: a */
    public final /* synthetic */ HttpResponse mo14515a() {
        String str = this.f15294e;
        str.hashCode();
        if (!str.equals("get")) {
            if (str.equals("post")) {
                byte[] bArr = this.f15292c;
                return (bArr == null || bArr.length <= 0) ? HttpEnv.getInstance().getHttpUtil().post(this.f15290a, this.f15291b, this.f15293d) : this.f15296g ? HttpEnv.getInstance().getHttpUtil().postAsFile(this.f15290a, this.f15291b, this.f15292c) : HttpEnv.getInstance().getHttpUtil().post(this.f15290a, this.f15291b, this.f15292c);
            }
            Log.m17860e("efs.util.http", "request not support method '" + this.f15294e + "'");
            return null;
        }
        return HttpEnv.getInstance().getHttpUtil().get(this.f15290a, this.f15291b);
    }
}
