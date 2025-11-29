package com.xiaomi.push.service;

import android.content.SharedPreferences;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.push.C16800as;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/* renamed from: com.xiaomi.push.service.h */
/* loaded from: classes5.dex */
public class C17203h {

    /* renamed from: a */
    private static Object f54770a = new Object();

    /* renamed from: b */
    private static Map<String, Queue<String>> f54771b = new HashMap();

    /* renamed from: a */
    public static boolean m19186a(XMPushService xMPushService, String str, String str2) {
        synchronized (f54770a) {
            SharedPreferences sharedPreferences = xMPushService.getSharedPreferences("push_message_ids", 0);
            Queue<String> queue = f54771b.get(str);
            if (queue == null) {
                String[] split = sharedPreferences.getString(str, "").split(C16737c.f52602r);
                LinkedList linkedList = new LinkedList();
                for (String str3 : split) {
                    linkedList.add(str3);
                }
                f54771b.put(str, linkedList);
                queue = linkedList;
            }
            if (queue.contains(str2)) {
                return true;
            }
            queue.add(str2);
            if (queue.size() > 25) {
                queue.poll();
            }
            String a = C16800as.m21352a(queue, C16737c.f52602r);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString(str, a);
            edit.commit();
            return false;
        }
    }
}
