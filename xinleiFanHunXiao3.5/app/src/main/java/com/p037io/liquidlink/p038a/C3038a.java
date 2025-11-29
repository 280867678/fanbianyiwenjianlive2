package com.p037io.liquidlink.p038a;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import com.p037io.liquidlink.p046i.C3088a;
import com.p054pm.liquidlink.p057c.C3576a;
import com.p054pm.liquidlink.p057c.C3579d;

/* renamed from: com.io.liquidlink.a.a */
/* loaded from: classes7.dex */
public class C3038a {

    /* renamed from: d */
    private static volatile C3038a f1242d;

    /* renamed from: b */
    private ClipboardManager f1244b;

    /* renamed from: a */
    private C3579d f1243a = C3579d.m1260a(C3038a.class);

    /* renamed from: e */
    private Runnable f1246e = new RunnableC3039b(this);

    /* renamed from: c */
    private Handler f1245c = new Handler();

    private C3038a(Context context) {
        this.f1244b = (ClipboardManager) context.getSystemService("clipboard");
    }

    /* renamed from: a */
    public static C3038a m1518a(Context context) {
        if (f1242d == null) {
            synchronized (C3038a.class) {
                if (f1242d == null) {
                    f1242d = new C3038a(context);
                }
            }
        }
        return f1242d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1519a(ClipData clipData) {
        try {
            this.f1244b.setPrimaryClip(clipData);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public ClipData m1513c() {
        try {
            return this.f1244b.getPrimaryClip();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public C3040c m1520a() {
        ClipData.Item itemAt;
        C3040c cVar = new C3040c();
        ClipData c = m1513c();
        if (c == null || c.getItemCount() <= 0 || (itemAt = c.getItemAt(0)) == null) {
            return cVar;
        }
        String str = null;
        String htmlText = Build.VERSION.SDK_INT >= 16 ? itemAt.getHtmlText() : null;
        if (itemAt.getText() != null) {
            str = itemAt.getText().toString();
        }
        return m1515a(htmlText, str);
    }

    /* renamed from: a */
    public C3040c m1515a(String str, String str2) {
        C3040c cVar = new C3040c();
        if (str != null && str.contains(C3576a.f1492d)) {
            cVar.m1506b(str);
            cVar.m1507b(2);
        }
        if (str2 != null && C3088a.m1330a(str2, 8).contains(C3576a.f1492d)) {
            cVar.m1509a(str2);
            cVar.m1507b(1);
        }
        return cVar;
    }

    /* renamed from: b */
    public void m1514b() {
        this.f1245c.postDelayed(this.f1246e, 2000L);
    }
}
