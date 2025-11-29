package cn.jiguang.p136z;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.p082ao.C0944a;
import cn.jiguang.p084aq.C0963e;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p086as.C0973a;
import cn.jiguang.p088au.C0975a;
import cn.jiguang.p088au.C0978b;
import cn.jiguang.p088au.C0981d;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p120j.C1204a;
import cn.jiguang.p120j.C1205b;
import cn.jiguang.p120j.C1206c;
import cn.jiguang.p120j.C1208d;
import cn.jiguang.p120j.C1209e;
import cn.jiguang.p120j.C1210f;
import cn.jiguang.p122l.C1218b;
import cn.jiguang.p125o.AbstractRunnableC1233e;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p126p.C1235a;
import cn.jiguang.p130t.C1253b;
import cn.jiguang.p131u.C1258b;
import cn.jiguang.p131u.C1261c;
import cn.jiguang.p131u.C1262d;
import cn.jiguang.p131u.C1267e;
import cn.jiguang.p131u.C1268f;
import cn.jiguang.p131u.C1269g;
import cn.jiguang.p135y.C1282b;
import com.huawei.hms.framework.common.ExceptionCode;
import com.p416ut.device.AidConstants;
import com.pili.pldroid.player.AVOptions;
import io.agora.rtc.internal.RtcEngineEvent;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* renamed from: cn.jiguang.z.b */
/* loaded from: classes.dex */
public class C1291b {

    /* renamed from: a */
    private static long f6448a;

    static {
        C1232d.m19115a("JCommon");
        C1232d.m19115a("JLocation");
        C1232d.m19115a("JArp");
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x02fa A[Catch: Throwable -> 0x032b, TryCatch #0 {Throwable -> 0x032b, blocks: (B:4:0x0009, B:6:0x0011, B:8:0x0017, B:10:0x001f, B:12:0x0027, B:13:0x002b, B:14:0x0038, B:16:0x003d, B:19:0x0049, B:22:0x0053, B:25:0x005d, B:28:0x0067, B:31:0x0072, B:34:0x007c, B:37:0x0086, B:40:0x0090, B:43:0x009a, B:46:0x00a4, B:51:0x00b4, B:53:0x00b9, B:54:0x00be, B:56:0x00c3, B:58:0x00d6, B:61:0x00e0, B:63:0x00fa, B:64:0x0101, B:65:0x0108, B:67:0x0114, B:70:0x011a, B:72:0x0124, B:73:0x0133, B:74:0x0148, B:76:0x0152, B:79:0x015c, B:81:0x0161, B:83:0x0166, B:85:0x0170, B:87:0x017c, B:90:0x0188, B:91:0x019e, B:93:0x01a2, B:96:0x01a9, B:97:0x01ad, B:99:0x01b2, B:102:0x01bd, B:105:0x01c8, B:108:0x01d2, B:111:0x01db, B:114:0x01e5, B:117:0x01f0, B:120:0x01fa, B:123:0x0204, B:126:0x020e, B:129:0x0219, B:133:0x0224, B:135:0x0229, B:137:0x0231, B:139:0x0237, B:140:0x023c, B:142:0x0248, B:143:0x024d, B:144:0x0258, B:146:0x0264, B:147:0x026f, B:148:0x0279, B:151:0x028f, B:154:0x029a, B:155:0x029e, B:156:0x02a2, B:157:0x02cb, B:159:0x02d5, B:160:0x02f6, B:162:0x02fa, B:165:0x0300, B:168:0x030a, B:174:0x0317, B:176:0x0323), top: B:180:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0300 A[Catch: Throwable -> 0x032b, TryCatch #0 {Throwable -> 0x032b, blocks: (B:4:0x0009, B:6:0x0011, B:8:0x0017, B:10:0x001f, B:12:0x0027, B:13:0x002b, B:14:0x0038, B:16:0x003d, B:19:0x0049, B:22:0x0053, B:25:0x005d, B:28:0x0067, B:31:0x0072, B:34:0x007c, B:37:0x0086, B:40:0x0090, B:43:0x009a, B:46:0x00a4, B:51:0x00b4, B:53:0x00b9, B:54:0x00be, B:56:0x00c3, B:58:0x00d6, B:61:0x00e0, B:63:0x00fa, B:64:0x0101, B:65:0x0108, B:67:0x0114, B:70:0x011a, B:72:0x0124, B:73:0x0133, B:74:0x0148, B:76:0x0152, B:79:0x015c, B:81:0x0161, B:83:0x0166, B:85:0x0170, B:87:0x017c, B:90:0x0188, B:91:0x019e, B:93:0x01a2, B:96:0x01a9, B:97:0x01ad, B:99:0x01b2, B:102:0x01bd, B:105:0x01c8, B:108:0x01d2, B:111:0x01db, B:114:0x01e5, B:117:0x01f0, B:120:0x01fa, B:123:0x0204, B:126:0x020e, B:129:0x0219, B:133:0x0224, B:135:0x0229, B:137:0x0231, B:139:0x0237, B:140:0x023c, B:142:0x0248, B:143:0x024d, B:144:0x0258, B:146:0x0264, B:147:0x026f, B:148:0x0279, B:151:0x028f, B:154:0x029a, B:155:0x029e, B:156:0x02a2, B:157:0x02cb, B:159:0x02d5, B:160:0x02f6, B:162:0x02fa, B:165:0x0300, B:168:0x030a, B:174:0x0317, B:176:0x0323), top: B:180:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a2 A[Catch: Throwable -> 0x032b, TryCatch #0 {Throwable -> 0x032b, blocks: (B:4:0x0009, B:6:0x0011, B:8:0x0017, B:10:0x001f, B:12:0x0027, B:13:0x002b, B:14:0x0038, B:16:0x003d, B:19:0x0049, B:22:0x0053, B:25:0x005d, B:28:0x0067, B:31:0x0072, B:34:0x007c, B:37:0x0086, B:40:0x0090, B:43:0x009a, B:46:0x00a4, B:51:0x00b4, B:53:0x00b9, B:54:0x00be, B:56:0x00c3, B:58:0x00d6, B:61:0x00e0, B:63:0x00fa, B:64:0x0101, B:65:0x0108, B:67:0x0114, B:70:0x011a, B:72:0x0124, B:73:0x0133, B:74:0x0148, B:76:0x0152, B:79:0x015c, B:81:0x0161, B:83:0x0166, B:85:0x0170, B:87:0x017c, B:90:0x0188, B:91:0x019e, B:93:0x01a2, B:96:0x01a9, B:97:0x01ad, B:99:0x01b2, B:102:0x01bd, B:105:0x01c8, B:108:0x01d2, B:111:0x01db, B:114:0x01e5, B:117:0x01f0, B:120:0x01fa, B:123:0x0204, B:126:0x020e, B:129:0x0219, B:133:0x0224, B:135:0x0229, B:137:0x0231, B:139:0x0237, B:140:0x023c, B:142:0x0248, B:143:0x024d, B:144:0x0258, B:146:0x0264, B:147:0x026f, B:148:0x0279, B:151:0x028f, B:154:0x029a, B:155:0x029e, B:156:0x02a2, B:157:0x02cb, B:159:0x02d5, B:160:0x02f6, B:162:0x02fa, B:165:0x0300, B:168:0x030a, B:174:0x0317, B:176:0x0323), top: B:180:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a9 A[Catch: Throwable -> 0x032b, TryCatch #0 {Throwable -> 0x032b, blocks: (B:4:0x0009, B:6:0x0011, B:8:0x0017, B:10:0x001f, B:12:0x0027, B:13:0x002b, B:14:0x0038, B:16:0x003d, B:19:0x0049, B:22:0x0053, B:25:0x005d, B:28:0x0067, B:31:0x0072, B:34:0x007c, B:37:0x0086, B:40:0x0090, B:43:0x009a, B:46:0x00a4, B:51:0x00b4, B:53:0x00b9, B:54:0x00be, B:56:0x00c3, B:58:0x00d6, B:61:0x00e0, B:63:0x00fa, B:64:0x0101, B:65:0x0108, B:67:0x0114, B:70:0x011a, B:72:0x0124, B:73:0x0133, B:74:0x0148, B:76:0x0152, B:79:0x015c, B:81:0x0161, B:83:0x0166, B:85:0x0170, B:87:0x017c, B:90:0x0188, B:91:0x019e, B:93:0x01a2, B:96:0x01a9, B:97:0x01ad, B:99:0x01b2, B:102:0x01bd, B:105:0x01c8, B:108:0x01d2, B:111:0x01db, B:114:0x01e5, B:117:0x01f0, B:120:0x01fa, B:123:0x0204, B:126:0x020e, B:129:0x0219, B:133:0x0224, B:135:0x0229, B:137:0x0231, B:139:0x0237, B:140:0x023c, B:142:0x0248, B:143:0x024d, B:144:0x0258, B:146:0x0264, B:147:0x026f, B:148:0x0279, B:151:0x028f, B:154:0x029a, B:155:0x029e, B:156:0x02a2, B:157:0x02cb, B:159:0x02d5, B:160:0x02f6, B:162:0x02fa, B:165:0x0300, B:168:0x030a, B:174:0x0317, B:176:0x0323), top: B:180:0x0007 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object m18822a(final android.content.Context r16, java.lang.String r17, final java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 984
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p136z.C1291b.m18822a(android.content.Context, java.lang.String, java.lang.Object):java.lang.Object");
    }

    /* renamed from: a */
    private static JSONObject m18821a(Bundle bundle) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bundle.getByteArray("RESPONSE_BODY"));
            f6448a = wrap.getLong();
            byte[] bArr = new byte[wrap.getShort()];
            wrap.get(bArr);
            String str = new String(bArr, "UTF-8");
            C0972a.m20678b("JCommonActionHelper", "parseBundle2Json content: " + str);
            return new JSONObject(str);
        } catch (Exception e) {
            C0972a.m20675e("JCommonActionHelper", "parseBundle2Json exception:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static void m18825a(Context context, int i) {
        long a = C1296d.m18805a();
        String a2 = C1282b.m18904a(context, i);
        byte[] a3 = C1296d.m18804a(f6448a, a2);
        Bundle bundle = new Bundle();
        bundle.putInt("cmd", 25);
        bundle.putInt("ver", 1);
        bundle.putLong("rid", a);
        bundle.putLong(AVOptions.KEY_PREPARE_TIMEOUT, 0L);
        bundle.putByteArray("body", a3);
        if (!TextUtils.isEmpty(a2)) {
            C0972a.m20678b("JCommonActionHelper", "tcp report deviceInfo:" + a2);
        }
        C1232d.m19128a(context, bundle);
    }

    /* renamed from: a */
    private static void m18824a(Context context, Bundle bundle) {
        JSONObject a = m18821a(bundle);
        if (a != null) {
            int optInt = a.optInt("cmd");
            m18825a(context, optInt);
            switch (optInt) {
                case 4:
                    if (C1199a.m19304a().m19303a(1100)) {
                        C1205b.m19291a().m19211c(context);
                        return;
                    }
                    return;
                case 5:
                case 45:
                    if (C1199a.m19304a().m19303a(1500) && C1170a.m19581l(context)) {
                        C0944a.m20802a().m19212b(context, a);
                        return;
                    }
                    return;
                case 9:
                    if (C1199a.m19304a().m19303a(1300)) {
                        C1208d.m19283a().m19211c(context);
                        return;
                    }
                    return;
                case 44:
                    if (C1199a.m19304a().m19303a(1102)) {
                        C1209e.m19282a().m19211c(context);
                        return;
                    }
                    return;
                case 50:
                    C0978b.m20650a(context, a);
                    return;
                case 51:
                    if (C1199a.m19304a().m19303a(1700)) {
                        C1269g.m18966a().m19219a(context, a);
                        return;
                    }
                    return;
                case 52:
                    if (C1199a.m19304a().m19303a(1600)) {
                        C1218b.m19245a().m19212b(context, a);
                        return;
                    }
                    return;
                case 54:
                    if (C1199a.m19304a().m19303a(1102)) {
                        C1209e.m19282a().m19219a(context, a);
                        return;
                    }
                    return;
                case 55:
                    if (C1199a.m19304a().m19303a(2200)) {
                        C1232d.m19123a(context, a);
                        return;
                    }
                    return;
                case 58:
                    if (C1199a.m19304a().m19303a(1400)) {
                        C1253b.m19013a().m19009a(context, a);
                        return;
                    }
                    return;
                case 70:
                    C0975a.m20665a(context);
                    return;
                case 74:
                    if (C1199a.m19304a().m19303a(ExceptionCode.CRASH_EXCEPTION)) {
                        C1210f.m19281a().m19211c(context);
                        return;
                    }
                    return;
                case 79:
                    C0963e.m20710a().m20709b(context, 0);
                    return;
                case 81:
                    if (C1199a.m19304a().m19303a(1450)) {
                        C1235a.m19075a().m19219a(context, a);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static int m18818b(Object obj) {
        return (!(obj instanceof Bundle) || !((Bundle) obj).getBoolean("login")) ? 0 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m18819b(final Context context, final Object obj) {
        C1199a a = C1199a.m19304a();
        if (a.m19303a(1600)) {
            C1218b.m19245a().m19223a(context, a.m19298b(1600));
        }
        if (a.m19303a(1500) && C1170a.m19581l(context)) {
            int b = a.m19298b(1500);
            C0944a.m20802a().m19223a(context, b);
            C0963e.m20710a().m19223a(context, b);
        }
        if (a.m19303a(1800)) {
            C1232d.m19116a(new AbstractRunnableC1233e() { // from class: cn.jiguang.z.b.2
                @Override // cn.jiguang.p125o.AbstractRunnableC1233e
                /* renamed from: a */
                public void mo18816a() {
                    C0973a.m20670a(context, C1291b.m18818b(obj));
                }
            }, a.m19298b(1800));
        }
        if (a.m19303a(AidConstants.EVENT_REQUEST_STARTED)) {
            C1258b.m18995a().m19223a(context, a.m19298b(AidConstants.EVENT_REQUEST_STARTED));
        }
        if (a.m19303a(1200)) {
            C1261c.m18989a().m19223a(context, a.m19298b(1200));
        }
        if (a.m19303a(1900)) {
            C1267e.m18974a().m19223a(context, a.m19298b(1900));
        }
        if (a.m19303a(1100)) {
            C1205b.m19291a().m19223a(context, a.m19298b(1100));
        }
        if (a.m19303a(ExceptionCode.CRASH_EXCEPTION)) {
            C1210f.m19281a().m19223a(context, a.m19298b(ExceptionCode.CRASH_EXCEPTION));
        }
        if (a.m19303a(RtcEngineEvent.EvtType.EVT_TRANSPORT_QUALITY)) {
            C1206c.m19289a().m19223a(context, a.m19298b(RtcEngineEvent.EvtType.EVT_TRANSPORT_QUALITY));
        }
        if (a.m19303a(1102)) {
            C1209e.m19282a().m19223a(context, a.m19298b(1102));
        }
        if (a.m19303a(1400)) {
            C1232d.m19116a(new AbstractRunnableC1233e() { // from class: cn.jiguang.z.b.3
                @Override // cn.jiguang.p125o.AbstractRunnableC1233e
                /* renamed from: a */
                public void mo18816a() {
                    C1253b.m19013a().m19004c(context);
                }
            }, a.m19298b(1400));
        }
        if (a.m19303a(1700)) {
            C1262d.m18988a().m19223a(context, a.m19298b(1700));
        }
        if (a.m19303a(1104)) {
            C1204a.m19293a().m19223a(context, a.m19298b(1104));
        }
        C0975a.m20661a(context, "heartbeat");
        C0978b.m20650a(context, null);
        C0981d.m20646a().m19213b(context);
        C1268f.m18971a().m19213b(context);
        if (a.m19303a(1450)) {
            C1235a.m19075a().m19223a(context, a.m19298b(1450));
        }
    }
}
