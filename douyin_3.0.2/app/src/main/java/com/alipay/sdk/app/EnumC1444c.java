package com.alipay.sdk.app;

/* renamed from: com.alipay.sdk.app.c */
/* loaded from: classes.dex */
public enum EnumC1444c {
    SUCCEEDED(OpenAuthTask.f9628a, "处理成功"),
    FAILED(OpenAuthTask.f9631d, "系统繁忙，请稍后再试"),
    CANCELED(6001, "用户取消"),
    NETWORK_ERROR(6002, "网络连接异常"),
    PARAMS_ERROR(OpenAuthTask.f9630c, "参数错误"),
    DOUBLE_REQUEST(5000, "重复请求"),
    PAY_WAITTING(8000, "支付结果确认中");
    

    /* renamed from: h */
    private int f9780h;

    /* renamed from: i */
    private String f9781i;

    EnumC1444c(int i, String str) {
        this.f9780h = i;
        this.f9781i = str;
    }

    /* renamed from: a */
    public void m28894a(int i) {
        this.f9780h = i;
    }

    /* renamed from: a */
    public int m28895a() {
        return this.f9780h;
    }

    /* renamed from: a */
    public void m28893a(String str) {
        this.f9781i = str;
    }

    /* renamed from: b */
    public String m28892b() {
        return this.f9781i;
    }

    /* renamed from: b */
    public static EnumC1444c m28891b(int i) {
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
