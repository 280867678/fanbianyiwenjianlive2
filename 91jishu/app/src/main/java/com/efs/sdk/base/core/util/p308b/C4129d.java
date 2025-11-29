package com.efs.sdk.base.core.util.p308b;

import com.efs.sdk.base.core.util.p307a.AbstractC4120b;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpEnv;
import com.efs.sdk.base.http.HttpResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.util.b.d */
/* loaded from: classes.dex */
public final class C4129d {

    /* renamed from: a */
    public C4127b f15309a;

    /* renamed from: b */
    private List<AbstractC4120b<HttpResponse>> f15310b;

    public C4129d(String str) {
        C4127b c4127b = new C4127b();
        this.f15309a = c4127b;
        c4127b.f15301a = str;
    }

    /* renamed from: a */
    public final C4128c m12527a() {
        C4128c c4128c = new C4128c(this.f15309a);
        List<AbstractC4120b<HttpResponse>> list = this.f15310b;
        if (list != null && list.size() > 0) {
            c4128c.m12548a(this.f15310b);
        }
        List<AbstractC4120b<HttpResponse>> httpListenerList = HttpEnv.getInstance().getHttpListenerList();
        if (httpListenerList != null && httpListenerList.size() > 0) {
            c4128c.m12548a(httpListenerList);
        }
        return c4128c;
    }

    /* renamed from: a */
    public final C4129d m12526a(AbsHttpListener absHttpListener) {
        if (this.f15310b == null) {
            this.f15310b = new ArrayList(5);
        }
        this.f15310b.add(absHttpListener);
        return this;
    }

    /* renamed from: a */
    public final C4129d m12525a(String str, String str2) {
        C4127b c4127b = this.f15309a;
        if (c4127b.f15306f == null) {
            c4127b.f15306f = new HashMap(5);
        }
        this.f15309a.f15306f.put(str, str2);
        return this;
    }

    /* renamed from: a */
    public final C4129d m12524a(Map<String, String> map) {
        this.f15309a.f15302b = map;
        return this;
    }
}
