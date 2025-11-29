package com.alipay.sdk.app;

/* renamed from: com.alipay.sdk.app.k */
/* loaded from: classes2.dex */
public enum EnumC2744k {
    SUCCEEDED(OpenAuthTask.f5399a, "处理成功"),
    FAILED(OpenAuthTask.f5402d, "系统繁忙，请稍后再试"),
    CANCELED(6001, "用户取消"),
    NETWORK_ERROR(6002, "网络连接异常"),
    PARAMS_ERROR(OpenAuthTask.f5401c, "参数错误"),
    DOUBLE_REQUEST(5000, "重复请求"),
    PAY_WAITTING(8000, "支付结果确认中");
    

    /* renamed from: h */
    private int f5556h;

    /* renamed from: i */
    private String f5557i;

    EnumC2744k(int i, String str) {
        this.f5556h = i;
        this.f5557i = str;
    }

    /* renamed from: a */
    public void m66783a(int i) {
        this.f5556h = i;
    }

    /* renamed from: a */
    public int m66784a() {
        return this.f5556h;
    }

    /* renamed from: a */
    public void m66782a(String str) {
        this.f5557i = str;
    }

    /* renamed from: b */
    public String m66781b() {
        return this.f5557i;
    }

    /* renamed from: b */
    public static EnumC2744k m66780b(int i) {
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
