package com.blankj.utilcode.util;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import androidx.core.app.C0449g;
import com.blankj.utilcode.util.C3438a0;

/* renamed from: com.blankj.utilcode.util.o */
/* loaded from: classes.dex */
public class C3474o {

    /* renamed from: com.blankj.utilcode.util.o$a */
    /* loaded from: classes.dex */
    public static class C3475a {

        /* renamed from: a */
        public static final C3475a f13941a = new C3475a(C3438a0.m15386a().getPackageName(), C3438a0.m15386a().getPackageName(), 3);

        /* renamed from: b */
        private NotificationChannel f13942b;

        public C3475a(String str, CharSequence charSequence, int i) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f13942b = new NotificationChannel(str, charSequence, i);
            }
        }

        /* renamed from: b */
        public NotificationChannel m15202b() {
            return this.f13942b;
        }
    }

    /* renamed from: a */
    public static Notification m15204a(C3475a c3475a, C3438a0.AbstractC3440b<C0449g.C0452c> abstractC3440b) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            ((NotificationManager) C3438a0.m15386a().getSystemService("notification")).createNotificationChannel(c3475a.m15202b());
        }
        C0449g.C0452c c0452c = new C0449g.C0452c(C3438a0.m15386a());
        if (i >= 26) {
            c0452c.m25720g(c3475a.f13942b.getId());
        }
        if (abstractC3440b != null) {
            abstractC3440b.mo15160a(c0452c);
        }
        return c0452c.m25725b();
    }
}
