package com.alipay.sdk.app;

/* renamed from: com.alipay.sdk.app.c */
/* loaded from: classes.dex */
public enum EnumC1656c {
    SUCCEEDED(OpenAuthTask.f11158a, "处理成功"),
    FAILED(OpenAuthTask.f11161d, "系统繁忙，请稍后再试"),
    CANCELED(6001, "用户取消"),
    NETWORK_ERROR(6002, "网络连接异常"),
    PARAMS_ERROR(OpenAuthTask.f11160c, "参数错误"),
    DOUBLE_REQUEST(5000, "重复请求"),
    PAY_WAITTING(8000, "支付结果确认中");
    

    /* renamed from: h */
    private int f11310h;

    /* renamed from: i */
    private String f11311i;

    EnumC1656c(int i, String str) {
        this.f11310h = i;
        this.f11311i = str;
    }

    /* renamed from: a */
    public void m32738a(int i) {
        this.f11310h = i;
    }

    /* renamed from: a */
    public int m32739a() {
        return this.f11310h;
    }

    /* renamed from: a */
    public void m32737a(String str) {
        this.f11311i = str;
    }

    /* renamed from: b */
    public String m32736b() {
        return this.f11311i;
    }

    /* renamed from: b */
    public static EnumC1656c m32735b(int i) {
        if (i == 4001) {
            return PARAMS_ERROR;
        }
        if (i == 5000) {
            return DOUBLE_REQUEST;
        }
        if (i == 8000) {
            return PAY_WAITTING;
        }
        if (i == 9000) {
            return SUCCEEDED;
        }
        switch (i) {
            case 6001:
                return CANCELED;
            case 6002:
                return NETWORK_ERROR;
            default:
                return FAILED;
        }
    }
}
