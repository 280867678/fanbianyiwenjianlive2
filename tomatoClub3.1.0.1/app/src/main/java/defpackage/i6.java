package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import com.fm.openinstall.b.a;

/* renamed from: i6  reason: default package */
/* loaded from: classes.dex */
public class i6 {
    private static volatile i6 d;
    private ClipboardManager a;
    Runnable c = new j6(this);
    private Handler b = new Handler();

    private i6(Context context) {
        c8.a(i6.class);
        this.a = (ClipboardManager) context.getSystemService("clipboard");
    }

    public static i6 a(Context context) {
        if (d == null) {
            synchronized (i6.class) {
                if (d == null) {
                    d = new i6(context);
                }
            }
        }
        return d;
    }

    private boolean a(String str) {
        try {
            int indexOf = str.indexOf(a8.e) + a8.e.length();
            return System.currentTimeMillis() < Long.parseLong(str.substring(indexOf, str.indexOf("-", indexOf)));
        } catch (Exception unused) {
            return true;
        }
    }

    public a a(String str, String str2) {
        a aVar = new a();
        if (str != null && str.contains(a8.d)) {
            aVar.b(str);
            aVar.b(2);
        }
        if (str2 != null && e8.a(str2).contains(a8.d)) {
            aVar.a(str2);
            aVar.b(1);
        }
        return aVar;
    }

    public boolean a() {
        ClipData.Item itemAt;
        ClipData primaryClip = this.a.getPrimaryClip();
        if (!(primaryClip == null || primaryClip.getItemCount() <= 0 || (itemAt = primaryClip.getItemAt(0)) == null)) {
            String str = null;
            String htmlText = Build.VERSION.SDK_INT >= 16 ? itemAt.getHtmlText() : null;
            if (itemAt.getText() != null) {
                str = itemAt.getText().toString();
            }
            if (htmlText != null && htmlText.contains(a8.e)) {
                if (a(htmlText)) {
                    return true;
                }
                c();
            }
            if (str != null) {
                String a = e8.a(str);
                if (a.contains(a8.e)) {
                    if (a(a)) {
                        return true;
                    }
                    c();
                }
            }
        }
        return false;
    }

    public a b() {
        ClipData.Item itemAt;
        a aVar = new a();
        ClipData primaryClip = this.a.getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0 || (itemAt = primaryClip.getItemAt(0)) == null) {
            return aVar;
        }
        String str = null;
        String htmlText = Build.VERSION.SDK_INT >= 16 ? itemAt.getHtmlText() : null;
        if (itemAt.getText() != null) {
            str = itemAt.getText().toString();
        }
        return a(htmlText, str);
    }

    public void c() {
        this.b.postDelayed(this.c, 2000L);
    }
}
