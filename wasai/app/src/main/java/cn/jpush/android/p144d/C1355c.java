package cn.jpush.android.p144d;

import android.content.Context;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.C1324c;
import cn.jpush.android.p141ad.C1333i;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;

/* renamed from: cn.jpush.android.d.c */
/* loaded from: classes.dex */
public class C1355c {

    /* renamed from: a */
    private static Queue<C1353a> f6615a;

    /* renamed from: a */
    public static synchronized void m18435a(Context context, String str) {
        synchronized (C1355c.class) {
            if (context == null) {
                Logger.m18388w("MsgQueueUtils", "unexcepted , context is null");
                return;
            }
            File filesDir = context.getFilesDir();
            if (filesDir == null) {
                Logger.m18388w("MsgQueueUtils", "can't get files dir");
                return;
            }
            File file = new File(filesDir, str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* renamed from: a */
    private static synchronized void m18434a(Context context, String str, ArrayList<C1353a> arrayList) {
        synchronized (C1355c.class) {
            Logger.m18390v("MsgQueueUtils", "Action - saveObjects");
            if (context == null) {
                Logger.m18388w("MsgQueueUtils", "unexcepted , context is null");
            } else if (arrayList == null) {
                Logger.m18388w("MsgQueueUtils", "mObjectList is null");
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
    public static boolean m18436a(Context context, C1353a aVar) {
        if (f6615a == null) {
            f6615a = new ConcurrentLinkedQueue();
            try {
                ArrayList<C1353a> b = m18433b(context, "msg_queue_v350");
                if (b != null && !b.isEmpty()) {
                    Iterator<C1353a> it2 = b.iterator();
                    while (it2.hasNext()) {
                        f6615a.offer(it2.next());
                    }
                }
            } catch (Exception e) {
                Logger.m18387ww("MsgQueueUtils", "init lastMsgQueue failed:" + e.getMessage());
            }
        }
        if (context == null) {
            Logger.m18387ww("MsgQueueUtils", "#unexcepted - context was null");
            return false;
        }
        if (aVar == null) {
            Logger.m18387ww("MsgQueueUtils", "#unexcepted - entityKey was null");
        }
        if (f6615a.contains(aVar)) {
            Logger.m18396e("MsgQueueUtils", "Duplicated msg. Give up processing - " + aVar);
            return true;
        }
        if (f6615a.size() >= 200) {
            f6615a.poll();
        }
        f6615a.offer(aVar);
        try {
            ArrayList<C1353a> b2 = m18433b(context, "msg_queue_v350");
            if (b2 == null) {
                b2 = new ArrayList<>();
            }
            if (b2.size() >= 50) {
                b2.remove(0);
            }
            b2.add(aVar);
            m18434a(context, "msg_queue_v350", b2);
        } catch (Exception e2) {
            Logger.m18387ww("MsgQueueUtils", "msg save in sp failed:" + e2.getMessage());
        }
        return false;
    }

    /* renamed from: b */
    private static synchronized ArrayList<C1353a> m18433b(Context context, String str) {
        FileInputStream fileInputStream;
        Throwable th;
        synchronized (C1355c.class) {
            FileInputStream fileInputStream2 = null;
            if (context == null) {
                Logger.m18388w("MsgQueueUtils", "unexcepted , context is null");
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
                        Logger.m18388w("MsgQueueUtils", "load objects error:" + th.getMessage());
                        m18435a(context, str);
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
