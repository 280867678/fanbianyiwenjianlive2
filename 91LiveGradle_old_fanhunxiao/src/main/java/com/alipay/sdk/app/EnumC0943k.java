package com.alipay.sdk.app;

import com.zzz.ipfssdk.callback.exception.CodeState;

/* renamed from: com.alipay.sdk.app.k */
public enum EnumC0943k {
    SUCCEEDED(9000, "处理成功"),
    FAILED(CodeState.CODES.CODE_PLAYER_PLAY_ERROR, "系统繁忙，请稍后再试"),
    CANCELED(6001, "用户取消"),
    NETWORK_ERROR(6002, "网络连接异常"),
    PARAMS_ERROR(4001, "参数错误"),
    DOUBLE_REQUEST(5000, "重复请求"),
    PAY_WAITTING(CodeState.CODES.CODE_PACKAGE_ERROR, "支付结果确认中");
    

    /* renamed from: h */
    private int f957h;

    /* renamed from: i */
    private String f958i;

    private EnumC0943k(int i, String str) {
        this.f957h = i;
        this.f958i = str;
    }

    /* renamed from: a */
    public void mo12663a(int i) {
        this.f957h = i;
    }

    /* renamed from: a */
    public int mo12662a() {
        return this.f957h;
    }

    /* renamed from: a */
    public void mo12664a(String str) {
        this.f958i = str;
    }

    /* renamed from: b */
    public String mo12665b() {
        return this.f958i;
    }

    /* renamed from: b */
    public static EnumC0943k m1100b(int i) {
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
