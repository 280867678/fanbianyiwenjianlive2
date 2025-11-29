package com.liulishuo.filedownloader.services;

import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import com.liulishuo.filedownloader.C4765R;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;

@TargetApi(26)
/* renamed from: com.liulishuo.filedownloader.services.i */
/* loaded from: classes2.dex */
public class ForegroundServiceConfig {

    /* renamed from: f */
    private static final String f27641f = "filedownloader_channel";

    /* renamed from: g */
    private static final String f27642g = "Filedownloader";

    /* renamed from: h */
    private static final int f27643h = 17301506;

    /* renamed from: a */
    private int f27644a;

    /* renamed from: b */
    private String f27645b;

    /* renamed from: c */
    private String f27646c;

    /* renamed from: d */
    private Notification f27647d;

    /* renamed from: e */
    private boolean f27648e;

    private ForegroundServiceConfig() {
    }

    /* renamed from: a */
    public int m13427a() {
        return this.f27644a;
    }

    /* renamed from: b */
    public String m13421b() {
        return this.f27645b;
    }

    /* renamed from: c */
    public String m13418c() {
        return this.f27646c;
    }

    /* renamed from: a */
    public Notification m13424a(Context context) {
        if (this.f27647d == null) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "build default notification", new Object[0]);
            }
            this.f27647d = m13420b(context);
        }
        return this.f27647d;
    }

    /* renamed from: d */
    public boolean m13417d() {
        return this.f27648e;
    }

    /* renamed from: a */
    public void m13426a(int i) {
        this.f27644a = i;
    }

    /* renamed from: a */
    public void m13423a(String str) {
        this.f27645b = str;
    }

    /* renamed from: b */
    public void m13419b(String str) {
        this.f27646c = str;
    }

    /* renamed from: a */
    public void m13425a(Notification notification) {
        this.f27647d = notification;
    }

    /* renamed from: a */
    public void m13422a(boolean z) {
        this.f27648e = z;
    }

    /* renamed from: b */
    private Notification m13420b(Context context) {
        String string = context.getString(C4765R.string.default_filedownloader_notification_title);
        String string2 = context.getString(C4765R.string.default_filedownloader_notification_content);
        Notification.Builder builder = new Notification.Builder(context, this.f27645b);
        builder.setContentTitle(string).setContentText(string2).setSmallIcon(f27643h);
        return builder.build();
    }

    public String toString() {
        return "ForegroundServiceConfig{notificationId=" + this.f27644a + ", notificationChannelId='" + this.f27645b + "', notificationChannelName='" + this.f27646c + "', notification=" + this.f27647d + ", needRecreateChannelId=" + this.f27648e + '}';
    }

    /* compiled from: ForegroundServiceConfig.java */
    /* renamed from: com.liulishuo.filedownloader.services.i$a */
    /* loaded from: classes2.dex */
    public static class C4852a {

        /* renamed from: a */
        private int f27649a;

        /* renamed from: b */
        private String f27650b;

        /* renamed from: c */
        private String f27651c;

        /* renamed from: d */
        private Notification f27652d;

        /* renamed from: e */
        private boolean f27653e;

        /* renamed from: a */
        public C4852a m13415a(int i) {
            this.f27649a = i;
            return this;
        }

        /* renamed from: a */
        public C4852a m13413a(String str) {
            this.f27650b = str;
            return this;
        }

        /* renamed from: b */
        public C4852a m13411b(String str) {
            this.f27651c = str;
            return this;
        }

        /* renamed from: a */
        public C4852a m13414a(Notification notification) {
            this.f27652d = notification;
            return this;
        }

        /* renamed from: a */
        public C4852a m13412a(boolean z) {
            this.f27653e = z;
            return this;
        }

        /* renamed from: a */
        public ForegroundServiceConfig m13416a() {
            ForegroundServiceConfig iVar = new ForegroundServiceConfig();
            String str = this.f27650b;
            if (str == null) {
                str = ForegroundServiceConfig.f27641f;
            }
            iVar.m13423a(str);
            String str2 = this.f27651c;
            if (str2 == null) {
                str2 = ForegroundServiceConfig.f27642g;
            }
            iVar.m13419b(str2);
            int i = this.f27649a;
            if (i == 0) {
                i = ForegroundServiceConfig.f27643h;
            }
            iVar.m13426a(i);
            iVar.m13422a(this.f27653e);
            iVar.m13425a(this.f27652d);
            return iVar;
        }
    }
}
