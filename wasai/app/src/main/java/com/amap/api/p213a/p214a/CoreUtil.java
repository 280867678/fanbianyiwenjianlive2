package com.amap.api.p213a.p214a;

import com.amap.api.maps.AMapException;
import com.amap.api.maps.AMapUtils;
import com.amap.api.maps.model.LatLng;
import com.tencent.imsdk.BaseConstants;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.amap.api.a.a.ft */
/* loaded from: classes.dex */
public class CoreUtil {

    /* renamed from: a */
    private static String[] f9742a = {"com.amap.api.trace", "com.amap.api.trace.core"};

    /* renamed from: a */
    public static void m15103a(String str, String str2) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("errcode")) {
                m15104a(jSONObject.getInt("errcode"), jSONObject.getString("errmsg"), str2);
                return;
            }
            if (jSONObject.has("status") && jSONObject.has("infocode")) {
                String string = jSONObject.getString("status");
                int i = jSONObject.getInt("infocode");
                if (!"1".equals(string)) {
                    String string2 = jSONObject.getString("info");
                    if ("0".equals(string)) {
                        m15104a(i, string2, str2);
                    }
                }
            }
        } catch (JSONException unused) {
            throw new AMapException(AMapException.ERROR_PROTOCOL);
        }
    }

    /* renamed from: a */
    protected static void m15104a(int i, String str, String str2) throws AMapException {
        if (i != 0) {
            switch (i) {
                case 10000:
                    return;
                case 10001:
                    throw new AMapException("用户key不正确或过期");
                case 10002:
                    throw new AMapException("请求服务不存在");
                case 10003:
                    throw new AMapException("访问已超出日访问量");
                case 10004:
                    throw new AMapException("用户访问过于频繁");
                case 10005:
                    throw new AMapException("用户IP无效");
                case BaseConstants.ERR_SVR_GROUP_FREQ_LIMIT /* 10006 */:
                    throw new AMapException("用户域名无效");
                case BaseConstants.ERR_SVR_GROUP_PERMISSION_DENY /* 10007 */:
                    throw new AMapException("用户签名未通过");
                case BaseConstants.ERR_SVR_GROUP_INVALID_REQ /* 10008 */:
                    throw new AMapException("用户MD5安全码未通过");
                case BaseConstants.ERR_SVR_GROUP_SUPER_NOT_ALLOW_QUIT /* 10009 */:
                    throw new AMapException("请求key与绑定平台不符");
                case BaseConstants.ERR_SVR_GROUP_NOT_FOUND /* 10010 */:
                    throw new AMapException("IP访问超限");
                case BaseConstants.ERR_SVR_GROUP_JSON_PARSE_FAILED /* 10011 */:
                    throw new AMapException("服务不支持https请求");
                case BaseConstants.ERR_SVR_GROUP_INVALID_ID /* 10012 */:
                    throw new AMapException("权限不足，服务请求被拒绝");
                case BaseConstants.ERR_SVR_GROUP_ALLREADY_MEMBER /* 10013 */:
                    throw new AMapException("开发者删除了key，key被删除后无法正常使用");
                default:
                    switch (i) {
                        case 20000:
                            throw new AMapException("请求参数非法");
                        case 20001:
                            throw new AMapException("缺少必填参数");
                        case 20002:
                            throw new AMapException("请求协议非法");
                        case 20003:
                            throw new AMapException("其他未知错误");
                        default:
                            switch (i) {
                                case 30000:
                                    throw new AMapException("请求服务响应错误");
                                case 30001:
                                    throw new AMapException("引擎返回数据异常");
                                case 30002:
                                    throw new AMapException("服务端请求链接超时");
                                case 30003:
                                    throw new AMapException("读取服务结果超时");
                                default:
                                    throw new AMapException(str);
                            }
                    }
            }
        }
    }

    /* renamed from: a */
    public static int m15102a(List<LatLng> list) {
        int i = 0;
        if (list == null || list.size() == 0) {
            return 0;
        }
        int i2 = 0;
        while (i < list.size() - 1) {
            LatLng latLng = list.get(i);
            i++;
            LatLng latLng2 = list.get(i);
            if (latLng == null || latLng2 == null) {
                return i2;
            }
            i2 = (int) (i2 + AMapUtils.calculateLineDistance(latLng, latLng2));
        }
        return i2;
    }
}
