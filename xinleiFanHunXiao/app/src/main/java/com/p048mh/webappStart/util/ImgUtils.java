package com.p048mh.webappStart.util;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import com.gen.p031mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p031mh.webapps.utils.Logger;
import com.p048mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.p048mh.webappStart.util.bean.ImageInfo;
import com.p048mh.webappStart.util.thread.ThreadManager;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* renamed from: com.mh.webappStart.util.ImgUtils */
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
        Logger.m1660i("CZ", "copyFile: oldPath = " + str + ",newPath = " + str2);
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
                    java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
                    java.lang.String r3 = r1     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
                    r2.<init>(r3)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
                    boolean r2 = r2.exists()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
                    if (r2 == 0) goto L59
                    java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
                    java.lang.String r3 = r1     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
                    r2.<init>(r3)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
                    java.lang.String r3 = r2     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L53
                    com.p048mh.webappStart.util.FileUtils.createFile(r3)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L53
                    java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L53
                    java.lang.String r4 = r2     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L53
                    r3.<init>(r4)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L53
                    r0 = 1444(0x5a4, float:2.023E-42)
                    byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L4a
                L26:
                    int r4 = r2.read(r0)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L4a
                    r5 = -1
                    if (r4 == r5) goto L31
                    r3.write(r0, r1, r4)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L4a
                    goto L26
                L31:
                    r0 = 1
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L4a
                    r2.close()     // Catch: java.io.IOException -> L3a
                    goto L3e
                L3a:
                    r1 = move-exception
                    r1.printStackTrace()
                L3e:
                    r3.close()     // Catch: java.io.IOException -> L42
                    goto L46
                L42:
                    r1 = move-exception
                    r1.printStackTrace()
                L46:
                    return r0
                L47:
                    r0 = move-exception
                    r1 = r0
                    goto L51
                L4a:
                    r0 = move-exception
                    r6 = r2
                    r2 = r0
                    r0 = r6
                    goto L63
                L4f:
                    r1 = move-exception
                    r3 = r0
                L51:
                    r0 = r2
                    goto L87
                L53:
                    r3 = move-exception
                    r6 = r3
                    r3 = r0
                    r0 = r2
                    r2 = r6
                    goto L63
                L59:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
                    return r0
                L5e:
                    r1 = move-exception
                    r3 = r0
                    goto L87
                L61:
                    r2 = move-exception
                    r3 = r0
                L63:
                    java.io.PrintStream r4 = java.lang.System.out     // Catch: java.lang.Throwable -> L86
                    java.lang.String r5 = "复制单个文件操作出错"
                    r4.println(r5)     // Catch: java.lang.Throwable -> L86
                    r2.printStackTrace()     // Catch: java.lang.Throwable -> L86
                    if (r0 == 0) goto L77
                    r0.close()     // Catch: java.io.IOException -> L73
                    goto L77
                L73:
                    r0 = move-exception
                    r0.printStackTrace()
                L77:
                    if (r3 == 0) goto L81
                    r3.close()     // Catch: java.io.IOException -> L7d
                    goto L81
                L7d:
                    r0 = move-exception
                    r0.printStackTrace()
                L81:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                    return r0
                L86:
                    r1 = move-exception
                L87:
                    if (r0 == 0) goto L91
                    r0.close()     // Catch: java.io.IOException -> L8d
                    goto L91
                L8d:
                    r0 = move-exception
                    r0.printStackTrace()
                L91:
                    if (r3 == 0) goto L9b
                    r3.close()     // Catch: java.io.IOException -> L97
                    goto L9b
                L97:
                    r0 = move-exception
                    r0.printStackTrace()
                L9b:
                    goto L9d
                L9c:
                    throw r1
                L9d:
                    goto L9c
                */
                throw new UnsupportedOperationException("Method not decompiled: com.p048mh.webappStart.util.ImgUtils.CallableC34791.call():java.lang.Boolean");
            }
        }).get()).booleanValue();
    }

    public static boolean copyFileAndDeleteOldFile(final String str, final String str2) throws ExecutionException, InterruptedException {
        Logger.m1660i("CZ", "copyFile: oldPath = " + str + ",newPath = " + str2);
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
                    java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L60
                    java.lang.String r3 = r1     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L60
                    r2.<init>(r3)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L60
                    boolean r3 = r2.exists()     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L60
                    if (r3 == 0) goto L58
                    java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L60
                    java.lang.String r4 = r1     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L60
                    r3.<init>(r4)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L60
                    java.lang.String r4 = r2     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
                    com.p048mh.webappStart.util.FileUtils.createFile(r4)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
                    java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
                    java.lang.String r5 = r2     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
                    r4.<init>(r5)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
                    r0 = 1444(0x5a4, float:2.023E-42)
                    byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
                L26:
                    int r5 = r3.read(r0)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
                    r6 = -1
                    if (r5 == r6) goto L31
                    r4.write(r0, r1, r5)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
                    goto L26
                L31:
                    r2.delete()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
                    r0 = 1
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
                    r3.close()     // Catch: java.io.IOException -> L3d
                    goto L41
                L3d:
                    r1 = move-exception
                    r1.printStackTrace()
                L41:
                    r4.close()     // Catch: java.io.IOException -> L45
                    goto L49
                L45:
                    r1 = move-exception
                    r1.printStackTrace()
                L49:
                    return r0
                L4a:
                    r0 = move-exception
                    r1 = r0
                    goto L52
                L4d:
                    r0 = move-exception
                    r2 = r0
                    goto L56
                L50:
                    r1 = move-exception
                    r4 = r0
                L52:
                    r0 = r3
                    goto L86
                L54:
                    r2 = move-exception
                    r4 = r0
                L56:
                    r0 = r3
                    goto L62
                L58:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L60
                    return r0
                L5d:
                    r1 = move-exception
                    r4 = r0
                    goto L86
                L60:
                    r2 = move-exception
                    r4 = r0
                L62:
                    java.io.PrintStream r3 = java.lang.System.out     // Catch: java.lang.Throwable -> L85
                    java.lang.String r5 = "复制单个文件操作出错"
                    r3.println(r5)     // Catch: java.lang.Throwable -> L85
                    r2.printStackTrace()     // Catch: java.lang.Throwable -> L85
                    if (r0 == 0) goto L76
                    r0.close()     // Catch: java.io.IOException -> L72
                    goto L76
                L72:
                    r0 = move-exception
                    r0.printStackTrace()
                L76:
                    if (r4 == 0) goto L80
                    r4.close()     // Catch: java.io.IOException -> L7c
                    goto L80
                L7c:
                    r0 = move-exception
                    r0.printStackTrace()
                L80:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                    return r0
                L85:
                    r1 = move-exception
                L86:
                    if (r0 == 0) goto L90
                    r0.close()     // Catch: java.io.IOException -> L8c
                    goto L90
                L8c:
                    r0 = move-exception
                    r0.printStackTrace()
                L90:
                    if (r4 == 0) goto L9a
                    r4.close()     // Catch: java.io.IOException -> L96
                    goto L9a
                L96:
                    r0 = move-exception
                    r0.printStackTrace()
                L9a:
                    goto L9c
                L9b:
                    throw r1
                L9c:
                    goto L9b
                */
                throw new UnsupportedOperationException("Method not decompiled: com.p048mh.webappStart.util.ImgUtils.CallableC34802.call():java.lang.Boolean");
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

            @Override // com.p048mh.webappStart.android_plugin_impl.callback.CommonCallBack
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
