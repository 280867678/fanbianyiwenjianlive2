package android.support.p025v4.content;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.OperationCanceledException;
import android.support.p025v4.p029c.CancellationSignal;

/* renamed from: android.support.v4.content.b */
/* loaded from: classes.dex */
public final class ContentResolverCompat {
    /* renamed from: a */
    public static Cursor m24406a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal aVar) {
        Object d;
        if (Build.VERSION.SDK_INT >= 16) {
            if (aVar != null) {
                try {
                    d = aVar.m24481d();
                } catch (Exception e) {
                    if (e instanceof OperationCanceledException) {
                        throw new android.support.p025v4.p029c.OperationCanceledException();
                    }
                    throw e;
                }
            } else {
                d = null;
            }
            return contentResolver.query(uri, strArr, str, strArr2, str2, (android.os.CancellationSignal) d);
        }
        if (aVar != null) {
            aVar.m24483b();
        }
        return contentResolver.query(uri, strArr, str, strArr2, str2);
    }
}
