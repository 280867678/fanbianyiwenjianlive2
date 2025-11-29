package com.slzhibo.library.utils.picker;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore.Files;
import android.provider.MediaStore.Images.Media;
import android.provider.MediaStore.Video;
import android.view.View;
import android.view.View.MeasureSpec;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLConnection;

public class PBitmapUtils {
    public static com.slzhibo.library.utils.picker.UriPathInfo copyFileToDCIM(android.content.Context r1, java.lang.String r2, java.lang.String r3, com.slzhibo.library.utils.picker.MimeType r4) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.slzhibo.library.utils.picker.PBitmapUtils.copyFileToDCIM(android.content.Context, java.lang.String, java.lang.String, com.slzhibo.library.utils.picker.MimeType):com.slzhibo.library.utils.picker.UriPathInfo
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = new android.content.ContentValues;
        r0.<init>();
        r1 = "_display_name";
        r0.put(r1, r7);
        r1 = r8.toString();
        r2 = "mime_type";
        r0.put(r2, r1);
        r1 = android.os.Build.VERSION.SDK_INT;
        r2 = 29;
        if (r1 < r2) goto L_0x0026;
        r1 = java.lang.System.currentTimeMillis();
        r1 = java.lang.Long.valueOf(r1);
        r2 = "datetaken";
        r0.put(r2, r1);
        r1 = r8.toString();
        r1 = com.slzhibo.library.utils.picker.MimeType.isImage(r1);
        if (r1 == 0) goto L_0x004d;
        r2 = getImageWidthHeight(r6);
        r3 = 0;
        r3 = r2[r3];
        r3 = java.lang.Integer.valueOf(r3);
        r4 = "width";
        r0.put(r4, r3);
        r3 = 1;
        r2 = r2[r3];
        r2 = java.lang.Integer.valueOf(r2);
        r3 = "height";
        r0.put(r3, r2);
        goto L_0x005a;
        r2 = getLocalVideoDuration(r6);
        r2 = java.lang.Long.valueOf(r2);
        r3 = "duration";
        r0.put(r3, r2);
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = ".";
        r2.append(r3);
        r8 = r8.getSuffix();
        r2.append(r8);
        r8 = r2.toString();
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = getDCIMDirectory();
        r3 = r3.getAbsolutePath();
        r2.append(r3);
        r3 = java.io.File.separator;
        r2.append(r3);
        r2.append(r7);
        r2.append(r8);
        r7 = r2.toString();
        r8 = "_data";
        r0.put(r8, r7);
        goto L_0x0095;
        r8 = r5.getContentResolver();
        if (r1 == 0) goto L_0x009e;
        r1 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        goto L_0x00a0;
        r1 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        r8 = r8.insert(r1, r0);
        copyFile(r5, r6, r8);
        r5 = new com.slzhibo.library.utils.picker.UriPathInfo;
        r5.<init>(r8, r7);
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.picker.PBitmapUtils.copyFileToDCIM(android.content.Context, java.lang.String, java.lang.String, com.slzhibo.library.utils.picker.MimeType):com.slzhibo.library.utils.picker.UriPathInfo");
    }

    public static android.net.Uri saveBitmapToDCIM(android.content.Context r1, android.graphics.Bitmap r2, java.lang.String r3, android.graphics.Bitmap.CompressFormat r4) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.slzhibo.library.utils.picker.PBitmapUtils.saveBitmapToDCIM(android.content.Context, android.graphics.Bitmap, java.lang.String, android.graphics.Bitmap$CompressFormat):android.net.Uri
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = new android.content.ContentValues;
        r0.<init>();
        r1 = "_display_name";
        r0.put(r1, r6);
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "image/";
        r1.append(r2);
        r2 = r7.toString();
        r1.append(r2);
        r1 = r1.toString();
        r2 = "mime_type";
        r0.put(r2, r1);
        r1 = r5.getWidth();
        r1 = java.lang.Integer.valueOf(r1);
        r2 = "width";
        r0.put(r2, r1);
        r1 = r5.getHeight();
        r1 = java.lang.Integer.valueOf(r1);
        r2 = "height";
        r0.put(r2, r1);
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = ".";
        r1.append(r2);
        r2 = r7.toString();
        r2 = r2.toLowerCase();
        r1.append(r2);
        r1 = r1.toString();
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = getDCIMDirectory();
        r3 = r3.getAbsolutePath();
        r2.append(r3);
        r3 = java.io.File.separator;
        r2.append(r3);
        r2.append(r6);
        r2.append(r1);
        r6 = r2.toString();
        r1 = "_data";
        r0.put(r1, r6);
        goto L_0x007d;
        r6 = r4.getContentResolver();
        r1 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        r6 = r6.insert(r1, r0);
        if (r6 == 0) goto L_0x00a3;
        r4 = r4.getContentResolver();
        r4 = r4.openOutputStream(r6);
        if (r4 == 0) goto L_0x00a3;
        r0 = 90;
        r5.compress(r7, r0, r4);
        r4.flush();
        r4.close();
        return r6;
        r4 = move-exception;
        r4.printStackTrace();
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.picker.PBitmapUtils.saveBitmapToDCIM(android.content.Context, android.graphics.Bitmap, java.lang.String, android.graphics.Bitmap$CompressFormat):android.net.Uri");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int[] getImageWidthHeight(android.content.Context r3, android.net.Uri r4) {
        /*
        r0 = 2;
        r3 = r3.getContentResolver();	 Catch:{ Exception -> 0x0029 }
        r1 = "r";
        r3 = r3.openFileDescriptor(r4, r1);	 Catch:{ Exception -> 0x0029 }
        if (r3 == 0) goto L_0x002d;
    L_0x000d:
        r4 = r3.getFileDescriptor();	 Catch:{ Exception -> 0x0029 }
        r4 = android.graphics.BitmapFactory.decodeFileDescriptor(r4);	 Catch:{ Exception -> 0x0029 }
        r3.close();	 Catch:{ Exception -> 0x0029 }
        r3 = new int[r0];	 Catch:{ Exception -> 0x0029 }
        r1 = 0;
        r2 = r4.getWidth();	 Catch:{ Exception -> 0x0029 }
        r3[r1] = r2;	 Catch:{ Exception -> 0x0029 }
        r1 = 1;
        r4 = r4.getHeight();	 Catch:{ Exception -> 0x0029 }
        r3[r1] = r4;	 Catch:{ Exception -> 0x0029 }
        return r3;
    L_0x0029:
        r3 = move-exception;
        r3.printStackTrace();
    L_0x002d:
        r3 = new int[r0];
        r3 = {0, 0};
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.picker.PBitmapUtils.getImageWidthHeight(android.content.Context, android.net.Uri):int[]");
    }

    public static Bitmap getBitmapFromUri(Context context, Uri uri) {
        try {
            context = context.getContentResolver().openFileDescriptor(uri, "r");
            if (context != null) {
                uri = BitmapFactory.decodeFileDescriptor(context.getFileDescriptor());
                context.close();
                return uri;
            }
        } catch (Context context2) {
            context2.printStackTrace();
        }
        return null;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int[] getImageWidthHeight(java.lang.String r5) {
        /*
        r0 = 2;
        r1 = new android.graphics.BitmapFactory$Options;	 Catch:{ Exception -> 0x0018 }
        r1.<init>();	 Catch:{ Exception -> 0x0018 }
        r2 = 1;
        r1.inJustDecodeBounds = r2;	 Catch:{ Exception -> 0x0018 }
        android.graphics.BitmapFactory.decodeFile(r5, r1);	 Catch:{ Exception -> 0x0018 }
        r5 = new int[r0];	 Catch:{ Exception -> 0x0018 }
        r3 = 0;
        r4 = r1.outWidth;	 Catch:{ Exception -> 0x0018 }
        r5[r3] = r4;	 Catch:{ Exception -> 0x0018 }
        r1 = r1.outHeight;	 Catch:{ Exception -> 0x0018 }
        r5[r2] = r1;	 Catch:{ Exception -> 0x0018 }
        return r5;
    L_0x0018:
        r5 = move-exception;
        r5.printStackTrace();
        r5 = new int[r0];
        r5 = {0, 0};
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.picker.PBitmapUtils.getImageWidthHeight(java.lang.String):int[]");
    }

    public static File getPickerFileDirectory(Context context) {
        File file = new File(context.getExternalFilesDir(null), VideoPicker.DEFAULT_FILE_NAME);
        return (file.exists() == null && file.mkdirs() == null) ? file : file;
    }

    public static File getDCIMDirectory() {
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
        return !externalStoragePublicDirectory.exists() ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) : externalStoragePublicDirectory;
    }

    public static String saveBitmapToFile(Context context, Bitmap bitmap, String str, CompressFormat compressFormat) {
        context = getPickerFileDirectory(context);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(".");
        stringBuilder.append(compressFormat.toString().toLowerCase());
        File file = new File(context, stringBuilder.toString());
        try {
            context = new FileOutputStream(file);
            bitmap.compress(compressFormat, 90, context);
            context.flush();
            context.close();
            return file.getAbsolutePath();
        } catch (Context context2) {
            context2.printStackTrace();
            if (file.exists() != null) {
                file.delete();
            }
            bitmap = new StringBuilder();
            bitmap.append("Exception:");
            bitmap.append(context2.getMessage());
            return bitmap.toString();
        }
    }

    private static boolean copyFile(Context context, String str, Uri uri) {
        if (uri == null) {
            return false;
        }
        InputStream inputStream = null;
        try {
            context = context.getContentResolver().openOutputStream(uri);
            if (context == null) {
                if (context != null) {
                    try {
                        context.close();
                    } catch (Context context2) {
                        context2.printStackTrace();
                    }
                }
                return false;
            }
            try {
                uri = new File(str);
                if (uri.exists() != null) {
                    str = new FileInputStream(uri);
                    try {
                        uri = copyFileWithStream(context2, str);
                        try {
                            str.close();
                            if (context2 != null) {
                                context2.close();
                            }
                        } catch (Context context22) {
                            context22.printStackTrace();
                        }
                        return uri;
                    } catch (Exception e) {
                        uri = e;
                        inputStream = str;
                        try {
                            uri.printStackTrace();
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Context context222) {
                                    context222.printStackTrace();
                                    return false;
                                }
                            }
                            if (context222 != null) {
                                context222.close();
                            }
                            return false;
                        } catch (Throwable th) {
                            uri = th;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Context context2222) {
                                    context2222.printStackTrace();
                                    throw uri;
                                }
                            }
                            if (context2222 != null) {
                                context2222.close();
                            }
                            throw uri;
                        }
                    } catch (Throwable th2) {
                        uri = th2;
                        inputStream = str;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (context2222 != null) {
                            context2222.close();
                        }
                        throw uri;
                    }
                }
                if (context2222 != null) {
                    try {
                        context2222.close();
                    } catch (Context context22222) {
                        context22222.printStackTrace();
                    }
                }
                return false;
            } catch (Exception e2) {
                uri = e2;
                uri.printStackTrace();
                if (inputStream != null) {
                    inputStream.close();
                }
                if (context22222 != null) {
                    context22222.close();
                }
                return false;
            }
        } catch (Exception e3) {
            uri = e3;
            context22222 = null;
            uri.printStackTrace();
            if (inputStream != null) {
                inputStream.close();
            }
            if (context22222 != null) {
                context22222.close();
            }
            return false;
        } catch (Throwable th3) {
            uri = th3;
            context22222 = null;
            if (inputStream != null) {
                inputStream.close();
            }
            if (context22222 != null) {
                context22222.close();
            }
            throw uri;
        }
    }

    private static boolean copyFileWithStream(OutputStream outputStream, InputStream inputStream) {
        boolean z = false;
        if (outputStream != null) {
            if (inputStream != null) {
                try {
                    byte[] bArr = new byte[1444];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        outputStream.write(bArr, 0, read);
                        outputStream.flush();
                    }
                    z = true;
                    return z;
                } catch (IOException e) {
                    e.printStackTrace();
                    return z;
                } finally {
                    try {
                        outputStream.close();
                        inputStream.close();
                    } catch (OutputStream outputStream2) {
                        outputStream2.printStackTrace();
                    }
                }
            }
        }
        return false;
    }

    public static Bitmap getViewBitmap(View view) {
        view.measure(MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
        view.setDrawingCacheQuality(1048576);
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache(true);
        return view.getDrawingCache(true);
    }

    public static Bitmap getVideoThumb(String str) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(str);
        return mediaMetadataRetriever.getFrameAtTime();
    }

    public static long getLocalVideoDuration(String str) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            return (long) Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
        } catch (String str2) {
            str2.printStackTrace();
            return 0;
        }
    }

    public static void refreshGalleryAddPic(Context context, Uri uri) {
        if (context != null) {
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(uri);
            context.sendBroadcast(intent);
        }
    }

    public static String getMimeTypeFromUri(Activity activity, Uri uri) {
        return activity.getContentResolver().getType(uri);
    }

    public static String getMimeTypeFromPath(String str) {
        return URLConnection.getFileNameMap().getContentTypeFor(new File(str).getName());
    }

    public static Uri getImageContentUri(Context context, String str) {
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = Media.EXTERNAL_CONTENT_URI;
        context = TransferTable.COLUMN_ID;
        str = contentResolver.query(uri, new String[]{context}, "_data=? ", new String[]{str}, null);
        if (str == null || !str.moveToFirst()) {
            return null;
        }
        context = str.getInt(str.getColumnIndex(context));
        Uri uri2 = Media.EXTERNAL_CONTENT_URI;
        str.close();
        str = new StringBuilder();
        str.append("");
        str.append(context);
        return Uri.withAppendedPath(uri2, str.toString());
    }

    public static Uri getVideoContentUri(Context context, String str) {
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = Media.EXTERNAL_CONTENT_URI;
        context = TransferTable.COLUMN_ID;
        str = contentResolver.query(uri, new String[]{context}, "_data=? ", new String[]{str}, null);
        if (str == null || !str.moveToFirst()) {
            return null;
        }
        context = str.getInt(str.getColumnIndex(context));
        Uri uri2 = Video.Media.EXTERNAL_CONTENT_URI;
        str.close();
        str = new StringBuilder();
        str.append("");
        str.append(context);
        return Uri.withAppendedPath(uri2, str.toString());
    }

    public static Uri getContentUri(String str, long j) {
        if (j <= 0) {
            return null;
        }
        if (MimeType.isImage(str)) {
            str = Media.EXTERNAL_CONTENT_URI;
        } else if (MimeType.isVideo(str) != null) {
            str = Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            str = Files.getContentUri("external");
        }
        return ContentUris.withAppendedId(str, j);
    }
}
