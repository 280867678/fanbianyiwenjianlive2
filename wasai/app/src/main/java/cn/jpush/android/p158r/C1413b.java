package cn.jpush.android.p158r;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p159s.C1438g;
import java.util.Locale;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: cn.jpush.android.r.b */
/* loaded from: classes.dex */
public class C1413b {

    /* renamed from: a */
    private static volatile C1413b f6903a;

    /* renamed from: b */
    private Context f6904b;

    /* renamed from: c */
    private NotificationManager f6905c;

    /* renamed from: d */
    private Notification.Builder f6906d;

    /* renamed from: e */
    private boolean f6907e;

    /* renamed from: f */
    private String f6908f;

    private C1413b(Context context) {
        this.f6904b = context;
        this.f6907e = true;
        Locale locale = Locale.getDefault();
        if (locale != null && !locale.getLanguage().contains("zh")) {
            this.f6907e = false;
        }
    }

    /* renamed from: a */
    public static C1413b m18167a(Context context) {
        if (f6903a == null) {
            synchronized (C1413b.class) {
                if (f6903a == null) {
                    f6903a = new C1413b(context);
                }
            }
        }
        return f6903a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00df A[Catch: Throwable -> 0x0159, TryCatch #0 {Throwable -> 0x0159, blocks: (B:2:0x0000, B:5:0x0006, B:7:0x0023, B:8:0x0058, B:10:0x005e, B:11:0x006e, B:13:0x0078, B:14:0x0086, B:16:0x009b, B:18:0x00a7, B:19:0x00b1, B:21:0x00bb, B:23:0x00bf, B:24:0x00c7, B:26:0x00cd, B:28:0x00d1, B:31:0x00df, B:32:0x00fa, B:36:0x0103, B:38:0x010e, B:39:0x0113, B:41:0x0129, B:43:0x0137), top: B:47:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010e A[Catch: Throwable -> 0x0159, TryCatch #0 {Throwable -> 0x0159, blocks: (B:2:0x0000, B:5:0x0006, B:7:0x0023, B:8:0x0058, B:10:0x005e, B:11:0x006e, B:13:0x0078, B:14:0x0086, B:16:0x009b, B:18:0x00a7, B:19:0x00b1, B:21:0x00bb, B:23:0x00bf, B:24:0x00c7, B:26:0x00cd, B:28:0x00d1, B:31:0x00df, B:32:0x00fa, B:36:0x0103, B:38:0x010e, B:39:0x0113, B:41:0x0129, B:43:0x0137), top: B:47:0x0000 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m18164c(cn.jpush.android.p158r.C1416d r10) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p158r.C1413b.m18164c(cn.jpush.android.r.d):void");
    }

    /* renamed from: a */
    public void m18168a() {
        if (this.f6905c != null) {
            Logger.m18398d("InAppDataChanger", "cancel notification");
            this.f6905c.cancel(10020);
            this.f6905c = null;
        }
    }

    /* renamed from: a */
    public void m18166a(C1416d dVar) {
        if (dVar != null) {
            try {
                if (Build.VERSION.SDK_INT >= 14) {
                    this.f6908f = dVar.f6911a;
                    m18164c(dVar);
                    int i = dVar.f6917g;
                    int i2 = dVar.f6916f;
                    int i3 = dVar.f6919i;
                    if (i2 > 0) {
                        String str = "MB";
                        int i4 = i / NTLMConstants.FLAG_UNIDENTIFIED_4;
                        int i5 = i2 / NTLMConstants.FLAG_UNIDENTIFIED_4;
                        if (i < 5242880) {
                            i4 = i / 1024;
                            i5 = i2 / 1024;
                            str = "KB";
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(i5 + str + "/" + i4 + str + "  ");
                        sb.append(this.f6907e ? "正在下载" : "Downloading");
                        this.f6906d.setContentText(sb.toString()).setProgress(100, i3, false);
                    }
                    m18165b(dVar);
                }
            } catch (Throwable th) {
                Logger.m18388w("InAppDataChanger", "get resource download progress failed:" + th.getMessage());
            }
        }
    }

    /* renamed from: b */
    public void m18165b(C1416d dVar) {
        try {
            if (dVar == null) {
                Logger.m18388w("InAppDataChanger", "download entry is null, show notification failed");
                C1438g.m18015a(this.f6904b, "showNotification", this.f6908f);
                return;
            }
            Notification notification = null;
            if (Build.VERSION.SDK_INT >= 16) {
                notification = this.f6906d.build();
            } else if (Build.VERSION.SDK_INT >= 11) {
                notification = this.f6906d.getNotification();
            }
            if (!dVar.f6920j && notification != null) {
                notification.flags = 34;
            }
            if (this.f6905c != null && notification != null) {
                this.f6905c.notify(10020, notification);
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDataChanger", "progress notification display failed, " + th.getMessage());
            C1374c.m18377a(this.f6908f, 1259, this.f6904b);
        }
    }
}
