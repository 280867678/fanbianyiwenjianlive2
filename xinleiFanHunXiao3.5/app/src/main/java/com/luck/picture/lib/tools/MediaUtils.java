package com.luck.picture.lib.tools;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferTable;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.listener.OnCallbackListener;
import com.luck.picture.lib.thread.PictureThreadUtils;
import java.io.InputStream;

/* loaded from: classes7.dex */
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

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
        if (r1 == null) goto L_0x0048;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int[] getImageSizeForUrlToAndroidQ(Context context, String str) {
        int[] iArr = new int[2];
        Cursor cursor = null;
        try {
            try {
                if (Build.VERSION.SDK_INT >= 26 && (cursor = context.getApplicationContext().getContentResolver().query(Uri.parse(str), null, null, null)) != null) {
                    cursor.moveToFirst();
                    iArr[0] = cursor.getInt(cursor.getColumnIndexOrThrow("width"));
                    iArr[1] = cursor.getInt(cursor.getColumnIndexOrThrow("height"));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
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
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getAudioFilePathFromUri(Context context, Uri uri) {
        String str = "";
        Cursor cursor = null;
        try {
            try {
                cursor = context.getApplicationContext().getContentResolver().query(uri, null, null, null, null);
                if (cursor != null) {
                    cursor.moveToFirst();
                    str = cursor.getString(cursor.getColumnIndex("_data"));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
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
