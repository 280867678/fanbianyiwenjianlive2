package com.huawei.hms.p304a;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.p304a.p305a.SystemManager;
import com.huawei.hms.p304a.p305a.SystemObserver;
import com.huawei.hms.p304a.p306b.BaseResolutionAdapter;
import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.p331i.C3419n;
import com.huawei.hms.p331i.JsonUtil;
import com.huawei.hms.support.api.PendingResultImpl;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.p337a.ApiClient;
import com.huawei.hms.support.api.p337a.PendingResult;
import com.huawei.hms.support.api.p337a.ResultCallback;
import com.huawei.hms.support.api.p337a.Status;
import com.huawei.hms.support.p343c.HiAnalyticsUtil;
import com.huawei.hms.support.p344d.HMSLog;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: com.huawei.hms.a.b */
/* loaded from: classes.dex */
public class BaseAdapter {

    /* renamed from: a */
    private WeakReference<ApiClient> f15310a;

    /* renamed from: b */
    private WeakReference<Activity> f15311b;

    /* renamed from: c */
    private AbstractC3220a f15312c;

    /* renamed from: d */
    private String f15313d;

    /* renamed from: e */
    private String f15314e;

    /* renamed from: f */
    private Parcelable f15315f;

    /* renamed from: g */
    private AbstractC3220a f15316g;

    /* renamed from: h */
    private String f15317h;

    /* renamed from: i */
    private Context f15318i;

    /* renamed from: j */
    private RequestHeader f15319j = new RequestHeader();

    /* renamed from: k */
    private ResponseHeader f15320k = new ResponseHeader();

    /* renamed from: l */
    private SystemObserver f15321l;

    /* compiled from: BaseAdapter.java */
    /* renamed from: com.huawei.hms.a.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC3220a {
        /* renamed from: a */
        void mo9126a(String str);

        /* renamed from: a */
        void mo9124a(String str, String str2, Parcelable parcelable);
    }

    public BaseAdapter(ApiClient bVar) {
        this.f15310a = new WeakReference<>(bVar);
    }

    public BaseAdapter(ApiClient bVar, Activity activity) {
        this.f15310a = new WeakReference<>(bVar);
        this.f15311b = new WeakReference<>(activity);
        this.f15318i = activity.getApplicationContext();
    }

    /* renamed from: a */
    public void m9382a(String str, String str2, Parcelable parcelable, AbstractC3220a aVar) {
        m9377b(str, str2, parcelable, aVar);
        WeakReference<ApiClient> weakReference = this.f15310a;
        if (weakReference == null) {
            HMSLog.m7975d("BaseAdapter", "client is null");
            m9366h();
            aVar.mo9126a(m9396a(-2));
            return;
        }
        ApiClient bVar = weakReference.get();
        this.f15312c = aVar;
        JsonUtil.m8266a(str, this.f15319j);
        CoreBaseRequest dVar = new CoreBaseRequest();
        dVar.m9334b(str2);
        dVar.m9335a(str);
        dVar.m9336a(parcelable);
        String b = this.f15319j.m9087b();
        if (TextUtils.isEmpty(b)) {
            HMSLog.m7975d("BaseAdapter", "get uri null");
            m9366h();
            aVar.mo9126a(m9396a(-5));
            return;
        }
        this.f15317h = this.f15319j.m9076g();
        if (TextUtils.isEmpty(this.f15317h)) {
            HMSLog.m7975d("BaseAdapter", "get transactionId null");
            m9366h();
            aVar.mo9126a(m9396a(-6));
            return;
        }
        HMSLog.m7977b("BaseAdapter", "in baseRequest + uri is :" + b + ", transactionId is : " + this.f15317h);
        m9394a(this.f15318i, this.f15319j);
        m9384a(bVar, b, dVar).mo8046a(new C3221b());
    }

    /* renamed from: a */
    private PendingResult<ResolveResult<CoreBaseResponse>> m9384a(ApiClient bVar, String str, CoreBaseRequest dVar) {
        return new C3222c(bVar, str, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BaseAdapter.java */
    /* renamed from: com.huawei.hms.a.b$c */
    /* loaded from: classes.dex */
    public static class C3222c extends PendingResultImpl<ResolveResult<CoreBaseResponse>, CoreBaseResponse> {
        public C3222c(ApiClient bVar, String str, IMessageEntity bVar2) {
            super(bVar, str, bVar2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public ResolveResult<CoreBaseResponse> mo8027a(CoreBaseResponse eVar) {
            ResolveResult<CoreBaseResponse> cVar = new ResolveResult<>(eVar);
            cVar.m8045a(Status.f16237a);
            return cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Activity m9397a() {
        if (this.f15311b == null) {
            HMSLog.m7977b("BaseAdapter", "activityWeakReference is " + this.f15311b);
            return null;
        }
        ApiClient bVar = this.f15310a.get();
        if (bVar == null) {
            HMSLog.m7977b("BaseAdapter", "tmpApi is " + bVar);
            return null;
        }
        HMSLog.m7977b("BaseAdapter", "activityWeakReference has " + this.f15311b.get());
        return C3419n.m8226a(this.f15311b.get(), bVar.mo8053b());
    }

    /* compiled from: BaseAdapter.java */
    /* renamed from: com.huawei.hms.a.b$b */
    /* loaded from: classes.dex */
    public class C3221b implements ResultCallback<ResolveResult<CoreBaseResponse>> {
        public C3221b() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo8044a(ResolveResult<CoreBaseResponse> cVar) {
            AbstractC3220a b = BaseAdapter.this.m9381b();
            if (b == null) {
                HMSLog.m7975d("BaseAdapter", "onResult baseCallBack null");
                BaseAdapter.this.m9366h();
            } else if (cVar == null) {
                HMSLog.m7975d("BaseAdapter", "result null");
                b.mo9126a(BaseAdapter.this.m9396a(-1));
                BaseAdapter.this.m9366h();
            } else {
                CoreBaseResponse a = cVar.m8025a();
                if (a == null) {
                    HMSLog.m7975d("BaseAdapter", "response null");
                    BaseAdapter.this.m9366h();
                    b.mo9126a(BaseAdapter.this.m9396a(-1));
                } else if (TextUtils.isEmpty(a.m9331c())) {
                    HMSLog.m7975d("BaseAdapter", "jsonHeader null");
                    BaseAdapter.this.m9366h();
                    b.mo9126a(BaseAdapter.this.m9396a(-1));
                } else {
                    JsonUtil.m8266a(a.m9331c(), BaseAdapter.this.f15320k);
                    BaseAdapter bVar = BaseAdapter.this;
                    bVar.m9393a(bVar.f15318i, BaseAdapter.this.f15320k);
                    if ("intent".equals(BaseAdapter.this.f15320k.m9054j())) {
                        Activity a2 = BaseAdapter.this.m9397a();
                        HMSLog.m7977b("BaseAdapter", "activity is " + a2);
                        if (a2 == null || a2.isFinishing()) {
                            HMSLog.m7975d("BaseAdapter", "activity null");
                            m9357a(b, a);
                            return;
                        }
                        PendingIntent b2 = a.m9332b();
                        if (b2 == null) {
                            Intent a3 = a.m9333a();
                            if (a3 == null) {
                                HMSLog.m7975d("BaseAdapter", "hasResolution is true but NO_SOLUTION");
                                BaseAdapter.this.m9366h();
                                b.mo9126a(BaseAdapter.this.m9396a(-4));
                            } else if (C3419n.m8215e(BaseAdapter.this.f15318i)) {
                                BaseAdapter.this.m9395a(a2, a3);
                            } else {
                                b.mo9126a(BaseAdapter.this.m9396a(-9));
                            }
                        } else if (C3419n.m8215e(BaseAdapter.this.f15318i)) {
                            BaseAdapter.this.m9395a(a2, b2);
                        } else {
                            b.mo9126a(BaseAdapter.this.m9396a(-9));
                        }
                    } else {
                        m9357a(b, a);
                    }
                }
            }
        }

        /* renamed from: a */
        private void m9357a(AbstractC3220a aVar, CoreBaseResponse eVar) {
            HMSLog.m7977b("BaseAdapter", "baseCallBack.onComplete");
            PendingIntent b = eVar.m9332b();
            if (b != null) {
                BaseAdapter.this.m9366h();
                aVar.mo9124a(eVar.m9331c(), eVar.m9330d(), b);
                return;
            }
            Intent a = eVar.m9333a();
            if (a != null) {
                BaseAdapter.this.m9366h();
                aVar.mo9124a(eVar.m9331c(), eVar.m9330d(), a);
                return;
            }
            BaseAdapter.this.m9366h();
            aVar.mo9124a(eVar.m9331c(), eVar.m9330d(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9395a(Activity activity, Parcelable parcelable) {
        HMSLog.m7977b("BaseAdapter", "startResolution");
        RequestHeader jVar = this.f15319j;
        if (jVar != null) {
            m9380b(this.f15318i, jVar);
        }
        if (this.f15321l == null) {
            m9365i();
        }
        SystemManager.m9402b().mo9398a(this.f15321l);
        Intent a = BridgeActivity.m9290a(activity, BaseResolutionAdapter.class.getName());
        Bundle bundle = new Bundle();
        bundle.putParcelable("resolution", parcelable);
        a.putExtras(bundle);
        a.putExtra("transaction_id", this.f15317h);
        activity.startActivity(a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public AbstractC3220a m9381b() {
        AbstractC3220a aVar = this.f15312c;
        if (aVar != null) {
            return aVar;
        }
        HMSLog.m7975d("BaseAdapter", "callback null");
        return null;
    }

    /* renamed from: a */
    private void m9394a(Context context, RequestHeader jVar) {
        Map<String, String> a = HiAnalyticsUtil.m7999a().m7996a(jVar);
        a.put("direction", "req");
        a.put("version", HiAnalyticsUtil.m7994a(String.valueOf(jVar.m9082d())));
        HiAnalyticsUtil.m7999a().m7993b(context, "HMS_SDK_BASE_CALL_AIDL", a);
    }

    /* renamed from: b */
    private void m9380b(Context context, RequestHeader jVar) {
        Map<String, String> a = HiAnalyticsUtil.m7999a().m7996a(jVar);
        a.put("direction", "req");
        a.put("version", HiAnalyticsUtil.m7994a(String.valueOf(jVar.m9082d())));
        HiAnalyticsUtil.m7999a().m7993b(context, "HMS_SDK_BASE_START_RESOLUTION", a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9393a(Context context, ResponseHeader lVar) {
        HiAnalyticsUtil.m7999a();
        Map<String, String> a = HiAnalyticsUtil.m7995a(lVar);
        a.put("direction", "rsp");
        a.put("version", HiAnalyticsUtil.m7994a(String.valueOf(this.f15319j.m9082d())));
        HiAnalyticsUtil.m7999a().m7993b(context, "HMS_SDK_BASE_CALL_AIDL", a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9392a(Context context, ResponseHeader lVar, long j) {
        HiAnalyticsUtil.m7999a();
        Map<String, String> a = HiAnalyticsUtil.m7995a(lVar);
        a.put("direction", "rsp");
        a.put("waitTime", String.valueOf(j));
        a.put("version", HiAnalyticsUtil.m7994a(String.valueOf(this.f15319j.m9082d())));
        HiAnalyticsUtil.m7999a().m7993b(context, "HMS_SDK_BASE_START_RESOLUTION", a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m9396a(int i) {
        this.f15320k.m9059f(this.f15319j.m9076g());
        this.f15320k.m9063d(this.f15319j.m9084c());
        this.f15320k.m9065c(this.f15319j.m9087b());
        this.f15320k.m9067b(this.f15319j.m9091a());
        this.f15320k.m9061e(this.f15319j.m9078f());
        this.f15320k.m9072a(1);
        this.f15320k.m9068b(i);
        this.f15320k.m9070a("Core error");
        return this.f15320k.m9053k();
    }

    /* renamed from: c */
    private String m9376c() {
        return this.f15313d;
    }

    /* renamed from: a */
    private void m9383a(String str) {
        this.f15313d = str;
    }

    /* renamed from: d */
    private String m9374d() {
        return this.f15314e;
    }

    /* renamed from: b */
    private void m9378b(String str) {
        this.f15314e = str;
    }

    /* renamed from: e */
    private Parcelable m9372e() {
        return this.f15315f;
    }

    /* renamed from: a */
    private void m9391a(Parcelable parcelable) {
        this.f15315f = parcelable;
    }

    /* renamed from: f */
    private AbstractC3220a m9370f() {
        return this.f15316g;
    }

    /* renamed from: a */
    private void m9390a(AbstractC3220a aVar) {
        this.f15316g = aVar;
    }

    /* renamed from: b */
    private void m9377b(String str, String str2, Parcelable parcelable, AbstractC3220a aVar) {
        m9383a(str);
        m9378b(str2);
        m9391a(parcelable);
        m9390a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m9368g() {
        this.f15320k = null;
        this.f15320k = new ResponseHeader();
        m9382a(m9376c(), m9374d(), m9372e(), m9370f());
        m9366h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m9366h() {
        m9383a((String) null);
        m9378b((String) null);
        m9391a((Parcelable) null);
        m9390a((AbstractC3220a) null);
    }

    /* renamed from: i */
    private void m9365i() {
        this.f15321l = new SystemObserver() { // from class: com.huawei.hms.a.b.1
            @Override // com.huawei.hms.p304a.p305a.SystemObserver
            /* renamed from: a */
            public boolean mo9364a(int i) {
                return false;
            }

            @Override // com.huawei.hms.p304a.p305a.SystemObserver
            /* renamed from: a */
            public boolean mo9363a(Intent intent, String str) {
                if (TextUtils.isEmpty(str)) {
                    HMSLog.m7975d("BaseAdapter", "onSolutionResult but id is null");
                    AbstractC3220a b = BaseAdapter.this.m9381b();
                    if (b == null) {
                        HMSLog.m7975d("BaseAdapter", "onSolutionResult baseCallBack null");
                        BaseAdapter.this.m9366h();
                        return true;
                    }
                    b.mo9126a(BaseAdapter.this.m9396a(-6));
                    BaseAdapter.this.m9366h();
                    return true;
                } else if (!str.equals(BaseAdapter.this.f15317h)) {
                    return false;
                } else {
                    HMSLog.m7977b("BaseAdapter", "onSolutionResult + id is :" + str);
                    AbstractC3220a b2 = BaseAdapter.this.m9381b();
                    if (b2 == null) {
                        HMSLog.m7975d("BaseAdapter", "onResult baseCallBack null");
                        BaseAdapter.this.m9366h();
                        return true;
                    }
                    long j = 0;
                    if (intent == null) {
                        HMSLog.m7975d("BaseAdapter", "onSolutionResult but data is null");
                        String a = BaseAdapter.this.m9396a(-7);
                        BaseAdapter bVar = BaseAdapter.this;
                        bVar.m9392a(bVar.f15318i, BaseAdapter.this.f15320k, 0L);
                        b2.mo9126a(a);
                        BaseAdapter.this.m9366h();
                        return true;
                    } else if (intent.getIntExtra("kit_update_result", 0) == 1) {
                        HMSLog.m7975d("BaseAdapter", "kit update success,replay request");
                        BaseAdapter.this.m9368g();
                        return true;
                    } else {
                        HMSLog.m7975d("BaseAdapter", "onComplete for on activity result");
                        String stringExtra = intent.getStringExtra("json_header");
                        String stringExtra2 = intent.getStringExtra("json_body");
                        Object a2 = JsonUtil.m8264a(stringExtra, "status_code");
                        Object a3 = JsonUtil.m8264a(stringExtra, "error_code");
                        if (intent.hasExtra("HMS_FOREGROUND_RES_UI")) {
                            Object a4 = JsonUtil.m8264a(intent.getStringExtra("HMS_FOREGROUND_RES_UI"), "uiDuration");
                            if (a4 instanceof Long) {
                                j = ((Long) a4).longValue();
                            }
                        }
                        if (!(a2 instanceof Integer) || !(a3 instanceof Integer)) {
                            BaseAdapter.this.m9396a(-8);
                            BaseAdapter bVar2 = BaseAdapter.this;
                            bVar2.m9392a(bVar2.f15318i, BaseAdapter.this.f15320k, j);
                        } else {
                            int intValue = ((Integer) a2).intValue();
                            BaseAdapter.this.m9396a(((Integer) a3).intValue());
                            BaseAdapter.this.f15320k.m9072a(intValue);
                            BaseAdapter bVar3 = BaseAdapter.this;
                            bVar3.m9392a(bVar3.f15318i, BaseAdapter.this.f15320k, j);
                        }
                        b2.mo9124a(stringExtra, stringExtra2, null);
                        return true;
                    }
                }
            }
        };
    }
}
