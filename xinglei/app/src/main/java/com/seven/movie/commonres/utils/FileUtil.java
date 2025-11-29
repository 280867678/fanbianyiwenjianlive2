package com.seven.movie.commonres.utils;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.seven.movie.commonservice.api.ApiConstant;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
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

    private String getValueByKey(String str) {
        if (TextUtils.isEmpty(this.channelAndChannemStr)) {
            return "";
        }
        try {
            String string = new JSONObject(this.channelAndChannemStr).getString(str);
            Log.w("FileUtil", str + ":" + string);
            return string;
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0043, code lost:
        if (r1 == null) goto L_0x0046;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0039, code lost:
        if (r1 != null) goto L_0x003b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003b, code lost:
        r1.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String getStr() {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            java.lang.String r2 = "/META-INF/mch.properties"
            java.lang.Class r3 = r5.getClass()     // Catch: all -> 0x003f, Exception -> 0x0041
            java.io.InputStream r1 = r3.getResourceAsStream(r2)     // Catch: all -> 0x003f, Exception -> 0x0041
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: all -> 0x003f, Exception -> 0x0041
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: all -> 0x003f, Exception -> 0x0041
            r3.<init>(r1)     // Catch: all -> 0x003f, Exception -> 0x0041
            r2.<init>(r3)     // Catch: all -> 0x003f, Exception -> 0x0041
        L_0x001a:
            java.lang.String r3 = r2.readLine()     // Catch: all -> 0x003f, Exception -> 0x0041
            if (r3 == 0) goto L_0x0035
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x003f, Exception -> 0x0041
            r4.<init>()     // Catch: all -> 0x003f, Exception -> 0x0041
            r4.append(r3)     // Catch: all -> 0x003f, Exception -> 0x0041
            java.lang.String r3 = "\n"
            r4.append(r3)     // Catch: all -> 0x003f, Exception -> 0x0041
            java.lang.String r3 = r4.toString()     // Catch: all -> 0x003f, Exception -> 0x0041
            r0.append(r3)     // Catch: all -> 0x003f, Exception -> 0x0041
            goto L_0x001a
        L_0x0035:
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x003f, Exception -> 0x0041
            if (r1 == 0) goto L_0x0046
        L_0x003b:
            r1.close()     // Catch: IOException -> 0x0046
            goto L_0x0046
        L_0x003f:
            r0 = move-exception
            goto L_0x0047
        L_0x0041:
            java.lang.String r0 = ""
            if (r1 == 0) goto L_0x0046
            goto L_0x003b
        L_0x0046:
            return r0
        L_0x0047:
            if (r1 == 0) goto L_0x004c
            r1.close()     // Catch: IOException -> 0x004c
        L_0x004c:
            goto L_0x004e
        L_0x004d:
            throw r0
        L_0x004e:
            goto L_0x004d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.FileUtil.getStr():java.lang.String");
    }

    public static String getHLWFolder() {
        return Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "huluwa";
    }

    public static List<String> getBlogAddress(Context context) {
        ArrayList arrayList = new ArrayList();
        try {
            InputStream open = context.getAssets().open("default_domain");
            byte[] bArr = new byte[open.available()];
            open.read(bArr);
            open.close();
            JSONArray jSONArray = new JSONObject(new String(bArr, "utf8")).getJSONArray("blog_url");
            for (int i = 0; i < jSONArray.length(); i++) {
                String optString = jSONArray.optString(i);
                arrayList.add(optString.replace("111", System.currentTimeMillis() + ""));
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static List<String> getAppAddress(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.optString(i));
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static List<String> getAppNewAddress(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("DOMAIN_URL");
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.optString(i) + "");
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static String getRealPathFromURI_19(Context context, Uri uri) {
        Cursor cursor = null;
        try {
            cursor = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_data");
            cursor.moveToFirst();
            return cursor.getString(columnIndexOrThrow);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cf  */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getFilePath(android.content.Context r11, android.net.Uri r12) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 0
            r2 = 19
            if (r0 < r2) goto L_0x0097
            android.content.Context r0 = r11.getApplicationContext()
            boolean r0 = android.provider.DocumentsContract.isDocumentUri(r0, r12)
            if (r0 == 0) goto L_0x0097
            boolean r0 = isExternalStorageDocument(r12)
            java.lang.String r2 = ":"
            r3 = 1
            if (r0 == 0) goto L_0x003d
            java.lang.String r11 = android.provider.DocumentsContract.getDocumentId(r12)
            java.lang.String[] r11 = r11.split(r2)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.io.File r0 = android.os.Environment.getExternalStorageDirectory()
            r12.append(r0)
            java.lang.String r0 = "/"
            r12.append(r0)
            r11 = r11[r3]
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            return r11
        L_0x003d:
            boolean r0 = isDownloadsDocument(r12)
            if (r0 == 0) goto L_0x005a
            java.lang.String r12 = android.provider.DocumentsContract.getDocumentId(r12)
            java.lang.String r0 = "content://downloads/public_downloads"
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.Long r12 = java.lang.Long.valueOf(r12)
            long r2 = r12.longValue()
            android.net.Uri r12 = android.content.ContentUris.withAppendedId(r0, r2)
            goto L_0x0097
        L_0x005a:
            boolean r0 = isMediaDocument(r12)
            if (r0 == 0) goto L_0x0097
            java.lang.String r0 = android.provider.DocumentsContract.getDocumentId(r12)
            java.lang.String[] r0 = r0.split(r2)
            r2 = 0
            r4 = r0[r2]
            java.lang.String r5 = "image"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L_0x0076
            android.net.Uri r12 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            goto L_0x008b
        L_0x0076:
            java.lang.String r5 = "video"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L_0x0081
            android.net.Uri r12 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI
            goto L_0x008b
        L_0x0081:
            java.lang.String r5 = "audio"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L_0x008b
            android.net.Uri r12 = android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI
        L_0x008b:
            java.lang.String[] r4 = new java.lang.String[r3]
            r0 = r0[r3]
            r4[r2] = r0
            java.lang.String r0 = "_id=?"
            r6 = r12
            r8 = r0
            r9 = r4
            goto L_0x009a
        L_0x0097:
            r6 = r12
            r8 = r1
            r9 = r8
        L_0x009a:
            java.lang.String r12 = r6.getScheme()
            java.lang.String r0 = "content"
            boolean r12 = r0.equalsIgnoreCase(r12)
            if (r12 == 0) goto L_0x00cf
            boolean r12 = isGooglePhotosUri(r6)
            if (r12 == 0) goto L_0x00b1
            java.lang.String r11 = r6.getLastPathSegment()
            return r11
        L_0x00b1:
            java.lang.String r12 = "_data"
            java.lang.String[] r7 = new java.lang.String[]{r12}
            android.content.ContentResolver r5 = r11.getContentResolver()     // Catch: Exception -> 0x00e0
            r10 = 0
            android.database.Cursor r11 = r5.query(r6, r7, r8, r9, r10)     // Catch: Exception -> 0x00e0
            int r12 = r11.getColumnIndexOrThrow(r12)     // Catch: Exception -> 0x00e0
            boolean r0 = r11.moveToFirst()     // Catch: Exception -> 0x00e0
            if (r0 == 0) goto L_0x00e0
            java.lang.String r11 = r11.getString(r12)     // Catch: Exception -> 0x00e0
            return r11
        L_0x00cf:
            java.lang.String r11 = r6.getScheme()
            java.lang.String r12 = "file"
            boolean r11 = r12.equalsIgnoreCase(r11)
            if (r11 == 0) goto L_0x00e0
            java.lang.String r11 = r6.getPath()
            return r11
        L_0x00e0:
            return r1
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
        if (Build.VERSION.SDK_INT < 19) {
            return getRealPathFromURI_19(context, uri);
        }
        return getFilePath(context, uri);
    }

    public static long getFileSize(String str) {
        File file = new File(str);
        if (file.exists()) {
            try {
                return new FileInputStream(file).available();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0L;
    }

    public static void textToFile(String str) {
        try {
            String str2 = Environment.getExternalStorageDirectory() + "/App";
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(str2 + File.separator + "upload_question.txt");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            input2File(str, file2.getPath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void textToRequestFile(String str) {
        try {
            String str2 = Environment.getExternalStorageDirectory() + LOG_PATH;
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(str2 + File.separator + "request_error.txt");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            input2File(str, file2.getPath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getTempFile() {
        String str = Environment.getExternalStorageDirectory() + temp;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public static String getTempFile(String str) {
        try {
            String str2 = Environment.getExternalStorageDirectory() + temp;
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(str2 + File.separator + str);
            if (!file2.exists()) {
                file2.createNewFile();
            }
            return file2.getPath();
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean deleteTempFile() {
        return deleteFile(Environment.getExternalStorageDirectory() + temp);
    }

    public static boolean deleteFile(String str) {
        return deleteFile(new File(str));
    }

    public static boolean deleteFile(File file) {
        if (!file.exists()) {
            return false;
        }
        if (file.isFile()) {
            return file.delete();
        }
        for (File file2 : file.listFiles()) {
            deleteFile(file2);
        }
        return file.delete();
    }

    private static void input2File(final String str, final String str2) {
        try {
            if (((Boolean) Executors.newSingleThreadExecutor().submit(new Callable<Boolean>() { // from class: com.seven.movie.commonres.utils.FileUtil.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Boolean call() {
                    Throwable th;
                    IOException e;
                    BufferedWriter bufferedWriter;
                    BufferedWriter bufferedWriter2 = null;
                    try {
                        try {
                            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(str2, true), "GBK"));
                        } catch (IOException e2) {
                            e = e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        bufferedWriter.write(str);
                        try {
                            bufferedWriter.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                        return true;
                    } catch (IOException e4) {
                        e = e4;
                        bufferedWriter2 = bufferedWriter;
                        e.printStackTrace();
                        if (bufferedWriter2 != null) {
                            try {
                                bufferedWriter2.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        return false;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedWriter2 = bufferedWriter;
                        if (bufferedWriter2 != null) {
                            try {
                                bufferedWriter2.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
            }).get()).booleanValue()) {
                return;
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e2) {
            e2.printStackTrace();
        }
        Log.e("input2File", "write crash info to " + str2 + " failed!");
    }

    public static String getHlwUpLoadMovieCachePath() {
        try {
            File file = new File(Environment.getExternalStorageDirectory() + MOVIE_OR_PIC_PATH);
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getPath();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getCacheDir() {
        return Environment.getExternalStorageDirectory() + LOG_PATH;
    }

    public static String getHlwLogPathFile() {
        try {
            return (Environment.getExternalStorageDirectory() + LOG_PATH) + File.separator + TimesUtils.getHMSTime(System.currentTimeMillis(), "yyyy-MM-dd") + ".txt";
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean isLogPathExists() {
        return new File(getHlwLogPathFile()).exists();
    }

    public static Uri getMipmapUri(Context context, int i) {
        Resources resources = context.getResources();
        return Uri.parse("android.resource://" + resources.getResourcePackageName(i) + "/" + resources.getResourceTypeName(i) + "/" + resources.getResourceEntryName(i));
    }
}
