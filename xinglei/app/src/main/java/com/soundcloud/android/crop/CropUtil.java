package com.soundcloud.android.crop;

import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.soundcloud.android.crop.MonitoredActivity;
import com.yalantis1.ucrop1.util.MimeType;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes12.dex */
class CropUtil {
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_FILE = "file";

    CropUtil() {
    }

    public static void closeSilently(@Nullable Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static int getExifRotation(File file) {
        if (file == null) {
            return 0;
        }
        try {
            int attributeInt = new ExifInterface(file.getAbsolutePath()).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 0);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e) {
            Log.e("Error getting Exif data", e);
            return 0;
        }
    }

    public static boolean copyExifRotation(File file, File file2) {
        if (!(file == null || file2 == null)) {
            try {
                ExifInterface exifInterface = new ExifInterface(file.getAbsolutePath());
                ExifInterface exifInterface2 = new ExifInterface(file2.getAbsolutePath());
                exifInterface2.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, exifInterface.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION));
                exifInterface2.saveAttributes();
                return true;
            } catch (IOException e) {
                Log.e("Error copying Exif data", e);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
        if (r3 != null) goto L_0x007b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
        if (r3 == null) goto L_0x008f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007b, code lost:
        r3.close();
     */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.File getFromMediaUri(android.content.Context r9, android.content.ContentResolver r10, android.net.Uri r11) {
        /*
            r0 = 0
            if (r11 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.String r1 = r11.getScheme()
            java.lang.String r2 = "file"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x001a
            java.io.File r9 = new java.io.File
            java.lang.String r10 = r11.getPath()
            r9.<init>(r10)
            return r9
        L_0x001a:
            java.lang.String r1 = r11.getScheme()
            java.lang.String r2 = "content"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x008f
            java.lang.String r1 = "_display_name"
            java.lang.String r2 = "_data"
            java.lang.String[] r5 = new java.lang.String[]{r2, r1}
            r6 = 0
            r7 = 0
            r8 = 0
            r3 = r10
            r4 = r11
            android.database.Cursor r3 = r3.query(r4, r5, r6, r7, r8)     // Catch: all -> 0x0075, SecurityException -> 0x0078, IllegalArgumentException -> 0x007f
            if (r3 == 0) goto L_0x0072
            boolean r4 = r3.moveToFirst()     // Catch: all -> 0x006c, SecurityException -> 0x006e, IllegalArgumentException -> 0x0070
            if (r4 == 0) goto L_0x0072
            java.lang.String r4 = r11.toString()     // Catch: all -> 0x006c, SecurityException -> 0x006e, IllegalArgumentException -> 0x0070
            java.lang.String r5 = "content://com.google.android.gallery3d"
            boolean r4 = r4.startsWith(r5)     // Catch: all -> 0x006c, SecurityException -> 0x006e, IllegalArgumentException -> 0x0070
            if (r4 == 0) goto L_0x0050
            int r1 = r3.getColumnIndex(r1)     // Catch: all -> 0x006c, SecurityException -> 0x006e, IllegalArgumentException -> 0x0070
            goto L_0x0054
        L_0x0050:
            int r1 = r3.getColumnIndex(r2)     // Catch: all -> 0x006c, SecurityException -> 0x006e, IllegalArgumentException -> 0x0070
        L_0x0054:
            r2 = -1
            if (r1 == r2) goto L_0x0072
            java.lang.String r1 = r3.getString(r1)     // Catch: all -> 0x006c, SecurityException -> 0x006e, IllegalArgumentException -> 0x0070
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: all -> 0x006c, SecurityException -> 0x006e, IllegalArgumentException -> 0x0070
            if (r2 != 0) goto L_0x0072
            java.io.File r2 = new java.io.File     // Catch: all -> 0x006c, SecurityException -> 0x006e, IllegalArgumentException -> 0x0070
            r2.<init>(r1)     // Catch: all -> 0x006c, SecurityException -> 0x006e, IllegalArgumentException -> 0x0070
            if (r3 == 0) goto L_0x006b
            r3.close()
        L_0x006b:
            return r2
        L_0x006c:
            r9 = move-exception
            goto L_0x0089
        L_0x006e:
            goto L_0x0079
        L_0x0070:
            r0 = r3
            goto L_0x007f
        L_0x0072:
            if (r3 == 0) goto L_0x008f
            goto L_0x007b
        L_0x0075:
            r9 = move-exception
            r3 = r0
            goto L_0x0089
        L_0x0078:
            r3 = r0
        L_0x0079:
            if (r3 == 0) goto L_0x008f
        L_0x007b:
            r3.close()
            goto L_0x008f
        L_0x007f:
            java.io.File r9 = getFromMediaUriPfd(r9, r10, r11)     // Catch: all -> 0x0075
            if (r0 == 0) goto L_0x0088
            r0.close()
        L_0x0088:
            return r9
        L_0x0089:
            if (r3 == 0) goto L_0x008e
            r3.close()
        L_0x008e:
            throw r9
        L_0x008f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soundcloud.android.crop.CropUtil.getFromMediaUri(android.content.Context, android.content.ContentResolver, android.net.Uri):java.io.File");
    }

    private static String getTempFilename(Context context) throws IOException {
        return File.createTempFile(MimeType.MIME_TYPE_PREFIX_IMAGE, "tmp", context.getCacheDir()).getAbsolutePath();
    }

    @Nullable
    private static File getFromMediaUriPfd(Context context, ContentResolver contentResolver, Uri uri) {
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        Throwable th;
        FileOutputStream fileOutputStream2 = null;
        if (uri == null) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(contentResolver.openFileDescriptor(uri, "r").getFileDescriptor());
            try {
                String tempFilename = getTempFilename(context);
                fileOutputStream = new FileOutputStream(tempFilename);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read != -1) {
                            fileOutputStream.write(bArr, 0, read);
                        } else {
                            File file = new File(tempFilename);
                            closeSilently(fileInputStream);
                            closeSilently(fileOutputStream);
                            return file;
                        }
                    }
                } catch (IOException unused) {
                    closeSilently(fileInputStream);
                    closeSilently(fileOutputStream);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    closeSilently(fileInputStream);
                    closeSilently(fileOutputStream2);
                    throw th;
                }
            } catch (IOException unused2) {
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException unused3) {
            fileOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    public static void startBackgroundJob(MonitoredActivity monitoredActivity, String str, String str2, Runnable runnable, Handler handler) {
        new Thread(new BackgroundJob(monitoredActivity, runnable, ProgressDialog.show(monitoredActivity, str, str2, true, false), handler)).start();
    }

    /* loaded from: classes12.dex */
    private static class BackgroundJob extends MonitoredActivity.LifeCycleAdapter implements Runnable {
        private final MonitoredActivity activity;
        private final Runnable cleanupRunner = new Runnable() { // from class: com.soundcloud.android.crop.CropUtil.BackgroundJob.1
            @Override // java.lang.Runnable
            public void run() {
                BackgroundJob.this.activity.removeLifeCycleListener(BackgroundJob.this);
                if (BackgroundJob.this.dialog.getWindow() != null) {
                    BackgroundJob.this.dialog.dismiss();
                }
            }
        };
        private final ProgressDialog dialog;
        private final Handler handler;
        private final Runnable job;

        public BackgroundJob(MonitoredActivity monitoredActivity, Runnable runnable, ProgressDialog progressDialog, Handler handler) {
            this.activity = monitoredActivity;
            this.dialog = progressDialog;
            this.job = runnable;
            this.activity.addLifeCycleListener(this);
            this.handler = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.job.run();
            } finally {
                this.handler.post(this.cleanupRunner);
            }
        }

        @Override // com.soundcloud.android.crop.MonitoredActivity.LifeCycleAdapter, com.soundcloud.android.crop.MonitoredActivity.LifeCycleListener
        public void onActivityDestroyed(MonitoredActivity monitoredActivity) {
            this.cleanupRunner.run();
            this.handler.removeCallbacks(this.cleanupRunner);
        }

        @Override // com.soundcloud.android.crop.MonitoredActivity.LifeCycleAdapter, com.soundcloud.android.crop.MonitoredActivity.LifeCycleListener
        public void onActivityStopped(MonitoredActivity monitoredActivity) {
            this.dialog.hide();
        }

        @Override // com.soundcloud.android.crop.MonitoredActivity.LifeCycleAdapter, com.soundcloud.android.crop.MonitoredActivity.LifeCycleListener
        public void onActivityStarted(MonitoredActivity monitoredActivity) {
            this.dialog.show();
        }
    }
}
