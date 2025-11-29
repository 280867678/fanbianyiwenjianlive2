package com.amap.api.p213a.p214a;

import com.huawei.hms.framework.common.ExceptionCode;
import com.p416ut.device.AidConstants;
import io.agora.rtc.internal.RtcEngineEvent;

/* renamed from: com.amap.api.a.a.fq */
/* loaded from: classes.dex */
public class AMapException extends Exception {

    /* renamed from: a */
    private String f9736a;

    /* renamed from: b */
    private int f9737b;

    public AMapException(String str) {
        super(str);
        this.f9736a = "";
        this.f9737b = AidConstants.EVENT_REQUEST_STARTED;
        this.f9736a = str;
        m15111a(str);
    }

    public AMapException() {
        this.f9736a = "";
        this.f9737b = AidConstants.EVENT_REQUEST_STARTED;
    }

    /* renamed from: a */
    public String m15112a() {
        return this.f9736a;
    }

    /* renamed from: a */
    private void m15111a(String str) {
        if ("用户签名未通过".equals(str)) {
            this.f9737b = 1001;
        } else if ("用户key不正确或过期".equals(str)) {
            this.f9737b = 1002;
        } else if ("请求服务不存在".equals(str)) {
            this.f9737b = 1003;
        } else if ("访问已超出日访问量".equals(str)) {
            this.f9737b = 1004;
        } else if ("用户访问过于频繁".equals(str)) {
            this.f9737b = 1005;
        } else if ("用户IP无效".equals(str)) {
            this.f9737b = 1006;
        } else if ("用户域名无效".equals(str)) {
            this.f9737b = 1007;
        } else if ("用户MD5安全码未通过".equals(str)) {
            this.f9737b = 1008;
        } else if ("请求key与绑定平台不符".equals(str)) {
            this.f9737b = 1009;
        } else if ("IP访问超限".equals(str)) {
            this.f9737b = 1010;
        } else if ("服务不支持https请求".equals(str)) {
            this.f9737b = 1011;
        } else if ("权限不足，服务请求被拒绝".equals(str)) {
            this.f9737b = 1012;
        } else if ("开发者删除了key，key被删除后无法正常使用".equals(str)) {
            this.f9737b = 1013;
        } else if ("请求服务响应错误".equals(str)) {
            this.f9737b = 1100;
        } else if ("引擎返回数据异常".equals(str)) {
            this.f9737b = RtcEngineEvent.EvtType.EVT_TRANSPORT_QUALITY;
        } else if ("服务端请求链接超时".equals(str)) {
            this.f9737b = 1102;
        } else if ("读取服务结果超时".equals(str)) {
            this.f9737b = ExceptionCode.CRASH_EXCEPTION;
        } else if ("请求参数非法".equals(str)) {
            this.f9737b = 1200;
        } else if ("缺少必填参数".equals(str)) {
            this.f9737b = 1201;
        } else if ("请求协议非法".equals(str)) {
            this.f9737b = 1202;
        } else if ("其他未知错误".equals(str)) {
            this.f9737b = 1203;
        } else if (com.amap.api.maps.AMapException.ERROR_PROTOCOL.equals(str)) {
            this.f9737b = 1801;
        } else if (com.amap.api.maps.AMapException.ERROR_SOCKE_TIME_OUT.equals(str)) {
            this.f9737b = 1802;
        } else if (com.amap.api.maps.AMapException.ERROR_URL.equals(str)) {
            this.f9737b = 1803;
        } else if (com.amap.api.maps.AMapException.ERROR_UNKNOW_HOST.equals(str)) {
            this.f9737b = 1804;
        } else if ("未知错误".equals(str)) {
            this.f9737b = 1900;
        } else if (com.amap.api.maps.AMapException.ERROR_INVALID_PARAMETER.equals(str)) {
            this.f9737b = 1901;
        } else if ("http或socket连接失败 - ConnectionException".equals(str)) {
            this.f9737b = 1806;
        } else if (com.amap.api.maps.AMapException.ERROR_IO.equals(str)) {
            this.f9737b = 1902;
        } else if (com.amap.api.maps.AMapException.ERROR_NULL_PARAMETER.equals(str)) {
            this.f9737b = 1903;
        } else {
            this.f9737b = 1800;
        }
    }
}
