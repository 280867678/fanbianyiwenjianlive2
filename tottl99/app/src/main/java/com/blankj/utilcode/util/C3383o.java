package com.blankj.utilcode.util;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import androidx.core.app.C0438g;
import com.blankj.utilcode.util.C3347a0;

/* renamed from: com.blankj.utilcode.util.o */
/* loaded from: classes.dex */
public class C3383o {

    /* renamed from: com.blankj.utilcode.util.o$a */
    /* loaded from: classes.dex */
    public static class C3384a {

        /* renamed from: a */
        public static final C3384a f13762a = new C3384a(C3347a0.m15347a().getPackageName(), C3347a0.m15347a().getPackageName(), 3);

        /* renamed from: b */
        private NotificationChannel f13763b;

        public C3384a(String str, CharSequence charSequence, int i) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f13763b = new NotificationChannel(str, charSequence, i);
            }
        }

        /* renamed from: b */
        public NotificationChannel mo12679b() {
            return this.f13763b;
        }
    }

    /* renamed from: a */
    public static Notification m15531a(C3384a c3384a, C3347a0.AbstractC3349b<C0438g.C0441c> abstractC3349b) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            ((NotificationManager) C3347a0.m15347a().getSystemService("notification")).createNotificationChannel(c3384a.mo12679b());
        }
        C0438g.C0441c c0441c = new C0438g.C0441c(C3347a0.m15347a());
        if (i >= 26) {
            c0441c.mo2648g(c3384a.f13763b.getId());
        }
        if (abstractC3349b != null) {
            abstractC3349b.mo12614a(c0441c);
        }
        return c0441c.mo2644b();
    }
}
