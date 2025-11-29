package com.mh.webappStart.util;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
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
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

public class ImgUtils {
    public static boolean copyFile2Gallery(Context context, String str) throws ExecutionException, InterruptedException {
        File file = new File(str);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Constants.GALLERY_PATH);
        stringBuilder.append(File.separator);
        stringBuilder.append(file.getName());
        File file2 = new File(stringBuilder.toString());
        if (copyFile(str, file2.getAbsolutePath()) == null) {
            return null;
        }
        str = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        str.setData(Uri.fromFile(file2));
        context.sendBroadcast(str);
        return true;
    }

    public static boolean copyFile(final String str, final String str2) throws ExecutionException, InterruptedException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("copyFile: oldPath = ");
        stringBuilder.append(str);
        stringBuilder.append(",newPath = ");
        stringBuilder.append(str2);
        Logger.i("CZ", stringBuilder.toString());
        return ((Boolean) ThreadManager.getInstance().submitTaskWithoutException(new Callable<Boolean>() {
            public Boolean call() throws Exception {
                FileOutputStream fileOutputStream;
                Exception exception;
                Throwable th;
                InputStream inputStream = null;
                try {
                    if (new File(str).exists()) {
                        InputStream fileInputStream = new FileInputStream(str);
                        try {
                            FileUtils.createFile(str2);
                            fileOutputStream = new FileOutputStream(str2);
                        } catch (Exception e) {
                            Exception exception2 = e;
                            fileOutputStream = null;
                            inputStream = fileInputStream;
                            exception = exception2;
                            try {
                                System.out.println("复制单个文件操作出错");
                                exception.printStackTrace();
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e22) {
                                        e22.printStackTrace();
                                    }
                                }
                                return Boolean.valueOf(false);
                            } catch (Throwable th2) {
                                th = th2;
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (IOException e222) {
                                        e222.printStackTrace();
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e2222) {
                                        e2222.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = null;
                            inputStream = fileInputStream;
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            throw th;
                        }
                        try {
                            byte[] bArr = new byte[1444];
                            while (true) {
                                int read = fileInputStream.read(bArr);
                                if (read == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, read);
                            }
                            Boolean valueOf = Boolean.valueOf(true);
                            try {
                                fileInputStream.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                            try {
                                fileOutputStream.close();
                            } catch (IOException e32) {
                                e32.printStackTrace();
                            }
                            return valueOf;
                        } catch (Exception e4) {
                            InputStream inputStream2 = fileInputStream;
                            exception = e4;
                            inputStream = inputStream2;
                            System.out.println("复制单个文件操作出错");
                            exception.printStackTrace();
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            return Boolean.valueOf(false);
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = fileInputStream;
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            throw th;
                        }
                    }
                    inputStream = Boolean.valueOf(false);
                    return inputStream;
                } catch (Exception e5) {
                    exception = e5;
                    fileOutputStream = inputStream;
                    System.out.println("复制单个文件操作出错");
                    exception.printStackTrace();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    return Boolean.valueOf(false);
                } catch (Throwable th5) {
                    th = th5;
                    fileOutputStream = inputStream;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            }
        }).get()).booleanValue();
    }

    public static boolean copyFileAndDeleteOldFile(final String str, final String str2) throws ExecutionException, InterruptedException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("copyFile: oldPath = ");
        stringBuilder.append(str);
        stringBuilder.append(",newPath = ");
        stringBuilder.append(str2);
        Logger.i("CZ", stringBuilder.toString());
        return ((Boolean) ThreadManager.getInstance().submitTaskWithoutException(new Callable<Boolean>() {
            public Boolean call() throws Exception {
                FileOutputStream fileOutputStream;
                Exception e;
                Throwable th;
                InputStream inputStream = null;
                try {
                    File file = new File(str);
                    if (file.exists()) {
                        InputStream fileInputStream = new FileInputStream(str);
                        try {
                            FileUtils.createFile(str2);
                            fileOutputStream = new FileOutputStream(str2);
                        } catch (Exception e2) {
                            e = e2;
                            fileOutputStream = null;
                            inputStream = fileInputStream;
                            try {
                                System.out.println("复制单个文件操作出错");
                                e.printStackTrace();
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e32) {
                                        e32.printStackTrace();
                                    }
                                }
                                return Boolean.valueOf(false);
                            } catch (Throwable th2) {
                                th = th2;
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (IOException e322) {
                                        e322.printStackTrace();
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e3222) {
                                        e3222.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = null;
                            inputStream = fileInputStream;
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            throw th;
                        }
                        try {
                            byte[] bArr = new byte[1444];
                            while (true) {
                                int read = fileInputStream.read(bArr);
                                if (read == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, read);
                            }
                            file.delete();
                            Boolean valueOf = Boolean.valueOf(true);
                            try {
                                fileInputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                            try {
                                fileOutputStream.close();
                            } catch (IOException e42) {
                                e42.printStackTrace();
                            }
                            return valueOf;
                        } catch (Exception e5) {
                            e = e5;
                            inputStream = fileInputStream;
                            System.out.println("复制单个文件操作出错");
                            e.printStackTrace();
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            return Boolean.valueOf(false);
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = fileInputStream;
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            throw th;
                        }
                    }
                    inputStream = Boolean.valueOf(false);
                    return inputStream;
                } catch (Exception e6) {
                    e = e6;
                    fileOutputStream = inputStream;
                    System.out.println("复制单个文件操作出错");
                    e.printStackTrace();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    return Boolean.valueOf(false);
                } catch (Throwable th5) {
                    th = th5;
                    fileOutputStream = inputStream;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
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
            String attribute = exifInterface.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_IMAGE_LENGTH);
            String attribute2 = exifInterface.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_IMAGE_WIDTH);
            String attribute3 = exifInterface.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION);
            imageInfo.setWidth(Integer.parseInt(attribute2));
            imageInfo.setHeight(Integer.parseInt(attribute));
            imageInfo.setPath(str);
            imageInfo.setOrientation(attribute3);
            str = str.split("\\.");
            imageInfo.setType(str[str.length - 1]);
            return imageInfo;
        } catch (String str2) {
            str2.printStackTrace();
            return null;
        }
    }

    public static void getNetImageInfo(Context context, String str, CommonCallBack<ImageInfo> commonCallBack) {
        SelectionSpec.getInstance().imageEngine.download(context, str, new ImgUtils$3(commonCallBack));
    }

    public static boolean qualityCompress(final Bitmap bitmap, final File file, final int i) throws ExecutionException, InterruptedException {
        return ((Boolean) ThreadManager.getInstance().submitTaskWithoutException(new Callable() {
            public Object call() throws Exception {
                ByteArrayOutputStream byteArrayOutputStream;
                FileOutputStream fileOutputStream;
                Exception exception;
                Throwable th;
                FileOutputStream fileOutputStream2 = null;
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(CompressFormat.JPEG, i, byteArrayOutputStream);
                        FileUtils.createFile(file.getAbsolutePath());
                        FileOutputStream fileOutputStream3 = new FileOutputStream(file);
                        try {
                            fileOutputStream3.write(byteArrayOutputStream.toByteArray());
                            fileOutputStream3.flush();
                            Boolean valueOf = Boolean.valueOf(true);
                            try {
                                fileOutputStream3.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                            return valueOf;
                        } catch (Exception e3) {
                            fileOutputStream = fileOutputStream3;
                            exception = e3;
                            fileOutputStream2 = fileOutputStream;
                            try {
                                exception.printStackTrace();
                                if (fileOutputStream2 != null) {
                                    try {
                                        fileOutputStream2.close();
                                    } catch (IOException e4) {
                                        e4.printStackTrace();
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (IOException e42) {
                                        e42.printStackTrace();
                                    }
                                }
                                return Boolean.valueOf(false);
                            } catch (Throwable th2) {
                                th = th2;
                                if (fileOutputStream2 != null) {
                                    try {
                                        fileOutputStream2.close();
                                    } catch (IOException e422) {
                                        e422.printStackTrace();
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (IOException e4222) {
                                        e4222.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            fileOutputStream = fileOutputStream3;
                            th = th3;
                            fileOutputStream2 = fileOutputStream;
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            throw th;
                        }
                    } catch (Exception e5) {
                        exception = e5;
                        exception.printStackTrace();
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        return Boolean.valueOf(false);
                    }
                } catch (Exception e6) {
                    exception = e6;
                    byteArrayOutputStream = null;
                    exception.printStackTrace();
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    return Boolean.valueOf(false);
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayOutputStream = null;
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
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
