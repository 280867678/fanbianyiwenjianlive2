package com.xiaomi.push.service;

import android.content.SharedPreferences;
import com.xiaomi.push.C6347bm;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/* renamed from: com.xiaomi.push.service.af */
/* loaded from: classes2.dex */
public class C6650af {

    /* renamed from: a */
    private static Object f25850a = new Object();

    /* renamed from: a */
    private static Map<String, Queue<String>> f25851a = new HashMap();

    /* renamed from: a */
    public static boolean m760a(XMPushService xMPushService, String str, String str2) {
        synchronized (f25850a) {
            SharedPreferences sharedPreferences = xMPushService.getSharedPreferences("push_message_ids", 0);
            Queue<String> queue = f25851a.get(str);
            if (queue == null) {
                String[] split = sharedPreferences.getString(str, "").split(",");
                LinkedList linkedList = new LinkedList();
                for (String str3 : split) {
                    linkedList.add(str3);
                }
                f25851a.put(str, linkedList);
                queue = linkedList;
            }
            if (queue.contains(str2)) {
                return true;
            }
            queue.add(str2);
            if (queue.size() > 25) {
                queue.poll();
            }
            String a = C6347bm.m2517a(queue, ",");
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString(str, a);
            edit.commit();
            return false;
        }
    }
}
