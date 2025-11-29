package androidx.core.content;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.OperationCanceledException;
import androidx.core.p030os.CancellationSignal;

/* renamed from: androidx.core.content.a */
/* loaded from: classes.dex */
public final class ContentResolverCompat {
    private ContentResolverCompat() {
    }

    /* renamed from: a */
    public static Cursor m35943a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal bVar) {
        Object d;
        if (Build.VERSION.SDK_INT >= 16) {
            if (bVar != null) {
                try {
                    d = bVar.m35528d();
                } catch (Exception e) {
                    if (e instanceof OperationCanceledException) {
                        throw new androidx.core.p030os.OperationCanceledException();
                    }
                    throw e;
                }
            } else {
                d = null;
            }
            return contentResolver.query(uri, strArr, str, strArr2, str2, (android.os.CancellationSignal) d);
        }
        if (bVar != null) {
            bVar.m35530b();
        }
        return contentResolver.query(uri, strArr, str, strArr2, str2);
    }
}
