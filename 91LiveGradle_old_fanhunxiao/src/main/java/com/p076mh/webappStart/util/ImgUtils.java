package com.p076mh.webappStart.util;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import com.gen.p060mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p060mh.webapps.utils.Logger;
import com.p076mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.p076mh.webappStart.util.bean.ImageInfo;
import com.p076mh.webappStart.util.thread.ThreadManager;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* renamed from: com.mh.webappStart.util.ImgUtils */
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
        Logger.m1712i("CZ", "copyFile: oldPath = " + str + ",newPath = " + str2);
        return ((Boolean) ThreadManager.getInstance().submitTaskWithoutException(new Callable<Boolean>() {
            /* class com.p076mh.webappStart.util.ImgUtils.CallableC23101 */

            /* JADX WARNING: Removed duplicated region for block: B:41:0x0070 A[SYNTHETIC, Splitter:B:41:0x0070] */
            /* JADX WARNING: Removed duplicated region for block: B:46:0x007a A[SYNTHETIC, Splitter:B:46:0x007a] */
            /* JADX WARNING: Removed duplicated region for block: B:54:0x008a A[SYNTHETIC, Splitter:B:54:0x008a] */
            /* JADX WARNING: Removed duplicated region for block: B:59:0x0094 A[SYNTHETIC, Splitter:B:59:0x0094] */
            @Override // java.util.concurrent.Callable
            public Boolean call() throws Exception {
                FileOutputStream fileOutputStream;
                Throwable th;
                Exception e;
                FileInputStream fileInputStream = null;
                try {
                    if (!new File(str).exists()) {
                        return false;
                    }
                    FileInputStream fileInputStream2 = new FileInputStream(str);
                    try {
                        FileUtils.createFile(str2);
                        fileOutputStream = new FileOutputStream(str2);
                    } catch (Exception e2) {
                        fileOutputStream = null;
                        fileInputStream = fileInputStream2;
                        e = e2;
                        try {
                            System.out.println("复制单个文件操作出错");
                            e.printStackTrace();
                            if (fileInputStream != null) {
                            }
                            if (fileOutputStream != null) {
                            }
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                        }
                        if (fileOutputStream != null) {
                        }
                        throw th;
                    }
                    try {
                        byte[] bArr = new byte[1444];
                        while (true) {
                            int read = fileInputStream2.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                        }
                        try {
                            fileInputStream2.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                        return true;
                    } catch (Exception e7) {
                        e = e7;
                        fileInputStream = fileInputStream2;
                        System.out.println("复制单个文件操作出错");
                        e.printStackTrace();
                        if (fileInputStream != null) {
                        }
                        if (fileOutputStream != null) {
                        }
                        return false;
                    } catch (Throwable th4) {
                        th = th4;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                        }
                        if (fileOutputStream != null) {
                        }
                        throw th;
                    }
                } catch (Exception e8) {
                    e = e8;
                    fileOutputStream = null;
                    System.out.println("复制单个文件操作出错");
                    e.printStackTrace();
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e9) {
                            e9.printStackTrace();
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th5) {
                    th = th5;
                    fileOutputStream = null;
                    if (fileInputStream != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                    throw th;
                }
            }
        }).get()).booleanValue();
    }

    public static boolean copyFileAndDeleteOldFile(final String str, final String str2) throws ExecutionException, InterruptedException {
        Logger.m1712i("CZ", "copyFile: oldPath = " + str + ",newPath = " + str2);
        return ((Boolean) ThreadManager.getInstance().submitTaskWithoutException(new Callable<Boolean>() {
            /* class com.p076mh.webappStart.util.ImgUtils.CallableC23112 */

            /* JADX WARNING: Removed duplicated region for block: B:42:0x006f A[SYNTHETIC, Splitter:B:42:0x006f] */
            /* JADX WARNING: Removed duplicated region for block: B:47:0x0079 A[SYNTHETIC, Splitter:B:47:0x0079] */
            /* JADX WARNING: Removed duplicated region for block: B:55:0x0089 A[SYNTHETIC, Splitter:B:55:0x0089] */
            /* JADX WARNING: Removed duplicated region for block: B:60:0x0093 A[SYNTHETIC, Splitter:B:60:0x0093] */
            @Override // java.util.concurrent.Callable
            public Boolean call() throws Exception {
                FileOutputStream fileOutputStream;
                Throwable th;
                Exception e;
                FileInputStream fileInputStream = null;
                try {
                    File file = new File(str);
                    if (!file.exists()) {
                        return false;
                    }
                    FileInputStream fileInputStream2 = new FileInputStream(str);
                    try {
                        FileUtils.createFile(str2);
                        fileOutputStream = new FileOutputStream(str2);
                    } catch (Exception e2) {
                        e = e2;
                        fileOutputStream = null;
                        fileInputStream = fileInputStream2;
                        try {
                            System.out.println("复制单个文件操作出错");
                            e.printStackTrace();
                            if (fileInputStream != null) {
                            }
                            if (fileOutputStream != null) {
                            }
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                        }
                        if (fileOutputStream != null) {
                        }
                        throw th;
                    }
                    try {
                        byte[] bArr = new byte[1444];
                        while (true) {
                            int read = fileInputStream2.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                        }
                        file.delete();
                        try {
                            fileInputStream2.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                        return true;
                    } catch (Exception e7) {
                        e = e7;
                        fileInputStream = fileInputStream2;
                        System.out.println("复制单个文件操作出错");
                        e.printStackTrace();
                        if (fileInputStream != null) {
                        }
                        if (fileOutputStream != null) {
                        }
                        return false;
                    } catch (Throwable th4) {
                        th = th4;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                        }
                        if (fileOutputStream != null) {
                        }
                        throw th;
                    }
                } catch (Exception e8) {
                    e = e8;
                    fileOutputStream = null;
                    System.out.println("复制单个文件操作出错");
                    e.printStackTrace();
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e9) {
                            e9.printStackTrace();
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th5) {
                    th = th5;
                    fileOutputStream = null;
                    if (fileInputStream != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                    throw th;
                }
            }
        }).get()).booleanValue();
    }

    public static ImageInfo getLocalImageInfo(String str) {
        try {
            ImageInfo imageInfo = new ImageInfo();
            ExifInterface exifInterface = new ExifInterface(str);
            String attribute = exifInterface.getAttribute(android.support.media.ExifInterface.TAG_IMAGE_LENGTH);
            String attribute2 = exifInterface.getAttribute(android.support.media.ExifInterface.TAG_IMAGE_WIDTH);
            String attribute3 = exifInterface.getAttribute(android.support.media.ExifInterface.TAG_ORIENTATION);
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
        SelectionSpec.getInstance().imageEngine.download(context, str, new CommonCallBack<File>() {
            /* class com.p076mh.webappStart.util.ImgUtils.C23123 */

            public void onResult(File file) {
                ImageInfo localImageInfo = ImgUtils.getLocalImageInfo(file.getAbsolutePath());
                CommonCallBack commonCallBack = commonCallBack;
                if (commonCallBack != null) {
                    commonCallBack.onResult(localImageInfo);
                }
            }

            @Override // com.p076mh.webappStart.android_plugin_impl.callback.CommonCallBack
            public void onFailure(Exception exc) {
                CommonCallBack commonCallBack = commonCallBack;
                if (commonCallBack != null) {
                    commonCallBack.onFailure(exc);
                }
            }
        });
    }

    public static boolean qualityCompress(final Bitmap bitmap, final File file, final int i) throws ExecutionException, InterruptedException {
        return ((Boolean) ThreadManager.getInstance().submitTaskWithoutException(new Callable() {
            /* class com.p076mh.webappStart.util.ImgUtils.CallableC23134 */

            /* JADX WARNING: Removed duplicated region for block: B:28:0x0057 A[SYNTHETIC, Splitter:B:28:0x0057] */
            /* JADX WARNING: Removed duplicated region for block: B:33:0x0061 A[SYNTHETIC, Splitter:B:33:0x0061] */
            /* JADX WARNING: Removed duplicated region for block: B:41:0x0072 A[SYNTHETIC, Splitter:B:41:0x0072] */
            /* JADX WARNING: Removed duplicated region for block: B:46:0x007c A[SYNTHETIC, Splitter:B:46:0x007c] */
            @Override // java.util.concurrent.Callable
            public Object call() throws Exception {
                Throwable th;
                ByteArrayOutputStream byteArrayOutputStream;
                Exception e;
                FileOutputStream fileOutputStream = null;
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
                        FileUtils.createFile(file.getAbsolutePath());
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            fileOutputStream2.write(byteArrayOutputStream.toByteArray());
                            fileOutputStream2.flush();
                            try {
                                fileOutputStream2.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                            return true;
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream = fileOutputStream2;
                            try {
                                e.printStackTrace();
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e5) {
                                        e5.printStackTrace();
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (IOException e6) {
                                        e6.printStackTrace();
                                    }
                                }
                                return false;
                            } catch (Throwable th2) {
                                th = th2;
                                if (fileOutputStream != null) {
                                }
                                if (byteArrayOutputStream != null) {
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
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
                            throw th;
                        }
                    } catch (Exception e9) {
                        e = e9;
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                        }
                        if (byteArrayOutputStream != null) {
                        }
                        return false;
                    }
                } catch (Exception e10) {
                    e = e10;
                    byteArrayOutputStream = null;
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                    }
                    if (byteArrayOutputStream != null) {
                    }
                    return false;
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayOutputStream = null;
                    if (fileOutputStream != null) {
                    }
                    if (byteArrayOutputStream != null) {
                    }
                    throw th;
                }
            }
        }).get()).booleanValue();
    }

    public static Bitmap zoomImage(Bitmap bitmap, double d, double d2) {
        float width = (float) bitmap.getWidth();
        float height = (float) bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(((float) d) / width, ((float) d2) / height);
        return Bitmap.createBitmap(bitmap, 0, 0, (int) width, (int) height, matrix, true);
    }
}
