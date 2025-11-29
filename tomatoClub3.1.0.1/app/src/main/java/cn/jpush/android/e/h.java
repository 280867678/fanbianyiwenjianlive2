package cn.jpush.android.e;

import android.content.Context;
import cn.jpush.android.data.c;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes.dex */
public final class h {
    public static Queue<c> a;

    private static synchronized void a(Context context, String str) {
        synchronized (h.class) {
            if (context != null) {
                File filesDir = context.getFilesDir();
                if (filesDir != null) {
                    File file = new File(filesDir, str);
                    if (file.exists()) {
                        file.delete();
                    }
                }
            }
        }
    }

    private static synchronized <T> void a(Context context, String str, ArrayList<T> arrayList) {
        synchronized (h.class) {
            if (context != null) {
                if (arrayList != null) {
                    try {
                        ObjectOutputStream objectOutputStream = new ObjectOutputStream(context.openFileOutput(str, 0));
                        objectOutputStream.writeObject(arrayList);
                        objectOutputStream.close();
                    } catch (FileNotFoundException e) {
                        g.c("MsgQueueUtils", "save Objects FileNotFoundException error:" + e.getMessage());
                    } catch (IOException e2) {
                        g.c("MsgQueueUtils", "save Objects IOException error:" + e2.getMessage());
                    }
                }
            }
        }
    }

    public static boolean a(Context context, c cVar) {
        if (a == null) {
            a = new ConcurrentLinkedQueue();
            try {
                ArrayList b = b(context, "msg_queue");
                if (b != null && !b.isEmpty()) {
                    Iterator it2 = b.iterator();
                    while (it2.hasNext()) {
                        a.offer((c) it2.next());
                    }
                }
            } catch (Exception e) {
                g.c("MsgQueueUtils", "init lastMsgQueue failed:" + e.getMessage());
            }
        }
        if (context == null) {
            g.c("MsgQueueUtils", "#unexcepted - context was null");
            return false;
        }
        if (cVar == null) {
            g.c("MsgQueueUtils", "#unexcepted - entityKey was null");
        }
        if (a.contains(cVar)) {
            return true;
        }
        if (a.size() >= 200) {
            a.poll();
        }
        a.offer(cVar);
        try {
            ArrayList b2 = b(context, "msg_queue");
            if (b2 == null) {
                b2 = new ArrayList();
            }
            if (b2.size() >= 50) {
                b2.remove(0);
            }
            b2.add(cVar);
            a(context, "msg_queue", b2);
        } catch (Exception e2) {
            g.c("MsgQueueUtils", "msg save in sp failed:" + e2.getMessage());
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList<T>] */
    private static synchronized <T> ArrayList<T> b(Context context, String str) {
        Throwable th;
        ArrayList<T> arrayList;
        ObjectInputStream objectInputStream;
        synchronized (h.class) {
            ObjectInputStream objectInputStream2 = null;
            if (context == null) {
                return null;
            }
            try {
                arrayList = new ArrayList<>();
                try {
                    objectInputStream = new ObjectInputStream(context.openFileInput(str));
                } catch (Exception unused) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                objectInputStream2 = (ArrayList<T>) ((ArrayList) objectInputStream.readObject());
                try {
                    objectInputStream.close();
                    objectInputStream2 = objectInputStream2;
                } catch (IOException unused2) {
                }
            } catch (Exception unused3) {
                objectInputStream2 = objectInputStream;
                a(context, str);
                if (objectInputStream2 != null) {
                    try {
                        objectInputStream2.close();
                    } catch (IOException unused4) {
                    }
                }
                objectInputStream2 = arrayList;
                return (ArrayList<T>) objectInputStream2;
            } catch (Throwable th3) {
                th = th3;
                objectInputStream2 = objectInputStream;
                if (objectInputStream2 != null) {
                    try {
                        objectInputStream2.close();
                    } catch (IOException unused5) {
                    }
                }
                throw th;
            }
            return (ArrayList<T>) objectInputStream2;
        }
    }
}
