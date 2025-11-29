package com.io.liquidlink.p066a;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import com.io.liquidlink.p074i.C2106a;
import com.pm.liquidlink.p089c.C2716a;
import com.pm.liquidlink.p089c.C2719d;

/* renamed from: com.io.liquidlink.a.a */
public class C2056a {

    /* renamed from: d */
    private static volatile C2056a f1421d;

    /* renamed from: b */
    private ClipboardManager f1422b;

    /* renamed from: c */
    private Handler f1423c;

    /* renamed from: e */
    private Runnable f1424e = new RunnableC2057b(this);

    private C2056a(Context context) {
        C2719d.m2095a(C2056a.class);
        this.f1422b = (ClipboardManager) context.getSystemService("clipboard");
        this.f1423c = new Handler();
    }

    /* renamed from: a */
    public static C2056a m1725a(Context context) {
        if (f1421d == null) {
            synchronized (C2056a.class) {
                if (f1421d == null) {
                    f1421d = new C2056a(context);
                }
            }
        }
        return f1421d;
    }

    /* access modifiers changed from: private */
    /* renamed from: a */
    public void m1726a(ClipData clipData) {
        try {
            this.f1422b.setPrimaryClip(clipData);
        } catch (Exception unused) {
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: c */
    public ClipData m1728c() {
        try {
            return this.f1422b.getPrimaryClip();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public C2058c mo33349a() {
        ClipData.Item itemAt;
        C2058c cVar = new C2058c();
        ClipData c = m1728c();
        if (c == null || c.getItemCount() <= 0 || (itemAt = c.getItemAt(0)) == null) {
            return cVar;
        }
        String str = null;
        String htmlText = Build.VERSION.SDK_INT >= 16 ? itemAt.getHtmlText() : null;
        if (itemAt.getText() != null) {
            str = itemAt.getText().toString();
        }
        return mo33350a(htmlText, str);
    }

    /* renamed from: a */
    public C2058c mo33350a(String str, String str2) {
        C2058c cVar = new C2058c();
        if (str != null && str.contains(C2716a.f1802d)) {
            cVar.mo33358b(str);
            cVar.mo33357b(2);
        }
        if (str2 != null && C2106a.m1922a(str2, 8).contains(C2716a.f1802d)) {
            cVar.mo33355a(str2);
            cVar.mo33357b(1);
        }
        return cVar;
    }

    /* renamed from: b */
    public void mo33351b() {
        this.f1423c.postDelayed(this.f1424e, 2000);
    }
}
