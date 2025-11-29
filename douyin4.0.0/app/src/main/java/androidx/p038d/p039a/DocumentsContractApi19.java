package androidx.p038d.p039a;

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
    private static final String f5787a = "DocumentFile";

    /* renamed from: b */
    private static final int f5788b = 512;

    /* renamed from: a */
    public static boolean m38027a(Context context, Uri uri) {
        return DocumentsContract.isDocumentUri(context, uri) && (m38020d(context, uri) & 512) != 0;
    }

    @Nullable
    /* renamed from: b */
    public static String m38022b(Context context, Uri uri) {
        return m38024a(context, uri, "_display_name", (String) null);
    }

    @Nullable
    /* renamed from: l */
    private static String m38012l(Context context, Uri uri) {
        return m38024a(context, uri, "mime_type", (String) null);
    }

    @Nullable
    /* renamed from: c */
    public static String m38021c(Context context, Uri uri) {
        String l = m38012l(context, uri);
        if ("vnd.android.document/directory".equals(l)) {
            return null;
        }
        return l;
    }

    /* renamed from: d */
    public static long m38020d(Context context, Uri uri) {
        return m38025a(context, uri, "flags", 0L);
    }

    /* renamed from: e */
    public static boolean m38019e(Context context, Uri uri) {
        return "vnd.android.document/directory".equals(m38012l(context, uri));
    }

    /* renamed from: f */
    public static boolean m38018f(Context context, Uri uri) {
        String l = m38012l(context, uri);
        return !"vnd.android.document/directory".equals(l) && !TextUtils.isEmpty(l);
    }

    /* renamed from: g */
    public static long m38017g(Context context, Uri uri) {
        return m38025a(context, uri, "last_modified", 0L);
    }

    /* renamed from: h */
    public static long m38016h(Context context, Uri uri) {
        return m38025a(context, uri, "_size", 0L);
    }

    /* renamed from: i */
    public static boolean m38015i(Context context, Uri uri) {
        return context.checkCallingOrSelfUriPermission(uri, 1) == 0 && !TextUtils.isEmpty(m38012l(context, uri));
    }

    /* renamed from: j */
    public static boolean m38014j(Context context, Uri uri) {
        if (context.checkCallingOrSelfUriPermission(uri, 2) != 0) {
            return false;
        }
        String l = m38012l(context, uri);
        int a = m38026a(context, uri, "flags", 0);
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
    public static boolean m38013k(Context context, Uri uri) {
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
            Log.w(f5787a, "Failed query: " + e);
            return false;
        } finally {
            m38023a(cursor);
        }
    }

    @Nullable
    /* renamed from: a */
    private static String m38024a(Context context, Uri uri, String str, @Nullable String str2) {
        Cursor cursor = null;
        try {
            cursor = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            return (!cursor.moveToFirst() || cursor.isNull(0)) ? str2 : cursor.getString(0);
        } catch (Exception e) {
            Log.w(f5787a, "Failed query: " + e);
            return str2;
        } finally {
            m38023a(cursor);
        }
    }

    /* renamed from: a */
    private static int m38026a(Context context, Uri uri, String str, int i) {
        return (int) m38025a(context, uri, str, i);
    }

    /* renamed from: a */
    private static long m38025a(Context context, Uri uri, String str, long j) {
        Cursor cursor = null;
        try {
            cursor = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            return (!cursor.moveToFirst() || cursor.isNull(0)) ? j : cursor.getLong(0);
        } catch (Exception e) {
            Log.w(f5787a, "Failed query: " + e);
            return j;
        } finally {
            m38023a(cursor);
        }
    }

    /* renamed from: a */
    private static void m38023a(@Nullable AutoCloseable autoCloseable) {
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
