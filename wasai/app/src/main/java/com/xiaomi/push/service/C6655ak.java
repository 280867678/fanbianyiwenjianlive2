package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6501g;
import com.xiaomi.push.C6613l;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: com.xiaomi.push.service.ak */
/* loaded from: classes2.dex */
public class C6655ak {

    /* renamed from: a */
    private static boolean f25857a = Log.isLoggable("NCHelper", 3);

    @TargetApi(26)
    /* renamed from: a */
    private static NotificationChannel m739a(String str, NotificationChannel notificationChannel) {
        NotificationChannel notificationChannel2 = new NotificationChannel(str, notificationChannel.getName(), notificationChannel.getImportance());
        notificationChannel2.setDescription(notificationChannel.getDescription());
        notificationChannel2.enableVibration(notificationChannel.shouldVibrate());
        notificationChannel2.enableLights(notificationChannel.shouldShowLights());
        notificationChannel2.setSound(notificationChannel.getSound(), notificationChannel.getAudioAttributes());
        notificationChannel2.setLockscreenVisibility(notificationChannel.getLockscreenVisibility());
        return notificationChannel2;
    }

    /* renamed from: a */
    private static SharedPreferences m747a(Context context) {
        return context.getSharedPreferences("mipush_channel_copy_sp", 0);
    }

    @TargetApi(26)
    /* renamed from: a */
    public static String m743a(C6663ao aoVar) {
        String b = aoVar.m692b();
        try {
            NotificationChannel notificationChannel = new NotificationChannel(b, C6501g.m1800b(aoVar.m712a(), aoVar.m711a()), 3);
            if (f25857a) {
                m740a("create default channel:" + notificationChannel);
            }
            m742a(aoVar, notificationChannel);
        } catch (Exception e) {
            AbstractC6188c.m3172a("NCHelper", "create default channel error " + e);
        }
        return b;
    }

    @TargetApi(26)
    /* renamed from: a */
    public static String m741a(C6663ao aoVar, String str, CharSequence charSequence, String str2, int i, int i2, String str3) {
        String a = aoVar.m698a(str);
        try {
            if (f25857a) {
                m740a("createChannel: appChannelId:" + a + " serverChannelId:" + str + " serverChannelName:" + ((Object) charSequence) + " serverChannelDesc:" + str2 + " serverChannelNotifyType:" + i + " serverChannelName:" + ((Object) charSequence) + " serverChannelImportance:" + i2 + " channelSoundStr:" + str3);
            }
            NotificationChannel notificationChannel = new NotificationChannel(a, charSequence, i2);
            notificationChannel.setDescription(str2);
            boolean z = false;
            notificationChannel.enableVibration((i & 2) != 0);
            if ((i & 4) != 0) {
                z = true;
            }
            notificationChannel.enableLights(z);
            if ((i & 1) == 0) {
                notificationChannel.setSound(null, null);
            } else if (!TextUtils.isEmpty(str3)) {
                if (str3.startsWith("android.resource://" + aoVar.m711a())) {
                    notificationChannel.setSound(Uri.parse(str3), Notification.AUDIO_ATTRIBUTES_DEFAULT);
                }
            }
            if (f25857a) {
                m740a("create channel:" + notificationChannel);
            }
            m742a(aoVar, notificationChannel);
        } catch (Exception e) {
            AbstractC6188c.m3172a("NCHelper", "create channel error " + e);
        }
        return a;
    }

    /* renamed from: a */
    public static void m746a(Context context, String str) {
        if (C6613l.m933a(context) && !TextUtils.isEmpty(str)) {
            try {
                C6663ao a = C6663ao.m702a(context, str);
                Set<String> keySet = m747a(context).getAll().keySet();
                ArrayList arrayList = new ArrayList();
                for (String str2 : keySet) {
                    if (a.m696a(str2)) {
                        arrayList.add(str2);
                        if (f25857a) {
                            m740a("delete channel copy record:" + str2);
                        }
                    }
                }
                m744a(context, arrayList);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private static void m744a(Context context, List<String> list) {
        if (f25857a) {
            m740a("deleteCopiedChannelRecord:" + list);
        }
        if (!list.isEmpty()) {
            SharedPreferences.Editor edit = m747a(context).edit();
            for (String str : list) {
                edit.remove(str);
            }
            edit.apply();
        }
    }

    @TargetApi(26)
    /* renamed from: a */
    private static void m742a(C6663ao aoVar, NotificationChannel notificationChannel) {
        if (aoVar == null || notificationChannel == null) {
            throw new Exception("params cannot be null");
        } else if (!TextUtils.isEmpty(notificationChannel.getId())) {
            Context a = aoVar.m712a();
            String id = notificationChannel.getId();
            String a2 = C6663ao.m695a(id, aoVar.m711a());
            if (f25857a) {
                m740a("appChannelId:" + id + " oldChannelId:" + a2);
            }
            if (!C6613l.m933a(a) || TextUtils.equals(id, a2)) {
                NotificationChannel a3 = aoVar.m699a(id);
                if (f25857a) {
                    m740a("elseLogic getNotificationChannel:" + a3);
                }
                if (a3 != null) {
                    return;
                }
            } else {
                NotificationManager notificationManager = (NotificationManager) a.getSystemService("notification");
                NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel(a2);
                NotificationChannel a4 = aoVar.m699a(id);
                if (f25857a) {
                    m740a("xmsfChannel:" + notificationChannel2);
                    m740a("appChannel:" + a4);
                }
                if (notificationChannel2 != null) {
                    NotificationChannel a5 = m739a(id, notificationChannel2);
                    if (f25857a) {
                        m740a("copyXmsf copyXmsfChannel:" + a5);
                    }
                    if (a4 != null) {
                        aoVar.m705a(a5, !m749a(a4));
                    } else {
                        aoVar.m706a(a5);
                    }
                    m738b(a, id);
                    notificationManager.deleteNotificationChannel(a2);
                    return;
                } else if (a4 != null) {
                    if (!m745a(a, id) && m748a(notificationChannel, a4)) {
                        if (f25857a) {
                            m740a("appHack updateNotificationChannel:" + notificationChannel);
                        }
                        aoVar.m705a(notificationChannel, !m749a(a4));
                        return;
                    }
                    return;
                } else if (f25857a) {
                    m740a("appHack createNotificationChannel:" + notificationChannel);
                }
            }
            aoVar.m706a(notificationChannel);
        } else {
            throw new Exception("serverChannel id cannot be empty");
        }
    }

    /* renamed from: a */
    private static void m740a(String str) {
        AbstractC6188c.m3172a("NCHelper", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m749a(android.app.NotificationChannel r5) {
        /*
            r0 = 0
            java.lang.String r1 = "getUserLockedFields"
            java.lang.Object[] r2 = new java.lang.Object[r0]     // Catch: Exception -> 0x0032
            java.lang.Object r1 = com.xiaomi.push.C6340bh.m2541b(r5, r1, r2)     // Catch: Exception -> 0x0032
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: Exception -> 0x0032
            int r1 = r1.intValue()     // Catch: Exception -> 0x0032
            boolean r2 = com.xiaomi.push.service.C6655ak.f25857a     // Catch: Exception -> 0x0030
            if (r2 == 0) goto L_0x004a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: Exception -> 0x0030
            r2.<init>()     // Catch: Exception -> 0x0030
            java.lang.String r3 = "isUserLockedChannel:"
            r2.append(r3)     // Catch: Exception -> 0x0030
            r2.append(r1)     // Catch: Exception -> 0x0030
            java.lang.String r3 = " "
            r2.append(r3)     // Catch: Exception -> 0x0030
            r2.append(r5)     // Catch: Exception -> 0x0030
            java.lang.String r5 = r2.toString()     // Catch: Exception -> 0x0030
            m740a(r5)     // Catch: Exception -> 0x0030
            goto L_0x004a
        L_0x0030:
            r5 = move-exception
            goto L_0x0034
        L_0x0032:
            r5 = move-exception
            r1 = 0
        L_0x0034:
            java.lang.String r2 = "NCHelper"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "is user locked error"
            r3.append(r4)
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3172a(r2, r5)
        L_0x004a:
            if (r1 <= 0) goto L_0x004d
            r0 = 1
        L_0x004d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C6655ak.m749a(android.app.NotificationChannel):boolean");
    }

    @TargetApi(26)
    /* renamed from: a */
    private static boolean m748a(NotificationChannel notificationChannel, NotificationChannel notificationChannel2) {
        boolean z;
        boolean z2 = false;
        if (notificationChannel == null || notificationChannel2 == null) {
            return false;
        }
        if (!TextUtils.equals(notificationChannel.getName(), notificationChannel2.getName())) {
            if (f25857a) {
                m740a("appHack channelConfigLowerCompare:getName");
            }
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.equals(notificationChannel.getDescription(), notificationChannel2.getDescription())) {
            if (f25857a) {
                m740a("appHack channelConfigLowerCompare:getDescription");
            }
            z = true;
        }
        if (notificationChannel.getImportance() != notificationChannel2.getImportance()) {
            notificationChannel.setImportance(Math.min(notificationChannel.getImportance(), notificationChannel2.getImportance()));
            if (f25857a) {
                m740a("appHack channelConfigLowerCompare:getImportance  " + notificationChannel.getImportance() + " " + notificationChannel2.getImportance());
            }
            z = true;
        }
        if (notificationChannel.shouldVibrate() != notificationChannel2.shouldVibrate()) {
            notificationChannel.enableVibration(false);
            if (f25857a) {
                m740a("appHack channelConfigLowerCompare:enableVibration");
            }
            z = true;
        }
        if (notificationChannel.shouldShowLights() != notificationChannel2.shouldShowLights()) {
            notificationChannel.enableLights(false);
            if (f25857a) {
                m740a("appHack channelConfigLowerCompare:enableLights");
            }
            z = true;
        }
        boolean z3 = notificationChannel.getSound() != null;
        if (notificationChannel2.getSound() != null) {
            z2 = true;
        }
        if (z3 != z2) {
            notificationChannel.setSound(null, null);
            if (f25857a) {
                m740a("appHack channelConfigLowerCompare:setSound");
            }
            z = true;
        }
        if (f25857a) {
            m740a("appHack channelConfigLowerCompare:isDifferent:" + z);
        }
        return z;
    }

    /* renamed from: a */
    private static boolean m745a(Context context, String str) {
        if (f25857a) {
            m740a("checkCopeidChannel:newFullChannelId:" + str + "  " + m747a(context).getBoolean(str, false));
        }
        return m747a(context).getBoolean(str, false);
    }

    /* renamed from: b */
    private static void m738b(Context context, String str) {
        if (f25857a) {
            m740a("recordCopiedChannel:" + str);
        }
        m747a(context).edit().putBoolean(str, true).apply();
    }
}
