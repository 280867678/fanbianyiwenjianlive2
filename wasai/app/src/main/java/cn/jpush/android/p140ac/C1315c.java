package cn.jpush.android.p140ac;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.asus.C1339b;
import cn.jpush.android.cache.C1351Sp;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.cache.Key;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.ActionHelper;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.AbstractRunnableC1327e;
import cn.jpush.android.p153m.C1392a;
import cn.jpush.android.p166y.C1523a;
import cn.jpush.android.p166y.C1526c;
import cn.jpush.android.service.PushReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: cn.jpush.android.ac.c */
/* loaded from: classes.dex */
public class C1315c {

    /* renamed from: d */
    private static C1315c f6501d;

    /* renamed from: a */
    private List<JThirdPlatFormInterface> f6503a = new ArrayList();

    /* renamed from: c */
    private boolean f6504c;

    /* renamed from: b */
    private static Map<String, Byte> f6500b = new HashMap();

    /* renamed from: e */
    private static final Object f6502e = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jpush.android.ac.c$a */
    /* loaded from: classes.dex */
    public class C1319a {

        /* renamed from: a */
        String f6513a;

        /* renamed from: b */
        int f6514b;

        /* renamed from: c */
        String f6515c;

        /* renamed from: d */
        byte f6516d;

        C1319a() {
        }

        public String toString() {
            return "ThirdMessage{msgid='" + this.f6513a + "', notiId=" + this.f6514b + ", content='" + this.f6515c + "', platform=" + ((int) this.f6516d) + '}';
        }
    }

    static {
        f6500b.put("cn.jpush.android.thirdpush.meizu.MeizuPushManager", (byte) 3);
        f6500b.put("cn.jpush.android.thirdpush.xiaomi.XMPushManager", (byte) 1);
        f6500b.put("cn.jpush.android.thirdpush.huawei.HWPushManager", (byte) 2);
        f6500b.put("cn.jpush.android.thirdpush.fcm.FCMPushManager", (byte) 8);
        f6500b.put("cn.jpush.android.thridpush.oppo.OPushManager", (byte) 4);
        f6500b.put("cn.jpush.android.thirdpush.vivo.VivoPushManager", (byte) 5);
        f6500b.put(C1339b.class.getName(), (byte) 6);
    }

    private C1315c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C1319a m18691a(Bundle bundle) {
        C1319a aVar;
        if (bundle != null) {
            aVar = new C1319a();
            aVar.f6515c = bundle.getString("data");
            aVar.f6513a = bundle.getString(JThirdPlatFormInterface.KEY_MSG_ID);
            aVar.f6514b = bundle.getInt(JThirdPlatFormInterface.KEY_NOTI_ID, 0);
            aVar.f6516d = bundle.getByte("platform", (byte) -1).byteValue();
        } else {
            aVar = null;
        }
        Logger.m18398d("ThirdPushManager", "parse third messgae:" + aVar);
        return aVar;
    }

    /* renamed from: a */
    public static C1315c m18700a() {
        if (f6501d == null) {
            synchronized (f6502e) {
                if (f6501d == null) {
                    f6501d = new C1315c();
                }
            }
        }
        return f6501d;
    }

    /* renamed from: a */
    private void m18695a(Context context, JThirdPlatFormInterface jThirdPlatFormInterface) {
        if (jThirdPlatFormInterface != null && jThirdPlatFormInterface.isNeedClearToken(context)) {
            byte romType = jThirdPlatFormInterface.getRomType(context);
            C1351Sp.set(context, Key.ThirdPush_RegUpload(romType).set(false));
            C1351Sp.set(context, Key.ThirdPush_RegID(romType).set(null));
        }
    }

    /* renamed from: a */
    private void m18694a(Context context, JThirdPlatFormInterface jThirdPlatFormInterface, String str) {
        Logger.m18398d("ThirdPushManager", "sendBroadCastToUploadToken:" + str);
        String token = jThirdPlatFormInterface.getToken(context);
        if (!TextUtils.isEmpty(token)) {
            m18688b(context, jThirdPlatFormInterface.getRomType(context), token);
            return;
        }
        try {
            Intent intent = new Intent(context, PushReceiver.class);
            intent.setAction(str);
            Bundle bundle = new Bundle();
            bundle.putString("sdktype", JPushConstants.SDK_TYPE);
            bundle.putByte("platform", jThirdPlatFormInterface.getRomType(context));
            intent.putExtras(bundle);
            intent.setPackage(context.getPackageName());
            context.sendBroadcast(intent);
        } catch (Throwable th) {
            Logger.m18387ww("ThirdPushManager", "send " + str + " failed:" + th);
        }
    }

    /* renamed from: b */
    private void m18688b(Context context, byte b, String str) {
        Logger.m18391ii("ThirdPushManager", "[uploadInService] regid:" + str + ",romtype:" + ((int) b));
        m18699a(context);
        for (JThirdPlatFormInterface jThirdPlatFormInterface : this.f6503a) {
            if (jThirdPlatFormInterface.getRomType(context) == b) {
                m18695a(context, jThirdPlatFormInterface);
                m18685c(context, b, str);
            }
        }
    }

    /* renamed from: c */
    private void m18685c(Context context, byte b, String str) {
        Logger.m18398d("ThirdPushManager", "sendUpdateRegIDRequest, WhichPlatform:" + ((int) b) + ",regID:" + str);
        C1351Sp.set(context, Key.ThirdPush_RegUpload(b).set(false));
        C1351Sp.set(context, Key.ThirdPush_RegID(b).set(str));
        C1312a.m18714a().m18712a(context, b, str);
    }

    /* renamed from: j */
    private void m18678j(Context context) {
        Object newInstance;
        Logger.m18398d("ThirdPushManager", "[loadThirdPush]");
        for (Map.Entry<String, Byte> entry : f6500b.entrySet()) {
            try {
                Class classInPlugin = entry.getValue().byteValue() == 6 ? ActionHelper.getInstance().getClassInPlugin(entry.getKey()) : null;
                if (classInPlugin == null) {
                    classInPlugin = context.getClassLoader().loadClass(entry.getKey());
                }
                if (!(classInPlugin == null || (newInstance = classInPlugin.newInstance()) == null || !(newInstance instanceof JThirdPlatFormInterface))) {
                    ((JThirdPlatFormInterface) newInstance).init(context);
                    if (((JThirdPlatFormInterface) newInstance).isSupport(context)) {
                        this.f6503a.add((JThirdPlatFormInterface) newInstance);
                    } else {
                        Byte value = entry.getValue();
                        C1351Sp.set(context, Key.ThirdPush_RegID(value.byteValue()).set(null));
                        C1351Sp.set(context, Key.ThirdPush_RegUpload(value.byteValue()).set(false));
                    }
                }
            } catch (Throwable th) {
                Byte value2 = entry.getValue();
                C1351Sp.set(context, Key.ThirdPush_RegID(value2.byteValue()).set(null));
                C1351Sp.set(context, Key.ThirdPush_RegUpload(value2.byteValue()).set(false));
                if ((th instanceof RuntimeException) && th.getMessage().contains("Please check") && JCoreManager.getDebugMode()) {
                    if (C1392a.f6836c >= 238) {
                        JCoreHelper.futureExecutor(context, new AbstractRunnableC1327e("ThirdPushManager#loadThirdPush") { // from class: cn.jpush.android.ac.c.1
                            @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
                            /* renamed from: a */
                            public void mo17533a() {
                                throw new RuntimeException(th);
                            }
                        });
                    } else {
                        new Thread(new Runnable() { // from class: cn.jpush.android.ac.c.2
                            @Override // java.lang.Runnable
                            public void run() {
                                throw new RuntimeException(th);
                            }
                        }).start();
                    }
                }
                Logger.m18388w("ThirdPushManager", "loadThirdPush error:" + th.getMessage());
            }
        }
        if (Build.VERSION.SDK_INT >= 26 && !this.f6503a.isEmpty()) {
            C1523a.m17623a(context);
        }
    }

    /* renamed from: a */
    public byte m18693a(Context context, String str) {
        if (!C1392a.m18288a()) {
            return (byte) -1;
        }
        for (JThirdPlatFormInterface jThirdPlatFormInterface : this.f6503a) {
            byte romType = jThirdPlatFormInterface.getRomType(context);
            if (romType == 1) {
                int nofiticationID = JThirdPlatFormInterface.getNofiticationID(str, romType);
                Logger.m18398d("ThirdPushManager", "clearThirdNotificaiton msgid:" + str + ",  romType:" + ((int) romType) + " , notificationId:" + nofiticationID);
                jThirdPlatFormInterface.clearNotification(context, nofiticationID);
                return romType;
            }
        }
        return (byte) -1;
    }

    /* renamed from: a */
    public synchronized void m18699a(Context context) {
        if (!this.f6504c) {
            if (context != null) {
                try {
                    Class.forName("cn.jpush.android.dy.JPushThirdDyManager").getDeclaredMethod("loadByJPush", Context.class).invoke(null, context);
                } catch (Throwable unused) {
                }
                m18678j(context);
                this.f6504c = true;
            }
        }
    }

    /* renamed from: a */
    public void m18698a(Context context, byte b, String str) {
        if (C1392a.m18288a()) {
            if (context == null) {
                context = JPushConstants.mApplicationContext;
            }
            if (context == null) {
                Logger.m18396e("ThirdPushManager", "context was null");
                return;
            }
            Logger.m18391ii("ThirdPushManager", "uploadRegID regid:" + str);
            m18699a(context);
            Bundle bundle = new Bundle();
            bundle.putString(JThirdPlatFormInterface.KEY_TOKEN, str);
            bundle.putByte("platform", b);
            JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "third_push_upload_regid", bundle);
        }
    }

    /* renamed from: a */
    public void m18697a(Context context, int i, String str) {
        try {
            Logger.m18397dd("ThirdPushManager", "[callBackTokenToUser] platform:" + i + ",token:" + str);
            Bundle bundle = new Bundle();
            bundle.putInt("platform", i);
            bundle.putString(JThirdPlatFormInterface.KEY_TOKEN, str);
            C1526c.m17599a(context, 10000, 0, "", bundle);
        } catch (Throwable th) {
            Logger.m18387ww("ThirdPushManager", "callBackTokenToUser failed:" + th.getMessage());
        }
    }

    /* renamed from: a */
    public void m18696a(Context context, Bundle bundle) {
        if (context == null) {
            context = JPushConstants.mApplicationContext;
        }
        if (context == null) {
            Logger.m18396e("ThirdPushManager", "context was null");
        } else if (bundle == null) {
            Logger.m18387ww("ThirdPushManager", "bundle is null");
        } else {
            m18688b(context, bundle.getByte("platform", (byte) 0).byteValue(), bundle.getString(JThirdPlatFormInterface.KEY_TOKEN));
        }
    }

    /* renamed from: a */
    public void m18692a(final Context context, final String str, final Bundle bundle) {
        try {
            Logger.m18397dd("ThirdPushManager", "doAction,action:" + str + ",bundle:" + bundle + ",enable:" + C1392a.m18288a());
            if (C1392a.m18288a()) {
                JCoreHelper.majorExecutor(context, "ThirdPushManager", new AbstractRunnableC1327e("ThirdPushManager#doAction") { // from class: cn.jpush.android.ac.c.3
                    @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
                    /* renamed from: a */
                    public void mo17533a() {
                        try {
                            if (!TextUtils.isEmpty(str)) {
                                if (str.equals(JThirdPlatFormInterface.ACTION_NOTIFICATION_ARRIVED)) {
                                    C1319a a = C1315c.this.m18691a(bundle);
                                    if (a != null) {
                                        C1314b.m18703a(context, a.f6515c, a.f6513a, a.f6514b, a.f6516d, 1);
                                    }
                                } else if (str.equals(JThirdPlatFormInterface.ACTION_NOTIFICATION_CLCKED)) {
                                    C1319a a2 = C1315c.this.m18691a(bundle);
                                    if (a2 != null) {
                                        C1314b.m18703a(context, a2.f6515c, a2.f6513a, a2.f6514b, a2.f6516d, 0);
                                    }
                                } else if (str.equals(JThirdPlatFormInterface.ACTION_NOTIFICATION_UN_SHOW)) {
                                    C1319a a3 = C1315c.this.m18691a(bundle);
                                    if (a3 != null) {
                                        C1314b.m18703a(context, a3.f6515c, a3.f6513a, a3.f6514b, a3.f6516d, 2);
                                    }
                                } else if (!str.equals(JThirdPlatFormInterface.ACTION_NOTIFICATION_SHOW) && str.equals(JThirdPlatFormInterface.ACTION_REGISTER_TOKEN) && bundle != null) {
                                    String string = bundle.getString(JThirdPlatFormInterface.KEY_TOKEN);
                                    C1315c.this.m18698a(context, bundle.getByte("platform", (byte) -1).byteValue(), string);
                                }
                            }
                        } catch (Throwable th) {
                            Logger.m18387ww("ThirdPushManager", "doAction failed internal:" + th.getMessage());
                        }
                    }
                });
            }
        } catch (Throwable th) {
            Logger.m18387ww("ThirdPushManager", "doAction failed:" + th.getMessage());
        }
    }

    /* renamed from: b */
    public void m18689b(Context context) {
        if (C1392a.m18288a()) {
            m18699a(context);
            if (!C1352a.m18471d(context.getApplicationContext())) {
                for (JThirdPlatFormInterface jThirdPlatFormInterface : this.f6503a) {
                    try {
                        jThirdPlatFormInterface.register(context);
                    } catch (Throwable th) {
                        Logger.m18386ww("ThirdPushManager", "Third push register failed#", th);
                    }
                }
                return;
            }
            Logger.m18398d("ThirdPushManager", "push has close");
        }
    }

    /* renamed from: b */
    public void m18687b(Context context, Bundle bundle) {
        if (!C1392a.m18288a()) {
            Logger.m18397dd("ThirdPushManager", "[refreshToken] third disabled");
            return;
        }
        m18699a(context);
        byte byteValue = bundle.getByte("platform", (byte) -1).byteValue();
        if (byteValue <= 0) {
            Logger.m18388w("ThirdPushManager", "refreshToken romtype is <= 0");
            return;
        }
        Logger.m18397dd("ThirdPushManager", "[refreshToken] romType: " + ((int) byteValue));
        for (JThirdPlatFormInterface jThirdPlatFormInterface : this.f6503a) {
            if (jThirdPlatFormInterface.getRomType(context) == byteValue) {
                String token = jThirdPlatFormInterface.getToken(context);
                if (!TextUtils.isEmpty(token)) {
                    m18698a(context, byteValue, token);
                } else {
                    jThirdPlatFormInterface.register(context);
                }
            }
        }
    }

    /* renamed from: c */
    public void m18686c(Context context) {
        if (C1392a.m18288a()) {
            m18699a(context);
            for (JThirdPlatFormInterface jThirdPlatFormInterface : this.f6503a) {
                jThirdPlatFormInterface.resumePush(context);
            }
        }
    }

    /* renamed from: d */
    public void m18684d(Context context) {
        if (C1392a.m18288a()) {
            m18699a(context);
            for (JThirdPlatFormInterface jThirdPlatFormInterface : this.f6503a) {
                jThirdPlatFormInterface.stopPush(context);
            }
        }
    }

    /* renamed from: e */
    public byte m18683e(Context context) {
        int i;
        byte b = 0;
        if (!C1392a.m18288a()) {
            return (byte) 0;
        }
        m18699a(context);
        for (JThirdPlatFormInterface jThirdPlatFormInterface : this.f6503a) {
            byte romType = jThirdPlatFormInterface.getRomType(context);
            b = (byte) (b | romType);
            byte b2 = romType;
            String str = (String) C1351Sp.get(context, Key.ThirdPush_RegID(b2));
            boolean booleanValue = ((Boolean) C1351Sp.get(context, Key.ThirdPush_RegUpload(b2))).booleanValue();
            if (jThirdPlatFormInterface.getRomType(context) == 8) {
                b = (byte) (b | 8);
                if (booleanValue && !TextUtils.isEmpty(str)) {
                    i = b | 32;
                    b = (byte) i;
                }
            } else {
                if (jThirdPlatFormInterface.getRomType(context) == 2) {
                    b = (byte) (b | 64);
                }
                if (!booleanValue || TextUtils.isEmpty(str)) {
                    i = b | 128;
                    b = (byte) i;
                }
            }
        }
        Logger.m18398d("ThirdPushManager", "getRomType,romType:" + ((int) b));
        return b;
    }

    /* renamed from: f */
    public String m18682f(Context context) {
        if (!C1392a.m18288a()) {
            return null;
        }
        for (JThirdPlatFormInterface jThirdPlatFormInterface : this.f6503a) {
            if (jThirdPlatFormInterface.getRomType(context) != 8) {
                return (String) C1351Sp.get(context, Key.ThirdPush_RegID(jThirdPlatFormInterface.getRomType(context)));
            }
        }
        return null;
    }

    /* renamed from: g */
    public void m18681g(Context context) {
        try {
            if (this.f6503a != null && !this.f6503a.isEmpty()) {
                for (JThirdPlatFormInterface jThirdPlatFormInterface : this.f6503a) {
                    m18685c(context, jThirdPlatFormInterface.getRomType(context), null);
                }
                return;
            }
            if (f6500b != null) {
                for (Byte b : f6500b.values()) {
                    C1351Sp.set(context, Key.ThirdPush_RegUpload(b.byteValue()).set(false));
                    C1351Sp.set(context, Key.ThirdPush_RegID(b.byteValue()).set(null));
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: h */
    public void m18680h(Context context) {
        if (C1392a.m18288a()) {
            if (context == null) {
                context = JPushConstants.mApplicationContext;
            }
            if (context == null) {
                Logger.m18396e("ThirdPushManager", "context was null");
                return;
            }
            m18699a(context);
            Logger.m18391ii("ThirdPushManager", "uploadRegIdAfterLogin");
            for (JThirdPlatFormInterface jThirdPlatFormInterface : this.f6503a) {
                m18694a(context, jThirdPlatFormInterface, JThirdPlatFormInterface.ACTION_PLUGIN_PALTFORM_REFRESSH_REGID);
            }
        }
    }

    /* renamed from: i */
    public void m18679i(Context context) {
        Logger.m18397dd("ThirdPushManager", "reRegisterInPushReceiver");
        m18699a(context);
        for (JThirdPlatFormInterface jThirdPlatFormInterface : this.f6503a) {
            m18694a(context, jThirdPlatFormInterface, JThirdPlatFormInterface.ACTION_PLUGIN_PALTFORM_REFRESSH_REGID);
        }
    }
}
