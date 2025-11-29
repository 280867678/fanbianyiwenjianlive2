package p063c.p219j.p220a.p233q.p237d;

import android.content.Context;
import android.media.MediaScannerConnection;
import java.io.File;

/* renamed from: c.j.a.q.d.b */
/* loaded from: classes.dex */
public class C3145b {
    /* renamed from: a */
    public static void m14983a(Context context, File... fileArr) {
        int length = fileArr.length;
        for (int i = 0; i < length; i++) {
            m14982b(context, fileArr[i].getAbsolutePath());
        }
    }

    /* renamed from: b */
    public static void m14982b(Context context, String... strArr) {
        MediaScannerConnection.scanFile(context.getApplicationContext(), strArr, null, null);
    }
}
