package com.efs.sdk.base.core.util.p313b;

import com.efs.sdk.base.core.util.p312a.AbstractC4193b;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpEnv;
import com.efs.sdk.base.http.HttpResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.util.b.d */
/* loaded from: classes.dex */
public final class C4202d {

    /* renamed from: a */
    public C4200b f15482a;

    /* renamed from: b */
    private List<AbstractC4193b<HttpResponse>> f15483b;

    public C4202d(String str) {
        C4200b c4200b = new C4200b();
        this.f15482a = c4200b;
        c4200b.f15474a = str;
    }

    /* renamed from: a */
    public final C4201c m13438a() {
        C4201c c4201c = new C4201c(this.f15482a);
        List<AbstractC4193b<HttpResponse>> list = this.f15483b;
        if (list != null && list.size() > 0) {
            c4201c.m13459a(this.f15483b);
        }
        List<AbstractC4193b<HttpResponse>> httpListenerList = HttpEnv.getInstance().getHttpListenerList();
        if (httpListenerList != null && httpListenerList.size() > 0) {
            c4201c.m13459a(httpListenerList);
        }
        return c4201c;
    }

    /* renamed from: a */
    public final C4202d m13437a(AbsHttpListener absHttpListener) {
        if (this.f15483b == null) {
            this.f15483b = new ArrayList(5);
        }
        this.f15483b.add(absHttpListener);
        return this;
    }

    /* renamed from: a */
    public final C4202d m13436a(String str, String str2) {
        C4200b c4200b = this.f15482a;
        if (c4200b.f15479f == null) {
            c4200b.f15479f = new HashMap(5);
        }
        this.f15482a.f15479f.put(str, str2);
        return this;
    }

    /* renamed from: a */
    public final C4202d m13435a(Map<String, String> map) {
        this.f15482a.f15475b = map;
        return this;
    }
}
