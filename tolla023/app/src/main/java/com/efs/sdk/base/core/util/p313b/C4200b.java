package com.efs.sdk.base.core.util.p313b;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p312a.AbstractC4194c;
import com.efs.sdk.base.http.HttpEnv;
import com.efs.sdk.base.http.HttpResponse;
import java.io.File;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.util.b.b */
/* loaded from: classes.dex */
public final class C4200b implements AbstractC4194c<HttpResponse> {

    /* renamed from: a */
    String f15474a;

    /* renamed from: b */
    Map<String, String> f15475b;

    /* renamed from: c */
    public byte[] f15476c;

    /* renamed from: d */
    public File f15477d;

    /* renamed from: e */
    public String f15478e;

    /* renamed from: f */
    public Map<String, String> f15479f;

    /* renamed from: g */
    public boolean f15480g = false;

    @Override // com.efs.sdk.base.core.util.p312a.AbstractC4194c
    /* renamed from: a */
    public final /* synthetic */ HttpResponse mo13440a() {
        String str = this.f15478e;
        str.hashCode();
        if (!str.equals("get")) {
            if (str.equals("post")) {
                byte[] bArr = this.f15476c;
                return (bArr == null || bArr.length <= 0) ? HttpEnv.getInstance().getHttpUtil().post(this.f15474a, this.f15475b, this.f15477d) : this.f15480g ? HttpEnv.getInstance().getHttpUtil().postAsFile(this.f15474a, this.f15475b, this.f15476c) : HttpEnv.getInstance().getHttpUtil().post(this.f15474a, this.f15475b, this.f15476c);
            }
            Log.m13486e("efs.util.http", "request not support method '" + this.f15478e + "'");
            return null;
        }
        return HttpEnv.getInstance().getHttpUtil().get(this.f15474a, this.f15475b);
    }
}
