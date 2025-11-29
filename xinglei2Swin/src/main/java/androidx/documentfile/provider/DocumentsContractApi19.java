package androidx.documentfile.provider;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(19)
class DocumentsContractApi19 {
    private static final int FLAG_VIRTUAL_DOCUMENT = 512;
    private static final String TAG = "DocumentFile";

    public static boolean isVirtual(Context context, Uri uri) {
        boolean z = false;
        if (!DocumentsContract.isDocumentUri(context, uri)) {
            return false;
        }
        if ((getFlags(context, uri) & 512) != 0) {
            z = true;
        }
        return z;
    }

    @Nullable
    public static String getName(Context context, Uri uri) {
        return queryForString(context, uri, "_display_name", null);
    }

    @Nullable
    private static String getRawType(Context context, Uri uri) {
        return queryForString(context, uri, "mime_type", null);
    }

    @Nullable
    public static String getType(Context context, Uri uri) {
        context = getRawType(context, uri);
        return "vnd.android.document/directory".equals(context) != null ? null : context;
    }

    public static long getFlags(Context context, Uri uri) {
        return queryForLong(context, uri, "flags", 0);
    }

    public static boolean isDirectory(Context context, Uri uri) {
        return "vnd.android.document/directory".equals(getRawType(context, uri));
    }

    public static boolean isFile(Context context, Uri uri) {
        context = getRawType(context, uri);
        if ("vnd.android.document/directory".equals(context) == null) {
            if (TextUtils.isEmpty(context) == null) {
                return true;
            }
        }
        return null;
    }

    public static long lastModified(Context context, Uri uri) {
        return queryForLong(context, uri, "last_modified", 0);
    }

    public static long length(Context context, Uri uri) {
        return queryForLong(context, uri, "_size", 0);
    }

    public static boolean canRead(Context context, Uri uri) {
        return context.checkCallingOrSelfUriPermission(uri, 1) == 0 && TextUtils.isEmpty(getRawType(context, uri)) == null;
    }

    public static boolean canWrite(Context context, Uri uri) {
        if (context.checkCallingOrSelfUriPermission(uri, 2) != 0) {
            return false;
        }
        CharSequence rawType = getRawType(context, uri);
        context = queryForInt(context, uri, "flags", 0);
        if (TextUtils.isEmpty(rawType) != null) {
            return false;
        }
        if ((context & 4) != null) {
            return true;
        }
        if ("vnd.android.document/directory".equals(rawType) != null && (context & 8) != null) {
            return true;
        }
        if (TextUtils.isEmpty(rawType) != null || (context & 2) == null) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean exists(android.content.Context r7, android.net.Uri r8) {
        /*
        r0 = r7.getContentResolver();
        r7 = 0;
        r6 = 0;
        r1 = "document_id";
        r2 = new java.lang.String[]{r1};	 Catch:{ Exception -> 0x0021 }
        r3 = 0;
        r4 = 0;
        r5 = 0;
        r1 = r8;
        r6 = r0.query(r1, r2, r3, r4, r5);	 Catch:{ Exception -> 0x0021 }
        r8 = r6.getCount();	 Catch:{ Exception -> 0x0021 }
        if (r8 <= 0) goto L_0x001b;
    L_0x001a:
        r7 = 1;
    L_0x001b:
        closeQuietly(r6);
        return r7;
    L_0x001f:
        r7 = move-exception;
        goto L_0x003c;
    L_0x0021:
        r8 = move-exception;
        r0 = "DocumentFile";
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x001f }
        r1.<init>();	 Catch:{ all -> 0x001f }
        r2 = "Failed query: ";
        r1.append(r2);	 Catch:{ all -> 0x001f }
        r1.append(r8);	 Catch:{ all -> 0x001f }
        r8 = r1.toString();	 Catch:{ all -> 0x001f }
        android.util.Log.w(r0, r8);	 Catch:{ all -> 0x001f }
        closeQuietly(r6);
        return r7;
    L_0x003c:
        closeQuietly(r6);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.documentfile.provider.DocumentsContractApi19.exists(android.content.Context, android.net.Uri):boolean");
    }

    @Nullable
    private static String queryForString(Context context, Uri uri, String str, @Nullable String str2) {
        AutoCloseable autoCloseable = null;
        try {
            autoCloseable = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            if (autoCloseable.moveToFirst() == null || autoCloseable.isNull(0) != null) {
                closeQuietly(autoCloseable);
                return str2;
            }
            context = autoCloseable.getString(0);
            return context;
        } catch (Context context2) {
            uri = TAG;
            str = new StringBuilder();
            str.append("Failed query: ");
            str.append(context2);
            context2 = str.toString();
            Log.w(uri, context2);
            return str2;
        } finally {
            closeQuietly(autoCloseable);
        }
    }

    private static int queryForInt(Context context, Uri uri, String str, int i) {
        return (int) queryForLong(context, uri, str, (long) i);
    }

    private static long queryForLong(Context context, Uri uri, String str, long j) {
        AutoCloseable autoCloseable = null;
        try {
            autoCloseable = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            if (autoCloseable.moveToFirst() == null || autoCloseable.isNull(0) != null) {
                closeQuietly(autoCloseable);
                return j;
            }
            context = autoCloseable.getLong(0);
            return context;
        } catch (Context context2) {
            uri = TAG;
            str = new StringBuilder();
            str.append("Failed query: ");
            str.append(context2);
            context2 = str.toString();
            Log.w(uri, context2);
            return j;
        } finally {
            closeQuietly(autoCloseable);
        }
    }

    private static void closeQuietly(@androidx.annotation.Nullable java.lang.AutoCloseable r0) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r0 == 0) goto L_0x0008;
    L_0x0002:
        r0.close();	 Catch:{ RuntimeException -> 0x0006, Exception -> 0x0008 }
        goto L_0x0008;
    L_0x0006:
        r0 = move-exception;
        throw r0;
    L_0x0008:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(java.lang.AutoCloseable):void");
    }

    private DocumentsContractApi19() {
    }
}
