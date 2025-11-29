package com.io.liquidlink.a;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import com.pm.liquidlink.c.d;

/* loaded from: classes3.dex */
public class a {
    private static volatile a d;

    /* renamed from: b  reason: collision with root package name */
    private ClipboardManager f510b;
    private Runnable e = new b(this);
    private Handler c = new Handler();

    private a(Context context) {
        d.a(a.class);
        this.f510b = (ClipboardManager) context.getSystemService("clipboard");
    }

    public static a a(Context context) {
        if (d == null) {
            synchronized (a.class) {
                if (d == null) {
                    d = new a(context);
                }
            }
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ClipData clipData) {
        try {
            this.f510b.setPrimaryClip(clipData);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ClipData c() {
        try {
            return this.f510b.getPrimaryClip();
        } catch (Exception unused) {
            return null;
        }
    }

    public c a() {
        ClipData.Item itemAt;
        c cVar = new c();
        ClipData c = c();
        if (c == null || c.getItemCount() <= 0 || (itemAt = c.getItemAt(0)) == null) {
            return cVar;
        }
        String str = null;
        String htmlText = Build.VERSION.SDK_INT >= 16 ? itemAt.getHtmlText() : null;
        if (itemAt.getText() != null) {
            str = itemAt.getText().toString();
        }
        return a(htmlText, str);
    }

    public c a(String str, String str2) {
        c cVar = new c();
        if (str != null && str.contains(com.pm.liquidlink.c.a.d)) {
            cVar.b(str);
            cVar.b(2);
        }
        if (str2 != null && com.io.liquidlink.i.a.a(str2, 8).contains(com.pm.liquidlink.c.a.d)) {
            cVar.a(str2);
            cVar.b(1);
        }
        return cVar;
    }

    public void b() {
        this.c.postDelayed(this.e, 2000L);
    }
}
