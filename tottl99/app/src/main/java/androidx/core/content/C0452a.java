package androidx.core.content;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import p006b.p028g.p034h.C1020a;
import p006b.p028g.p034h.C1023c;

/* renamed from: androidx.core.content.a */
/* loaded from: classes.dex */
public final class C0452a {
    /* renamed from: a */
    public static Cursor m2464a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, C1020a c1020a) {
        Object mo5837b;
        if (Build.VERSION.SDK_INT < 16) {
            if (c1020a != null) {
                c1020a.mo5840e();
            }
            return contentResolver.query(uri, strArr, str, strArr2, str2);
        }
        if (c1020a != null) {
            try {
                mo5837b = c1020a.mo5837b();
            } catch (Exception e) {
                if (!(e instanceof OperationCanceledException)) {
                    throw e;
                }
                throw new C1023c();
            }
        } else {
            mo5837b = null;
        }
        return contentResolver.query(uri, strArr, str, strArr2, str2, (CancellationSignal) mo5837b);
    }
}
