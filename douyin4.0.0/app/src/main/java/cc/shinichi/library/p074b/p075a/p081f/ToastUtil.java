package cc.shinichi.library.p074b.p075a.p081f;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

/* renamed from: cc.shinichi.library.b.a.f.b */
/* loaded from: classes.dex */
public class ToastUtil {

    /* renamed from: a */
    private static final Handler f10143a = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public static ToastUtil m34062a() {
        return C1452a.f10150a;
    }

    /* renamed from: a */
    public void m34061a(final Context context, final String str) {
        f10143a.post(new Runnable() { // from class: cc.shinichi.library.b.a.f.b.1
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(context.getApplicationContext(), str, 0).show();
            }
        });
    }

    /* renamed from: b */
    public void m34060b(final Context context, final String str) {
        f10143a.post(new Runnable() { // from class: cc.shinichi.library.b.a.f.b.2
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(context.getApplicationContext(), str, 1).show();
            }
        });
    }

    /* compiled from: ToastUtil.java */
    /* renamed from: cc.shinichi.library.b.a.f.b$a */
    /* loaded from: classes.dex */
    private static class C1452a {

        /* renamed from: a */
        private static ToastUtil f10150a = new ToastUtil();

        private C1452a() {
        }
    }
}
