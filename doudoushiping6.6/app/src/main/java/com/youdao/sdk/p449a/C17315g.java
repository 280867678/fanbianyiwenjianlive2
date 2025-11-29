package com.youdao.sdk.p449a;

import android.content.Context;
import com.youdao.sdk.app.other.AbstractC17353t;
import com.youdao.sdk.app.other.C17339h;
import com.youdao.sdk.app.other.C17355v;
import java.util.Map;

/* renamed from: com.youdao.sdk.a.g */
/* loaded from: classes5.dex */
public class C17315g extends AbstractC17353t {
    public C17315g(Context context) {
        super(context);
    }

    /* renamed from: t */
    public C17315g mo18638g(String str) {
        this.f55157c = str;
        return this;
    }

    @Override // com.youdao.sdk.app.other.AbstractC17353t
    /* renamed from: a */
    public Map<String, String> mo18650a() {
        m18636i(this.f55157c);
        m18634k(this.f55158d);
        C17339h a = C17339h.m18691a(this.f55156b);
        mo18635j(a.m18673o());
        mo18702a(a.m18672p());
        m18699a(a.m18676l(), a.m18675m(), a.m18674n());
        m18696c(a.m18679i());
        m18695d(a.m18678j());
        m18633l(C17355v.m18622c());
        m18632m(a.m18692a());
        m18649a(a.m18684e());
        String f = a.m18682f();
        m18631n(f);
        m18630o(f);
        m18627r(a.m18688c());
        m18629p(a.m18681g());
        m18628q(a.m18680h());
        m18646a(a.m18690b());
        m18648a(a.m18686d());
        m18698b(a.m18671q());
        m18626s(a.m18670r());
        m18794e();
        m18644b();
        m18792u(a.m18677k());
        return this.f55119a;
    }

    /* renamed from: e */
    protected void m18794e() {
        m18701a("osType", "Android");
    }

    /* renamed from: u */
    protected void m18792u(String str) {
        m18701a("screen", str);
    }

    @Override // com.youdao.sdk.app.other.AbstractC17353t
    /* renamed from: j */
    protected void mo18635j(String str) {
        m18701a("sdkversion", str);
    }

    @Override // com.youdao.sdk.app.other.AbstractC17338g
    /* renamed from: a */
    protected void mo18702a(String str) {
        m18701a("version", str);
    }
}
