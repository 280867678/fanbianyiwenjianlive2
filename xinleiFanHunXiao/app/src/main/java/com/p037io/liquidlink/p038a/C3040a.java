package com.p037io.liquidlink.p038a;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import com.p037io.liquidlink.p046i.C3090a;
import com.p054pm.liquidlink.p057c.C3588a;
import com.p054pm.liquidlink.p057c.C3591d;

/* renamed from: com.io.liquidlink.a.a */
/* loaded from: classes6.dex */
public class C3040a {

    /* renamed from: d */
    private static volatile C3040a f1242d;

    /* renamed from: b */
    private ClipboardManager f1244b;

    /* renamed from: a */
    private C3591d f1243a = C3591d.m1387a(C3040a.class);

    /* renamed from: e */
    private Runnable f1246e = new RunnableC3041b(this);

    /* renamed from: c */
    private Handler f1245c = new Handler();

    private C3040a(Context context) {
        this.f1244b = (ClipboardManager) context.getSystemService("clipboard");
    }

    /* renamed from: a */
    public static C3040a m1645a(Context context) {
        if (f1242d == null) {
            synchronized (C3040a.class) {
                if (f1242d == null) {
                    f1242d = new C3040a(context);
                }
            }
        }
        return f1242d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1646a(ClipData clipData) {
        try {
            this.f1244b.setPrimaryClip(clipData);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public ClipData m1640c() {
        try {
            return this.f1244b.getPrimaryClip();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public C3042c m1647a() {
        ClipData.Item itemAt;
        C3042c cVar = new C3042c();
        ClipData c = m1640c();
        if (c == null || c.getItemCount() <= 0 || (itemAt = c.getItemAt(0)) == null) {
            return cVar;
        }
        String str = null;
        String htmlText = Build.VERSION.SDK_INT >= 16 ? itemAt.getHtmlText() : null;
        if (itemAt.getText() != null) {
            str = itemAt.getText().toString();
        }
        return m1642a(htmlText, str);
    }

    /* renamed from: a */
    public C3042c m1642a(String str, String str2) {
        C3042c cVar = new C3042c();
        if (str != null && str.contains(C3588a.f1493d)) {
            cVar.m1633b(str);
            cVar.m1634b(2);
        }
        if (str2 != null && C3090a.m1457a(str2, 8).contains(C3588a.f1493d)) {
            cVar.m1636a(str2);
            cVar.m1634b(1);
        }
        return cVar;
    }

    /* renamed from: b */
    public void m1641b() {
        this.f1245c.postDelayed(this.f1246e, 2000L);
    }
}
