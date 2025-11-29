package cn.jiguang.p101bg;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p099be.C1054b;
import cn.jiguang.p103bi.C1099b;
import cn.jiguang.p103bi.C1102e;
import cn.jiguang.p103bi.C1103f;
import cn.jiguang.p105bk.C1119a;
import cn.jiguang.p105bk.C1120b;
import cn.jiguang.p105bk.C1121c;
import cn.jiguang.p105bk.C1122d;
import cn.jiguang.p105bk.C1123e;
import cn.jiguang.p106bl.AbstractC1124a;
import cn.jiguang.p108bn.C1130a;
import cn.jiguang.p108bn.C1131b;
import cn.jiguang.p108bn.C1132c;
import cn.jiguang.p108bn.C1133d;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p111bq.C1148b;
import cn.jiguang.p111bq.C1150d;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1187e;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p116f.C1190h;
import cn.jiguang.p116f.C1191i;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.Random;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;
import org.json.JSONObject;

/* renamed from: cn.jiguang.bg.c */
/* loaded from: classes.dex */
public class C1058c {
    /* renamed from: a */
    public static int m20220a(Context context, AbstractC1124a aVar) {
        String str;
        String str2;
        Pair<C1121c, ByteBuffer> a;
        long f = C1170a.m19587f(context);
        String k = C1189g.m19408k(C1170a.m19584i(context));
        if (k == null) {
            k = "";
        }
        String e = C1170a.m19588e(context);
        C1099b a2 = C1099b.m19994a();
        byte a3 = a2.m19992a(context);
        String f2 = a2.m19976f();
        C1037c.m20338f("ConnectingHelper", "Login with - juid:" + f + ", appKey:" + e + ", sdkVersion:" + f2 + ", pluginPlatformType:" + ((int) a3));
        short c = a2.m19979c();
        int a4 = C1190h.m19405a(context);
        String a5 = C1148b.m19761a(context);
        Object a6 = C1102e.m19972a(context, "get_loc_info", null);
        JSONObject jSONObject = new JSONObject();
        if (a6 instanceof Bundle) {
            try {
                Bundle bundle = (Bundle) a6;
                jSONObject.put("lat", bundle.getDouble("lat", 200.0d));
                jSONObject.put("lng", bundle.getDouble("lot", 200.0d));
                jSONObject.put("time", bundle.getLong("time"));
            } catch (Throwable unused) {
            }
        }
        String jSONObject2 = jSONObject.length() > 0 ? jSONObject.toString() : "";
        String b = C1189g.m19418b(String.format(Locale.ENGLISH, m20208g(context), new Object[0]));
        String upperCase = b == null ? "" : b.toUpperCase();
        String d = C1170a.m19589d(context);
        int i = C1054b.f5642b;
        C1037c.m20344c("ConnectingHelper", "login - juid:" + f + ", flag:" + ((int) c) + " netType:" + a4 + " deviceId:" + a5 + " locInfo:" + jSONObject2 + " countryCode:" + upperCase + " accountId:" + d + ",sdkver:" + f2 + ", userType :" + i);
        byte[] a7 = C1120b.m19853a(m20212c(context), f, k, e, f2, (long) c, a3, a4, a5, jSONObject2, upperCase, d, i);
        StringBuilder sb = new StringBuilder();
        sb.append("pluginPlatformType:0b");
        sb.append(Integer.toBinaryString(a3 & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD));
        C1037c.m20340e("ConnectingHelper", sb.toString());
        byte[] a8 = C1120b.m19848a(context, a7);
        if (a8 == null || a8.length < 1 || aVar.mo19836a(a8) != 0) {
            return -1;
        }
        try {
            a = C1119a.m19857a(context, aVar.mo19838a(20000).array(), "");
        } catch (C1103f e2) {
            str = "ConnectingHelper";
            str2 = "Login failed - recv msg failed wit error:" + e2;
        }
        if (a == null || a.first == null || a.second == null || ((C1121c) a.first).f5892c != 1) {
            str = "ConnectingHelper";
            str2 = "Login failed - can't parse a Login Response";
            C1037c.m20336h(str, str2);
            return -1;
        }
        C1122d dVar = new C1122d((C1121c) a.first, (ByteBuffer) a.second);
        C1037c.m20344c("ConnectingHelper", dVar.toString());
        int i2 = dVar.f5898a;
        C1193b.m19321a(context, C1192a.m19345i().m19365a((C1192a<Integer>) Integer.valueOf(dVar.f5901d)));
        if (i2 == 0) {
            JConstants.tcpSessionId = dVar.f5899b;
            long j = dVar.f5900c * 1000;
            C1054b.m20253a(context, j);
            C1054b.m20241b(context, dVar.f5901d);
            C1037c.m20338f("ConnectingHelper", "Login succeed - sid:" + JConstants.tcpSessionId + ", serverTime;" + j);
            m20221a(context, f);
        } else {
            C1037c.m20336h("ConnectingHelper", "Login failed with server error - code:" + C1132c.m19810a(i2));
        }
        return i2;
    }

    /* renamed from: a */
    public static void m20224a(Context context) {
        C1193b.m19321a(context, C1192a.m19378M().m19365a((C1192a<String>) null), C1192a.m19377N().m19365a((C1192a<String>) null), C1192a.m19354d(false).m19365a((C1192a<String>) null), C1192a.m19354d(true).m19365a((C1192a<String>) null), C1192a.m19373R().m19365a((C1192a<String>) null), C1192a.m19376O().m19365a((C1192a<Boolean>) null), C1192a.m19375P().m19365a((C1192a<Long>) null), C1192a.m19360b(true).m19365a((C1192a<String>) null), C1192a.m19360b(false).m19365a((C1192a<String>) null), C1192a.m19357c(true).m19365a((C1192a<String>) null), C1192a.m19357c(false).m19365a((C1192a<String>) null));
        C1193b.m19321a(context, C1192a.m19351f().m19365a((C1192a<Long>) null), C1192a.m19349g().m19365a((C1192a<String>) null), C1192a.m19347h().m19365a((C1192a<String>) null));
    }

    /* renamed from: a */
    public static void m20223a(Context context, int i) {
        m20222a(context, i, true);
    }

    /* renamed from: a */
    public static void m20222a(Context context, int i, boolean z) {
        String str;
        String str2;
        StringBuilder sb;
        String str3;
        String str4;
        if (z) {
            String a = C1132c.m19810a(i);
            C1037c.m20334j("ConnectingHelper", "Register Failed with server error - code:" + i);
            if (!TextUtils.isEmpty(a)) {
                C1037c.m20336h("ConnectingHelper", "Local error description: " + a);
            }
            C1099b.m19994a().m19991a(context, 0, i, a);
        }
        String e = C1170a.m19588e(context);
        if (i == 11) {
            return;
        }
        if (i != 1012) {
            if (i != 10001) {
                switch (i) {
                    case 1005:
                        sb = new StringBuilder();
                        sb.append("包名: ");
                        sb.append(context.getPackageName());
                        sb.append(" 与 AppKey:");
                        sb.append(e);
                        str2 = "不匹配";
                        sb.append(str2);
                        str = sb.toString();
                        break;
                    case 1006:
                        sb = new StringBuilder();
                        sb.append("包名: ");
                        sb.append(context.getPackageName());
                        str2 = " 不存在";
                        sb.append(str2);
                        str = sb.toString();
                        break;
                    case 1007:
                        str3 = "ConnectingHelper";
                        str4 = "IMEI is duplicated reported by server. Give up now. ";
                        C1037c.m20340e(str3, str4);
                        return;
                    case 1008:
                        sb = new StringBuilder();
                        sb.append(" AppKey:");
                        sb.append(e);
                        str2 = " 是无效的AppKey,请确认与JIGUANG web端的AppKey一致";
                        sb.append(str2);
                        str = sb.toString();
                        break;
                    case 1009:
                        sb = new StringBuilder();
                        sb.append(" AppKey:");
                        sb.append(e);
                        str2 = " 非android AppKey";
                        sb.append(str2);
                        str = sb.toString();
                        break;
                    default:
                        str3 = "ConnectingHelper";
                        str4 = "Unhandled server response error code - " + i;
                        C1037c.m20340e(str3, str4);
                        return;
                }
            } else {
                str = " 未在manifest中配置AppKey";
            }
            C1180a.m19500a(context, str, -1);
            return;
        }
        m20224a(context);
    }

    /* renamed from: a */
    private static void m20221a(final Context context, final long j) {
        if (j > 0) {
            C1054b.m20235d(new AbstractRunnableC1142b() { // from class: cn.jiguang.bg.c.1
                @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
                /* renamed from: a */
                public void mo19294a() {
                    String a = C1150d.m19736a("" + j);
                    if (!TextUtils.isEmpty(a)) {
                        String str = new String(Base64.encode(a.getBytes(), 2));
                        Log.i("StatusCallback", "status: " + str);
                    }
                    if (C1180a.m19487c(context, "android.permission.READ_EXTERNAL_STORAGE") && C1180a.m19487c(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                        try {
                            String str2 = C1130a.m19827a(context).f5948l;
                            if (!"huawei".equals(str2.toLowerCase()) && !"honor".equals(str2.toLowerCase())) {
                                C1187e.m19433b(context, "jpush_uid");
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            }, new int[0]);
        }
    }

    /* renamed from: a */
    private static synchronized byte[] m20219a(String str, int i, byte[] bArr, boolean z, int i2) {
        byte[] b;
        synchronized (C1058c.class) {
            if (TextUtils.isEmpty(str) || str.length() != 2 || bArr == null || bArr.length == 0) {
                throw new IllegalArgumentException("flag or body length error");
            }
            C1131b bVar = new C1131b(300);
            byte b2 = 0;
            bVar.m19814b(0);
            bVar.m19817a(str.getBytes());
            bVar.m19820a(i);
            bVar.m19814b(i2);
            bVar.m19817a(bArr);
            bVar.m19813b(bVar.m19823a(), 0);
            if (z) {
                b2 = (byte) 1;
            }
            bVar.m19821a((int) ((byte) (b2 | 16)), 4);
            b = bVar.m19815b();
        }
        return b;
    }

    /* renamed from: a */
    public static byte[] m20218a(String str, String str2) {
        boolean z;
        byte[] a;
        byte[] j = C1189g.m19409j(str2);
        try {
            a = C1191i.m19394a(j);
        } catch (IOException unused) {
        }
        if (a.length < j.length) {
            j = a;
            z = true;
            int length = j.length;
            int a2 = C1150d.m19739a();
            String a3 = C1150d.m19738a(a2);
            return m20219a(str, a2, C1150d.m19729a(j, a3, a3.substring(0, 16), true), z, length);
        }
        z = false;
        int length2 = j.length;
        int a22 = C1150d.m19739a();
        String a32 = C1150d.m19738a(a22);
        return m20219a(str, a22, C1150d.m19729a(j, a32, a32.substring(0, 16), true), z, length2);
    }

    /* renamed from: a */
    public static byte[] m20217a(DatagramSocket datagramSocket, DatagramPacket datagramPacket) {
        datagramSocket.setSoTimeout(6000);
        datagramSocket.send(datagramPacket);
        byte[] bArr = new byte[1024];
        DatagramPacket datagramPacket2 = new DatagramPacket(bArr, bArr.length);
        C1037c.m20342d("ConnectingHelper", "udp Receiving...");
        datagramSocket.receive(datagramPacket2);
        byte[] bArr2 = new byte[datagramPacket2.getLength()];
        System.arraycopy(datagramPacket2.getData(), 0, bArr2, 0, bArr2.length);
        return bArr2;
    }

    /* renamed from: a */
    public static byte[] m20216a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            throw new C1103f(4, "response is empty!");
        }
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            wrap.getShort();
            wrap.getShort();
            int i = wrap.getInt();
            int i2 = i >>> 24;
            long j = i & 16777215;
            wrap.getShort();
            int remaining = wrap.remaining();
            byte[] bArr2 = new byte[remaining];
            wrap.get(bArr2, 0, remaining);
            if (j != 0) {
                String a = C1150d.m19738a(j);
                try {
                    bArr2 = C1150d.m19729a(bArr2, a, a.substring(0, 16), false);
                    if (bArr2 == null) {
                        throw new C1103f(5, "decrypt response error");
                    }
                } catch (Exception unused) {
                    throw new C1103f(5, "decrypt response error");
                }
            }
            if ((i2 & 1) != 1) {
                return bArr2;
            }
            try {
                return C1191i.m19392b(bArr2);
            } catch (IOException unused2) {
                return bArr2;
            }
        } catch (Throwable th) {
            throw new C1103f(4, "parse head error:" + th.getMessage());
        }
    }

    /* renamed from: b */
    public static int m20214b(Context context, AbstractC1124a aVar) {
        String d = m20211d(context);
        String str = C1130a.m19827a(context).f5937a;
        String e = m20210e(context);
        String f = m20209f(context);
        long b = C1099b.m19994a().m19984b();
        String d2 = C1170a.m19589d(context);
        C1037c.m20344c("ConnectingHelper", "Register with: key:" + d + ", apkVersion:" + str + ", clientInfo:" + e + ", extKey:" + f + ",reg business:" + b + " accountId:" + d2);
        byte[] a = C1120b.m19848a(context, C1120b.m19852a(m20212c(context), d, str, e, f, b, d2));
        if (a == null) {
            C1037c.m20336h("ConnectingHelper", "Register failed - encrytor reg info failed");
            return -1;
        } else if (aVar.mo19836a(a) != 0) {
            C1037c.m20336h("ConnectingHelper", "Register failed - send reg info failed");
            return -1;
        } else {
            try {
                Pair<C1121c, ByteBuffer> a2 = C1119a.m19857a(context, aVar.mo19838a(20000).array(), "");
                if (a2 == null || a2.first == null || a2.second == null || ((C1121c) a2.first).f5892c != 0) {
                    C1037c.m20336h("ConnectingHelper", "Register failed - can't parse a Register Response");
                    return -1;
                }
                C1123e eVar = new C1123e((C1121c) a2.first, (ByteBuffer) a2.second);
                C1037c.m20344c("ConnectingHelper", "register response:" + eVar);
                int i = eVar.f5907a;
                C1193b.m19321a(context, C1192a.m19386E().m19365a((C1192a<Integer>) Integer.valueOf(i)));
                if (i == 0) {
                    long j = eVar.f5908b;
                    String str2 = eVar.f5909c;
                    String str3 = eVar.f5910d;
                    String str4 = eVar.f5911e;
                    C1037c.m20338f("ConnectingHelper", "Register succeed - juid:" + j + ", registrationId:" + str3 + ", deviceId:" + str4);
                    if (C1189g.m19424a(str3) || 0 == j) {
                        C1037c.m20334j("ConnectingHelper", "Unexpected: registrationId/juid should not be empty. ");
                        return -1;
                    }
                    C1054b.m20249a(context, str4);
                    C1054b.m20252a(context, j, str2, str3);
                }
                return i;
            } catch (C1103f e2) {
                C1037c.m20336h("ConnectingHelper", "Register failed - recv msg failed with error:" + e2);
                return -1;
            }
        }
    }

    /* renamed from: b */
    private static String m20213b(String str, String str2) {
        return !C1189g.m19424a(str) ? str : str2;
    }

    /* renamed from: b */
    public static void m20215b(Context context) {
        C1193b.m19321a(context, C1192a.m19357c(true).m19365a((C1192a<String>) null), C1192a.m19357c(false).m19365a((C1192a<String>) null));
    }

    /* renamed from: c */
    public static synchronized long m20212c(Context context) {
        long j;
        synchronized (C1058c.class) {
            long longValue = ((Long) C1193b.m19325a(context, C1192a.m19380K())).longValue();
            if (longValue == -1) {
                longValue = Math.abs(new Random().nextInt(10000));
            }
            long j2 = 2;
            if (longValue % 2 == 0) {
                j2 = 1;
            }
            j = (longValue + j2) % 10000;
            C1193b.m19321a(context, C1192a.m19380K().m19365a((C1192a<Long>) Long.valueOf(j)));
        }
        return j;
    }

    /* renamed from: d */
    private static String m20211d(Context context) {
        String a = C1133d.m19808a(context);
        String str = C1130a.m19827a(context).f5951o;
        return m20213b(a, " ") + "$$" + m20213b(str, " ") + "$$" + context.getPackageName() + "$$" + C1170a.m19588e(context);
    }

    /* renamed from: e */
    private static String m20210e(Context context) {
        String e = C1099b.m19994a().m19977e();
        C1037c.m20344c("ConnectingHelper", "regVersion:" + e);
        C1130a a = C1130a.m19827a(context);
        return m20213b(a.f5938b, " ") + "$$" + m20213b(a.f5939c, " ") + "$$" + m20213b(a.f5940d, " ") + "$$" + m20213b(a.f5941e, " ") + "$$" + m20213b(C1170a.m19586g(context), " ") + "$$" + e + "$$" + a.f5943g + "$$" + a.f5944h + "$$" + a.f5948l + "$$" + a.f5953q + ContainerUtils.FIELD_DELIMITER + a.f5954r;
    }

    /* renamed from: f */
    private static String m20209f(final Context context) {
        try {
            String str = C1130a.m19827a(context).f5946j;
            if ("unknown".equalsIgnoreCase(str)) {
                str = " ";
            }
            final String a = C1148b.m19761a(context);
            C1146d.m19769a("FUTURE_TASK", new AbstractRunnableC1142b() { // from class: cn.jiguang.bg.c.2
                @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
                /* renamed from: a */
                public void mo19294a() {
                    Bundle bundle = new Bundle();
                    bundle.putString("jg_device_id", a);
                    C1102e.m19972a(context, "device_id_map", bundle);
                }
            });
            int i = C1148b.f5993a;
            String str2 = C1130a.m19827a(context).f5952p;
            String str3 = C1130a.m19827a(context).f5945i;
            String str4 = "";
            if (C1170a.m19581l(context)) {
                str4 = C1180a.m19479g(context, "");
            }
            Object a2 = C1102e.m19972a(context, "get_all_ids", null);
            String str5 = "";
            String str6 = "";
            String str7 = "";
            String str8 = "";
            String str9 = "";
            if (a2 != null && (a2 instanceof JSONObject)) {
                C1037c.m20344c("ConnectingHelper", "parse ids:" + a2.toString());
                str5 = ((JSONObject) a2).optString("udid", "");
                str6 = ((JSONObject) a2).optString("joad", "");
                str7 = ((JSONObject) a2).optString("jvad", "");
                str8 = ((JSONObject) a2).optString("jaad", "");
                str9 = ((JSONObject) a2).optString("jgad", "");
            }
            return i + "$$" + m20213b(a, " ") + "$$" + m20213b(str2, " ") + "$$" + m20213b(str3, " ") + "$$" + m20213b(str4, " ") + "$$" + m20213b(str, " ") + "$$" + m20213b(str5, " ") + "$$" + m20213b(str6, " ") + "$$" + m20213b(str7, " ") + "$$" + m20213b(str8, " ") + "$$" + m20213b(str9, " ");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: g */
    private static String m20208g(Context context) {
        String str = JCoreManager.isInternal() ? JConstants.testCountry : null;
        return !TextUtils.isEmpty(str) ? str : C1180a.m19468p(context);
    }
}
