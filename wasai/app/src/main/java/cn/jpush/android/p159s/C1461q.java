package cn.jpush.android.p159s;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.C1322b;
import cn.jpush.android.p141ad.C1324c;
import cn.jpush.android.p144d.C1356d;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;

/* renamed from: cn.jpush.android.s.q */
/* loaded from: classes.dex */
public class C1461q {

    /* renamed from: a */
    private static List<C1356d> f7079a = null;

    /* renamed from: b */
    private static int f7080b = 10;

    /* renamed from: a */
    public static synchronized int m17868a(Context context) {
        int size;
        synchronized (C1461q.class) {
            if (f7079a == null) {
                f7079a = new LinkedList();
                ArrayList<C1356d> b = m17862b(context, "notify_inapp_data");
                if (b != null && !b.isEmpty()) {
                    f7079a.addAll(b);
                }
            }
            size = f7079a.size();
        }
        return size;
    }

    /* renamed from: a */
    public static synchronized void m17867a(Context context, C1356d dVar) {
        boolean z;
        synchronized (C1461q.class) {
            try {
            } catch (Throwable th) {
                Logger.m18388w("NotifyInAppListUtils", "cache notify inapp message failed, " + th.getMessage());
            }
            if (dVar == null) {
                Logger.m18387ww("NotifyInAppListUtils", "#unexcepted -  message is null");
                return;
            }
            f7080b = dVar.f6689at > 0 ? dVar.f6689at : 10;
            ArrayList<C1356d> arrayList = null;
            if (f7079a == null) {
                f7079a = new LinkedList();
                z = true;
                arrayList = m17862b(context, "notify_inapp_data");
                if (arrayList != null && !arrayList.isEmpty()) {
                    f7079a.addAll(arrayList);
                }
            } else {
                z = false;
            }
            if (m17864a(dVar)) {
                Logger.m18398d("NotifyInAppListUtils", "the notify message cache already, messageId: " + dVar.f6711c);
                return;
            }
            if (f7079a.size() >= f7080b) {
                for (List<C1356d> list = f7079a; list.size() >= f7080b; list = f7079a) {
                    f7079a.remove(0);
                }
            }
            f7079a.add(dVar);
            Logger.m18398d("NotifyInAppListUtils", "notify in app cache, current size is " + f7079a.size() + ", cache max size: " + f7080b);
            if (!z) {
                arrayList = m17862b(context, "notify_inapp_data");
            }
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (arrayList.size() >= f7080b) {
                arrayList.remove(0);
            }
            arrayList.add(dVar);
            m17865a(context, "notify_inapp_data", arrayList);
        }
    }

    /* renamed from: a */
    private static void m17865a(Context context, String str, ArrayList<C1356d> arrayList) {
        String str2;
        String str3;
        Logger.m18390v("NotifyInAppListUtils", "Action - saveObjects");
        if (context == null) {
            str2 = "NotifyInAppListUtils";
            str3 = "unexcepted , context is null";
        } else if (arrayList == null || arrayList.size() <= 0) {
            str2 = "NotifyInAppListUtils";
            str3 = "mObjectList is null or size is 0";
        } else {
            try {
                File a = C1324c.m18618a(context, str);
                if (a == null) {
                    Logger.m18388w("NotifyInAppListUtils", "file is null");
                    return;
                }
                new JSONArray();
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    C1356d dVar = arrayList.get(size);
                    if (dVar != null) {
                        if (TextUtils.isEmpty(dVar.f6688as) || C1322b.m18620b(dVar.f6688as) > System.currentTimeMillis()) {
                            arrayList2.add(0, dVar.m18420c());
                            if (arrayList2.size() == f7080b) {
                                Logger.m18398d("NotifyInAppListUtils", "[saveObjects] reach max cache message count: " + f7080b + ", drop message count: " + (arrayList.size() - f7080b));
                                break;
                            }
                        } else {
                            Logger.m18397dd("NotifyInAppListUtils", "message out of date, endTime: " + dVar.f6688as);
                            C1374c.m18377a(dVar.f6711c, 1603, context);
                        }
                    }
                    size--;
                }
                JSONArray jSONArray = new JSONArray((Collection) arrayList2);
                Logger.m18398d("NotifyInAppListUtils", "save object to file, size: " + jSONArray.length());
                C1324c.m18612a(a.getAbsolutePath(), jSONArray.toString());
                return;
            } catch (Throwable th) {
                Logger.m18387ww("NotifyInAppListUtils", "save Objects  error:" + th.getMessage());
                return;
            }
        }
        Logger.m18388w(str2, str3);
    }

    /* renamed from: a */
    public static synchronized boolean m17866a(Context context, String str) {
        boolean z;
        String str2;
        synchronized (C1461q.class) {
            ArrayList<C1356d> arrayList = null;
            try {
                if (f7079a == null) {
                    f7079a = new LinkedList();
                    arrayList = m17862b(context, "notify_inapp_data");
                    if (arrayList != null && !arrayList.isEmpty()) {
                        f7079a.addAll(arrayList);
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (f7079a.size() <= 0) {
                    return false;
                }
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= f7079a.size()) {
                        break;
                    }
                    C1356d dVar = f7079a.get(i2);
                    if (dVar != null && dVar.f6711c.equals(str)) {
                        f7079a.remove(i2);
                        Logger.m18398d("NotifyInAppListUtils", "cancel notify in app, delete from cache msgId: " + str);
                        i = i2;
                        break;
                    }
                    i2++;
                }
                if (i < 0) {
                    return false;
                }
                if (f7079a.size() == 0) {
                    str2 = "notify_inapp_data";
                } else {
                    if (!z) {
                        arrayList = m17862b(context, "notify_inapp_data");
                    }
                    if (arrayList != null && arrayList.size() >= i + 1) {
                        arrayList.remove(i);
                        if (arrayList.size() > 0) {
                            m17865a(context, "notify_inapp_data", arrayList);
                        } else {
                            str2 = "notify_inapp_data";
                        }
                    }
                    return true;
                }
                m17861c(context, str2);
                return true;
            } catch (Throwable th) {
                Logger.m18388w("NotifyInAppListUtils", "get notify inapp message failed, " + th.getMessage());
                return false;
            }
        }
    }

    /* renamed from: a */
    private static boolean m17864a(C1356d dVar) {
        if (f7079a.size() <= 0) {
            return false;
        }
        if (dVar == null) {
            return true;
        }
        for (C1356d dVar2 : f7079a) {
            if (dVar2.f6711c.equals(dVar.f6711c)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static synchronized C1356d m17863b(Context context) {
        Throwable th;
        C1356d dVar;
        ArrayList<C1356d> arrayList;
        int size;
        String str;
        synchronized (C1461q.class) {
            boolean z = false;
            try {
                if (f7079a == null) {
                    f7079a = new LinkedList();
                    ArrayList<C1356d> b = m17862b(context, "notify_inapp_data");
                    if (b != null && !b.isEmpty()) {
                        f7079a.addAll(b);
                    }
                    arrayList = b;
                    z = true;
                } else {
                    arrayList = null;
                }
                size = f7079a.size();
            } catch (Throwable th2) {
                th = th2;
                dVar = null;
            }
            if (size <= 0) {
                return null;
            }
            int i = size - 1;
            dVar = f7079a.get(i);
            try {
                f7079a.remove(i);
            } catch (Throwable th3) {
                th = th3;
                Logger.m18388w("NotifyInAppListUtils", "get notify inapp message failed, " + th.getMessage());
                Logger.m18398d("NotifyInAppListUtils", "get notify in app, current size is " + f7079a.size());
                return dVar;
            }
            if (f7079a.size() == 0) {
                str = "notify_inapp_data";
            } else {
                if (!z) {
                    arrayList = m17862b(context, "notify_inapp_data");
                }
                if (arrayList != null && arrayList.size() > 0) {
                    arrayList.remove(arrayList.size() - 1);
                    if (arrayList.size() > 0) {
                        m17865a(context, "notify_inapp_data", arrayList);
                    } else {
                        str = "notify_inapp_data";
                    }
                }
                Logger.m18398d("NotifyInAppListUtils", "get notify in app, current size is " + f7079a.size());
                return dVar;
            }
            m17861c(context, str);
            Logger.m18398d("NotifyInAppListUtils", "get notify in app, current size is " + f7079a.size());
            return dVar;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0086, code lost:
        cn.jpush.android.helper.Logger.m18398d("NotifyInAppListUtils", "[loadObjects] reach max cache message count: " + cn.jpush.android.p159s.C1461q.f7080b + ", drop message count: " + (r2.length() - cn.jpush.android.p159s.C1461q.f7080b));
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.ArrayList<cn.jpush.android.p144d.C1356d> m17862b(android.content.Context r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p159s.C1461q.m17862b(android.content.Context, java.lang.String):java.util.ArrayList");
    }

    /* renamed from: c */
    private static void m17861c(Context context, String str) {
        String str2;
        String str3;
        if (context == null) {
            str2 = "NotifyInAppListUtils";
            str3 = "unexcepted , context is null";
        } else {
            File a = C1324c.m18618a(context, str);
            if (a == null) {
                str2 = "NotifyInAppListUtils";
                str3 = "can't get files dir";
            } else if (a.exists()) {
                a.delete();
                return;
            } else {
                return;
            }
        }
        Logger.m18388w(str2, str3);
    }
}
