package com.huawei.hms.support.api;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.p304a.BaseAdapter;
import com.huawei.hms.p318e.p319a.AbstractMessageEntity;
import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.p331i.C3419n;
import com.huawei.hms.support.api.p337a.ApiClient;
import com.huawei.hms.support.api.p337a.InnerPendingResult;
import com.huawei.hms.support.api.p337a.Result;
import com.huawei.hms.support.api.p337a.ResultCallback;
import com.huawei.hms.support.api.p337a.Status;
import com.huawei.hms.support.api.p337a.SubAppInfo;
import com.huawei.hms.support.api.p341d.DatagramTransport;
import com.huawei.hms.support.p342b.GenericTypeReflector;
import com.huawei.hms.support.p343c.HiAnalyticsUtil;
import com.huawei.hms.support.p344d.HMSLog;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;

/* renamed from: com.huawei.hms.support.api.a */
/* loaded from: classes.dex */
public abstract class PendingResultImpl<R extends Result, T extends IMessageEntity> extends InnerPendingResult<R> {

    /* renamed from: b */
    private CountDownLatch f16227b;

    /* renamed from: d */
    private WeakReference<ApiClient> f16229d;

    /* renamed from: a */
    protected DatagramTransport f16226a = null;

    /* renamed from: c */
    private R f16228c = null;

    /* renamed from: e */
    private String f16230e = null;

    /* renamed from: f */
    private String f16231f = null;

    /* renamed from: g */
    private boolean f16232g = true;

    /* renamed from: a */
    public abstract R mo8027a(T t);

    /* renamed from: a */
    protected boolean mo8029a(ApiClient bVar) {
        return true;
    }

    public PendingResultImpl(ApiClient bVar, String str, IMessageEntity bVar2) {
        m8059a(bVar, str, bVar2, m8064a(), 0);
    }

    public PendingResultImpl(ApiClient bVar, String str, IMessageEntity bVar2, Class<T> cls) {
        m8059a(bVar, str, bVar2, cls, 0);
    }

    /* renamed from: a */
    private void m8059a(ApiClient bVar, String str, IMessageEntity bVar2, Class<T> cls, int i) {
        HMSLog.m7977b("PendingResultImpl", "init uri:" + str);
        this.f16230e = str;
        if (bVar == null) {
            HMSLog.m7975d("PendingResultImpl", "client is null");
            return;
        }
        this.f16229d = new WeakReference<>(bVar);
        this.f16227b = new CountDownLatch(1);
        try {
            this.f16226a = (DatagramTransport) Class.forName(bVar.mo8049f()).getConstructor(String.class, IMessageEntity.class, Class.class, Integer.TYPE).newInstance(str, bVar2, cls, Integer.valueOf(i));
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            HMSLog.m7975d("PendingResultImpl", "gen transport error:" + e.getMessage());
            throw new IllegalStateException("Instancing transport exception, " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    protected Class<T> m8064a() {
        Type type;
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass == null || (type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[1]) == null) {
            return null;
        }
        return (Class) type;
    }

    @Override // com.huawei.hms.support.api.p337a.PendingResult
    /* renamed from: a */
    public void mo8046a(ResultCallback<R> gVar) {
        this.f16232g = !(gVar instanceof BaseAdapter.C3221b);
        m8060a(Looper.getMainLooper(), gVar);
    }

    /* renamed from: a */
    public final void m8060a(Looper looper, final ResultCallback<R> gVar) {
        HMSLog.m7977b("PendingResultImpl", "setResultCallback");
        if (looper == null) {
            looper = Looper.myLooper();
        }
        final HandlerC3437a aVar = new HandlerC3437a(looper);
        WeakReference<ApiClient> weakReference = this.f16229d;
        if (weakReference == null) {
            HMSLog.m7975d("PendingResultImpl", "api is null");
            m8061a(907135003, (IMessageEntity) null);
            return;
        }
        ApiClient bVar = weakReference.get();
        if (!mo8029a(bVar)) {
            HMSLog.m7975d("PendingResultImpl", "client is invalid");
            m8061a(907135003, (IMessageEntity) null);
            aVar.m8056a(gVar, this.f16228c);
            return;
        }
        if (this.f16232g) {
            m8062a(0, 1);
        }
        this.f16226a.mo8018b(bVar, new DatagramTransport.AbstractC3442a() { // from class: com.huawei.hms.support.api.a.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.huawei.hms.support.api.p341d.DatagramTransport.AbstractC3442a
            /* renamed from: a */
            public void mo8017a(int i, IMessageEntity bVar2) {
                PendingResultImpl.this.m8061a(i, bVar2);
                aVar.m8056a(gVar, PendingResultImpl.this.f16228c);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m8061a(int i, IMessageEntity bVar) {
        Status b;
        HMSLog.m7977b("PendingResultImpl", "setResult:" + i);
        Status a = bVar instanceof AbstractMessageEntity ? ((AbstractMessageEntity) bVar).m9042a() : null;
        if (i == 0) {
            this.f16228c = mo8027a((PendingResultImpl<R, T>) bVar);
        } else {
            this.f16228c = m8063a(i);
        }
        if (this.f16232g) {
            m8062a(i, 2);
        }
        R r = this.f16228c;
        if (r != null && (b = r.mo8041b()) != null && a != null) {
            int a2 = b.m8043a();
            String c = b.m8040c();
            int a3 = a.m8043a();
            String c2 = a.m8040c();
            if (a2 != a3) {
                HMSLog.m7975d("PendingResultImpl", "rstStatus code (" + a2 + ") is not equal commonStatus code (" + a3 + ")");
                HMSLog.m7975d("PendingResultImpl", "rstStatus msg (" + c + ") is not equal commonStatus msg (" + c2 + ")");
            } else if (TextUtils.isEmpty(c) && !TextUtils.isEmpty(c2)) {
                HMSLog.m7977b("PendingResultImpl", "rstStatus msg (" + c + ") is not equal commonStatus msg (" + c2 + ")");
                this.f16228c.m8045a(new Status(a2, c2, b.m8039d()));
            }
        }
    }

    /* renamed from: a */
    protected R m8063a(int i) {
        Type genericSuperclass = getClass().getGenericSuperclass();
        Type type = genericSuperclass != null ? ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0] : null;
        Class<?> a = type != null ? GenericTypeReflector.m8004a(type) : null;
        if (a != null) {
            try {
                this.f16228c = (R) ((Result) a.newInstance());
                this.f16228c.m8045a(new Status(i));
            } catch (Exception e) {
                HMSLog.m7975d("PendingResultImpl", "on Error:" + e.getMessage());
                return null;
            }
        }
        return this.f16228c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: PendingResultImpl.java */
    /* renamed from: com.huawei.hms.support.api.a$a */
    /* loaded from: classes.dex */
    public static class HandlerC3437a<R extends Result> extends Handler {
        public HandlerC3437a() {
            this(Looper.getMainLooper());
        }

        /* renamed from: a */
        public void m8056a(ResultCallback<? super R> gVar, R r) {
            sendMessage(obtainMessage(1, new Pair(gVar, r)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                Pair pair = (Pair) message.obj;
                m8055b((ResultCallback) pair.first, (Result) pair.second);
            }
        }

        public HandlerC3437a(Looper looper) {
            super(looper);
        }

        /* renamed from: b */
        protected void m8055b(ResultCallback<? super R> gVar, R r) {
            gVar.mo8044a(r);
        }
    }

    /* renamed from: a */
    private void m8062a(int i, int i2) {
        SubAppInfo g;
        HMSLog.m7977b("PendingResultImpl", "biReportEvent ====== ");
        ApiClient bVar = this.f16229d.get();
        if (bVar != null && this.f16230e != null && !HiAnalyticsUtil.m7999a().m7998a(bVar.mo8053b())) {
            HashMap hashMap = new HashMap();
            hashMap.put("package", bVar.mo8052c());
            hashMap.put("baseVersion", "5.0.0.301");
            if (i2 == 1) {
                hashMap.put("direction", "req");
            } else {
                hashMap.put("direction", "rsp");
                hashMap.put("result", String.valueOf(i));
                R r = this.f16228c;
                if (!(r == null || r.mo8041b() == null)) {
                    hashMap.put("statusCode", String.valueOf(this.f16228c.mo8041b().m8043a()));
                }
            }
            hashMap.put("version", "0");
            String a = C3419n.m8225a(bVar.mo8053b());
            if (TextUtils.isEmpty(a) && (g = bVar.mo8048g()) != null) {
                a = g.m8035a();
            }
            hashMap.put("appid", a);
            if (TextUtils.isEmpty(this.f16231f)) {
                this.f16231f = TransactionIdCreater.m9043a(a, this.f16230e);
                hashMap.put("transId", this.f16231f);
            } else {
                hashMap.put("transId", this.f16231f);
                this.f16231f = null;
            }
            String[] split = this.f16230e.split("\\.");
            if (split.length >= 2) {
                hashMap.put("service", split[0]);
                hashMap.put("apiName", split[1]);
            }
            hashMap.put("callTime", String.valueOf(System.currentTimeMillis()));
            HiAnalyticsUtil.m7999a().m7997a(bVar.mo8053b(), "HMS_SDK_BASE_CALL_AIDL", hashMap);
        }
    }
}
