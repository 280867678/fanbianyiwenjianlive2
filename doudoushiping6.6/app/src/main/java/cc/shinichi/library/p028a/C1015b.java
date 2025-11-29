package cc.shinichi.library.p028a;

import android.app.Activity;
import android.content.Context;
import com.bumptech.glide.Glide;
import java.io.File;

/* renamed from: cc.shinichi.library.a.b */
/* loaded from: classes2.dex */
public class C1015b {
    /* renamed from: a */
    public static File m70280a(Context context, String str) {
        return null;
    }

    /* renamed from: a */
    public static void m70282a(Activity activity) {
        Glide.get(activity.getApplicationContext()).clearMemory();
    }

    /* renamed from: a */
    public static void m70281a(final Context context) {
        new Thread(new Runnable() { // from class: cc.shinichi.library.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                Glide.get(context.getApplicationContext()).clearDiskCache();
            }
        }).start();
    }
}
