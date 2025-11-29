package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.os.StrictMode;
import android.os.StrictMode.ThreadPolicy;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

@RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
public class TypefaceCompatUtil {
    private static final String CACHE_FILE_PREFIX = ".font";
    private static final String TAG = "TypefaceCompatUtil";

    private TypefaceCompatUtil() {
    }

    @androidx.annotation.Nullable
    public static java.io.File getTempFile(android.content.Context r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = r5.getCacheDir();
        r0 = 0;
        if (r5 != 0) goto L_0x0008;
    L_0x0007:
        return r0;
    L_0x0008:
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = ".font";
        r1.append(r2);
        r2 = android.os.Process.myPid();
        r1.append(r2);
        r2 = "-";
        r1.append(r2);
        r3 = android.os.Process.myTid();
        r1.append(r3);
        r1.append(r2);
        r1 = r1.toString();
        r2 = 0;
    L_0x002d:
        r3 = 100;
        if (r2 >= r3) goto L_0x004f;
    L_0x0031:
        r3 = new java.io.File;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r4.append(r1);
        r4.append(r2);
        r4 = r4.toString();
        r3.<init>(r5, r4);
        r4 = r3.createNewFile();	 Catch:{ IOException -> 0x004c }
        if (r4 == 0) goto L_0x004c;
    L_0x004b:
        return r3;
    L_0x004c:
        r2 = r2 + 1;
        goto L_0x002d;
    L_0x004f:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatUtil.getTempFile(android.content.Context):java.io.File");
    }

    @androidx.annotation.RequiresApi(19)
    @androidx.annotation.Nullable
    private static java.nio.ByteBuffer mmap(java.io.File r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.io.FileInputStream;	 Catch:{ IOException -> 0x0023 }
        r0.<init>(r7);	 Catch:{ IOException -> 0x0023 }
        r1 = r0.getChannel();	 Catch:{ all -> 0x0019 }
        r5 = r1.size();	 Catch:{ all -> 0x0019 }
        r2 = java.nio.channels.FileChannel.MapMode.READ_ONLY;	 Catch:{ all -> 0x0019 }
        r3 = 0;	 Catch:{ all -> 0x0019 }
        r7 = r1.map(r2, r3, r5);	 Catch:{ all -> 0x0019 }
        r0.close();	 Catch:{ IOException -> 0x0023 }
        return r7;
    L_0x0019:
        r7 = move-exception;
        r0.close();	 Catch:{ all -> 0x001e }
        goto L_0x0022;
    L_0x001e:
        r0 = move-exception;
        r7.addSuppressed(r0);	 Catch:{ IOException -> 0x0023 }
    L_0x0022:
        throw r7;	 Catch:{ IOException -> 0x0023 }
    L_0x0023:
        r7 = 0;
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatUtil.mmap(java.io.File):java.nio.ByteBuffer");
    }

    @androidx.annotation.RequiresApi(19)
    @androidx.annotation.Nullable
    public static java.nio.ByteBuffer mmap(android.content.Context r7, android.os.CancellationSignal r8, android.net.Uri r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = r7.getContentResolver();
        r0 = 0;
        r1 = "r";	 Catch:{ IOException -> 0x004b }
        r7 = r7.openFileDescriptor(r9, r1, r8);	 Catch:{ IOException -> 0x004b }
        if (r7 != 0) goto L_0x0013;	 Catch:{ IOException -> 0x004b }
    L_0x000d:
        if (r7 == 0) goto L_0x0012;	 Catch:{ IOException -> 0x004b }
    L_0x000f:
        r7.close();	 Catch:{ IOException -> 0x004b }
    L_0x0012:
        return r0;
    L_0x0013:
        r8 = new java.io.FileInputStream;	 Catch:{ all -> 0x003f }
        r9 = r7.getFileDescriptor();	 Catch:{ all -> 0x003f }
        r8.<init>(r9);	 Catch:{ all -> 0x003f }
        r1 = r8.getChannel();	 Catch:{ all -> 0x0035 }
        r5 = r1.size();	 Catch:{ all -> 0x0035 }
        r2 = java.nio.channels.FileChannel.MapMode.READ_ONLY;	 Catch:{ all -> 0x0035 }
        r3 = 0;	 Catch:{ all -> 0x0035 }
        r9 = r1.map(r2, r3, r5);	 Catch:{ all -> 0x0035 }
        r8.close();	 Catch:{ all -> 0x003f }
        if (r7 == 0) goto L_0x0034;
    L_0x0031:
        r7.close();	 Catch:{ IOException -> 0x004b }
    L_0x0034:
        return r9;
    L_0x0035:
        r9 = move-exception;
        r8.close();	 Catch:{ all -> 0x003a }
        goto L_0x003e;
    L_0x003a:
        r8 = move-exception;
        r9.addSuppressed(r8);	 Catch:{ all -> 0x003f }
    L_0x003e:
        throw r9;	 Catch:{ all -> 0x003f }
    L_0x003f:
        r8 = move-exception;
        if (r7 == 0) goto L_0x004a;
    L_0x0042:
        r7.close();	 Catch:{ all -> 0x0046 }
        goto L_0x004a;
    L_0x0046:
        r7 = move-exception;
        r8.addSuppressed(r7);	 Catch:{ IOException -> 0x004b }
    L_0x004a:
        throw r8;	 Catch:{ IOException -> 0x004b }
    L_0x004b:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatUtil.mmap(android.content.Context, android.os.CancellationSignal, android.net.Uri):java.nio.ByteBuffer");
    }

    @RequiresApi(19)
    @Nullable
    public static ByteBuffer copyToDirectBuffer(Context context, Resources resources, int i) {
        context = getTempFile(context);
        if (context == null) {
            return null;
        }
        try {
            if (copyToFile(context, resources, i) == null) {
                return null;
            }
            resources = mmap(context);
            context.delete();
            return resources;
        } finally {
            context.delete();
        }
    }

    public static boolean copyToFile(File file, InputStream inputStream) {
        StringBuilder stringBuilder;
        ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        Closeable closeable = null;
        try {
            Closeable fileOutputStream = new FileOutputStream(file, false);
            try {
                file = new byte[1024];
                while (true) {
                    int read = inputStream.read(file);
                    if (read != -1) {
                        fileOutputStream.write(file, 0, read);
                    } else {
                        closeQuietly(fileOutputStream);
                        StrictMode.setThreadPolicy(allowThreadDiskWrites);
                        return true;
                    }
                }
            } catch (IOException e) {
                file = e;
                closeable = fileOutputStream;
                try {
                    inputStream = TAG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Error copying resource contents to temp file: ");
                    stringBuilder.append(file.getMessage());
                    Log.e(inputStream, stringBuilder.toString());
                    closeQuietly(closeable);
                    StrictMode.setThreadPolicy(allowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    file = th;
                    closeQuietly(closeable);
                    StrictMode.setThreadPolicy(allowThreadDiskWrites);
                    throw file;
                }
            } catch (Throwable th2) {
                file = th2;
                closeable = fileOutputStream;
                closeQuietly(closeable);
                StrictMode.setThreadPolicy(allowThreadDiskWrites);
                throw file;
            }
        } catch (IOException e2) {
            file = e2;
            inputStream = TAG;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Error copying resource contents to temp file: ");
            stringBuilder.append(file.getMessage());
            Log.e(inputStream, stringBuilder.toString());
            closeQuietly(closeable);
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            return false;
        }
    }

    public static boolean copyToFile(File file, Resources resources, int i) {
        try {
            resources = resources.openRawResource(i);
            try {
                file = copyToFile(file, resources);
                closeQuietly(resources);
                return file;
            } catch (Throwable th) {
                file = th;
                closeQuietly(resources);
                throw file;
            }
        } catch (Throwable th2) {
            file = th2;
            resources = null;
            closeQuietly(resources);
            throw file;
        }
    }

    public static void closeQuietly(java.io.Closeable r0) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r0 == 0) goto L_0x0005;
    L_0x0002:
        r0.close();	 Catch:{ IOException -> 0x0005 }
    L_0x0005:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatUtil.closeQuietly(java.io.Closeable):void");
    }
}
