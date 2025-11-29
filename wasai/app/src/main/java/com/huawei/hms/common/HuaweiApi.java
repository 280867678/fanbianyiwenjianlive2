package com.huawei.hms.common;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.hmf.tasks.AbstractC3210e;
import com.huawei.hmf.tasks.C3211f;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.common.internal.ClientSettings;
import com.huawei.hms.common.internal.ConnectionManagerKey;
import com.huawei.hms.common.internal.HuaweiApiManager;
import com.huawei.hms.common.internal.TaskApiCall;
import com.huawei.hms.p313c.Api;
import com.huawei.hms.p313c.Api.AbstractC3231a;
import com.huawei.hms.p331i.C3419n;
import com.huawei.hms.p331i.Checker;
import com.huawei.hms.p331i.HMSBIInitializer;
import com.huawei.hms.support.api.p337a.Status;
import com.huawei.hms.support.api.p337a.SubAppInfo;
import com.huawei.hms.support.p343c.HiAnalyticsInnerClient;
import com.huawei.hms.support.p344d.HMSLog;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* renamed from: com.huawei.hms.common.b */
/* loaded from: classes.dex */
public class HuaweiApi<TOption extends Api.AbstractC3231a> {

    /* renamed from: a */
    private HuaweiApiManager f15465a;

    /* renamed from: b */
    private Context f15466b;

    /* renamed from: c */
    private ConnectionManagerKey<TOption> f15467c;

    /* renamed from: d */
    private TOption f15468d;

    /* renamed from: e */
    private AbstractClientBuilder<?, TOption> f15469e;

    /* renamed from: f */
    private String f15470f;

    /* renamed from: g */
    private String f15471g;

    /* renamed from: h */
    private String f15472h;

    /* renamed from: i */
    private SubAppInfo f15473i;

    /* renamed from: j */
    private WeakReference<Activity> f15474j;

    /* renamed from: k */
    private int f15475k;

    /* renamed from: l */
    private int f15476l = 1;

    /* renamed from: m */
    private boolean f15477m = false;

    public HuaweiApi(Activity activity, Api<TOption> aVar, TOption toption, AbstractClientBuilder aVar2) {
        Checker.m8318a(activity, "Null activity is not permitted.");
        this.f15474j = new WeakReference<>(activity);
        m9190a(activity, aVar, toption, aVar2, 0, null);
    }

    public HuaweiApi(Context context, Api<TOption> aVar, TOption toption, AbstractClientBuilder aVar2) {
        Checker.m8318a(context, "Null context is not permitted.");
        m9190a(context, aVar, toption, aVar2, 0, null);
    }

    /* renamed from: a */
    private void m9190a(Context context, Api<TOption> aVar, TOption toption, AbstractClientBuilder aVar2, int i, String str) {
        this.f15466b = context.getApplicationContext();
        this.f15465a = HuaweiApiManager.m9121a(this.f15466b);
        this.f15467c = ConnectionManagerKey.m9129a(context, aVar, toption, str);
        this.f15468d = toption;
        this.f15469e = aVar2;
        this.f15470f = C3419n.m8225a(context);
        this.f15471g = this.f15470f;
        this.f15472h = C3419n.m8217c(context);
        this.f15473i = new SubAppInfo("");
        this.f15475k = i;
        if (!TextUtils.isEmpty(str)) {
            if (str.equals(this.f15470f)) {
                HMSLog.m7975d("HuaweiApi", "subAppId is host appid");
            } else {
                HMSLog.m7977b("HuaweiApi", "subAppId is " + str);
                this.f15473i = new SubAppInfo(str);
            }
        }
        m9191a(context);
    }

    /* renamed from: a */
    private void m9191a(Context context) {
        HMSBIInitializer.m8288a(context).m8289a();
    }

    /* renamed from: a */
    public <TResult, TClient extends AnyClient> AbstractC3210e<TResult> m9188a(TaskApiCall<TClient, TResult> mVar) {
        this.f15477m = true;
        if (mVar == null) {
            HMSLog.m7975d("HuaweiApi", "in doWrite:taskApiCall is null");
            C3211f fVar = new C3211f();
            fVar.m9418a((Exception) new ApiException(Status.f16238b));
            return fVar.m9420a();
        }
        HiAnalyticsInnerClient.m7980a(this.f15466b, mVar.m9051b(), TextUtils.isEmpty(this.f15473i.m8035a()) ? this.f15471g : this.f15473i.m8035a(), mVar.m9049c(), String.valueOf(m9180h()));
        return m9186b(mVar);
    }

    /* renamed from: a */
    public int m9193a() {
        return this.f15476l;
    }

    /* renamed from: b */
    public ConnectionManagerKey<TOption> m9187b() {
        return this.f15467c;
    }

    /* renamed from: b */
    private <TResult, TClient extends AnyClient> AbstractC3210e<TResult> m9186b(TaskApiCall<TClient, TResult> mVar) {
        C3211f<TResult> fVar;
        if (mVar.m9052a() == null) {
            fVar = new C3211f<>();
        } else {
            fVar = new C3211f<>(mVar.m9052a());
        }
        this.f15465a.m9120a(this, mVar, fVar);
        return fVar.m9420a();
    }

    /* renamed from: a */
    public AnyClient m9189a(Looper looper, HuaweiApiManager.C3256a aVar) {
        return this.f15469e.mo8987a(this.f15466b, m9185c(), aVar, aVar);
    }

    /* renamed from: c */
    protected ClientSettings m9185c() {
        ClientSettings dVar = new ClientSettings(this.f15466b.getPackageName(), this.f15466b.getClass().getName(), m9184d(), this.f15470f, null, this.f15473i);
        dVar.m9136a(this.f15472h);
        WeakReference<Activity> weakReference = this.f15474j;
        if (weakReference != null) {
            dVar.m9138a(weakReference.get());
        }
        return dVar;
    }

    /* renamed from: d */
    protected List<Object> m9184d() {
        return Collections.emptyList();
    }

    /* renamed from: e */
    public String m9183e() {
        return this.f15471g;
    }

    /* renamed from: f */
    public String m9182f() {
        return this.f15473i.m8035a();
    }

    /* renamed from: g */
    public Context m9181g() {
        return this.f15466b;
    }

    /* renamed from: h */
    public int m9180h() {
        return this.f15475k;
    }

    /* renamed from: a */
    public void m9192a(int i) {
        this.f15475k = i;
    }
}
