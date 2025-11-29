package com.mh.webappStart.util;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.mh.webappStart.util.bean.ImageInfo;
import com.mh.webappStart.util.thread.ThreadManager;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* loaded from: classes7.dex */
public class ImgUtils {
    public static boolean copyFile2Gallery(Context context, String str) throws ExecutionException, InterruptedException {
        File file = new File(str);
        File file2 = new File(Constants.GALLERY_PATH + File.separator + file.getName());
        if (!copyFile(str, file2.getAbsolutePath())) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(Uri.fromFile(file2));
        context.sendBroadcast(intent);
        return true;
    }

    public static boolean copyFile(final String str, final String str2) throws ExecutionException, InterruptedException {
        Logger.i("CZ", "copyFile: oldPath = " + str + ",newPath = " + str2);
        return ((Boolean) ThreadManager.getInstance().submitTaskWithoutException(new Callable<Boolean>() { // from class: com.mh.webappStart.util.ImgUtils.1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Removed duplicated region for block: B:58:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Boolean call() throws java.lang.Exception {
                /*
                    r7 = this;
                    r0 = 0
                    r1 = 0
                    java.io.File r2 = new java.io.File     // Catch: all -> 0x005e, Exception -> 0x0061
                    java.lang.String r3 = r1     // Catch: all -> 0x005e, Exception -> 0x0061
                    r2.<init>(r3)     // Catch: all -> 0x005e, Exception -> 0x0061
                    boolean r2 = r2.exists()     // Catch: all -> 0x005e, Exception -> 0x0061
                    if (r2 == 0) goto L_0x0059
                    java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: all -> 0x005e, Exception -> 0x0061
                    java.lang.String r3 = r1     // Catch: all -> 0x005e, Exception -> 0x0061
                    r2.<init>(r3)     // Catch: all -> 0x005e, Exception -> 0x0061
                    java.lang.String r3 = r2     // Catch: all -> 0x004f, Exception -> 0x0053
                    com.mh.webappStart.util.FileUtils.createFile(r3)     // Catch: all -> 0x004f, Exception -> 0x0053
                    java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: all -> 0x004f, Exception -> 0x0053
                    java.lang.String r4 = r2     // Catch: all -> 0x004f, Exception -> 0x0053
                    r3.<init>(r4)     // Catch: all -> 0x004f, Exception -> 0x0053
                    r0 = 1444(0x5a4, float:2.023E-42)
                    byte[] r0 = new byte[r0]     // Catch: all -> 0x0047, Exception -> 0x004a
                L_0x0026:
                    int r4 = r2.read(r0)     // Catch: all -> 0x0047, Exception -> 0x004a
                    r5 = -1
                    if (r4 == r5) goto L_0x0031
                    r3.write(r0, r1, r4)     // Catch: all -> 0x0047, Exception -> 0x004a
                    goto L_0x0026
                L_0x0031:
                    r0 = 1
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: all -> 0x0047, Exception -> 0x004a
                    r2.close()     // Catch: IOException -> 0x003a
                    goto L_0x003e
                L_0x003a:
                    r1 = move-exception
                    r1.printStackTrace()
                L_0x003e:
                    r3.close()     // Catch: IOException -> 0x0042
                    goto L_0x0046
                L_0x0042:
                    r1 = move-exception
                    r1.printStackTrace()
                L_0x0046:
                    return r0
                L_0x0047:
                    r0 = move-exception
                    r1 = r0
                    goto L_0x0051
                L_0x004a:
                    r0 = move-exception
                    r6 = r2
                    r2 = r0
                    r0 = r6
                    goto L_0x0063
                L_0x004f:
                    r1 = move-exception
                    r3 = r0
                L_0x0051:
                    r0 = r2
                    goto L_0x0087
                L_0x0053:
                    r3 = move-exception
                    r6 = r3
                    r3 = r0
                    r0 = r2
                    r2 = r6
                    goto L_0x0063
                L_0x0059:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)     // Catch: all -> 0x005e, Exception -> 0x0061
                    return r0
                L_0x005e:
                    r1 = move-exception
                    r3 = r0
                    goto L_0x0087
                L_0x0061:
                    r2 = move-exception
                    r3 = r0
                L_0x0063:
                    java.io.PrintStream r4 = java.lang.System.out     // Catch: all -> 0x0086
                    java.lang.String r5 = "复制单个文件操作出错"
                    r4.println(r5)     // Catch: all -> 0x0086
                    r2.printStackTrace()     // Catch: all -> 0x0086
                    if (r0 == 0) goto L_0x0077
                    r0.close()     // Catch: IOException -> 0x0073
                    goto L_0x0077
                L_0x0073:
                    r0 = move-exception
                    r0.printStackTrace()
                L_0x0077:
                    if (r3 == 0) goto L_0x0081
                    r3.close()     // Catch: IOException -> 0x007d
                    goto L_0x0081
                L_0x007d:
                    r0 = move-exception
                    r0.printStackTrace()
                L_0x0081:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                    return r0
                L_0x0086:
                    r1 = move-exception
                L_0x0087:
                    if (r0 == 0) goto L_0x0091
                    r0.close()     // Catch: IOException -> 0x008d
                    goto L_0x0091
                L_0x008d:
                    r0 = move-exception
                    r0.printStackTrace()
                L_0x0091:
                    if (r3 == 0) goto L_0x009b
                    r3.close()     // Catch: IOException -> 0x0097
                    goto L_0x009b
                L_0x0097:
                    r0 = move-exception
                    r0.printStackTrace()
                L_0x009b:
                    goto L_0x009d
                L_0x009c:
                    throw r1
                L_0x009d:
                    goto L_0x009c
                */
                throw new UnsupportedOperationException("Method not decompiled: com.mh.webappStart.util.ImgUtils.AnonymousClass1.call():java.lang.Boolean");
            }
        }).get()).booleanValue();
    }

    public static boolean copyFileAndDeleteOldFile(final String str, final String str2) throws ExecutionException, InterruptedException {
        Logger.i("CZ", "copyFile: oldPath = " + str + ",newPath = " + str2);
        return ((Boolean) ThreadManager.getInstance().submitTaskWithoutException(new Callable<Boolean>() { // from class: com.mh.webappStart.util.ImgUtils.2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:67:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Boolean call() throws java.lang.Exception {
                /*
                    r7 = this;
                    r0 = 0
                    r1 = 0
                    java.io.File r2 = new java.io.File     // Catch: all -> 0x005d, Exception -> 0x0060
                    java.lang.String r3 = r1     // Catch: all -> 0x005d, Exception -> 0x0060
                    r2.<init>(r3)     // Catch: all -> 0x005d, Exception -> 0x0060
                    boolean r3 = r2.exists()     // Catch: all -> 0x005d, Exception -> 0x0060
                    if (r3 == 0) goto L_0x0058
                    java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: all -> 0x005d, Exception -> 0x0060
                    java.lang.String r4 = r1     // Catch: all -> 0x005d, Exception -> 0x0060
                    r3.<init>(r4)     // Catch: all -> 0x005d, Exception -> 0x0060
                    java.lang.String r4 = r2     // Catch: all -> 0x0050, Exception -> 0x0054
                    com.mh.webappStart.util.FileUtils.createFile(r4)     // Catch: all -> 0x0050, Exception -> 0x0054
                    java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: all -> 0x0050, Exception -> 0x0054
                    java.lang.String r5 = r2     // Catch: all -> 0x0050, Exception -> 0x0054
                    r4.<init>(r5)     // Catch: all -> 0x0050, Exception -> 0x0054
                    r0 = 1444(0x5a4, float:2.023E-42)
                    byte[] r0 = new byte[r0]     // Catch: all -> 0x004a, Exception -> 0x004d
                L_0x0026:
                    int r5 = r3.read(r0)     // Catch: all -> 0x004a, Exception -> 0x004d
                    r6 = -1
                    if (r5 == r6) goto L_0x0031
                    r4.write(r0, r1, r5)     // Catch: all -> 0x004a, Exception -> 0x004d
                    goto L_0x0026
                L_0x0031:
                    r2.delete()     // Catch: all -> 0x004a, Exception -> 0x004d
                    r0 = 1
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: all -> 0x004a, Exception -> 0x004d
                    r3.close()     // Catch: IOException -> 0x003d
                    goto L_0x0041
                L_0x003d:
                    r1 = move-exception
                    r1.printStackTrace()
                L_0x0041:
                    r4.close()     // Catch: IOException -> 0x0045
                    goto L_0x0049
                L_0x0045:
                    r1 = move-exception
                    r1.printStackTrace()
                L_0x0049:
                    return r0
                L_0x004a:
                    r0 = move-exception
                    r1 = r0
                    goto L_0x0052
                L_0x004d:
                    r0 = move-exception
                    r2 = r0
                    goto L_0x0056
                L_0x0050:
                    r1 = move-exception
                    r4 = r0
                L_0x0052:
                    r0 = r3
                    goto L_0x0086
                L_0x0054:
                    r2 = move-exception
                    r4 = r0
                L_0x0056:
                    r0 = r3
                    goto L_0x0062
                L_0x0058:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)     // Catch: all -> 0x005d, Exception -> 0x0060
                    return r0
                L_0x005d:
                    r1 = move-exception
                    r4 = r0
                    goto L_0x0086
                L_0x0060:
                    r2 = move-exception
                    r4 = r0
                L_0x0062:
                    java.io.PrintStream r3 = java.lang.System.out     // Catch: all -> 0x0085
                    java.lang.String r5 = "复制单个文件操作出错"
                    r3.println(r5)     // Catch: all -> 0x0085
                    r2.printStackTrace()     // Catch: all -> 0x0085
                    if (r0 == 0) goto L_0x0076
                    r0.close()     // Catch: IOException -> 0x0072
                    goto L_0x0076
                L_0x0072:
                    r0 = move-exception
                    r0.printStackTrace()
                L_0x0076:
                    if (r4 == 0) goto L_0x0080
                    r4.close()     // Catch: IOException -> 0x007c
                    goto L_0x0080
                L_0x007c:
                    r0 = move-exception
                    r0.printStackTrace()
                L_0x0080:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                    return r0
                L_0x0085:
                    r1 = move-exception
                L_0x0086:
                    if (r0 == 0) goto L_0x0090
                    r0.close()     // Catch: IOException -> 0x008c
                    goto L_0x0090
                L_0x008c:
                    r0 = move-exception
                    r0.printStackTrace()
                L_0x0090:
                    if (r4 == 0) goto L_0x009a
                    r4.close()     // Catch: IOException -> 0x0096
                    goto L_0x009a
                L_0x0096:
                    r0 = move-exception
                    r0.printStackTrace()
                L_0x009a:
                    goto L_0x009c
                L_0x009b:
                    throw r1
                L_0x009c:
                    goto L_0x009b
                */
                throw new UnsupportedOperationException("Method not decompiled: com.mh.webappStart.util.ImgUtils.AnonymousClass2.call():java.lang.Boolean");
            }
        }).get()).booleanValue();
    }

    public static ImageInfo getLocalImageInfo(String str) {
        try {
            ImageInfo imageInfo = new ImageInfo();
            ExifInterface exifInterface = new ExifInterface(str);
            String attribute = exifInterface.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_IMAGE_LENGTH);
            String attribute2 = exifInterface.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_IMAGE_WIDTH);
            String attribute3 = exifInterface.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION);
            imageInfo.setWidth(Integer.parseInt(attribute2));
            imageInfo.setHeight(Integer.parseInt(attribute));
            imageInfo.setPath(str);
            imageInfo.setOrientation(attribute3);
            String[] split = str.split("\\.");
            imageInfo.setType(split[split.length - 1]);
            return imageInfo;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void getNetImageInfo(Context context, String str, final CommonCallBack<ImageInfo> commonCallBack) {
        SelectionSpec.getInstance().imageEngine.download(context, str, new CommonCallBack<File>() { // from class: com.mh.webappStart.util.ImgUtils.3
            public void onResult(File file) {
                ImageInfo localImageInfo = ImgUtils.getLocalImageInfo(file.getAbsolutePath());
                CommonCallBack commonCallBack2 = CommonCallBack.this;
                if (commonCallBack2 != null) {
                    commonCallBack2.onResult(localImageInfo);
                }
            }

            @Override // com.mh.webappStart.android_plugin_impl.callback.CommonCallBack
            public void onFailure(Exception exc) {
                CommonCallBack commonCallBack2 = CommonCallBack.this;
                if (commonCallBack2 != null) {
                    commonCallBack2.onFailure(exc);
                }
            }
        });
    }

    public static boolean qualityCompress(final Bitmap bitmap, final File file, final int i) throws ExecutionException, InterruptedException {
        return ((Boolean) ThreadManager.getInstance().submitTaskWithoutException(new Callable() { // from class: com.mh.webappStart.util.ImgUtils.4
            @Override // java.util.concurrent.Callable
            public Object call() throws Exception {
                Throwable th;
                ByteArrayOutputStream byteArrayOutputStream;
                Exception e;
                FileOutputStream fileOutputStream;
                FileOutputStream fileOutputStream2 = null;
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
                            FileUtils.createFile(file.getAbsolutePath());
                            fileOutputStream = new FileOutputStream(file);
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e3) {
                    e = e3;
                    byteArrayOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = null;
                }
                try {
                    fileOutputStream.write(byteArrayOutputStream.toByteArray());
                    fileOutputStream.flush();
                    try {
                        fileOutputStream.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                    return true;
                } catch (Exception e6) {
                    e = e6;
                    fileOutputStream2 = fileOutputStream;
                    e.printStackTrace();
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e8) {
                            e8.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e9) {
                            e9.printStackTrace();
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
        }).get()).booleanValue();
    }

    public static Bitmap zoomImage(Bitmap bitmap, double d, double d2) {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(((float) d) / width, ((float) d2) / height);
        return Bitmap.createBitmap(bitmap, 0, 0, (int) width, (int) height, matrix, true);
    }
}
