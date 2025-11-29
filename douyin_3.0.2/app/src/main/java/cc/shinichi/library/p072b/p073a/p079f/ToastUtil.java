package cc.shinichi.library.p072b.p073a.p079f;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

/* renamed from: cc.shinichi.library.b.a.f.b */
/* loaded from: classes.dex */
public class ToastUtil {

    /* renamed from: a */
    private static final Handler f8619a = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public static ToastUtil m30205a() {
        return C1246a.f8626a;
    }

    /* renamed from: a */
    public void m30204a(final Context context, final String str) {
        f8619a.post(new Runnable() { // from class: cc.shinichi.library.b.a.f.b.1
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(context.getApplicationContext(), str, 0).show();
            }
        });
    }

    /* renamed from: b */
    public void m30203b(final Context context, final String str) {
        f8619a.post(new Runnable() { // from class: cc.shinichi.library.b.a.f.b.2
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(context.getApplicationContext(), str, 1).show();
            }
        });
    }

    /* compiled from: ToastUtil.java */
    /* renamed from: cc.shinichi.library.b.a.f.b$a */
    /* loaded from: classes.dex */
    private static class C1246a {

        /* renamed from: a */
        private static ToastUtil f8626a = new ToastUtil();

        private C1246a() {
        }
    }
}
