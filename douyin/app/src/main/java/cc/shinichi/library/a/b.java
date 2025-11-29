package cc.shinichi.library.a;

import android.app.Activity;
import android.content.Context;
import com.bumptech.glide.c;
import com.bumptech.glide.k.a;
import com.bumptech.glide.load.engine.a0.a;
import com.bumptech.glide.load.k.g;
import java.io.File;

/* compiled from: ImageLoader.java */
/* loaded from: classes.dex */
public class b {

    /* compiled from: ImageLoader.java */
    /* loaded from: classes.dex */
    static class a implements Runnable {
        final /* synthetic */ Context o0;

        a(Context context) {
            this.o0 = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.a(this.o0.getApplicationContext()).a();
        }
    }

    public static File a(Context context, String str) {
        try {
            a.e f = com.bumptech.glide.k.a.a(new File(context.getCacheDir(), a.AbstractC0141a.f3741b), 1, 1, 262144000L).f(new cc.shinichi.library.a.d.b().a(new cc.shinichi.library.a.d.a(new g(str), com.bumptech.glide.n.c.a())));
            if (f != null) {
                return f.a(0);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void a(Activity activity) {
        c.a(activity.getApplicationContext()).b();
    }

    public static void a(Context context) {
        new Thread(new a(context)).start();
    }
}
