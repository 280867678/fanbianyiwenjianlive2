package cn.jpush.android.p159s;

import android.content.Context;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.C1324c;
import cn.jpush.android.p141ad.C1333i;
import cn.jpush.android.p144d.C1353a;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;

/* renamed from: cn.jpush.android.s.k */
/* loaded from: classes.dex */
public class C1445k {

    /* renamed from: a */
    private static Queue<C1353a> f7033a;

    /* renamed from: a */
    public static ArrayList<C1353a> m17925a(Context context) {
        ArrayList<C1353a> b = m17921b(context, "inmsg_queue_v405");
        if (b != null && b.size() > 0) {
            m17923a(context, "inmsg_queue_v405");
        }
        return b;
    }

    /* renamed from: a */
    private static synchronized void m17923a(Context context, String str) {
        synchronized (C1445k.class) {
            if (context == null) {
                Logger.m18388w("InAppMsgQueueUtils", "unexcepted , context is null");
                return;
            }
            File filesDir = context.getFilesDir();
            if (filesDir == null) {
                Logger.m18388w("InAppMsgQueueUtils", "can't get files dir");
                return;
            }
            File file = new File(filesDir, str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* renamed from: a */
    private static synchronized void m17922a(Context context, String str, ArrayList<C1353a> arrayList) {
        synchronized (C1445k.class) {
            Logger.m18390v("InAppMsgQueueUtils", "Action - saveObjects");
            if (context == null) {
                Logger.m18388w("InAppMsgQueueUtils", "unexcepted , context is null");
            } else if (arrayList == null) {
                Logger.m18388w("InAppMsgQueueUtils", "mObjectList is null");
            } else {
                File file = new File(context.getFilesDir(), str);
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < arrayList.size(); i++) {
                    jSONArray.put(arrayList.get(i).m18446a());
                }
                C1324c.m18612a(file.getAbsolutePath(), jSONArray.toString());
            }
        }
    }

    /* renamed from: a */
    public static boolean m17924a(Context context, C1353a aVar, boolean z) {
        if (f7033a == null) {
            f7033a = new ConcurrentLinkedQueue();
            try {
                ArrayList<C1353a> b = m17921b(context, "inmsg_queue_v405");
                if (b != null && !b.isEmpty()) {
                    Iterator<C1353a> it2 = b.iterator();
                    while (it2.hasNext()) {
                        f7033a.offer(it2.next());
                    }
                }
            } catch (Throwable th) {
                Logger.m18388w("InAppMsgQueueUtils", "init exposeMsgQueue failed:" + th.getMessage());
            }
        }
        if (context == null) {
            Logger.m18388w("InAppMsgQueueUtils", "#unexcepted - context was null");
            return false;
        }
        if (aVar == null) {
            Logger.m18388w("InAppMsgQueueUtils", "#unexcepted - entityKey was null");
        }
        if (f7033a.contains(aVar)) {
            if (!z) {
                f7033a.remove(aVar);
                try {
                    ArrayList<C1353a> b2 = m17921b(context, "inmsg_queue_v405");
                    if (b2 == null) {
                        b2 = new ArrayList<>();
                    }
                    b2.remove(aVar);
                    m17922a(context, "inmsg_queue_v405", b2);
                } catch (Throwable th2) {
                    Logger.m18388w("InAppMsgQueueUtils", "msg save in sp failed:" + th2.getMessage());
                }
                Logger.m18398d("InAppMsgQueueUtils", "Exposed msg. remove processing - " + aVar);
            }
            return true;
        }
        if (z) {
            f7033a.offer(aVar);
            try {
                ArrayList<C1353a> b3 = m17921b(context, "inmsg_queue_v405");
                if (b3 == null) {
                    b3 = new ArrayList<>();
                }
                b3.add(aVar);
                m17922a(context, "inmsg_queue_v405", b3);
            } catch (Throwable th3) {
                Logger.m18388w("InAppMsgQueueUtils", "msg save in sp failed:" + th3.getMessage());
            }
        }
        return true;
    }

    /* renamed from: b */
    private static synchronized ArrayList<C1353a> m17921b(Context context, String str) {
        FileInputStream fileInputStream;
        Throwable th;
        synchronized (C1445k.class) {
            FileInputStream fileInputStream2 = null;
            if (context == null) {
                Logger.m18388w("InAppMsgQueueUtils", "unexcepted , context is null");
                return null;
            }
            ArrayList<C1353a> arrayList = new ArrayList<>();
            try {
                File file = new File(context.getFilesDir(), str);
                if (file.exists()) {
                    fileInputStream = new FileInputStream(file);
                    try {
                        JSONArray jSONArray = new JSONArray(new String(C1333i.m18577a((InputStream) fileInputStream)));
                        for (int i = 0; i < jSONArray.length(); i++) {
                            arrayList.add(C1353a.m18445a(jSONArray.getJSONObject(i)));
                        }
                        fileInputStream2 = fileInputStream;
                    } catch (Throwable th2) {
                        th = th2;
                        Logger.m18388w("InAppMsgQueueUtils", "load objects error:" + th.getMessage());
                        m17923a(context, str);
                        C1333i.m18578a((Closeable) fileInputStream);
                        return arrayList;
                    }
                }
                C1333i.m18578a((Closeable) fileInputStream2);
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
            return arrayList;
        }
    }
}
