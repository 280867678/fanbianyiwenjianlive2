package com.imagepicker.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Environment;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Log;
import com.RNFetchBlob.RNFetchBlobConst;
import com.facebook.react.bridge.ReadableMap;
import com.imagepicker.ResponseHelper;
import com.imagepicker.media.ImageConfig;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import java.util.UUID;

public class MediaUtils {
    @Nullable
    public static File createNewFile(@NonNull Context context, @NonNull ReadableMap readableMap, @NonNull boolean z) {
        File file;
        String str = "image-" + UUID.randomUUID().toString() + ".jpg";
        if (ReadableMapUtils.hasAndNotNullReadableMap(readableMap, "storageOptions") && ReadableMapUtils.hasAndNotEmptyString(readableMap.getMap("storageOptions"), RNFetchBlobConst.RNFB_RESPONSE_PATH)) {
            file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), readableMap.getMap("storageOptions").getString(RNFetchBlobConst.RNFB_RESPONSE_PATH));
        } else if (!z) {
            file = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        } else {
            file = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        }
        File file2 = new File(file, str);
        try {
            file.mkdirs();
            file2.createNewFile();
            return file2;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0107, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x010d, code lost:
        if (r0 != null) goto L_0x010f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0113, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0114, code lost:
        r0.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0119, code lost:
        r2.close();
     */
    @NonNull
    public static ImageConfig getResizedImage(@NonNull Context context, @NonNull ReadableMap readableMap, @NonNull ImageConfig imageConfig, int i, int i2, int i3) {
        int i4;
        int i5;
        ImageConfig imageConfig2;
        BitmapFactory.Options options = new BitmapFactory.Options();
        boolean z = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        if (imageConfig.maxWidth != 0 || imageConfig.maxHeight != 0) {
            i5 = i;
            i4 = i2;
            while (true) {
                if ((imageConfig.maxWidth != 0 && i5 <= imageConfig.maxWidth * 2) || (imageConfig.maxHeight != 0 && i4 <= imageConfig.maxHeight * 2)) {
                    break;
                }
                options.inSampleSize *= 2;
                i4 /= 2;
                i5 /= 2;
            }
        } else {
            i5 = i;
            i4 = i2;
        }
        Bitmap decodeFile = BitmapFactory.decodeFile(imageConfig.original.getAbsolutePath(), options);
        if (decodeFile == null) {
            return null;
        }
        if (imageConfig.maxWidth == 0 || imageConfig.maxWidth > i5) {
            imageConfig2 = imageConfig.withMaxWidth(i5);
        } else {
            imageConfig2 = imageConfig;
        }
        if (imageConfig.maxHeight == 0 || imageConfig.maxWidth > i4) {
            imageConfig2 = imageConfig2.withMaxHeight(i4);
        }
        double d = (double) imageConfig2.maxWidth;
        double d2 = (double) i5;
        Double.isNaN(d);
        Double.isNaN(d2);
        double d3 = d / d2;
        double d4 = (double) imageConfig2.maxHeight;
        double d5 = (double) i4;
        Double.isNaN(d4);
        Double.isNaN(d5);
        double d6 = d4 / d5;
        if (d3 < d6) {
            d6 = d3;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate((float) imageConfig2.rotation);
        float f = (float) d6;
        matrix.postScale(f, f);
        try {
            int attributeInt = new ExifInterface(imageConfig2.original.getAbsolutePath()).getAttributeInt(android.support.media.ExifInterface.TAG_ORIENTATION, 0);
            if (attributeInt == 3) {
                matrix.postRotate(180.0f);
            } else if (attributeInt == 6) {
                matrix.postRotate(90.0f);
            } else if (attributeInt == 8) {
                matrix.postRotate(270.0f);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        Bitmap createBitmap = Bitmap.createBitmap(decodeFile, 0, 0, decodeFile.getWidth(), decodeFile.getHeight(), matrix, true);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        createBitmap.compress(Bitmap.CompressFormat.JPEG, imageConfig2.quality, byteArrayOutputStream);
        if (i3 == 13001) {
            z = true;
        }
        File createNewFile = createNewFile(context, readableMap, !z);
        if (createNewFile == null) {
            if (decodeFile != null) {
                decodeFile.recycle();
            }
            if (createBitmap != null) {
                createBitmap.recycle();
            }
            return imageConfig;
        }
        ImageConfig withResizedFile = imageConfig2.withResizedFile(createNewFile);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(withResizedFile.resized);
            byteArrayOutputStream.writeTo(fileOutputStream);
            fileOutputStream.close();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        if (decodeFile != null) {
            decodeFile.recycle();
        }
        if (createBitmap != null) {
            createBitmap.recycle();
        }
        return withResizedFile;
        throw th;
    }

    public static void removeUselessFiles(int i, @NonNull ImageConfig imageConfig) {
        if (i == 13001) {
            if (imageConfig.original != null && imageConfig.original.exists()) {
                imageConfig.original.delete();
            }
            if (imageConfig.resized != null && imageConfig.resized.exists()) {
                imageConfig.resized.delete();
            }
        }
    }

    public static void fileScan(@Nullable Context context, @NonNull String str) {
        if (context != null) {
            MediaScannerConnection.scanFile(context, new String[]{str}, null, new MediaScannerConnection.OnScanCompletedListener() {
                /* class com.imagepicker.utils.MediaUtils.AnonymousClass1 */

                public void onScanCompleted(String str, Uri uri) {
                    Log.i("TAG", "Finished scanning " + str);
                }
            });
        }
    }

    public static ReadExifResult readExifInterface(@NonNull ResponseHelper responseHelper, @NonNull ImageConfig imageConfig) {
        int i = 0;
        try {
            ExifInterface exifInterface = new ExifInterface(imageConfig.original.getAbsolutePath());
            float[] fArr = new float[2];
            exifInterface.getLatLong(fArr);
            float f = fArr[0];
            boolean z = true;
            float f2 = fArr[1];
            if (!(f == 0.0f && f2 == 0.0f)) {
                responseHelper.putDouble("latitude", (double) f);
                responseHelper.putDouble("longitude", (double) f2);
            }
            String attribute = exifInterface.getAttribute(android.support.media.ExifInterface.TAG_DATETIME);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
            simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
            try {
                responseHelper.putString("timestamp", simpleDateFormat2.format(simpleDateFormat.parse(attribute)) + "Z");
            } catch (Exception unused) {
            }
            int attributeInt = exifInterface.getAttributeInt(android.support.media.ExifInterface.TAG_ORIENTATION, 1);
            if (attributeInt != 3) {
                if (attributeInt == 6) {
                    i = 90;
                } else if (attributeInt == 8) {
                    i = 270;
                }
                z = false;
            } else {
                i = 180;
            }
            responseHelper.putInt("originalRotation", i);
            responseHelper.putBoolean("isVertical", z);
            return new ReadExifResult(i, null);
        } catch (IOException e) {
            e.printStackTrace();
            return new ReadExifResult(0, e);
        }
    }

    @Nullable
    public static RolloutPhotoResult rolloutPhotoFromCamera(@NonNull ImageConfig imageConfig) {
        ImageConfig imageConfig2;
        File file = imageConfig.resized == null ? imageConfig.original : imageConfig.resized;
        File file2 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getPath(), file.getName());
        try {
            moveFile(file, file2);
            if (imageConfig.resized != null) {
                imageConfig2 = imageConfig.withResizedFile(file2);
            } else {
                imageConfig2 = imageConfig.withOriginalFile(file2);
            }
            return new RolloutPhotoResult(imageConfig2, null);
        } catch (IOException e) {
            e.printStackTrace();
            return new RolloutPhotoResult(imageConfig, e);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x003c A[SYNTHETIC, Splitter:B:22:0x003c] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0044 A[Catch:{ IOException -> 0x0040 }] */
    private static void moveFile(@NonNull File file, @NonNull File file2) throws IOException {
        Throwable th;
        FileChannel fileChannel;
        FileChannel fileChannel2 = null;
        try {
            fileChannel = new FileInputStream(file).getChannel();
            try {
                FileChannel channel = new FileOutputStream(file2).getChannel();
                try {
                    fileChannel.transferTo(0, fileChannel.size(), channel);
                    file.delete();
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                    if (channel != null) {
                        channel.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileChannel2 = channel;
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            throw th;
                        }
                    }
                    if (fileChannel2 != null) {
                        fileChannel2.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                if (fileChannel != null) {
                }
                if (fileChannel2 != null) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            fileChannel = null;
            if (fileChannel != null) {
            }
            if (fileChannel2 != null) {
            }
            throw th;
        }
    }

    public static class RolloutPhotoResult {
        public final Throwable error;
        public final ImageConfig imageConfig;

        public RolloutPhotoResult(@NonNull ImageConfig imageConfig2, @Nullable Throwable th) {
            this.imageConfig = imageConfig2;
            this.error = th;
        }
    }

    public static class ReadExifResult {
        public final int currentRotation;
        public final Throwable error;

        public ReadExifResult(int i, @Nullable Throwable th) {
            this.currentRotation = i;
            this.error = th;
        }
    }
}
