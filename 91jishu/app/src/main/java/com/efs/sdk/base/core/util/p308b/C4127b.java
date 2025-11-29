package com.efs.sdk.base.core.util.p308b;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p307a.AbstractC4121c;
import com.efs.sdk.base.http.HttpEnv;
import com.efs.sdk.base.http.HttpResponse;
import java.io.File;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.util.b.b */
/* loaded from: classes.dex */
public final class C4127b implements AbstractC4121c<HttpResponse> {

    /* renamed from: a */
    String f15301a;

    /* renamed from: b */
    Map<String, String> f15302b;

    /* renamed from: c */
    public byte[] f15303c;

    /* renamed from: d */
    public File f15304d;

    /* renamed from: e */
    public String f15305e;

    /* renamed from: f */
    public Map<String, String> f15306f;

    /* renamed from: g */
    public boolean f15307g = false;

    @Override // com.efs.sdk.base.core.util.p307a.AbstractC4121c
    /* renamed from: a */
    public final /* synthetic */ HttpResponse mo12529a() {
        String str = this.f15305e;
        str.hashCode();
        if (!str.equals("get")) {
            if (str.equals("post")) {
                byte[] bArr = this.f15303c;
                return (bArr == null || bArr.length <= 0) ? HttpEnv.getInstance().getHttpUtil().post(this.f15301a, this.f15302b, this.f15304d) : this.f15307g ? HttpEnv.getInstance().getHttpUtil().postAsFile(this.f15301a, this.f15302b, this.f15303c) : HttpEnv.getInstance().getHttpUtil().post(this.f15301a, this.f15302b, this.f15303c);
            }
            Log.m12575e("efs.util.http", "request not support method '" + this.f15305e + "'");
            return null;
        }
        return HttpEnv.getInstance().getHttpUtil().get(this.f15301a, this.f15302b);
    }
}
