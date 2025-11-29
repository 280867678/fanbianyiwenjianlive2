package androidx.p035d.p036a;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(19)
/* renamed from: androidx.d.a.b */
/* loaded from: classes.dex */
class DocumentsContractApi19 {

    /* renamed from: a */
    private static final String f4382a = "DocumentFile";

    /* renamed from: b */
    private static final int f4383b = 512;

    /* renamed from: a */
    public static boolean m34323a(Context context, Uri uri) {
        return DocumentsContract.isDocumentUri(context, uri) && (m34316d(context, uri) & 512) != 0;
    }

    @Nullable
    /* renamed from: b */
    public static String m34318b(Context context, Uri uri) {
        return m34320a(context, uri, "_display_name", (String) null);
    }

    @Nullable
    /* renamed from: l */
    private static String m34308l(Context context, Uri uri) {
        return m34320a(context, uri, "mime_type", (String) null);
    }

    @Nullable
    /* renamed from: c */
    public static String m34317c(Context context, Uri uri) {
        String l = m34308l(context, uri);
        if ("vnd.android.document/directory".equals(l)) {
            return null;
        }
        return l;
    }

    /* renamed from: d */
    public static long m34316d(Context context, Uri uri) {
        return m34321a(context, uri, "flags", 0L);
    }

    /* renamed from: e */
    public static boolean m34315e(Context context, Uri uri) {
        return "vnd.android.document/directory".equals(m34308l(context, uri));
    }

    /* renamed from: f */
    public static boolean m34314f(Context context, Uri uri) {
        String l = m34308l(context, uri);
        return !"vnd.android.document/directory".equals(l) && !TextUtils.isEmpty(l);
    }

    /* renamed from: g */
    public static long m34313g(Context context, Uri uri) {
        return m34321a(context, uri, "last_modified", 0L);
    }

    /* renamed from: h */
    public static long m34312h(Context context, Uri uri) {
        return m34321a(context, uri, "_size", 0L);
    }

    /* renamed from: i */
    public static boolean m34311i(Context context, Uri uri) {
        return context.checkCallingOrSelfUriPermission(uri, 1) == 0 && !TextUtils.isEmpty(m34308l(context, uri));
    }

    /* renamed from: j */
    public static boolean m34310j(Context context, Uri uri) {
        if (context.checkCallingOrSelfUriPermission(uri, 2) != 0) {
            return false;
        }
        String l = m34308l(context, uri);
        int a = m34322a(context, uri, "flags", 0);
        if (TextUtils.isEmpty(l)) {
            return false;
        }
        if ((a & 4) != 0) {
            return true;
        }
        if (!"vnd.android.document/directory".equals(l) || (a & 8) == 0) {
            return !TextUtils.isEmpty(l) && (a & 2) != 0;
        }
        return true;
    }

    /* renamed from: k */
    public static boolean m34309k(Context context, Uri uri) {
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = false;
        Cursor cursor = null;
        try {
            cursor = contentResolver.query(uri, new String[]{"document_id"}, null, null, null);
            if (cursor.getCount() > 0) {
                z = true;
            }
            return z;
        } catch (Exception e) {
            Log.w(f4382a, "Failed query: " + e);
            return false;
        } finally {
            m34319a(cursor);
        }
    }

    @Nullable
    /* renamed from: a */
    private static String m34320a(Context context, Uri uri, String str, @Nullable String str2) {
        Cursor cursor = null;
        try {
            cursor = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            return (!cursor.moveToFirst() || cursor.isNull(0)) ? str2 : cursor.getString(0);
        } catch (Exception e) {
            Log.w(f4382a, "Failed query: " + e);
            return str2;
        } finally {
            m34319a(cursor);
        }
    }

    /* renamed from: a */
    private static int m34322a(Context context, Uri uri, String str, int i) {
        return (int) m34321a(context, uri, str, i);
    }

    /* renamed from: a */
    private static long m34321a(Context context, Uri uri, String str, long j) {
        Cursor cursor = null;
        try {
            cursor = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            return (!cursor.moveToFirst() || cursor.isNull(0)) ? j : cursor.getLong(0);
        } catch (Exception e) {
            Log.w(f4382a, "Failed query: " + e);
            return j;
        } finally {
            m34319a(cursor);
        }
    }

    /* renamed from: a */
    private static void m34319a(@Nullable AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    private DocumentsContractApi19() {
    }
}
