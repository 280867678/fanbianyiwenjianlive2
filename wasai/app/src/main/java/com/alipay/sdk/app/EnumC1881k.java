package com.alipay.sdk.app;

import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.tencent.imsdk.BaseConstants;

/* renamed from: com.alipay.sdk.app.k */
/* loaded from: classes.dex */
public enum EnumC1881k {
    SUCCEEDED(9000, "处理成功"),
    FAILED(4000, "系统繁忙，请稍后再试"),
    CANCELED(BaseConstants.ERR_PARSE_RESPONSE_FAILED, "用户取消"),
    NETWORK_ERROR(BaseConstants.ERR_SERIALIZE_REQ_FAILED, "网络连接异常"),
    PARAMS_ERROR(GLMapStaticValue.AM_PARAMETERNAME_HALF_LEVEL_ZOOM, "参数错误"),
    DOUBLE_REQUEST(GLMapStaticValue.TMC_REFRESH_TIMELIMIT, "重复请求"),
    PAY_WAITTING(8000, "支付结果确认中");
    

    /* renamed from: h */
    public int f8228h;

    /* renamed from: i */
    public String f8229i;

    EnumC1881k(int i, String str) {
        this.f8228h = i;
        this.f8229i = str;
    }

    /* renamed from: a */
    public static EnumC1881k m16472a(int i) {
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
            case BaseConstants.ERR_PARSE_RESPONSE_FAILED /* 6001 */:
                return CANCELED;
            case BaseConstants.ERR_SERIALIZE_REQ_FAILED /* 6002 */:
                return NETWORK_ERROR;
            default:
                return FAILED;
        }
    }
}
