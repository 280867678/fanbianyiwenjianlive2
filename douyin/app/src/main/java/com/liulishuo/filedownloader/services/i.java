package com.liulishuo.filedownloader.services;

import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import com.liulishuo.filedownloader.R;
import com.liulishuo.filedownloader.n0.e;

/* compiled from: ForegroundServiceConfig.java */
@TargetApi(26)
/* loaded from: classes2.dex */
public class i {
    private static final String f = "filedownloader_channel";
    private static final String g = "Filedownloader";
    private static final int h = 17301506;

    /* renamed from: a  reason: collision with root package name */
    private int f8006a;

    /* renamed from: b  reason: collision with root package name */
    private String f8007b;

    /* renamed from: c  reason: collision with root package name */
    private String f8008c;

    /* renamed from: d  reason: collision with root package name */
    private Notification f8009d;
    private boolean e;

    /* compiled from: ForegroundServiceConfig.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private int f8010a;

        /* renamed from: b  reason: collision with root package name */
        private String f8011b;

        /* renamed from: c  reason: collision with root package name */
        private String f8012c;

        /* renamed from: d  reason: collision with root package name */
        private Notification f8013d;
        private boolean e;

        public b a(int i) {
            this.f8010a = i;
            return this;
        }

        public b b(String str) {
            this.f8012c = str;
            return this;
        }

        public b a(String str) {
            this.f8011b = str;
            return this;
        }

        public b a(Notification notification) {
            this.f8013d = notification;
            return this;
        }

        public b a(boolean z) {
            this.e = z;
            return this;
        }

        public i a() {
            i iVar = new i();
            String str = this.f8011b;
            if (str == null) {
                str = i.f;
            }
            iVar.a(str);
            String str2 = this.f8012c;
            if (str2 == null) {
                str2 = i.g;
            }
            iVar.b(str2);
            int i = this.f8010a;
            if (i == 0) {
                i = i.h;
            }
            iVar.a(i);
            iVar.a(this.e);
            iVar.a(this.f8013d);
            return iVar;
        }
    }

    public String a() {
        return this.f8007b;
    }

    public String b() {
        return this.f8008c;
    }

    public int c() {
        return this.f8006a;
    }

    public boolean d() {
        return this.e;
    }

    public String toString() {
        return "ForegroundServiceConfig{notificationId=" + this.f8006a + ", notificationChannelId='" + this.f8007b + "', notificationChannelName='" + this.f8008c + "', notification=" + this.f8009d + ", needRecreateChannelId=" + this.e + '}';
    }

    private i() {
    }

    public Notification a(Context context) {
        if (this.f8009d == null) {
            if (e.f7971a) {
                e.a(this, "build default notification", new Object[0]);
            }
            this.f8009d = b(context);
        }
        return this.f8009d;
    }

    public void b(String str) {
        this.f8008c = str;
    }

    private Notification b(Context context) {
        String string = context.getString(R.string.default_filedownloader_notification_title);
        String string2 = context.getString(R.string.default_filedownloader_notification_content);
        Notification.Builder builder = new Notification.Builder(context, this.f8007b);
        builder.setContentTitle(string).setContentText(string2).setSmallIcon(h);
        return builder.build();
    }

    public void a(int i) {
        this.f8006a = i;
    }

    public void a(String str) {
        this.f8007b = str;
    }

    public void a(Notification notification) {
        this.f8009d = notification;
    }

    public void a(boolean z) {
        this.e = z;
    }
}
