package com.youdao.sdk.app.other;

import android.content.Context;
import com.youdao.sdk.p449a.AsyncTaskC17311d;
import com.youdao.sdk.p449a.C17313e;
import com.youdao.sdk.p449a.C17316h;
import com.youdao.sdk.p449a.p450a.C17307a;
import java.util.Map;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpUriRequest;

/* renamed from: com.youdao.sdk.app.other.m */
/* loaded from: classes5.dex */
public final class RunnableC17345m implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f55142a;

    /* renamed from: b */
    final /* synthetic */ Context f55143b;

    /* renamed from: c */
    final /* synthetic */ Map f55144c;

    /* renamed from: d */
    final /* synthetic */ AsyncTaskC17311d.AbstractC17312a f55145d;

    public RunnableC17345m(String str, Context context, Map map, AsyncTaskC17311d.AbstractC17312a aVar) {
        this.f55142a = str;
        this.f55143b = context;
        this.f55144c = map;
        this.f55145d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            HttpUriRequest b = C17313e.m18800b(this.f55142a, this.f55143b);
            b.setEntity(new UrlEncodedFormEntity(C17350q.m18660a(this.f55144c)));
            C17307a.m18821a(new AsyncTaskC17311d(this.f55145d), b);
        } catch (Exception unused) {
            C17316h.m18787c("Failed to hit tracking endpoint: " + this.f55142a);
        }
    }
}
