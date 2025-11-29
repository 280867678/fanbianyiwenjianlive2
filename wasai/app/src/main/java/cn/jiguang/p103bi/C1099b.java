package cn.jiguang.p103bi;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JDispatchAction;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p067a.C0909a;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p105bk.C1121c;
import cn.jiguang.p112c.C1151a;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p115e.C1177a;
import cn.jiguang.p116f.C1180a;
import cn.jpush.android.api.JPushInterface;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: cn.jiguang.bi.b */
/* loaded from: classes.dex */
public class C1099b {

    /* renamed from: b */
    private static volatile C1099b f5806b;

    /* renamed from: c */
    private static final Object f5807c = new Object();

    /* renamed from: a */
    public static HashMap<String, JDispatchAction> f5805a = new HashMap<>();

    private C1099b() {
        Object a = C1170a.m19598a();
        if (a instanceof HashMap) {
            StringBuilder sb = new StringBuilder();
            sb.append("actiom map size:");
            HashMap<String, String> hashMap = (HashMap) a;
            sb.append(hashMap.size());
            C1037c.m20344c("DispatchActionManager", sb.toString());
            m19985a(hashMap);
            m19986a(JConstants.SDK_TYPE, C1151a.class.getCanonicalName());
        }
    }

    /* renamed from: a */
    private static int m19987a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        String[] split = str.split("\\.");
        return (Integer.parseInt(split[0]) << 16) + (Integer.parseInt(split[1]) << 8) + Integer.parseInt(split[2]);
    }

    /* renamed from: a */
    public static C1099b m19994a() {
        if (f5806b == null) {
            synchronized (f5807c) {
                if (f5806b == null) {
                    f5806b = new C1099b();
                }
            }
        }
        return f5806b;
    }

    /* renamed from: b */
    private void m19981b(Context context, int i, int i2, String str) {
        Intent intent = null;
        try {
            if (i == 0 && i2 == 0) {
                intent = new Intent(JPushInterface.ACTION_REGISTRATION_ID);
                intent.putExtra(JPushInterface.EXTRA_REGISTRATION_ID, str);
            } else if (i == -1 || i == 1) {
                intent = new Intent(JPushInterface.ACTION_CONNECTION_CHANGE);
                if (i == -1) {
                    intent.putExtra(JPushInterface.EXTRA_CONNECTION_CHANGE, false);
                } else {
                    intent.putExtra(JPushInterface.EXTRA_CONNECTION_CHANGE, true);
                }
            }
            if (intent != null) {
                String packageName = context.getPackageName();
                intent.addCategory(packageName);
                intent.setPackage(packageName);
                C1180a.m19504a(context, intent);
            }
        } catch (Throwable th) {
            C1037c.m20337g("DispatchActionManager", "sendToOldPushUser failed:" + th.getMessage());
        }
    }

    /* renamed from: a */
    public byte m19992a(Context context) {
        for (Map.Entry<String, JDispatchAction> entry : f5805a.entrySet()) {
            JDispatchAction value = entry.getValue();
            if (value != null) {
                Object beforLogin = value.beforLogin(context, entry.getKey(), 24, "platformtype");
                if (beforLogin instanceof Byte) {
                    return ((Byte) beforLogin).byteValue();
                }
            }
        }
        return (byte) 0;
    }

    /* renamed from: a */
    public void m19991a(Context context, int i, int i2, String str) {
        for (Map.Entry<String, JDispatchAction> entry : f5805a.entrySet()) {
            JDispatchAction value = entry.getValue();
            if (value != null) {
                value.onEvent(context, entry.getKey(), i, i2, str);
            }
        }
        m19981b(context, i, i2, str);
    }

    /* renamed from: a */
    public void m19990a(Context context, C1121c cVar, ByteBuffer byteBuffer) {
        if (cVar == null) {
            C1037c.m20337g("DispatchActionManager", "Action - dispatchMessage unexcepted - head was null");
            return;
        }
        C1101d a = C1112j.m19892a().m19891a(cVar.f5894e);
        if (a != null) {
            C1037c.m20344c("DispatchActionManager", "dispacth msg with reuqest :" + a);
            JDispatchAction jDispatchAction = f5805a.get(a.f5810c);
            if (jDispatchAction != null) {
                jDispatchAction.dispatchMessage(context, a.f5810c, cVar.f5892c, cVar.f5891b, cVar.f5894e, a.f5809b, byteBuffer);
            }
            Bundle bundle = new Bundle();
            bundle.putLong("rid", cVar.f5894e);
            C1106h.m19962a().m19959a(context, "tcp_a7", bundle);
            return;
        }
        for (Map.Entry<String, JDispatchAction> entry : f5805a.entrySet()) {
            JDispatchAction value = entry.getValue();
            if (value != null && value.isSupportedCMD(entry.getKey(), cVar.f5892c)) {
                value.dispatchMessage(context, entry.getKey(), cVar.f5892c, cVar.f5891b, cVar.f5894e, -1L, byteBuffer);
            }
        }
    }

    /* renamed from: a */
    public void m19989a(Context context, String str, long j, int i) {
        if (TextUtils.isEmpty(str) || !str.equals(JConstants.SDK_TYPE)) {
            JDispatchAction jDispatchAction = f5805a.get(str);
            if (jDispatchAction != null) {
                jDispatchAction.dispatchTimeOutMessage(context, str, j, i);
                return;
            }
            C1037c.m20337g("DispatchActionManager", "not found dispatch action by sdktype:" + str);
        } else if (i == 26) {
            C1114k.m19883a().m19876b(context, j);
        } else if (i == 30 || i == 32) {
            C1177a.m19532b().m19544a(context, i);
        }
    }

    /* renamed from: a */
    public void m19988a(Context context, String str, Bundle bundle) {
        if (bundle == null) {
            C1037c.m20336h("DispatchActionManager", "run action bundle is null");
        } else if (TextUtils.isEmpty(str)) {
            C1037c.m20336h("DispatchActionManager", "run action sdktype is empty");
        } else {
            if (JConstants.SDK_TYPE.contains(str)) {
                str = JConstants.SDK_TYPE;
            }
            JDispatchAction jDispatchAction = f5805a.get(str);
            if (jDispatchAction == null) {
                C1037c.m20336h("DispatchActionManager", "dispacth action is null by sdktype:" + str);
                return;
            }
            jDispatchAction.onActionRun(context, str, bundle.getString("internal_action"), bundle);
        }
    }

    /* renamed from: a */
    public void m19986a(String str, String str2) {
        C1037c.m20344c("DispatchActionManager", "addAction type:" + str + ",action:" + str2);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (!f5805a.containsKey(str)) {
            try {
                Object newInstance = Class.forName(str2).newInstance();
                if (newInstance instanceof JDispatchAction) {
                    f5805a.put(str, (JDispatchAction) newInstance);
                    C1037c.m20344c("DispatchActionManager", "action init:" + newInstance.getClass().getName());
                } else {
                    C1037c.m20337g("DispatchActionManager", "this action is not a JDispatchAction,please check and extends JDispatchAction");
                }
            } catch (Throwable th) {
                C1037c.m20336h("DispatchActionManager", "#unexcepted - instance " + str2 + " class failed:" + th);
            }
        } else {
            C1037c.m20344c("DispatchActionManager", "has same type action");
        }
    }

    /* renamed from: a */
    public void m19985a(HashMap<String, String> hashMap) {
        if (hashMap == null || hashMap.isEmpty()) {
            C1037c.m20337g("DispatchActionManager", "init map is empty");
            return;
        }
        for (Map.Entry<String, String> entry : hashMap.entrySet()) {
            m19986a(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: a */
    public boolean m19993a(int i) {
        for (Map.Entry<String, JDispatchAction> entry : f5805a.entrySet()) {
            JDispatchAction value = entry.getValue();
            if (value != null) {
                try {
                    C1037c.m20342d("DispatchActionManager", "isAllowAction actionType:" + i + ",sdktype:" + entry.getKey() + ",action:" + value.checkAction(entry.getKey(), i));
                    if (!value.checkAction(entry.getKey(), i)) {
                        return false;
                    }
                } catch (Throwable th) {
                    C1037c.m20337g("DispatchActionManager", "isAllowAction error:" + th.getMessage());
                }
            }
        }
        return true;
    }

    /* renamed from: b */
    public String m19983b(int i) {
        for (Map.Entry<String, JDispatchAction> entry : f5805a.entrySet()) {
            JDispatchAction value = entry.getValue();
            if (value != null && value.getRegPriority(entry.getKey()) == i) {
                return value.getSdkVersion(entry.getKey());
            }
        }
        return "";
    }

    /* renamed from: b */
    public String m19982b(Context context) {
        for (Map.Entry<String, JDispatchAction> entry : f5805a.entrySet()) {
            JDispatchAction value = entry.getValue();
            if (value != null) {
                Object beforLogin = value.beforLogin(context, entry.getKey(), 24, "platformregid");
                if (beforLogin instanceof String) {
                    return (String) beforLogin;
                }
            }
        }
        return "";
    }

    /* renamed from: b */
    public String m19980b(String str, String str2) {
        JDispatchAction jDispatchAction = f5805a.get(str);
        if (jDispatchAction != null) {
            String sdkVersion = jDispatchAction.getSdkVersion(str);
            if (!TextUtils.isEmpty(sdkVersion)) {
                return sdkVersion;
            }
            C1037c.m20348a("DispatchActionManager", str + " sdk action sdkversion:" + sdkVersion);
        } else {
            C1037c.m20348a("DispatchActionManager", str + " sdk action is null");
        }
        return str2;
    }

    /* renamed from: b */
    public short m19984b() {
        short regFlag;
        short s = 0;
        for (Map.Entry<String, JDispatchAction> entry : f5805a.entrySet()) {
            JDispatchAction value = entry.getValue();
            if (!(value == null || (regFlag = value.getRegFlag(entry.getKey())) == 0)) {
                s = (short) (s | regFlag);
            }
        }
        return s;
    }

    /* renamed from: c */
    public short m19979c() {
        short loginFlag;
        short s = 0;
        for (Map.Entry<String, JDispatchAction> entry : f5805a.entrySet()) {
            JDispatchAction value = entry.getValue();
            if (!(value == null || (loginFlag = value.getLoginFlag(entry.getKey())) == 0)) {
                s = (short) (s | loginFlag);
            }
        }
        return s;
    }

    /* renamed from: d */
    public Map<Integer, Bundle> m19978d() {
        int i;
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, JDispatchAction> entry : f5805a.entrySet()) {
            Bundle pInfo = entry.getValue().getPInfo(entry.getKey());
            if (pInfo != null && (i = pInfo.getInt("pid", 0)) > 0) {
                hashMap.put(Integer.valueOf(i), pInfo);
            }
        }
        return hashMap;
    }

    /* renamed from: e */
    public String m19977e() {
        StringBuilder sb;
        JDispatchAction value;
        String str = "";
        short s = 3;
        for (Map.Entry<String, JDispatchAction> entry : f5805a.entrySet()) {
            short regPriority = entry.getValue().getRegPriority(entry.getKey());
            if (s < regPriority) {
                s = regPriority;
            }
        }
        C1037c.m20344c("DispatchActionManager", "max reg priority:" + ((int) s));
        for (int i = 0; i <= s; i++) {
            if (i == 3) {
                sb = new StringBuilder();
                sb.append(str);
                str = C0909a.f5192b;
            } else {
                Iterator<Map.Entry<String, JDispatchAction>> it2 = f5805a.entrySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Map.Entry<String, JDispatchAction> next = it2.next();
                    if (next.getValue().getRegPriority(next.getKey()) == i) {
                        str = str + value.getSdkVersion(next.getKey());
                        break;
                    }
                }
                sb = new StringBuilder();
            }
            sb.append(str);
            sb.append("|");
            str = sb.toString();
        }
        return str.substring(0, str.length() - 1);
    }

    /* renamed from: f */
    public String m19976f() {
        JDispatchAction value;
        String str = m19987a(C0909a.f5192b) + "|";
        short s = 0;
        for (Map.Entry<String, JDispatchAction> entry : f5805a.entrySet()) {
            short logPriority = entry.getValue().getLogPriority(entry.getKey());
            if (s < logPriority) {
                s = logPriority;
            }
        }
        C1037c.m20344c("DispatchActionManager", "max login priority:" + ((int) s));
        for (int i = 1; i <= s; i++) {
            Iterator<Map.Entry<String, JDispatchAction>> it2 = f5805a.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    Map.Entry<String, JDispatchAction> next = it2.next();
                    if (next.getValue().getLogPriority(next.getKey()) == i) {
                        str = str + m19987a(value.getSdkVersion(next.getKey()));
                        break;
                    }
                }
            }
            str = str + "|";
        }
        return str.substring(0, str.length() - 1);
    }
}
