package com.liulishuo.filedownloader.services;

import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import com.liulishuo.filedownloader.C4376R;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;

@TargetApi(26)
/* renamed from: com.liulishuo.filedownloader.services.i */
/* loaded from: classes2.dex */
public class ForegroundServiceConfig {

    /* renamed from: f */
    private static final String f25457f = "filedownloader_channel";

    /* renamed from: g */
    private static final String f25458g = "Filedownloader";

    /* renamed from: h */
    private static final int f25459h = 17301506;

    /* renamed from: a */
    private int f25460a;

    /* renamed from: b */
    private String f25461b;

    /* renamed from: c */
    private String f25462c;

    /* renamed from: d */
    private Notification f25463d;

    /* renamed from: e */
    private boolean f25464e;

    private ForegroundServiceConfig() {
    }

    /* renamed from: a */
    public int m11025a() {
        return this.f25460a;
    }

    /* renamed from: b */
    public String m11019b() {
        return this.f25461b;
    }

    /* renamed from: c */
    public String m11016c() {
        return this.f25462c;
    }

    /* renamed from: a */
    public Notification m11022a(Context context) {
        if (this.f25463d == null) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "build default notification", new Object[0]);
            }
            this.f25463d = m11018b(context);
        }
        return this.f25463d;
    }

    /* renamed from: d */
    public boolean m11015d() {
        return this.f25464e;
    }

    /* renamed from: a */
    public void m11024a(int i) {
        this.f25460a = i;
    }

    /* renamed from: a */
    public void m11021a(String str) {
        this.f25461b = str;
    }

    /* renamed from: b */
    public void m11017b(String str) {
        this.f25462c = str;
    }

    /* renamed from: a */
    public void m11023a(Notification notification) {
        this.f25463d = notification;
    }

    /* renamed from: a */
    public void m11020a(boolean z) {
        this.f25464e = z;
    }

    /* renamed from: b */
    private Notification m11018b(Context context) {
        String string = context.getString(C4376R.string.default_filedownloader_notification_title);
        String string2 = context.getString(C4376R.string.default_filedownloader_notification_content);
        Notification.Builder builder = new Notification.Builder(context, this.f25461b);
        builder.setContentTitle(string).setContentText(string2).setSmallIcon(f25459h);
        return builder.build();
    }

    public String toString() {
        return "ForegroundServiceConfig{notificationId=" + this.f25460a + ", notificationChannelId='" + this.f25461b + "', notificationChannelName='" + this.f25462c + "', notification=" + this.f25463d + ", needRecreateChannelId=" + this.f25464e + '}';
    }

    /* compiled from: ForegroundServiceConfig.java */
    /* renamed from: com.liulishuo.filedownloader.services.i$a */
    /* loaded from: classes2.dex */
    public static class C4463a {

        /* renamed from: a */
        private int f25465a;

        /* renamed from: b */
        private String f25466b;

        /* renamed from: c */
        private String f25467c;

        /* renamed from: d */
        private Notification f25468d;

        /* renamed from: e */
        private boolean f25469e;

        /* renamed from: a */
        public C4463a m11013a(int i) {
            this.f25465a = i;
            return this;
        }

        /* renamed from: a */
        public C4463a m11011a(String str) {
            this.f25466b = str;
            return this;
        }

        /* renamed from: b */
        public C4463a m11009b(String str) {
            this.f25467c = str;
            return this;
        }

        /* renamed from: a */
        public C4463a m11012a(Notification notification) {
            this.f25468d = notification;
            return this;
        }

        /* renamed from: a */
        public C4463a m11010a(boolean z) {
            this.f25469e = z;
            return this;
        }

        /* renamed from: a */
        public ForegroundServiceConfig m11014a() {
            ForegroundServiceConfig iVar = new ForegroundServiceConfig();
            String str = this.f25466b;
            if (str == null) {
                str = ForegroundServiceConfig.f25457f;
            }
            iVar.m11021a(str);
            String str2 = this.f25467c;
            if (str2 == null) {
                str2 = ForegroundServiceConfig.f25458g;
            }
            iVar.m11017b(str2);
            int i = this.f25465a;
            if (i == 0) {
                i = ForegroundServiceConfig.f25459h;
            }
            iVar.m11024a(i);
            iVar.m11020a(this.f25469e);
            iVar.m11023a(this.f25468d);
            return iVar;
        }
    }
}
