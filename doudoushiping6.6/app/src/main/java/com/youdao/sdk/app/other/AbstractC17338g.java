package com.youdao.sdk.app.other;

import com.alipay.sdk.p086g.C2773a;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.youdao.sdk.app.other.g */
/* loaded from: classes5.dex */
public abstract class AbstractC17338g {

    /* renamed from: a */
    protected Map<String, String> f55119a = new HashMap();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m18701a(String str, String str2) {
        if (str2 != null && !C17358y.m18618a(str2)) {
            this.f55119a.put(str, str2);
        }
    }

    /* renamed from: a */
    protected void mo18702a(String str) {
        m18701a("version", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m18698b(String str) {
        m18701a(C2773a.f5673k, str);
    }

    /* renamed from: a */
    protected void m18700a(boolean z) {
        m18701a("android_perms_ext_storage", z ? "1" : "0");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m18699a(String... strArr) {
        StringBuilder sb = new StringBuilder();
        if (strArr != null && strArr.length >= 1) {
            for (int i = 0; i < strArr.length - 1; i++) {
                sb.append(strArr[i]);
                sb.append(C16737c.f52602r);
            }
            sb.append(strArr[strArr.length - 1]);
            m18701a("dn", sb.toString());
        }
    }

    /* renamed from: b */
    protected void m18697b(boolean z) {
        if (z) {
            m18701a("dnt", "1");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void m18696c(String str) {
        m18701a("udid", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void m18695d(String str) {
        m18701a("auid", str);
    }

    /* renamed from: e */
    protected void m18694e(String str) {
        m18701a("osvs", str);
    }

    /* renamed from: f */
    protected void m18693f(String str) {
        m18701a("osv", str);
    }
}
