package com.alipay.sdk.app;

/* loaded from: classes.dex */
public enum c {
    SUCCEEDED(OpenAuthTask.g, "处理成功"),
    FAILED(OpenAuthTask.j, "系统繁忙，请稍后再试"),
    CANCELED(6001, "用户取消"),
    NETWORK_ERROR(6002, "网络连接异常"),
    PARAMS_ERROR(OpenAuthTask.i, "参数错误"),
    DOUBLE_REQUEST(5000, "重复请求"),
    PAY_WAITTING(8000, "支付结果确认中");
    
    private int h;
    private String i;

    c(int i, String str) {
        this.h = i;
        this.i = str;
    }

    public void a(int i) {
        this.h = i;
    }

    public String b() {
        return this.i;
    }

    public static c b(int i) {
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

    public int a() {
        return this.h;
    }

    public void a(String str) {
        this.i = str;
    }
}
