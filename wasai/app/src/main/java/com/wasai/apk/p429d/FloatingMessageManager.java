package com.wasai.apk.p429d;

import android.text.TextUtils;
import com.wasai.apk.activity.AudioChatActivity;
import com.wasai.apk.activity.PhoneLoginActivity;
import com.wasai.apk.activity.RegisterActivity;
import com.wasai.apk.activity.SplashActivity;
import com.wasai.apk.activity.VideoChatAutoActivity;
import com.wasai.apk.activity.VideoChatOneActivity2;
import com.wasai.apk.activity.WaitActorActivity;
import com.wasai.apk.p435im.ChatActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* renamed from: com.wasai.apk.d.d */
/* loaded from: classes2.dex */
public class FloatingMessageManager {

    /* renamed from: a */
    private static final Class[] f22088a = {SplashActivity.class, ChatActivity.class, AudioChatActivity.class, VideoChatAutoActivity.class, VideoChatOneActivity2.class, WaitActorActivity.class, PhoneLoginActivity.class, RegisterActivity.class};

    /* renamed from: b */
    private static final List<C5598a> f22089b = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FloatingMessageManager.java */
    /* renamed from: com.wasai.apk.d.d$a */
    /* loaded from: classes2.dex */
    public static class C5598a {

        /* renamed from: a */
        public String f22090a;

        private C5598a() {
        }
    }

    /* renamed from: a */
    public static void m4437a(String str) {
        synchronized (f22089b) {
            ListIterator<C5598a> listIterator = f22089b.listIterator();
            while (listIterator.hasNext()) {
                C5598a next = listIterator.next();
                if (!TextUtils.isEmpty(str) && str.equals(next.f22090a)) {
                    listIterator.remove();
                }
            }
        }
    }
}
