package cc.shinichi.library.p070a;

import android.app.Activity;
import android.content.Context;
import cc.shinichi.library.p070a.p071a.DataCacheKey;
import cc.shinichi.library.p070a.p071a.SafeKeyGenerator;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.p147b.DiskCache;
import com.bumptech.glide.load.p144b.GlideUrl;
import com.bumptech.glide.p138a.DiskLruCache;
import com.bumptech.glide.p141d.EmptySignature;
import java.io.File;

/* renamed from: cc.shinichi.library.a.b */
/* loaded from: classes.dex */
public class ImageLoader {
    /* renamed from: a */
    public static File m34243a(Context context, String str) {
        try {
            DiskLruCache.C2023d a = DiskLruCache.m28728a(new File(context.getCacheDir(), DiskCache.AbstractC2141a.f13488b), 1, 1, 262144000L).m28724a(new SafeKeyGenerator().m34246a(new DataCacheKey(new GlideUrl(str), EmptySignature.m28573a())));
            if (a != null) {
                return a.m28676a(0);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static void m34245a(Activity activity) {
        Glide.m28640b(activity.getApplicationContext()).m28630g();
    }

    /* renamed from: a */
    public static void m34244a(final Context context) {
        new Thread(new Runnable() { // from class: cc.shinichi.library.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                Glide.m28640b(context.getApplicationContext()).m28629h();
            }
        }).start();
    }
}
