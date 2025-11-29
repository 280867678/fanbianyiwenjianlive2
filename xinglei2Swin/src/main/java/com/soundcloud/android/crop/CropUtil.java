package com.soundcloud.android.crop;

import android.app.ProgressDialog;
import android.content.Context;
import android.media.ExifInterface;
import android.os.Handler;
import com.soundcloud.android.crop.MonitoredActivity.LifeCycleAdapter;
import com.yalantis1.ucrop1.util.MimeType;
import java.io.File;
import java.io.IOException;

class CropUtil {
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_FILE = "file";

    private static class BackgroundJob extends LifeCycleAdapter implements Runnable {
        private final MonitoredActivity activity;
        private final Runnable cleanupRunner = new Runnable() {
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

        public void run() {
            try {
                this.job.run();
            } finally {
                this.handler.post(this.cleanupRunner);
            }
        }

        public void onActivityDestroyed(MonitoredActivity monitoredActivity) {
            this.cleanupRunner.run();
            this.handler.removeCallbacks(this.cleanupRunner);
        }

        public void onActivityStopped(MonitoredActivity monitoredActivity) {
            this.dialog.hide();
        }

        public void onActivityStarted(MonitoredActivity monitoredActivity) {
            this.dialog.show();
        }
    }

    @androidx.annotation.Nullable
    public static java.io.File getFromMediaUri(android.content.Context r1, android.content.ContentResolver r2, android.net.Uri r3) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.soundcloud.android.crop.CropUtil.getFromMediaUri(android.content.Context, android.content.ContentResolver, android.net.Uri):java.io.File
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r11 != 0) goto L_0x0004;
        return r0;
        r1 = r11.getScheme();
        r2 = "file";
        r1 = r2.equals(r1);
        if (r1 == 0) goto L_0x001a;
        r9 = new java.io.File;
        r10 = r11.getPath();
        r9.<init>(r10);
        return r9;
        r1 = r11.getScheme();
        r2 = "content";
        r1 = r2.equals(r1);
        if (r1 == 0) goto L_0x008f;
        r1 = "_display_name";
        r2 = "_data";
        r5 = new java.lang.String[]{r2, r1};
        r6 = 0;
        r7 = 0;
        r8 = 0;
        r3 = r10;
        r4 = r11;
        r3 = r3.query(r4, r5, r6, r7, r8);
        if (r3 == 0) goto L_0x0072;
        r4 = r3.moveToFirst();
        if (r4 == 0) goto L_0x0072;
        r4 = r11.toString();
        r5 = "content://com.google.android.gallery3d";
        r4 = r4.startsWith(r5);
        if (r4 == 0) goto L_0x0050;
        r1 = r3.getColumnIndex(r1);
        goto L_0x0054;
        r1 = r3.getColumnIndex(r2);
        r2 = -1;
        if (r1 == r2) goto L_0x0072;
        r1 = r3.getString(r1);
        r2 = android.text.TextUtils.isEmpty(r1);
        if (r2 != 0) goto L_0x0072;
        r2 = new java.io.File;
        r2.<init>(r1);
        if (r3 == 0) goto L_0x006b;
        r3.close();
        return r2;
        r9 = move-exception;
        goto L_0x0089;
        goto L_0x0079;
    L_0x0070:
        r0 = r3;
        goto L_0x007f;
        if (r3 == 0) goto L_0x008f;
        goto L_0x007b;
        r9 = move-exception;
        r3 = r0;
        goto L_0x0089;
    L_0x0078:
        r3 = r0;
        if (r3 == 0) goto L_0x008f;
        r3.close();
        goto L_0x008f;
    L_0x007f:
        r9 = getFromMediaUriPfd(r9, r10, r11);
        if (r0 == 0) goto L_0x0088;
        r0.close();
        return r9;
        if (r3 == 0) goto L_0x008e;
        r3.close();
        throw r9;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soundcloud.android.crop.CropUtil.getFromMediaUri(android.content.Context, android.content.ContentResolver, android.net.Uri):java.io.File");
    }

    CropUtil() {
    }

    public static void closeSilently(@androidx.annotation.Nullable java.io.Closeable r0) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        if (r0 != 0) goto L_0x0003;
    L_0x0002:
        return;
    L_0x0003:
        r0.close();	 Catch:{ all -> 0x0006 }
    L_0x0006:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soundcloud.android.crop.CropUtil.closeSilently(java.io.Closeable):void");
    }

    public static int getExifRotation(File file) {
        if (file == null) {
            return 0;
        }
        try {
            file = new ExifInterface(file.getAbsolutePath()).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 0);
            if (file == 3) {
                return 180;
            }
            if (file == 6) {
                return 90;
            }
            if (file != 8) {
                return 0;
            }
            return 270;
        } catch (File file2) {
            Log.e("Error getting Exif data", file2);
            return 0;
        }
    }

    public static boolean copyExifRotation(File file, File file2) {
        String str = androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION;
        if (file != null) {
            if (file2 != null) {
                try {
                    ExifInterface exifInterface = new ExifInterface(file.getAbsolutePath());
                    file = new ExifInterface(file2.getAbsolutePath());
                    file.setAttribute(str, exifInterface.getAttribute(str));
                    file.saveAttributes();
                    return true;
                } catch (File file3) {
                    Log.e("Error copying Exif data", file3);
                }
            }
        }
        return false;
    }

    private static String getTempFilename(Context context) throws IOException {
        return File.createTempFile(MimeType.MIME_TYPE_PREFIX_IMAGE, "tmp", context.getCacheDir()).getAbsolutePath();
    }

    @androidx.annotation.Nullable
    private static java.io.File getFromMediaUriPfd(android.content.Context r4, android.content.ContentResolver r5, android.net.Uri r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 0;
        if (r6 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = "r";	 Catch:{ IOException -> 0x0048, all -> 0x003f }
        r5 = r5.openFileDescriptor(r6, r1);	 Catch:{ IOException -> 0x0048, all -> 0x003f }
        r5 = r5.getFileDescriptor();	 Catch:{ IOException -> 0x0048, all -> 0x003f }
        r6 = new java.io.FileInputStream;	 Catch:{ IOException -> 0x0048, all -> 0x003f }
        r6.<init>(r5);	 Catch:{ IOException -> 0x0048, all -> 0x003f }
        r4 = getTempFilename(r4);	 Catch:{ IOException -> 0x003d, all -> 0x003b }
        r5 = new java.io.FileOutputStream;	 Catch:{ IOException -> 0x003d, all -> 0x003b }
        r5.<init>(r4);	 Catch:{ IOException -> 0x003d, all -> 0x003b }
        r1 = 4096; // 0x1000 float:5.74E-42 double:2.0237E-320;
        r1 = new byte[r1];	 Catch:{ IOException -> 0x004a, all -> 0x0038 }
    L_0x0020:
        r2 = r6.read(r1);	 Catch:{ IOException -> 0x004a, all -> 0x0038 }
        r3 = -1;	 Catch:{ IOException -> 0x004a, all -> 0x0038 }
        if (r2 == r3) goto L_0x002c;	 Catch:{ IOException -> 0x004a, all -> 0x0038 }
    L_0x0027:
        r3 = 0;	 Catch:{ IOException -> 0x004a, all -> 0x0038 }
        r5.write(r1, r3, r2);	 Catch:{ IOException -> 0x004a, all -> 0x0038 }
        goto L_0x0020;	 Catch:{ IOException -> 0x004a, all -> 0x0038 }
    L_0x002c:
        r1 = new java.io.File;	 Catch:{ IOException -> 0x004a, all -> 0x0038 }
        r1.<init>(r4);	 Catch:{ IOException -> 0x004a, all -> 0x0038 }
        closeSilently(r6);
        closeSilently(r5);
        return r1;
    L_0x0038:
        r4 = move-exception;
        r0 = r5;
        goto L_0x0041;
    L_0x003b:
        r4 = move-exception;
        goto L_0x0041;
    L_0x003d:
        r5 = r0;
        goto L_0x004a;
    L_0x003f:
        r4 = move-exception;
        r6 = r0;
    L_0x0041:
        closeSilently(r6);
        closeSilently(r0);
        throw r4;
    L_0x0048:
        r5 = r0;
        r6 = r5;
    L_0x004a:
        closeSilently(r6);
        closeSilently(r5);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soundcloud.android.crop.CropUtil.getFromMediaUriPfd(android.content.Context, android.content.ContentResolver, android.net.Uri):java.io.File");
    }

    public static void startBackgroundJob(MonitoredActivity monitoredActivity, String str, String str2, Runnable runnable, Handler handler) {
        new Thread(new BackgroundJob(monitoredActivity, runnable, ProgressDialog.show(monitoredActivity, str, str2, true, false), handler)).start();
    }
}
