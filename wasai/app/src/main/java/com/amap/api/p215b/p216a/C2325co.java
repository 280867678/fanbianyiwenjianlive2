package com.amap.api.p215b.p216a;

import com.amap.api.maps.AMapException;
import com.amap.api.p215b.p219d.C2384a;
import com.amap.api.p215b.p219d.LatLonPoint;
import com.tencent.imsdk.BaseConstants;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CoreUtil.java */
/* renamed from: com.amap.api.b.a.co */
/* loaded from: classes.dex */
public class C2325co {
    /* renamed from: a */
    public static boolean m13319a(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* renamed from: b */
    public static void m13314b(String str) throws C2384a {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("errcode")) {
                m13320a(jSONObject.getInt("errcode"), jSONObject.getString("errmsg"));
            } else if (jSONObject.has("status")) {
                String string = jSONObject.getString("status");
                if (!string.equals("1")) {
                    if (string.equals("0") && !jSONObject.has("infocode")) {
                        throw new C2384a("未知错误");
                    }
                    int i = jSONObject.getInt("infocode");
                    if (string.equals("0")) {
                        m13320a(i, jSONObject.getString("info"));
                    }
                }
            }
        } catch (JSONException e) {
            m13318a(e, "CoreUtil", "paseAuthFailurJson");
            throw new C2384a(AMapException.ERROR_PROTOCOL);
        }
    }

    /* renamed from: a */
    private static void m13320a(int i, String str) throws C2384a, JSONException {
        if (i == 0) {
            return;
        }
        if (i != 22000) {
            switch (i) {
                case 10000:
                    return;
                case 10001:
                    throw new C2384a("用户key不正确或过期", 2, str);
                case 10002:
                    throw new C2384a("请求服务不存在", 2, str);
                case 10003:
                    throw new C2384a("访问已超出日访问量", 2, str);
                case 10004:
                    throw new C2384a("用户访问过于频繁", 2, str);
                case 10005:
                    throw new C2384a("用户IP无效", 2, str);
                case BaseConstants.ERR_SVR_GROUP_FREQ_LIMIT /* 10006 */:
                    throw new C2384a("用户域名无效", 2, str);
                case BaseConstants.ERR_SVR_GROUP_PERMISSION_DENY /* 10007 */:
                    throw new C2384a("用户签名未通过", 2, str);
                case BaseConstants.ERR_SVR_GROUP_INVALID_REQ /* 10008 */:
                    throw new C2384a("用户MD5安全码未通过", 2, str);
                case BaseConstants.ERR_SVR_GROUP_SUPER_NOT_ALLOW_QUIT /* 10009 */:
                    throw new C2384a("请求key与绑定平台不符", 2, str);
                case BaseConstants.ERR_SVR_GROUP_NOT_FOUND /* 10010 */:
                    throw new C2384a("IP访问超限", 2, str);
                case BaseConstants.ERR_SVR_GROUP_JSON_PARSE_FAILED /* 10011 */:
                    throw new C2384a("服务不支持https请求", 2, str);
                case BaseConstants.ERR_SVR_GROUP_INVALID_ID /* 10012 */:
                    throw new C2384a("权限不足，服务请求被拒绝", 2, str);
                case BaseConstants.ERR_SVR_GROUP_ALLREADY_MEMBER /* 10013 */:
                    throw new C2384a("开发者删除了key，key被删除后无法正常使用", 2, str);
                default:
                    switch (i) {
                        case 20000:
                            throw new C2384a("请求参数非法", 2, str);
                        case 20001:
                            throw new C2384a("缺少必填参数", 2, str);
                        case 20002:
                            throw new C2384a("请求协议非法", 2, str);
                        case 20003:
                            throw new C2384a("其他未知错误", 2, str);
                        default:
                            switch (i) {
                                case 20800:
                                    throw new C2384a("规划点（包括起点、终点、途经点）不在中国陆地范围内", 2, str);
                                case 20801:
                                    throw new C2384a("规划点（起点、终点、途经点）附近搜不到路", 2, str);
                                case 20802:
                                    throw new C2384a("路线计算失败，通常是由于道路连通关系导致", 2, str);
                                case 20803:
                                    throw new C2384a("起点终点距离过长", 2, str);
                                default:
                                    switch (i) {
                                        case 30000:
                                            throw new C2384a("请求服务响应错误", 2, str);
                                        case 30001:
                                            throw new C2384a("引擎返回数据异常", 2, str);
                                        case 30002:
                                            throw new C2384a("服务端请求链接超时", 2, str);
                                        case 30003:
                                            throw new C2384a("读取服务结果超时", 2, str);
                                        default:
                                            switch (i) {
                                                case 32000:
                                                    throw new C2384a("key对应的tableID不存在", 2, str);
                                                case 32001:
                                                    throw new C2384a("ID不存在", 2, str);
                                                case 32002:
                                                    throw new C2384a("服务器维护中", 2, str);
                                                default:
                                                    switch (i) {
                                                        case 32200:
                                                            throw new C2384a("找不到对应的userid信息,请检查您提供的userid是否存在", 2, str);
                                                        case 32201:
                                                            throw new C2384a("App key未开通“附近”功能,请注册附近KEY", 2, str);
                                                        default:
                                                            throw new C2384a(str, 2, str);
                                                    }
                                            }
                                    }
                            }
                    }
            }
        } else {
            throw new C2384a("tableID格式不正确不存在", 2, str);
        }
    }

    /* renamed from: a */
    public static double m13321a(double d) {
        return Double.parseDouble(new DecimalFormat("0.000000", new DecimalFormatSymbols(Locale.US)).format(d));
    }

    /* renamed from: a */
    public static String m13317a(Date date) {
        return date != null ? new SimpleDateFormat("HH:mm").format(date) : "";
    }

    /* renamed from: c */
    public static Date m13313c(String str) {
        if (str == null || str.trim().equals("")) {
            return null;
        }
        try {
            return new SimpleDateFormat("HH:mm").parse(str);
        } catch (ParseException e) {
            m13318a(e, "CoreUtil", "parseTime");
            return null;
        }
    }

    /* renamed from: a */
    public static String m13316a(List<LatLonPoint> list) {
        return m13315a(list, ";");
    }

    /* renamed from: a */
    public static String m13315a(List<LatLonPoint> list, String str) {
        if (list == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < list.size(); i++) {
            LatLonPoint bVar = list.get(i);
            if (bVar != null) {
                double a = m13321a(bVar.m13040a());
                double a2 = m13321a(bVar.m13039b());
                stringBuffer.append(a);
                stringBuffer.append(",");
                stringBuffer.append(a2);
                stringBuffer.append(str);
            }
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static void m13318a(Throwable th, String str, String str2) {
        try {
            C2226ae d = C2226ae.m13663d();
            if (d != null) {
                d.m13666b(th, str, str2);
            }
            th.printStackTrace();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
