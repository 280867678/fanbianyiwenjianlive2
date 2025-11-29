package cc.shinichi.library.p068a;

import android.app.Activity;
import android.content.Context;
import cc.shinichi.library.p068a.p069a.DataCacheKey;
import cc.shinichi.library.p068a.p069a.SafeKeyGenerator;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.p140b.DiskCache;
import com.bumptech.glide.load.p137b.GlideUrl;
import com.bumptech.glide.p131a.DiskLruCache;
import com.bumptech.glide.p134d.EmptySignature;
import java.io.File;

/* renamed from: cc.shinichi.library.a.b */
/* loaded from: classes.dex */
public class ImageLoader {
    /* renamed from: a */
    public static File m30386a(Context context, String str) {
        try {
            DiskLruCache.C1739d a = DiskLruCache.m25595a(new File(context.getCacheDir(), DiskCache.AbstractC1856a.f11744b), 1, 1, 262144000L).m25591a(new SafeKeyGenerator().m30389a(new DataCacheKey(new GlideUrl(str), EmptySignature.m25440a())));
            if (a != null) {
                return a.m25543a(0);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static void m30388a(Activity activity) {
        Glide.m25507b(activity.getApplicationContext()).m25497g();
    }

    /* renamed from: a */
    public static void m30387a(final Context context) {
        new Thread(new Runnable() { // from class: cc.shinichi.library.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                Glide.m25507b(context.getApplicationContext()).m25496h();
            }
        }).start();
    }
}
