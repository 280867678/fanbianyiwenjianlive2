package com.seven.movie.commonres.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Environment;
import android.util.Log;
import com.seven.movie.commonservice.api.ApiConstant;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

public class FileUtil {
    private static final String LOG_PATH = "/h";
    private static final String MOVIE_OR_PIC_PATH = "/movieCache";
    private static final String temp = "/huluwa/temp";
    private final String TAG = "FileUtil";
    private String channelAndChannemStr = getStr();

    public String getGameId() {
        return getValueByKey(ApiConstant.GAME_ID);
    }

    public String getGameName() {
        return getValueByKey("game_name");
    }

    public String getGameAppid() {
        return getValueByKey("game_appid");
    }

    public String getPromoteId() {
        return getValueByKey("promote_id");
    }

    public String getPromoteAccount() {
        return getValueByKey("promote_account");
    }

    private java.lang.String getValueByKey(java.lang.String r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r4.channelAndChannemStr;
        r0 = android.text.TextUtils.isEmpty(r0);
        r1 = "";
        if (r0 == 0) goto L_0x000b;
    L_0x000a:
        return r1;
    L_0x000b:
        r0 = new org.json.JSONObject;	 Catch:{ JSONException -> 0x0030 }
        r2 = r4.channelAndChannemStr;	 Catch:{ JSONException -> 0x0030 }
        r0.<init>(r2);	 Catch:{ JSONException -> 0x0030 }
        r0 = r0.getString(r5);	 Catch:{ JSONException -> 0x0030 }
        r2 = "FileUtil";	 Catch:{ JSONException -> 0x0030 }
        r3 = new java.lang.StringBuilder;	 Catch:{ JSONException -> 0x0030 }
        r3.<init>();	 Catch:{ JSONException -> 0x0030 }
        r3.append(r5);	 Catch:{ JSONException -> 0x0030 }
        r5 = ":";	 Catch:{ JSONException -> 0x0030 }
        r3.append(r5);	 Catch:{ JSONException -> 0x0030 }
        r3.append(r0);	 Catch:{ JSONException -> 0x0030 }
        r5 = r3.toString();	 Catch:{ JSONException -> 0x0030 }
        android.util.Log.w(r2, r5);	 Catch:{ JSONException -> 0x0030 }
        goto L_0x0031;
    L_0x0030:
        r0 = r1;
    L_0x0031:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.FileUtil.getValueByKey(java.lang.String):java.lang.String");
    }

    private java.lang.String getStr() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = 0;
        r2 = "/META-INF/mch.properties";	 Catch:{ Exception -> 0x0041 }
        r3 = r5.getClass();	 Catch:{ Exception -> 0x0041 }
        r1 = r3.getResourceAsStream(r2);	 Catch:{ Exception -> 0x0041 }
        r2 = new java.io.BufferedReader;	 Catch:{ Exception -> 0x0041 }
        r3 = new java.io.InputStreamReader;	 Catch:{ Exception -> 0x0041 }
        r3.<init>(r1);	 Catch:{ Exception -> 0x0041 }
        r2.<init>(r3);	 Catch:{ Exception -> 0x0041 }
    L_0x001a:
        r3 = r2.readLine();	 Catch:{ Exception -> 0x0041 }
        if (r3 == 0) goto L_0x0035;	 Catch:{ Exception -> 0x0041 }
    L_0x0020:
        r4 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0041 }
        r4.<init>();	 Catch:{ Exception -> 0x0041 }
        r4.append(r3);	 Catch:{ Exception -> 0x0041 }
        r3 = "\n";	 Catch:{ Exception -> 0x0041 }
        r4.append(r3);	 Catch:{ Exception -> 0x0041 }
        r3 = r4.toString();	 Catch:{ Exception -> 0x0041 }
        r0.append(r3);	 Catch:{ Exception -> 0x0041 }
        goto L_0x001a;	 Catch:{ Exception -> 0x0041 }
    L_0x0035:
        r0 = r0.toString();	 Catch:{ Exception -> 0x0041 }
        if (r1 == 0) goto L_0x0046;
    L_0x003b:
        r1.close();	 Catch:{ IOException -> 0x0046 }
        goto L_0x0046;
    L_0x003f:
        r0 = move-exception;
        goto L_0x0047;
    L_0x0041:
        r0 = "";	 Catch:{ all -> 0x003f }
        if (r1 == 0) goto L_0x0046;
    L_0x0045:
        goto L_0x003b;
    L_0x0046:
        return r0;
    L_0x0047:
        if (r1 == 0) goto L_0x004c;
    L_0x0049:
        r1.close();	 Catch:{ IOException -> 0x004c }
    L_0x004c:
        goto L_0x004e;
    L_0x004d:
        throw r0;
    L_0x004e:
        goto L_0x004d;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.FileUtil.getStr():java.lang.String");
    }

    public static String getHLWFolder() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory().getAbsolutePath());
        stringBuilder.append(File.separator);
        stringBuilder.append("huluwa");
        return stringBuilder.toString();
    }

    public static java.util.List<java.lang.String> getBlogAddress(android.content.Context r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.util.ArrayList;
        r0.<init>();
        r7 = r7.getAssets();	 Catch:{ Exception -> 0x0059 }
        r1 = "default_domain";	 Catch:{ Exception -> 0x0059 }
        r7 = r7.open(r1);	 Catch:{ Exception -> 0x0059 }
        r1 = r7.available();	 Catch:{ Exception -> 0x0059 }
        r1 = new byte[r1];	 Catch:{ Exception -> 0x0059 }
        r7.read(r1);	 Catch:{ Exception -> 0x0059 }
        r7.close();	 Catch:{ Exception -> 0x0059 }
        r7 = new java.lang.String;	 Catch:{ Exception -> 0x0059 }
        r2 = "utf8";	 Catch:{ Exception -> 0x0059 }
        r7.<init>(r1, r2);	 Catch:{ Exception -> 0x0059 }
        r1 = new org.json.JSONObject;	 Catch:{ Exception -> 0x0059 }
        r1.<init>(r7);	 Catch:{ Exception -> 0x0059 }
        r7 = "blog_url";	 Catch:{ Exception -> 0x0059 }
        r7 = r1.getJSONArray(r7);	 Catch:{ Exception -> 0x0059 }
        r1 = 0;	 Catch:{ Exception -> 0x0059 }
    L_0x002e:
        r2 = r7.length();	 Catch:{ Exception -> 0x0059 }
        if (r1 >= r2) goto L_0x0059;	 Catch:{ Exception -> 0x0059 }
    L_0x0034:
        r2 = r7.optString(r1);	 Catch:{ Exception -> 0x0059 }
        r3 = "111";	 Catch:{ Exception -> 0x0059 }
        r4 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0059 }
        r4.<init>();	 Catch:{ Exception -> 0x0059 }
        r5 = java.lang.System.currentTimeMillis();	 Catch:{ Exception -> 0x0059 }
        r4.append(r5);	 Catch:{ Exception -> 0x0059 }
        r5 = "";	 Catch:{ Exception -> 0x0059 }
        r4.append(r5);	 Catch:{ Exception -> 0x0059 }
        r4 = r4.toString();	 Catch:{ Exception -> 0x0059 }
        r2 = r2.replace(r3, r4);	 Catch:{ Exception -> 0x0059 }
        r0.add(r2);	 Catch:{ Exception -> 0x0059 }
        r1 = r1 + 1;
        goto L_0x002e;
    L_0x0059:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.FileUtil.getBlogAddress(android.content.Context):java.util.List<java.lang.String>");
    }

    public static java.util.List<java.lang.String> getAppAddress(java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = new org.json.JSONArray;	 Catch:{ Exception -> 0x001b }
        r1.<init>(r3);	 Catch:{ Exception -> 0x001b }
        r3 = 0;	 Catch:{ Exception -> 0x001b }
    L_0x000b:
        r2 = r1.length();	 Catch:{ Exception -> 0x001b }
        if (r3 >= r2) goto L_0x001b;	 Catch:{ Exception -> 0x001b }
    L_0x0011:
        r2 = r1.optString(r3);	 Catch:{ Exception -> 0x001b }
        r0.add(r2);	 Catch:{ Exception -> 0x001b }
        r3 = r3 + 1;
        goto L_0x000b;
    L_0x001b:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.FileUtil.getAppAddress(java.lang.String):java.util.List<java.lang.String>");
    }

    public static java.util.List<java.lang.String> getAppNewAddress(android.content.Context r3, java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = new java.util.ArrayList;
        r3.<init>();
        r0 = new org.json.JSONObject;	 Catch:{ Exception -> 0x0032 }
        r0.<init>(r4);	 Catch:{ Exception -> 0x0032 }
        r4 = "DOMAIN_URL";	 Catch:{ Exception -> 0x0032 }
        r4 = r0.getJSONArray(r4);	 Catch:{ Exception -> 0x0032 }
        r0 = 0;	 Catch:{ Exception -> 0x0032 }
    L_0x0011:
        r1 = r4.length();	 Catch:{ Exception -> 0x0032 }
        if (r0 >= r1) goto L_0x0032;	 Catch:{ Exception -> 0x0032 }
    L_0x0017:
        r1 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0032 }
        r1.<init>();	 Catch:{ Exception -> 0x0032 }
        r2 = r4.optString(r0);	 Catch:{ Exception -> 0x0032 }
        r1.append(r2);	 Catch:{ Exception -> 0x0032 }
        r2 = "";	 Catch:{ Exception -> 0x0032 }
        r1.append(r2);	 Catch:{ Exception -> 0x0032 }
        r1 = r1.toString();	 Catch:{ Exception -> 0x0032 }
        r3.add(r1);	 Catch:{ Exception -> 0x0032 }
        r0 = r0 + 1;
        goto L_0x0011;
    L_0x0032:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.FileUtil.getAppNewAddress(android.content.Context, java.lang.String):java.util.List<java.lang.String>");
    }

    public static String getRealPathFromURI_19(Context context, Uri uri) {
        String str = "_data";
        Cursor cursor = null;
        try {
            cursor = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            context = cursor.getColumnIndexOrThrow(str);
            cursor.moveToFirst();
            context = cursor.getString(context);
            return context;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    @android.annotation.SuppressLint({"NewApi"})
    public static java.lang.String getFilePath(android.content.Context r11, android.net.Uri r12) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 0;
        r2 = 19;
        if (r0 < r2) goto L_0x0097;
    L_0x0007:
        r0 = r11.getApplicationContext();
        r0 = android.provider.DocumentsContract.isDocumentUri(r0, r12);
        if (r0 == 0) goto L_0x0097;
    L_0x0011:
        r0 = isExternalStorageDocument(r12);
        r2 = ":";
        r3 = 1;
        if (r0 == 0) goto L_0x003d;
    L_0x001a:
        r11 = android.provider.DocumentsContract.getDocumentId(r12);
        r11 = r11.split(r2);
        r12 = new java.lang.StringBuilder;
        r12.<init>();
        r0 = android.os.Environment.getExternalStorageDirectory();
        r12.append(r0);
        r0 = "/";
        r12.append(r0);
        r11 = r11[r3];
        r12.append(r11);
        r11 = r12.toString();
        return r11;
    L_0x003d:
        r0 = isDownloadsDocument(r12);
        if (r0 == 0) goto L_0x005a;
    L_0x0043:
        r12 = android.provider.DocumentsContract.getDocumentId(r12);
        r0 = "content://downloads/public_downloads";
        r0 = android.net.Uri.parse(r0);
        r12 = java.lang.Long.valueOf(r12);
        r2 = r12.longValue();
        r12 = android.content.ContentUris.withAppendedId(r0, r2);
        goto L_0x0097;
    L_0x005a:
        r0 = isMediaDocument(r12);
        if (r0 == 0) goto L_0x0097;
    L_0x0060:
        r0 = android.provider.DocumentsContract.getDocumentId(r12);
        r0 = r0.split(r2);
        r2 = 0;
        r4 = r0[r2];
        r5 = "image";
        r5 = r5.equals(r4);
        if (r5 == 0) goto L_0x0076;
    L_0x0073:
        r12 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        goto L_0x008b;
    L_0x0076:
        r5 = "video";
        r5 = r5.equals(r4);
        if (r5 == 0) goto L_0x0081;
    L_0x007e:
        r12 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        goto L_0x008b;
    L_0x0081:
        r5 = "audio";
        r4 = r5.equals(r4);
        if (r4 == 0) goto L_0x008b;
    L_0x0089:
        r12 = android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
    L_0x008b:
        r4 = new java.lang.String[r3];
        r0 = r0[r3];
        r4[r2] = r0;
        r0 = "_id=?";
        r6 = r12;
        r8 = r0;
        r9 = r4;
        goto L_0x009a;
    L_0x0097:
        r6 = r12;
        r8 = r1;
        r9 = r8;
    L_0x009a:
        r12 = r6.getScheme();
        r0 = "content";
        r12 = r0.equalsIgnoreCase(r12);
        if (r12 == 0) goto L_0x00cf;
    L_0x00a6:
        r12 = isGooglePhotosUri(r6);
        if (r12 == 0) goto L_0x00b1;
    L_0x00ac:
        r11 = r6.getLastPathSegment();
        return r11;
    L_0x00b1:
        r12 = "_data";
        r7 = new java.lang.String[]{r12};
        r5 = r11.getContentResolver();	 Catch:{ Exception -> 0x00e0 }
        r10 = 0;	 Catch:{ Exception -> 0x00e0 }
        r11 = r5.query(r6, r7, r8, r9, r10);	 Catch:{ Exception -> 0x00e0 }
        r12 = r11.getColumnIndexOrThrow(r12);	 Catch:{ Exception -> 0x00e0 }
        r0 = r11.moveToFirst();	 Catch:{ Exception -> 0x00e0 }
        if (r0 == 0) goto L_0x00e0;	 Catch:{ Exception -> 0x00e0 }
    L_0x00ca:
        r11 = r11.getString(r12);	 Catch:{ Exception -> 0x00e0 }
        return r11;
    L_0x00cf:
        r11 = r6.getScheme();
        r12 = "file";
        r11 = r12.equalsIgnoreCase(r11);
        if (r11 == 0) goto L_0x00e0;
    L_0x00db:
        r11 = r6.getPath();
        return r11;
    L_0x00e0:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.FileUtil.getFilePath(android.content.Context, android.net.Uri):java.lang.String");
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static boolean isGooglePhotosUri(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    public static String getRealPathFromURI(Context context, Uri uri) {
        if (VERSION.SDK_INT < 19) {
            return getRealPathFromURI_19(context, uri);
        }
        return getFilePath(context, uri);
    }

    public static long getFileSize(String str) {
        File file = new File(str);
        if (file.exists() != null) {
            try {
                return (long) new FileInputStream(file).available();
            } catch (String str2) {
                str2.printStackTrace();
            }
        }
        return 0;
    }

    public static void textToFile(String str) {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(Environment.getExternalStorageDirectory());
            stringBuilder.append("/App");
            String stringBuilder2 = stringBuilder.toString();
            String str2 = "upload_question.txt";
            File file = new File(stringBuilder2);
            if (!file.exists()) {
                file.mkdirs();
            }
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(File.separator);
            stringBuilder3.append(str2);
            file = new File(stringBuilder3.toString());
            if (!file.exists()) {
                file.createNewFile();
            }
            input2File(str, file.getPath());
        } catch (String str3) {
            str3.printStackTrace();
        }
    }

    public static void textToRequestFile(String str) {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(Environment.getExternalStorageDirectory());
            stringBuilder.append(LOG_PATH);
            String stringBuilder2 = stringBuilder.toString();
            String str2 = "request_error.txt";
            File file = new File(stringBuilder2);
            if (!file.exists()) {
                file.mkdirs();
            }
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(File.separator);
            stringBuilder3.append(str2);
            file = new File(stringBuilder3.toString());
            if (!file.exists()) {
                file.createNewFile();
            }
            input2File(str, file.getPath());
        } catch (String str3) {
            str3.printStackTrace();
        }
    }

    public static String getTempFile() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory());
        stringBuilder.append(temp);
        String stringBuilder2 = stringBuilder.toString();
        File file = new File(stringBuilder2);
        if (!file.exists()) {
            file.mkdirs();
        }
        return stringBuilder2;
    }

    public static java.lang.String getTempFile(java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x004a }
        r0.<init>();	 Catch:{ Exception -> 0x004a }
        r1 = android.os.Environment.getExternalStorageDirectory();	 Catch:{ Exception -> 0x004a }
        r0.append(r1);	 Catch:{ Exception -> 0x004a }
        r1 = "/huluwa/temp";	 Catch:{ Exception -> 0x004a }
        r0.append(r1);	 Catch:{ Exception -> 0x004a }
        r0 = r0.toString();	 Catch:{ Exception -> 0x004a }
        r1 = new java.io.File;	 Catch:{ Exception -> 0x004a }
        r1.<init>(r0);	 Catch:{ Exception -> 0x004a }
        r2 = r1.exists();	 Catch:{ Exception -> 0x004a }
        if (r2 != 0) goto L_0x0023;	 Catch:{ Exception -> 0x004a }
    L_0x0020:
        r1.mkdirs();	 Catch:{ Exception -> 0x004a }
    L_0x0023:
        r1 = new java.io.File;	 Catch:{ Exception -> 0x004a }
        r2 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x004a }
        r2.<init>();	 Catch:{ Exception -> 0x004a }
        r2.append(r0);	 Catch:{ Exception -> 0x004a }
        r0 = java.io.File.separator;	 Catch:{ Exception -> 0x004a }
        r2.append(r0);	 Catch:{ Exception -> 0x004a }
        r2.append(r3);	 Catch:{ Exception -> 0x004a }
        r3 = r2.toString();	 Catch:{ Exception -> 0x004a }
        r1.<init>(r3);	 Catch:{ Exception -> 0x004a }
        r3 = r1.exists();	 Catch:{ Exception -> 0x004a }
        if (r3 != 0) goto L_0x0045;	 Catch:{ Exception -> 0x004a }
    L_0x0042:
        r1.createNewFile();	 Catch:{ Exception -> 0x004a }
    L_0x0045:
        r3 = r1.getPath();	 Catch:{ Exception -> 0x004a }
        return r3;
    L_0x004a:
        r3 = "";
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.FileUtil.getTempFile(java.lang.String):java.lang.String");
    }

    public static boolean deleteTempFile() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory());
        stringBuilder.append(temp);
        return deleteFile(stringBuilder.toString());
    }

    public static boolean deleteFile(String str) {
        return deleteFile(new File(str));
    }

    public static boolean deleteFile(File file) {
        int i = 0;
        if (!file.exists()) {
            return false;
        }
        if (file.isFile()) {
            return file.delete();
        }
        File[] listFiles = file.listFiles();
        int length = listFiles.length;
        while (i < length) {
            deleteFile(listFiles[i]);
            i++;
        }
        return file.delete();
    }

    private static void input2File(final String str, final String str2) {
        try {
            if (((Boolean) Executors.newSingleThreadExecutor().submit(new Callable<Boolean>() {
                public Boolean call() {
                    IOException e;
                    Boolean valueOf;
                    Throwable th;
                    BufferedWriter bufferedWriter = null;
                    try {
                        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(str2, true), "GBK"));
                        try {
                            bufferedWriter2.write(str);
                            Boolean valueOf2 = Boolean.valueOf(true);
                            try {
                                bufferedWriter2.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                            return valueOf2;
                        } catch (IOException e3) {
                            e2 = e3;
                            bufferedWriter = bufferedWriter2;
                            try {
                                e2.printStackTrace();
                                valueOf = Boolean.valueOf(false);
                                if (bufferedWriter != null) {
                                    try {
                                        bufferedWriter.close();
                                    } catch (IOException e32) {
                                        e32.printStackTrace();
                                    }
                                }
                                return valueOf;
                            } catch (Throwable th2) {
                                th = th2;
                                if (bufferedWriter != null) {
                                    try {
                                        bufferedWriter.close();
                                    } catch (IOException e322) {
                                        e322.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedWriter = bufferedWriter2;
                            if (bufferedWriter != null) {
                                bufferedWriter.close();
                            }
                            throw th;
                        }
                    } catch (IOException e4) {
                        e2 = e4;
                        e2.printStackTrace();
                        valueOf = Boolean.valueOf(false);
                        if (bufferedWriter != null) {
                            bufferedWriter.close();
                        }
                        return valueOf;
                    }
                }
            }).get()).booleanValue() != null) {
                return;
            }
        } catch (String str3) {
            str3.printStackTrace();
        } catch (String str32) {
            str32.printStackTrace();
        }
        str32 = new StringBuilder();
        str32.append("write crash info to ");
        str32.append(str2);
        str32.append(" failed!");
        Log.e("input2File", str32.toString());
    }

    public static java.lang.String getHlwUpLoadMovieCachePath() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0028 }
        r0.<init>();	 Catch:{ Exception -> 0x0028 }
        r1 = android.os.Environment.getExternalStorageDirectory();	 Catch:{ Exception -> 0x0028 }
        r0.append(r1);	 Catch:{ Exception -> 0x0028 }
        r1 = "/movieCache";	 Catch:{ Exception -> 0x0028 }
        r0.append(r1);	 Catch:{ Exception -> 0x0028 }
        r0 = r0.toString();	 Catch:{ Exception -> 0x0028 }
        r1 = new java.io.File;	 Catch:{ Exception -> 0x0028 }
        r1.<init>(r0);	 Catch:{ Exception -> 0x0028 }
        r0 = r1.exists();	 Catch:{ Exception -> 0x0028 }
        if (r0 != 0) goto L_0x0023;	 Catch:{ Exception -> 0x0028 }
    L_0x0020:
        r1.mkdirs();	 Catch:{ Exception -> 0x0028 }
    L_0x0023:
        r0 = r1.getPath();	 Catch:{ Exception -> 0x0028 }
        return r0;
    L_0x0028:
        r0 = "";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.FileUtil.getHlwUpLoadMovieCachePath():java.lang.String");
    }

    public static String getCacheDir() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory());
        stringBuilder.append(LOG_PATH);
        return stringBuilder.toString();
    }

    public static java.lang.String getHlwLogPathFile() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0039 }
        r0.<init>();	 Catch:{ Exception -> 0x0039 }
        r1 = android.os.Environment.getExternalStorageDirectory();	 Catch:{ Exception -> 0x0039 }
        r0.append(r1);	 Catch:{ Exception -> 0x0039 }
        r1 = "/h";	 Catch:{ Exception -> 0x0039 }
        r0.append(r1);	 Catch:{ Exception -> 0x0039 }
        r0 = r0.toString();	 Catch:{ Exception -> 0x0039 }
        r1 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0039 }
        r1.<init>();	 Catch:{ Exception -> 0x0039 }
        r1.append(r0);	 Catch:{ Exception -> 0x0039 }
        r0 = java.io.File.separator;	 Catch:{ Exception -> 0x0039 }
        r1.append(r0);	 Catch:{ Exception -> 0x0039 }
        r2 = java.lang.System.currentTimeMillis();	 Catch:{ Exception -> 0x0039 }
        r0 = "yyyy-MM-dd";	 Catch:{ Exception -> 0x0039 }
        r0 = com.seven.movie.commonres.utils.TimesUtils.getHMSTime(r2, r0);	 Catch:{ Exception -> 0x0039 }
        r1.append(r0);	 Catch:{ Exception -> 0x0039 }
        r0 = ".txt";	 Catch:{ Exception -> 0x0039 }
        r1.append(r0);	 Catch:{ Exception -> 0x0039 }
        r0 = r1.toString();	 Catch:{ Exception -> 0x0039 }
        return r0;
    L_0x0039:
        r0 = "";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.FileUtil.getHlwLogPathFile():java.lang.String");
    }

    public static boolean isLogPathExists() {
        return new File(getHlwLogPathFile()).exists();
    }

    public static Uri getMipmapUri(Context context, int i) {
        context = context.getResources();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("android.resource://");
        stringBuilder.append(context.getResourcePackageName(i));
        String str = "/";
        stringBuilder.append(str);
        stringBuilder.append(context.getResourceTypeName(i));
        stringBuilder.append(str);
        stringBuilder.append(context.getResourceEntryName(i));
        return Uri.parse(stringBuilder.toString());
    }
}
