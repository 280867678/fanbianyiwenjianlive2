package p063c.p221k.p222a.p235q.p239d;

import android.content.Context;
import android.media.MediaScannerConnection;
import java.io.File;

/* renamed from: c.k.a.q.d.b */
/* loaded from: classes.dex */
public class C3169b {
    /* renamed from: a */
    public static void m15984a(Context context, File... fileArr) {
        int length = fileArr.length;
        for (int i = 0; i < length; i++) {
            m15983b(context, fileArr[i].getAbsolutePath());
        }
    }

    /* renamed from: b */
    public static void m15983b(Context context, String... strArr) {
        MediaScannerConnection.scanFile(context.getApplicationContext(), strArr, null, null);
    }
}
