package androidx.core.content;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import p006b.p028g.p034h.C1038a;
import p006b.p028g.p034h.C1041c;

/* renamed from: androidx.core.content.a */
/* loaded from: classes.dex */
public final class C0463a {
    /* renamed from: a */
    public static Cursor m24649a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, C1038a c1038a) {
        Object m21943b;
        if (Build.VERSION.SDK_INT < 16) {
            if (c1038a != null) {
                c1038a.m21940e();
            }
            return contentResolver.query(uri, strArr, str, strArr2, str2);
        }
        if (c1038a != null) {
            try {
                m21943b = c1038a.m21943b();
            } catch (Exception e) {
                if (!(e instanceof OperationCanceledException)) {
                    throw e;
                }
                throw new C1041c();
            }
        } else {
            m21943b = null;
        }
        return contentResolver.query(uri, strArr, str, strArr2, str2, (CancellationSignal) m21943b);
    }
}
