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
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferService;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16978g;
import com.xiaomi.push.C17063it;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: com.xiaomi.push.service.m */
/* loaded from: classes3.dex */
public class C17208m {

    /* renamed from: a */
    private static boolean f54777a = Log.isLoggable("NCHelper", 3);

    @TargetApi(26)
    /* renamed from: a */
    private static NotificationChannel m19165a(String str, NotificationChannel notificationChannel) {
        NotificationChannel notificationChannel2 = new NotificationChannel(str, notificationChannel.getName(), notificationChannel.getImportance());
        notificationChannel2.setDescription(notificationChannel.getDescription());
        notificationChannel2.enableVibration(notificationChannel.shouldVibrate());
        notificationChannel2.enableLights(notificationChannel.shouldShowLights());
        notificationChannel2.setSound(notificationChannel.getSound(), notificationChannel.getAudioAttributes());
        notificationChannel2.setLockscreenVisibility(notificationChannel.getLockscreenVisibility());
        return notificationChannel2;
    }

    /* renamed from: a */
    private static SharedPreferences m19172a(Context context) {
        return context.getSharedPreferences("mipush_channel_copy_sp", 0);
    }

    @TargetApi(26)
    /* renamed from: a */
    public static String m19169a(C17216q qVar) {
        String c = qVar.m19122c();
        try {
            NotificationChannel notificationChannel = new NotificationChannel(c, C16978g.m20448f(qVar.m19138a(), qVar.m19126b()), 3);
            if (f54777a) {
                m19166a("create default channel:" + notificationChannel);
            }
            m19168a(qVar, notificationChannel);
        } catch (Exception e) {
            AbstractC16662c.m22022a("NCHelper", "create default channel error " + e);
        }
        return c;
    }

    @TargetApi(26)
    /* renamed from: a */
    public static String m19167a(C17216q qVar, String str, CharSequence charSequence, String str2, int i, int i2, String str3) {
        String b = qVar.m19124b(str);
        try {
            if (f54777a) {
                m19166a("createChannel: appChannelId:" + b + " serverChannelId:" + str + " serverChannelName:" + ((Object) charSequence) + " serverChannelDesc:" + str2 + " serverChannelNotifyType:" + i + " serverChannelName:" + ((Object) charSequence) + " serverChannelImportance:" + i2 + " channelSoundStr:" + str3);
            }
            NotificationChannel notificationChannel = new NotificationChannel(b, charSequence, i2);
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
                if (str3.startsWith("android.resource://" + qVar.m19126b())) {
                    notificationChannel.setSound(Uri.parse(str3), Notification.AUDIO_ATTRIBUTES_DEFAULT);
                }
            }
            if (f54777a) {
                m19166a("create channel:" + notificationChannel);
            }
            m19168a(qVar, notificationChannel);
        } catch (Exception e) {
            AbstractC16662c.m22022a("NCHelper", "create channel error " + e);
        }
        return b;
    }

    /* renamed from: a */
    public static void m19171a(Context context, String str) {
        if (C17063it.m19710a(context) && !TextUtils.isEmpty(str)) {
            try {
                C17216q a = C17216q.m19132a(context, str);
                Set<String> keySet = m19172a(context).getAll().keySet();
                ArrayList arrayList = new ArrayList();
                for (String str2 : keySet) {
                    if (a.m19130a(str2)) {
                        arrayList.add(str2);
                        if (f54777a) {
                            m19166a("delete channel copy record:" + str2);
                        }
                    }
                }
                m19170a(context, arrayList);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private static void m19170a(Context context, List<String> list) {
        if (f54777a) {
            m19166a("deleteCopiedChannelRecord:" + list);
        }
        if (!list.isEmpty()) {
            SharedPreferences.Editor edit = m19172a(context).edit();
            for (String str : list) {
                edit.remove(str);
            }
            edit.apply();
        }
    }

    @TargetApi(26)
    /* renamed from: a */
    private static void m19168a(C17216q qVar, NotificationChannel notificationChannel) {
        if (qVar == null || notificationChannel == null) {
            throw new Exception("params cannot be null");
        } else if (!TextUtils.isEmpty(notificationChannel.getId())) {
            Context a = qVar.m19138a();
            String id = notificationChannel.getId();
            String a2 = C17216q.m19129a(id, qVar.m19126b());
            if (f54777a) {
                m19166a("appChannelId:" + id + " oldChannelId:" + a2);
            }
            if (!C17063it.m19710a(a) || TextUtils.equals(id, a2)) {
                NotificationChannel c = qVar.m19121c(id);
                if (f54777a) {
                    m19166a("elseLogic getNotificationChannel:" + c);
                }
                if (c != null) {
                    return;
                }
            } else {
                NotificationManager notificationManager = (NotificationManager) a.getSystemService(TransferService.f7606c);
                NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel(a2);
                NotificationChannel c2 = qVar.m19121c(id);
                if (f54777a) {
                    m19166a("xmsfChannel:" + notificationChannel2);
                    m19166a("appChannel:" + c2);
                }
                if (notificationChannel2 != null) {
                    NotificationChannel a3 = m19165a(id, notificationChannel2);
                    if (f54777a) {
                        m19166a("copyXmsf copyXmsfChannel:" + a3);
                    }
                    if (c2 != null) {
                        qVar.m19134a(a3, !m19174a(c2));
                    } else {
                        qVar.m19135a(a3);
                    }
                    m19164b(a, id);
                    notificationManager.deleteNotificationChannel(a2);
                    return;
                } else if (c2 != null) {
                    if (!m19163c(a, id) && m19173a(notificationChannel, c2)) {
                        if (f54777a) {
                            m19166a("appHack updateNotificationChannel:" + notificationChannel);
                        }
                        qVar.m19134a(notificationChannel, !m19174a(c2));
                        return;
                    }
                    return;
                } else if (f54777a) {
                    m19166a("appHack createNotificationChannel:" + notificationChannel);
                }
            }
            qVar.m19135a(notificationChannel);
        } else {
            throw new Exception("serverChannel id cannot be empty");
        }
    }

    /* renamed from: a */
    private static void m19166a(String str) {
        AbstractC16662c.m22022a("NCHelper", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m19174a(android.app.NotificationChannel r4) {
        /*
            r0 = 0
            java.lang.String r1 = "getUserLockedFields"
            java.lang.Object[] r2 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L32
            java.lang.Object r1 = com.xiaomi.push.C16793an.m21375b(r4, r1, r2)     // Catch: java.lang.Exception -> L32
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L32
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L32
            boolean r2 = com.xiaomi.push.service.C17208m.f54777a     // Catch: java.lang.Exception -> L30
            if (r2 == 0) goto L4a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L30
            r2.<init>()     // Catch: java.lang.Exception -> L30
            java.lang.String r3 = "isUserLockedChannel:"
            r2.append(r3)     // Catch: java.lang.Exception -> L30
            r2.append(r1)     // Catch: java.lang.Exception -> L30
            java.lang.String r3 = " "
            r2.append(r3)     // Catch: java.lang.Exception -> L30
            r2.append(r4)     // Catch: java.lang.Exception -> L30
            java.lang.String r4 = r2.toString()     // Catch: java.lang.Exception -> L30
            m19166a(r4)     // Catch: java.lang.Exception -> L30
            goto L4a
        L30:
            r4 = move-exception
            goto L34
        L32:
            r4 = move-exception
            r1 = 0
        L34:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "is user locked error"
            r2.append(r3)
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            java.lang.String r2 = "NCHelper"
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22022a(r2, r4)
        L4a:
            if (r1 <= 0) goto L4d
            r0 = 1
        L4d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C17208m.m19174a(android.app.NotificationChannel):boolean");
    }

    @TargetApi(26)
    /* renamed from: a */
    private static boolean m19173a(NotificationChannel notificationChannel, NotificationChannel notificationChannel2) {
        boolean z;
        boolean z2 = false;
        if (notificationChannel == null || notificationChannel2 == null) {
            return false;
        }
        if (!TextUtils.equals(notificationChannel.getName(), notificationChannel2.getName())) {
            if (f54777a) {
                m19166a("appHack channelConfigLowerCompare:getName");
            }
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.equals(notificationChannel.getDescription(), notificationChannel2.getDescription())) {
            if (f54777a) {
                m19166a("appHack channelConfigLowerCompare:getDescription");
            }
            z = true;
        }
        if (notificationChannel.getImportance() != notificationChannel2.getImportance()) {
            notificationChannel.setImportance(Math.min(notificationChannel.getImportance(), notificationChannel2.getImportance()));
            if (f54777a) {
                m19166a("appHack channelConfigLowerCompare:getImportance  " + notificationChannel.getImportance() + ConstantUtils.PLACEHOLDER_STR_ONE + notificationChannel2.getImportance());
            }
            z = true;
        }
        if (notificationChannel.shouldVibrate() != notificationChannel2.shouldVibrate()) {
            notificationChannel.enableVibration(false);
            if (f54777a) {
                m19166a("appHack channelConfigLowerCompare:enableVibration");
            }
            z = true;
        }
        if (notificationChannel.shouldShowLights() != notificationChannel2.shouldShowLights()) {
            notificationChannel.enableLights(false);
            if (f54777a) {
                m19166a("appHack channelConfigLowerCompare:enableLights");
            }
            z = true;
        }
        boolean z3 = notificationChannel.getSound() != null;
        if (notificationChannel2.getSound() != null) {
            z2 = true;
        }
        if (z3 != z2) {
            notificationChannel.setSound(null, null);
            if (f54777a) {
                m19166a("appHack channelConfigLowerCompare:setSound");
            }
            z = true;
        }
        if (f54777a) {
            m19166a("appHack channelConfigLowerCompare:isDifferent:" + z);
        }
        return z;
    }

    /* renamed from: b */
    private static void m19164b(Context context, String str) {
        if (f54777a) {
            m19166a("recordCopiedChannel:" + str);
        }
        m19172a(context).edit().putBoolean(str, true).apply();
    }

    /* renamed from: c */
    private static boolean m19163c(Context context, String str) {
        if (f54777a) {
            m19166a("checkCopeidChannel:newFullChannelId:" + str + ConstantUtils.PLACEHOLDER_STR_TWO + m19172a(context).getBoolean(str, false));
        }
        return m19172a(context).getBoolean(str, false);
    }
}
