package com.alipay.sdk.app;

/* renamed from: com.alipay.sdk.app.k */
/* loaded from: classes.dex */
public enum EnumC0993k {
    SUCCEEDED(OpenAuthTask.f253OK, "处理成功"),
    FAILED(4000, "系统繁忙，请稍后再试"),
    CANCELED(6001, "用户取消"),
    NETWORK_ERROR(6002, "网络连接异常"),
    PARAMS_ERROR(4001, "参数错误"),
    DOUBLE_REQUEST(5000, "重复请求"),
    PAY_WAITTING(8000, "支付结果确认中");
    

    /* renamed from: h */
    private int f320h;

    /* renamed from: i */
    private String f321i;

    EnumC0993k(int i, String str) {
        this.f320h = i;
        this.f321i = str;
    }

    /* renamed from: a */
    public void m2381a(int i) {
        this.f320h = i;
    }

    /* renamed from: a */
    public int m2382a() {
        return this.f320h;
    }

    /* renamed from: a */
    public void m2380a(String str) {
        this.f321i = str;
    }

    /* renamed from: b */
    public String m2379b() {
        return this.f321i;
    }

    /* renamed from: b */
    public static EnumC0993k m2378b(int i) {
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
        if (i == 6001) {
            return CANCELED;
        }
        if (i != 6002) {
            return FAILED;
        }
        return NETWORK_ERROR;
    }
}
