package com.youdao.sdk.app.other;

import com.youdao.sdk.p449a.AsyncTaskC17311d;
import com.youdao.sdk.p449a.C17310c;
import com.youdao.sdk.p449a.C17314f;
import com.youdao.sdk.p449a.C17316h;

/* renamed from: com.youdao.sdk.app.other.n */
/* loaded from: classes5.dex */
public final class C17346n implements AsyncTaskC17311d.AbstractC17312a {
    @Override // com.youdao.sdk.p449a.AsyncTaskC17311d.AbstractC17312a
    /* renamed from: a */
    public void mo18664a(String str, C17310c cVar) {
        if (cVar == null || cVar.m18813b() != 200) {
            C17316h.m18787c("Failed to hit tracking endpoint: " + str);
        } else if (C17314f.m18795c(cVar) != null) {
            C17316h.m18787c("Successfully hit tracking endpoint: " + str);
        } else {
            C17316h.m18787c("Failed to hit tracking endpoint: " + str);
        }
    }
}
