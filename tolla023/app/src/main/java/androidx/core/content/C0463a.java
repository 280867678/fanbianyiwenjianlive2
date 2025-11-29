package androidx.core.content;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import p006b.p028g.p034h.C1046a;
import p006b.p028g.p034h.C1049c;

/* renamed from: androidx.core.content.a */
/* loaded from: classes.dex */
public final class C0463a {
    /* renamed from: a */
    public static Cursor m25684a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, C1046a c1046a) {
        Object m22988b;
        if (Build.VERSION.SDK_INT < 16) {
            if (c1046a != null) {
                c1046a.m22985e();
            }
            return contentResolver.query(uri, strArr, str, strArr2, str2);
        }
        if (c1046a != null) {
            try {
                m22988b = c1046a.m22988b();
            } catch (Exception e) {
                if (!(e instanceof OperationCanceledException)) {
                    throw e;
                }
                throw new C1049c();
            }
        } else {
            m22988b = null;
        }
        return contentResolver.query(uri, strArr, str, strArr2, str2, (CancellationSignal) m22988b);
    }
}
