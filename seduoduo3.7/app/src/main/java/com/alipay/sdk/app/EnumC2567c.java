package com.alipay.sdk.app;

import com.tencent.smtt.sdk.TbsReaderView;

/* renamed from: com.alipay.sdk.app.c */
/* loaded from: classes.dex */
public enum EnumC2567c {
    SUCCEEDED(9000, "处理成功"),
    FAILED(4000, "系统繁忙，请稍后再试"),
    CANCELED(6001, "用户取消"),
    NETWORK_ERROR(6002, "网络连接异常"),
    PARAMS_ERROR(4001, "参数错误"),
    DOUBLE_REQUEST(TbsReaderView.ReaderCallback.GET_BAR_ANIMATING, "重复请求"),
    PAY_WAITTING(8000, "支付结果确认中");
    

    /* renamed from: i */
    public int f8826i;

    /* renamed from: j */
    public String f8827j;

    EnumC2567c(int i, String str) {
        this.f8826i = i;
        this.f8827j = str;
    }

    /* renamed from: a */
    public static EnumC2567c m35670a(int i) {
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

    /* renamed from: c */
    public int m35669c() {
        return this.f8826i;
    }

    /* renamed from: d */
    public String m35668d() {
        return this.f8827j;
    }
}
