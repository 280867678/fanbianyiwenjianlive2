package com.amap.api.p215b.p219d;

import com.amap.api.maps.AMapException;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.huawei.hms.framework.common.ExceptionCode;
import com.p416ut.device.AidConstants;
import io.agora.rtc.internal.RtcEngineEvent;

/* compiled from: AMapException.java */
/* renamed from: com.amap.api.b.d.a */
/* loaded from: classes.dex */
public class C2384a extends Exception {

    /* renamed from: a */
    private int f11476a;

    /* renamed from: b */
    private String f11477b;

    /* renamed from: c */
    private String f11478c;

    /* renamed from: d */
    private int f11479d;

    /* renamed from: a */
    public int m13045a() {
        return this.f11476a;
    }

    /* renamed from: b */
    public String m13043b() {
        return this.f11477b;
    }

    public C2384a(String str) {
        super(str);
        this.f11476a = 0;
        this.f11477b = null;
        this.f11478c = "";
        this.f11479d = AidConstants.EVENT_REQUEST_STARTED;
        this.f11478c = str;
        this.f11476a = 0;
        m13044a(str);
    }

    public C2384a(String str, int i, String str2) {
        super(str);
        this.f11476a = 0;
        this.f11477b = null;
        this.f11478c = "";
        this.f11479d = AidConstants.EVENT_REQUEST_STARTED;
        this.f11478c = str;
        this.f11476a = i;
        this.f11477b = str2;
        m13044a(str);
    }

    public C2384a() {
        this.f11476a = 0;
        this.f11477b = null;
        this.f11478c = "";
        this.f11479d = AidConstants.EVENT_REQUEST_STARTED;
    }

    /* renamed from: c */
    public String m13042c() {
        return this.f11478c;
    }

    /* renamed from: d */
    public int m13041d() {
        return this.f11479d;
    }

    /* renamed from: a */
    private void m13044a(String str) {
        if ("用户签名未通过".equals(str)) {
            this.f11479d = 1001;
        } else if ("用户key不正确或过期".equals(str)) {
            this.f11479d = 1002;
        } else if ("请求服务不存在".equals(str)) {
            this.f11479d = 1003;
        } else if ("访问已超出日访问量".equals(str)) {
            this.f11479d = 1004;
        } else if ("用户访问过于频繁".equals(str)) {
            this.f11479d = 1005;
        } else if ("用户IP无效".equals(str)) {
            this.f11479d = 1006;
        } else if ("用户域名无效".equals(str)) {
            this.f11479d = 1007;
        } else if ("用户MD5安全码未通过".equals(str)) {
            this.f11479d = 1008;
        } else if ("请求key与绑定平台不符".equals(str)) {
            this.f11479d = 1009;
        } else if ("IP访问超限".equals(str)) {
            this.f11479d = 1010;
        } else if ("服务不支持https请求".equals(str)) {
            this.f11479d = 1011;
        } else if ("权限不足，服务请求被拒绝".equals(str)) {
            this.f11479d = 1012;
        } else if ("开发者删除了key，key被删除后无法正常使用".equals(str)) {
            this.f11479d = 1013;
        } else if ("请求服务响应错误".equals(str)) {
            this.f11479d = 1100;
        } else if ("引擎返回数据异常".equals(str)) {
            this.f11479d = RtcEngineEvent.EvtType.EVT_TRANSPORT_QUALITY;
        } else if ("服务端请求链接超时".equals(str)) {
            this.f11479d = 1102;
        } else if ("读取服务结果超时".equals(str)) {
            this.f11479d = ExceptionCode.CRASH_EXCEPTION;
        } else if ("请求参数非法".equals(str)) {
            this.f11479d = 1200;
        } else if ("缺少必填参数".equals(str)) {
            this.f11479d = 1201;
        } else if ("请求协议非法".equals(str)) {
            this.f11479d = 1202;
        } else if ("其他未知错误".equals(str)) {
            this.f11479d = 1203;
        } else if (AMapException.ERROR_PROTOCOL.equals(str)) {
            this.f11479d = 1801;
        } else if (AMapException.ERROR_SOCKE_TIME_OUT.equals(str)) {
            this.f11479d = 1802;
        } else if (AMapException.ERROR_URL.equals(str)) {
            this.f11479d = 1803;
        } else if (AMapException.ERROR_UNKNOW_HOST.equals(str)) {
            this.f11479d = 1804;
        } else if (AMapException.ERROR_INVALID_PARAMETER.equals(str)) {
            this.f11479d = 1901;
        } else if ("http或socket连接失败 - ConnectionException".equals(str)) {
            this.f11479d = 1806;
        } else if (AMapException.ERROR_IO.equals(str)) {
            this.f11479d = 1902;
        } else if (AMapException.ERROR_NULL_PARAMETER.equals(str)) {
            this.f11479d = 1903;
        } else if ("tableID格式不正确不存在".equals(str)) {
            this.f11479d = 2000;
        } else if ("ID不存在".equals(str)) {
            this.f11479d = 2001;
        } else if ("服务器维护中".equals(str)) {
            this.f11479d = 2002;
        } else if ("key对应的tableID不存在".equals(str)) {
            this.f11479d = 2003;
        } else if ("找不到对应的userid信息,请检查您提供的userid是否存在".equals(str)) {
            this.f11479d = 2100;
        } else if ("App key未开通“附近”功能,请注册附近KEY".equals(str)) {
            this.f11479d = 2101;
        } else if ("规划点（包括起点、终点、途经点）不在中国陆地范围内".equals(str)) {
            this.f11479d = 3000;
        } else if ("规划点（起点、终点、途经点）附近搜不到路".equals(str)) {
            this.f11479d = GLMapStaticValue.AM_PARAMETERNAME_PROCESS_REALCITY;
        } else if ("路线计算失败，通常是由于道路连通关系导致".equals(str)) {
            this.f11479d = GLMapStaticValue.AM_PARAMETERNAME_REALCITY_3DLINEVALID;
        } else if ("起点终点距离过长".equals(str)) {
            this.f11479d = GLMapStaticValue.AM_PARAMETERNAME_REALCITY_ANIMATE;
        } else if ("已开启自动上传".equals(str)) {
            this.f11479d = 2200;
        } else if ("USERID非法".equals(str)) {
            this.f11479d = 2201;
        } else if ("NearbyInfo对象为空".equals(str)) {
            this.f11479d = 2202;
        } else if ("两次单次上传的间隔低于7秒".equals(str)) {
            this.f11479d = 2203;
        } else if ("Point为空，或与前次上传的相同".equals(str)) {
            this.f11479d = 2204;
        } else if ("短串分享认证失败".equals(str)) {
            this.f11479d = 4000;
        } else if ("短串请求失败".equals(str)) {
            this.f11479d = GLMapStaticValue.AM_PARAMETERNAME_HALF_LEVEL_ZOOM;
        } else if ("用户签名未通过".equals(str)) {
            this.f11479d = 4002;
        } else if ("未知错误".equals(str)) {
            this.f11479d = 1900;
            this.f11477b = "CLIENT_UNKNOWN_ERROR";
        } else {
            this.f11479d = 1800;
            this.f11477b = "AMAP_CLIENT_ERRORCODE_MISSSING";
        }
    }
}
