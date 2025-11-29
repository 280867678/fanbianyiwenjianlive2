package cc.shinichi.library.b.a.f;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

/* compiled from: ToastUtil.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final Handler f2851a = new Handler(Looper.getMainLooper());

    /* compiled from: ToastUtil.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        final /* synthetic */ Context o0;
        final /* synthetic */ String p0;

        a(Context context, String str) {
            this.o0 = context;
            this.p0 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(this.o0.getApplicationContext(), this.p0, 0).show();
        }
    }

    /* compiled from: ToastUtil.java */
    /* renamed from: cc.shinichi.library.b.a.f.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0109b implements Runnable {
        final /* synthetic */ Context o0;
        final /* synthetic */ String p0;

        RunnableC0109b(Context context, String str) {
            this.o0 = context;
            this.p0 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(this.o0.getApplicationContext(), this.p0, 1).show();
        }
    }

    /* compiled from: ToastUtil.java */
    /* loaded from: classes.dex */
    private static class c {

        /* renamed from: a  reason: collision with root package name */
        private static b f2852a = new b();

        private c() {
        }
    }

    public static b a() {
        return c.f2852a;
    }

    public void b(Context context, String str) {
        f2851a.post(new a(context, str));
    }

    public void a(Context context, String str) {
        f2851a.post(new RunnableC0109b(context, str));
    }
}
