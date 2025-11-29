package com.luck.picture.lib.tools;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.listener.OnCallbackListener;
import com.luck.picture.lib.thread.PictureThreadUtils;
import java.io.InputStream;

/* loaded from: classes6.dex */
public class MediaUtils {
    public static boolean isLongImg(int i, int i2) {
        return i2 > i * 3;
    }

    @Nullable
    public static Uri createImageUri(Context context, String str) {
        Uri[] uriArr = {null};
        String externalStorageState = Environment.getExternalStorageState();
        String valueOf = ValueOf.toString(Long.valueOf(System.currentTimeMillis()));
        ContentValues contentValues = new ContentValues(3);
        contentValues.put("_display_name", DateUtils.getCreateFileName("IMG_"));
        contentValues.put("datetaken", valueOf);
        if (TextUtils.isEmpty(str)) {
            str = "image/jpeg";
        }
        contentValues.put("mime_type", str);
        if (externalStorageState.equals("mounted")) {
            contentValues.put("relative_path", PictureMimeType.DCIM);
            uriArr[0] = context.getContentResolver().insert(MediaStore.Images.Media.getContentUri("external"), contentValues);
        } else {
            uriArr[0] = context.getContentResolver().insert(MediaStore.Images.Media.getContentUri("internal"), contentValues);
        }
        return uriArr[0];
    }

    @Nullable
    public static Uri createVideoUri(Context context, String str) {
        Uri[] uriArr = {null};
        String externalStorageState = Environment.getExternalStorageState();
        String valueOf = ValueOf.toString(Long.valueOf(System.currentTimeMillis()));
        ContentValues contentValues = new ContentValues(3);
        contentValues.put("_display_name", DateUtils.getCreateFileName("VID_"));
        contentValues.put("datetaken", valueOf);
        if (TextUtils.isEmpty(str)) {
            str = "video/mp4";
        }
        contentValues.put("mime_type", str);
        if (externalStorageState.equals("mounted")) {
            contentValues.put("relative_path", Environment.DIRECTORY_MOVIES);
            uriArr[0] = context.getContentResolver().insert(MediaStore.Video.Media.getContentUri("external"), contentValues);
        } else {
            uriArr[0] = context.getContentResolver().insert(MediaStore.Video.Media.getContentUri("internal"), contentValues);
        }
        return uriArr[0];
    }

    public static long extractDuration(Context context, boolean z, String str) {
        if (z) {
            return getLocalDuration(context, Uri.parse(str));
        }
        return getLocalDuration(str);
    }

    public static boolean isLongImg(LocalMedia localMedia) {
        if (localMedia == null) {
            return false;
        }
        return localMedia.getHeight() > localMedia.getWidth() * 3;
    }

    private static long getLocalDuration(Context context, Uri uri) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(context, uri);
            return Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    private static long getLocalDuration(String str) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            return Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
        if (r1 == null) goto L_0x0049;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int[] getImageSizeForUrlToAndroidQ(android.content.Context r4, java.lang.String r5) {
        /*
            r0 = 2
            int[] r0 = new int[r0]
            r1 = 0
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: all -> 0x0040, Exception -> 0x0042
            r3 = 26
            if (r2 < r3) goto L_0x003a
            android.content.Context r4 = r4.getApplicationContext()     // Catch: all -> 0x0040, Exception -> 0x0042
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: all -> 0x0040, Exception -> 0x0042
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch: all -> 0x0040, Exception -> 0x0042
            android.database.Cursor r1 = r4.query(r5, r1, r1, r1)     // Catch: all -> 0x0040, Exception -> 0x0042
            if (r1 == 0) goto L_0x003a
            r1.moveToFirst()     // Catch: all -> 0x0040, Exception -> 0x0042
            r4 = 0
            java.lang.String r5 = "width"
            int r5 = r1.getColumnIndexOrThrow(r5)     // Catch: all -> 0x0040, Exception -> 0x0042
            int r5 = r1.getInt(r5)     // Catch: all -> 0x0040, Exception -> 0x0042
            r0[r4] = r5     // Catch: all -> 0x0040, Exception -> 0x0042
            r4 = 1
            java.lang.String r5 = "height"
            int r5 = r1.getColumnIndexOrThrow(r5)     // Catch: all -> 0x0040, Exception -> 0x0042
            int r5 = r1.getInt(r5)     // Catch: all -> 0x0040, Exception -> 0x0042
            r0[r4] = r5     // Catch: all -> 0x0040, Exception -> 0x0042
        L_0x003a:
            if (r1 == 0) goto L_0x0049
        L_0x003c:
            r1.close()
            goto L_0x0049
        L_0x0040:
            r4 = move-exception
            goto L_0x004a
        L_0x0042:
            r4 = move-exception
            r4.printStackTrace()     // Catch: all -> 0x0040
            if (r1 == 0) goto L_0x0049
            goto L_0x003c
        L_0x0049:
            return r0
        L_0x004a:
            if (r1 == 0) goto L_0x004f
            r1.close()
        L_0x004f:
            goto L_0x0051
        L_0x0050:
            throw r4
        L_0x0051:
            goto L_0x0050
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.tools.MediaUtils.getImageSizeForUrlToAndroidQ(android.content.Context, java.lang.String):int[]");
    }

    public static int[] getVideoSizeForUrl(String str) {
        int[] iArr = new int[2];
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            iArr[0] = ValueOf.toInt(mediaMetadataRetriever.extractMetadata(18));
            iArr[1] = ValueOf.toInt(mediaMetadataRetriever.extractMetadata(19));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return iArr;
    }

    public static int[] getVideoSizeForUri(Context context, Uri uri) {
        int[] iArr = new int[2];
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(context, uri);
            iArr[0] = ValueOf.toInt(mediaMetadataRetriever.extractMetadata(18));
            iArr[1] = ValueOf.toInt(mediaMetadataRetriever.extractMetadata(19));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return iArr;
    }

    public static int[] getImageSizeForUrl(String str) {
        int[] iArr = new int[2];
        try {
            ExifInterface exifInterface = new ExifInterface(str);
            int attributeInt = exifInterface.getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_IMAGE_WIDTH, 1);
            int attributeInt2 = exifInterface.getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_IMAGE_LENGTH, 1);
            iArr[0] = attributeInt;
            iArr[1] = attributeInt2;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return iArr;
    }

    public static int[] getImageSizeForUri(Context context, Uri uri) {
        Throwable th;
        Exception e;
        int[] iArr = new int[2];
        ParcelFileDescriptor parcelFileDescriptor = null;
        try {
            try {
                parcelFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                if (parcelFileDescriptor != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFileDescriptor(parcelFileDescriptor.getFileDescriptor(), null, options);
                        parcelFileDescriptor = null;
                        iArr[0] = options.outWidth;
                        iArr[1] = options.outHeight;
                    } catch (Exception e2) {
                        e = e2;
                        parcelFileDescriptor = parcelFileDescriptor;
                        e.printStackTrace();
                        PictureFileUtils.close(parcelFileDescriptor);
                        return iArr;
                    } catch (Throwable th2) {
                        th = th2;
                        PictureFileUtils.close(parcelFileDescriptor);
                        throw th;
                    }
                }
                PictureFileUtils.close(parcelFileDescriptor);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e3) {
            e = e3;
        }
        return iArr;
    }

    public static void removeMedia(Context context, int i) {
        try {
            context.getApplicationContext().getContentResolver().delete(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id=?", new String[]{Long.toString(i)});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int getDCIMLastImageId(Context context) {
        Cursor cursor = null;
        try {
            try {
                String dCIMCameraPath = PictureFileUtils.getDCIMCameraPath();
                cursor = context.getApplicationContext().getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null, "_data like ?", new String[]{dCIMCameraPath + "%"}, "_id DESC limit 1 offset 0");
                if (cursor == null || cursor.getCount() <= 0 || !cursor.moveToFirst()) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return -1;
                }
                int i = cursor.getInt(cursor.getColumnIndex(TransferTable.COLUMN_ID));
                if (DateUtils.dateDiffer(cursor.getLong(cursor.getColumnIndex("date_added"))) > 1) {
                    i = -1;
                }
                if (cursor != null) {
                    cursor.close();
                }
                return i;
            } catch (Exception e) {
                e.printStackTrace();
                if (cursor != null) {
                    cursor.close();
                }
                return -1;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public static long getCameraFirstBucketId(Context context) {
        Cursor cursor = null;
        try {
            try {
                String dCIMCameraPath = PictureFileUtils.getDCIMCameraPath();
                cursor = context.getApplicationContext().getContentResolver().query(MediaStore.Files.getContentUri("external"), null, "_data like ?", new String[]{dCIMCameraPath + "%"}, "_id DESC limit 1 offset 0");
            } catch (Exception e) {
                e.printStackTrace();
                if (cursor == null) {
                    return -1L;
                }
            }
            if (cursor == null || cursor.getCount() <= 0 || !cursor.moveToFirst()) {
                if (cursor == null) {
                    return -1L;
                }
                cursor.close();
                return -1L;
            }
            long j = cursor.getLong(cursor.getColumnIndex(PictureConfig.EXTRA_BUCKET_ID));
            if (cursor != null) {
                cursor.close();
            }
            return j;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
        if (r1 == null) goto L_0x0033;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
        return r0;
     */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getAudioFilePathFromUri(android.content.Context r8, android.net.Uri r9) {
        /*
            java.lang.String r0 = ""
            r1 = 0
            android.content.Context r8 = r8.getApplicationContext()     // Catch: all -> 0x002a, Exception -> 0x002c
            android.content.ContentResolver r2 = r8.getContentResolver()     // Catch: all -> 0x002a, Exception -> 0x002c
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r3 = r9
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7)     // Catch: all -> 0x002a, Exception -> 0x002c
            if (r1 == 0) goto L_0x0024
            r1.moveToFirst()     // Catch: all -> 0x002a, Exception -> 0x002c
            java.lang.String r8 = "_data"
            int r8 = r1.getColumnIndex(r8)     // Catch: all -> 0x002a, Exception -> 0x002c
            java.lang.String r8 = r1.getString(r8)     // Catch: all -> 0x002a, Exception -> 0x002c
            r0 = r8
        L_0x0024:
            if (r1 == 0) goto L_0x0033
        L_0x0026:
            r1.close()
            goto L_0x0033
        L_0x002a:
            r8 = move-exception
            goto L_0x0034
        L_0x002c:
            r8 = move-exception
            r8.printStackTrace()     // Catch: all -> 0x002a
            if (r1 == 0) goto L_0x0033
            goto L_0x0026
        L_0x0033:
            return r0
        L_0x0034:
            if (r1 == 0) goto L_0x0039
            r1.close()
        L_0x0039:
            goto L_0x003b
        L_0x003a:
            throw r8
        L_0x003b:
            goto L_0x003a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.tools.MediaUtils.getAudioFilePathFromUri(android.content.Context, android.net.Uri):java.lang.String");
    }

    public static int getVideoOrientationForUrl(String str) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            int i = ValueOf.toInt(mediaMetadataRetriever.extractMetadata(24));
            if (i != 90) {
                return i != 270 ? 0 : 8;
            }
            return 6;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int getVideoOrientationForUri(Context context, Uri uri) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(context, uri);
            int i = ValueOf.toInt(mediaMetadataRetriever.extractMetadata(24));
            if (i != 90) {
                return i != 270 ? 0 : 8;
            }
            return 6;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int getImageOrientationForUrl(Context context, String str) {
        Exception e;
        InputStream inputStream;
        int i = 0;
        InputStream inputStream2 = null;
        InputStream inputStream3 = null;
        ExifInterface exifInterface = null;
        try {
            try {
                if (!SdkVersionUtils.checkedAndroid_Q() || !PictureMimeType.isContent(str)) {
                    exifInterface = new ExifInterface(str);
                    inputStream = null;
                } else {
                    inputStream = context.getContentResolver().openInputStream(Uri.parse(str));
                    if (inputStream != null) {
                        try {
                            exifInterface = new ExifInterface(inputStream);
                        } catch (Exception e2) {
                            e = e2;
                            inputStream2 = inputStream;
                            e.printStackTrace();
                            PictureFileUtils.close(inputStream2);
                            return 0;
                        } catch (Throwable th) {
                            th = th;
                            inputStream3 = inputStream;
                            PictureFileUtils.close(inputStream3);
                            throw th;
                        }
                    }
                }
                if (exifInterface != null) {
                    i = exifInterface.getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
                }
                PictureFileUtils.close(inputStream);
                return i;
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void setOrientationAsynchronous(final Context context, final LocalMedia localMedia, boolean z, boolean z2, final OnCallbackListener<LocalMedia> onCallbackListener) {
        if (PictureMimeType.isHasImage(localMedia.getMimeType()) && !z) {
            return;
        }
        if (PictureMimeType.isHasVideo(localMedia.getMimeType()) && !z2) {
            return;
        }
        if (localMedia.getOrientation() == -1) {
            PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<Integer>() { // from class: com.luck.picture.lib.tools.MediaUtils.1
                @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
                public Integer doInBackground() {
                    int i;
                    if (PictureMimeType.isHasImage(LocalMedia.this.getMimeType())) {
                        i = MediaUtils.getImageOrientationForUrl(context, LocalMedia.this.getPath());
                    } else if (!PictureMimeType.isHasVideo(LocalMedia.this.getMimeType())) {
                        i = 0;
                    } else if (PictureMimeType.isContent(LocalMedia.this.getPath())) {
                        i = MediaUtils.getVideoOrientationForUri(context, Uri.parse(LocalMedia.this.getPath()));
                    } else {
                        i = MediaUtils.getVideoOrientationForUrl(LocalMedia.this.getPath());
                    }
                    return Integer.valueOf(i);
                }

                public void onSuccess(Integer num) {
                    if (num.intValue() == 6 || num.intValue() == 8) {
                        int width = LocalMedia.this.getWidth();
                        LocalMedia.this.setWidth(LocalMedia.this.getHeight());
                        LocalMedia.this.setHeight(width);
                    }
                    LocalMedia.this.setOrientation(num.intValue());
                    OnCallbackListener onCallbackListener2 = onCallbackListener;
                    if (onCallbackListener2 != null) {
                        onCallbackListener2.onCall(LocalMedia.this);
                    }
                }
            });
        } else if (onCallbackListener != null) {
            onCallbackListener.onCall(localMedia);
        }
    }

    public static void setOrientationSynchronous(Context context, LocalMedia localMedia, boolean z, boolean z2) {
        if (PictureMimeType.isHasImage(localMedia.getMimeType()) && !z) {
            return;
        }
        if (!PictureMimeType.isHasVideo(localMedia.getMimeType()) || z2) {
            int i = 0;
            if (PictureMimeType.isHasImage(localMedia.getMimeType())) {
                i = getImageOrientationForUrl(context, localMedia.getPath());
            } else if (PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                if (PictureMimeType.isContent(localMedia.getPath())) {
                    i = getVideoOrientationForUri(context, Uri.parse(localMedia.getPath()));
                } else {
                    i = getVideoOrientationForUrl(localMedia.getPath());
                }
            }
            if (i == 6 || i == 8) {
                int width = localMedia.getWidth();
                localMedia.setWidth(localMedia.getHeight());
                localMedia.setHeight(width);
            }
            localMedia.setOrientation(i);
        }
    }
}
