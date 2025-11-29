package com.huawei.hms.aaid;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import com.huawei.hmf.tasks.AbstractC3210e;
import com.huawei.hmf.tasks.C3211f;
import com.huawei.hmf.tasks.C3215h;
import com.huawei.hms.aaid.p308b.AAIDResult;
import com.huawei.hms.aaid.p308b.TokenReq;
import com.huawei.hms.aaid.p308b.TokenResult;
import com.huawei.hms.aaid.p310d.ProxyCenter;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.C3262i;
import com.huawei.hms.p313c.Api;
import com.huawei.hms.p321f.AAIDCallable;
import com.huawei.hms.p321f.AaidUtils;
import com.huawei.hms.p321f.ErrorEnum;
import com.huawei.hms.p321f.GetTokenTask;
import com.huawei.hms.p321f.PushBiUtil;
import com.huawei.hms.p321f.PushClientBuilder;
import com.huawei.hms.p321f.PushPreferences;
import com.huawei.hms.p321f.SecretUtil;
import com.huawei.hms.p331i.JsonUtil;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.aaid.a */
/* loaded from: classes.dex */
public class HmsInstanceId {

    /* renamed from: a */
    public static final String f15345a = "a";

    /* renamed from: b */
    private static final byte[] f15346b = new byte[0];

    /* renamed from: c */
    private static final byte[] f15347c = new byte[0];

    /* renamed from: d */
    private Context f15348d;

    /* renamed from: e */
    private PushPreferences f15349e;

    /* renamed from: f */
    private HuaweiApi<Object> f15350f;

    private HmsInstanceId(Context context) {
        this.f15348d = null;
        this.f15349e = null;
        this.f15348d = context.getApplicationContext();
        this.f15349e = new PushPreferences(context, "aaid");
        Api aVar = new Api("HuaweiPush.API");
        if (context instanceof Activity) {
            this.f15350f = new HuaweiApi<>((Activity) context, (Api<Api.AbstractC3231a>) aVar, (Api.AbstractC3231a) null, (AbstractClientBuilder) new PushClientBuilder());
        } else {
            this.f15350f = new HuaweiApi<>(context, aVar, (Api.AbstractC3231a) null, new PushClientBuilder());
        }
        this.f15350f.m9192a(50002300);
    }

    /* renamed from: a */
    public static HmsInstanceId m9328a(Context context) {
        C3262i.m9093a(context);
        SecretUtil.m9001b(context);
        return new HmsInstanceId(context);
    }

    /* renamed from: a */
    public String m9329a() {
        return AaidUtils.m8980b(this.f15348d);
    }

    /* renamed from: b */
    public AbstractC3210e<AAIDResult> m9326b() {
        try {
            return C3215h.m9413a(new AAIDCallable(this.f15348d.getApplicationContext()));
        } catch (Exception unused) {
            C3211f fVar = new C3211f();
            fVar.m9418a((Exception) ErrorEnum.m9008a(ErrorEnum.ERROR_INTERNAL_ERROR));
            return fVar.m9420a();
        }
    }

    /* renamed from: a */
    public String m9327a(String str, String str2) throws ApiException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw ErrorEnum.m9008a(ErrorEnum.ERROR_MAIN_THREAD);
        } else if (ProxyCenter.m9307a().m9306b() != null) {
            ProxyCenter.m9307a().m9306b().m9303a(this.f15348d);
            HMSLog.m7977b(f15345a, "use proxy get token, please check HmsMessageService.onNewToken receive result.");
            return null;
        } else {
            String a = PushBiUtil.m8974a(this.f15348d, "push.gettoken");
            try {
                TokenReq a2 = AaidUtils.m8981a(str, str2, this.f15348d);
                a2.m9318c(m9329a());
                String str3 = f15345a;
                HMSLog.m7979a(str3, "getToken req :" + a2.toString());
                return ((TokenResult) C3215h.m9414a(this.f15350f.m9188a(new GetTokenTask("push.gettoken", JsonUtil.m8268a(a2), this.f15348d, a)))).m9313a();
            } catch (Exception e) {
                if (e.getCause() instanceof ApiException) {
                    ApiException aVar = (ApiException) e.getCause();
                    PushBiUtil.m8972a(this.f15348d, "push.gettoken", a, aVar.m9195a());
                    throw aVar;
                }
                PushBiUtil.m8971a(this.f15348d, "push.gettoken", a, ErrorEnum.ERROR_INTERNAL_ERROR);
                throw ErrorEnum.m9008a(ErrorEnum.ERROR_INTERNAL_ERROR);
            }
        }
    }
}
