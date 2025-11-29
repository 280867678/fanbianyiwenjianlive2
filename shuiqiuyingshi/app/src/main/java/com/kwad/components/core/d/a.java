package com.kwad.components.core.d;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.components.offline.api.IOfflineCompo;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.components.d;
import com.kwad.sdk.components.f;
import com.kwad.sdk.core.a.h;
import com.kwad.sdk.core.d.b;
import com.kwad.sdk.utils.as;
import com.kwad.sdk.utils.at;
import com.kwad.sdk.utils.av;
import com.yxcorp.kuaishou.addfp.KWEGIDDFP;
import com.yxcorp.kuaishou.addfp.ResponseDfpCallback;

/* loaded from: classes6.dex */
public class a extends d implements f {

    /* renamed from: a  reason: collision with root package name */
    private Context f2555a;

    /* renamed from: b  reason: collision with root package name */
    private String f2556b;
    private long c;
    private String d;

    private void a(Context context) {
        b.c("EncryptComponentsImpl", "初次获取Gid: initGId");
        KWEGIDDFP.instance().getEGidByCallback(context, false, new ResponseDfpCallback() { // from class: com.kwad.components.core.d.a.1
            @Override // com.yxcorp.kuaishou.addfp.ResponseDfpCallback
            public final void onFailed(int i, String str) {
                b.e("EncryptComponentsImpl", "初次获取Gid: initGId onFailed errorCode:" + i + "errorMessage :" + str);
            }

            @Override // com.yxcorp.kuaishou.addfp.ResponseDfpCallback
            public final void onSuccess(String str, String str2) {
                b.a("SDKPrivateSafetyData", "deviceInfo：" + str2);
                a.this.b(str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        if (this.f2555a == null || at.a(str) || at.a(f(), str)) {
            return;
        }
        this.d = str;
        as.j(this.f2555a, str);
    }

    private void c() {
        String c = as.c(this.f2555a);
        String e = av.e();
        if (TextUtils.isEmpty(c)) {
            as.e(this.f2555a, e);
        } else if (TextUtils.equals(c, e)) {
        } else {
            this.f2556b = "";
            this.c = 0L;
            this.d = "";
            as.d(this.f2555a, "");
            as.a(this.f2555a, this.c);
            as.j(this.f2555a, this.d);
            as.e(this.f2555a, e);
        }
    }

    private String d() {
        if (TextUtils.isEmpty(this.f2556b)) {
            this.f2556b = as.a(this.f2555a);
        }
        return this.f2556b;
    }

    private long e() {
        if (this.c == 0) {
            this.c = as.b(this.f2555a);
        }
        return this.c;
    }

    private String f() {
        if (TextUtils.isEmpty(this.d)) {
            this.d = as.d(this.f2555a);
        }
        return this.d;
    }

    @Override // com.kwad.sdk.components.f
    public final String a() {
        return (com.kwad.sdk.core.config.d.D() || System.currentTimeMillis() >= e() || TextUtils.isEmpty(d())) ? f() : "";
    }

    @Override // com.kwad.sdk.components.f
    public final void a(long j) {
        if (this.f2555a == null || j <= 0 || j == e()) {
            return;
        }
        this.c = j;
        as.a(this.f2555a, j);
    }

    @Override // com.kwad.sdk.components.f
    public final void a(String str) {
        if (this.f2555a == null || at.a(str) || at.a(d(), str)) {
            return;
        }
        try {
            this.f2556b = str;
            as.d(this.f2555a, str);
            KWEGIDDFP.instance().setEgid(this.f2555a, str);
        } catch (Throwable th) {
            b.e("EncryptComponentsImpl", "setEGid error : " + th);
        }
    }

    @Override // com.kwad.sdk.components.f
    public final h b() {
        return new com.kwad.sdk.core.a.a();
    }

    @Override // com.kwad.sdk.components.a
    public Class getComponentsType() {
        return f.class;
    }

    @Override // com.kwad.sdk.components.a
    public void init(Context context, SdkConfig sdkConfig) {
        try {
            this.f2555a = context;
            c();
            a(context);
        } catch (Throwable th) {
            b.e("EncryptComponentsImpl", "initGId error : " + th);
        }
    }

    @Override // com.kwad.sdk.components.d, com.kwad.sdk.components.a
    public int priority() {
        return IOfflineCompo.Priority.HIGHEST;
    }
}
