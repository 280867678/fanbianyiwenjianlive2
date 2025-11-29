package cc.shinichi.library.p029b.p035f;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

/* renamed from: cc.shinichi.library.b.f.b */
/* loaded from: classes2.dex */
public class C1037b {

    /* renamed from: a */
    private static final Handler f3051a = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public static C1037b m70112a() {
        return C1040a.f3058a;
    }

    /* renamed from: a */
    public void m70111a(final Context context, final String str) {
        f3051a.post(new Runnable() { // from class: cc.shinichi.library.b.f.b.1
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(context.getApplicationContext(), str, 0).show();
            }
        });
    }

    /* renamed from: b */
    public void m70110b(final Context context, final String str) {
        f3051a.post(new Runnable() { // from class: cc.shinichi.library.b.f.b.2
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(context.getApplicationContext(), str, 1).show();
            }
        });
    }

    /* renamed from: cc.shinichi.library.b.f.b$a */
    /* loaded from: classes2.dex */
    private static class C1040a {

        /* renamed from: a */
        private static C1037b f3058a = new C1037b();

        private C1040a() {
        }
    }
}
