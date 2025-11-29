package com.slzhibo.library.analytics.data;

import android.content.ContentProviderOperation;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.OperationApplicationException;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import com.slzhibo.library.analytics.AopConstants;
import com.slzhibo.library.analytics.DataEntity;
import com.slzhibo.library.analytics.SensorsDataAPI;
import com.slzhibo.library.analytics.data.PersistentLoader;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

public class DbAdapter {
    private static final String TAG = "SA.DbAdapter";
    private static DbAdapter instance;
    private ContentResolver contentResolver;
    private long mAppEndTime = 0;
    private final Context mContext;
    private final File mDatabaseFile;
    private final DbParams mDbParams;
    private int mSessionTime = HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT;

    private DbAdapter(Context context, String str) {
        this.mContext = context.getApplicationContext();
        this.contentResolver = this.mContext.getContentResolver();
        this.mDatabaseFile = context.getDatabasePath("sensorsdata");
        this.mDbParams = DbParams.getInstance(str);
    }

    public static DbAdapter getInstance(Context context, String str) {
        if (instance == null) {
            instance = new DbAdapter(context, str);
        }
        return instance;
    }

    public static DbAdapter getInstance() {
        DbAdapter dbAdapter = instance;
        if (dbAdapter != null) {
            return dbAdapter;
        }
        throw new IllegalStateException("The static method getInstance(Context context, String packageName) should be called before calling getInstance()");
    }

    private long getMaxCacheSize(Context context) {
        try {
            return SensorsDataAPI.sharedInstance(context).getMaxCacheSize();
        } catch (Exception unused) {
            return 33554432;
        }
    }

    private boolean belowMemThreshold() {
        if (!this.mDatabaseFile.exists() || this.mDatabaseFile.length() < getMaxCacheSize(this.mContext)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0076, code lost:
        if (r1 != null) goto L_0x0078;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0078, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0084, code lost:
        if (0 == 0) goto L_0x0087;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0087, code lost:
        return r0;
     */
    public int addJSON(JSONObject jSONObject) {
        String[] generateDataString;
        int i = -1;
        Cursor cursor = null;
        try {
            if (belowMemThreshold() && ((generateDataString = generateDataString("events", 100)) == null || (i = cleanupEvents(generateDataString[0])) <= 0)) {
                return -2;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("data", jSONObject.toString() + "\t" + jSONObject.toString().hashCode());
            contentValues.put("created_at", Long.valueOf(System.currentTimeMillis()));
            this.contentResolver.insert(this.mDbParams.getEventUri(), contentValues);
            cursor = this.contentResolver.query(this.mDbParams.getEventUri(), null, null, null, null);
            if (cursor != null) {
                i = cursor.getCount();
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0092, code lost:
        if (r1 != null) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0094, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00a0, code lost:
        if (0 == 0) goto L_0x00a3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00a3, code lost:
        return r0;
     */
    public int addJSON(List<JSONObject> list) {
        String[] generateDataString;
        int i = -1;
        Cursor cursor = null;
        try {
            int i2 = 0;
            if (belowMemThreshold() && ((generateDataString = generateDataString("events", 100)) == null || (i = cleanupEvents(generateDataString[0])) <= 0)) {
                return -2;
            }
            ContentValues[] contentValuesArr = new ContentValues[list.size()];
            for (JSONObject jSONObject : list) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("data", jSONObject.toString() + "\t" + jSONObject.toString().hashCode());
                contentValues.put("created_at", Long.valueOf(System.currentTimeMillis()));
                contentValuesArr[i2] = contentValues;
                i2++;
            }
            this.contentResolver.bulkInsert(this.mDbParams.getEventUri(), contentValuesArr);
            cursor = this.contentResolver.query(this.mDbParams.getEventUri(), null, null, null, null);
            if (cursor != null) {
                i = cursor.getCount();
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public void deleteAllEvents() {
        try {
            this.contentResolver.delete(this.mDbParams.getEventUri(), null, null);
        } catch (Exception unused) {
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0038, code lost:
        if (0 == 0) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002b, code lost:
        if (r0 != null) goto L_0x002d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
        r0.close();
     */
    public int cleanupEvents(String str) {
        Cursor cursor = null;
        int i = -1;
        try {
            this.contentResolver.delete(this.mDbParams.getEventUri(), "_id <= ?", new String[]{str});
            cursor = this.contentResolver.query(this.mDbParams.getEventUri(), null, null, null, null);
            if (cursor != null) {
                i = cursor.getCount();
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    cursor.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
        return i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0065, code lost:
        if (0 == 0) goto L_0x0068;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0052, code lost:
        if (r11 != null) goto L_0x0054;
     */
    public int cleanupEvents(List<String> list) {
        ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(ContentProviderOperation.newDelete(this.mDbParams.getEventUri()).withSelection("_id = ?", new String[]{it2.next()}).build());
        }
        Cursor cursor = null;
        int i = -1;
        try {
            this.contentResolver.applyBatch(SensorsDataContentProvider.authority, arrayList);
            cursor = this.contentResolver.query(this.mDbParams.getEventUri(), null, null, null, null);
            if (cursor != null) {
                i = cursor.getCount();
            }
        } catch (OperationApplicationException e) {
            e.printStackTrace();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            if (0 != 0) {
                try {
                    cursor.close();
                } catch (Exception unused) {
                }
            }
            Log.i("meme", "数据库剩余：" + i);
            return i;
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    cursor.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    public void commitActivityCount(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("activity_started_count", Integer.valueOf(i));
        this.contentResolver.insert(this.mDbParams.getActivityStartCountUri(), contentValues);
    }

    public int getActivityCount() {
        Cursor query = this.contentResolver.query(this.mDbParams.getActivityStartCountUri(), null, null, null, null);
        int i = 0;
        if (query != null && query.getCount() > 0) {
            int i2 = 0;
            while (query.moveToNext()) {
                i2 = query.getInt(0);
            }
            i = i2;
        }
        if (query != null) {
            query.close();
        }
        return i;
    }

    public void commitAppStartTime(long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(PersistentLoader.PersistentName.APP_START_TIME, Long.valueOf(j));
        this.contentResolver.insert(this.mDbParams.getAppStartTimeUri(), contentValues);
    }

    public long getAppStartTime() {
        Cursor query = this.contentResolver.query(this.mDbParams.getAppStartTimeUri(), null, null, null, null);
        long j = 0;
        if (query != null && query.getCount() > 0) {
            while (query.moveToNext()) {
                j = query.getLong(0);
            }
        }
        if (query != null) {
            query.close();
        }
        return j;
    }

    public void commitAppEndTime(long j) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(PersistentLoader.PersistentName.APP_PAUSED_TIME, Long.valueOf(j));
            this.contentResolver.insert(this.mDbParams.getAppPausedUri(), contentValues);
        } catch (Exception unused) {
        }
        this.mAppEndTime = j;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0035, code lost:
        if (r0 != null) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0040, code lost:
        if (0 == 0) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0042, code lost:
        r0.close();
     */
    public long getAppEndTime() {
        if (System.currentTimeMillis() - this.mAppEndTime > ((long) this.mSessionTime)) {
            Cursor cursor = null;
            try {
                cursor = this.contentResolver.query(this.mDbParams.getAppPausedUri(), null, null, null, null);
                if (cursor != null && cursor.getCount() > 0) {
                    while (cursor.moveToNext()) {
                        this.mAppEndTime = cursor.getLong(0);
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }
        return this.mAppEndTime;
    }

    public void commitAppEndData(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(PersistentLoader.PersistentName.APP_END_DATA, str);
        this.contentResolver.insert(this.mDbParams.getAppEndDataUri(), contentValues);
    }

    public String getAppEndData() {
        Cursor query = this.contentResolver.query(this.mDbParams.getAppEndDataUri(), null, null, null, null);
        String str = "";
        if (query != null && query.getCount() > 0) {
            while (query.moveToNext()) {
                str = query.getString(0);
            }
        }
        if (query != null) {
            query.close();
        }
        return str;
    }

    public void commitLoginId(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(PersistentLoader.PersistentName.LOGIN_ID, str);
        this.contentResolver.insert(this.mDbParams.getLoginIdUri(), contentValues);
    }

    public String getLoginId() {
        Cursor query = this.contentResolver.query(this.mDbParams.getLoginIdUri(), null, null, null, null);
        String str = "";
        if (query != null && query.getCount() > 0) {
            while (query.moveToNext()) {
                str = query.getString(0);
            }
        }
        if (query != null) {
            query.close();
        }
        return str;
    }

    public void commitSessionIntervalTime(int i) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(PersistentLoader.PersistentName.APP_SESSION_TIME, Integer.valueOf(i));
            this.contentResolver.insert(this.mDbParams.getSessionTimeUri(), contentValues);
        } catch (Exception unused) {
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0032, code lost:
        if (0 == 0) goto L_0x0037;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0034, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0039, code lost:
        return r7.mSessionTime;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0027, code lost:
        if (r0 != null) goto L_0x0034;
     */
    public int getSessionIntervalTime() {
        Cursor cursor = null;
        try {
            cursor = this.contentResolver.query(this.mDbParams.getSessionTimeUri(), null, null, null, null);
            if (cursor != null && cursor.getCount() > 0) {
                while (cursor.moveToNext()) {
                    this.mSessionTime = cursor.getInt(0);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00cc A[RETURN] */
    public String[] generateDataString(String str, int i) {
        String str2;
        String str3;
        Cursor cursor;
        Throwable th;
        try {
            cursor = this.contentResolver.query(this.mDbParams.getEventUri(), null, null, null, "created_at ASC LIMIT " + i);
            if (cursor != null) {
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append("[");
                    String str4 = ",";
                    str3 = null;
                    while (cursor.moveToNext()) {
                        if (cursor.isLast()) {
                            str4 = "]";
                            str3 = cursor.getString(cursor.getColumnIndex(TransferTable.COLUMN_ID));
                        }
                        try {
                            String string = cursor.getString(cursor.getColumnIndex("data"));
                            if (!TextUtils.isEmpty(string)) {
                                int lastIndexOf = string.lastIndexOf("\t");
                                if (lastIndexOf > -1) {
                                    String replaceFirst = string.substring(lastIndexOf).replaceFirst("\t", "");
                                    string = string.substring(0, lastIndexOf);
                                    if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(replaceFirst)) {
                                        if (!replaceFirst.equals(String.valueOf(string.hashCode()))) {
                                        }
                                    }
                                }
                                sb.append((CharSequence) string, 0, string.length() - 1);
                                sb.append("}");
                                sb.append(str4);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    str2 = sb.toString();
                } catch (SQLiteException unused2) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    str2 = null;
                    str3 = null;
                    if (str3 == null) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } else {
                str2 = null;
                str3 = null;
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (SQLiteException unused3) {
            cursor = null;
            if (cursor != null) {
            }
            str2 = null;
            str3 = null;
            if (str3 == null) {
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
            if (cursor != null) {
            }
            throw th;
        }
        if (str3 == null) {
            return null;
        }
        return new String[]{str3, str2};
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(9:8|(1:10)|11|12|13|(1:46)(4:15|(2:17|(2:21|(2:23|49)))|24|50)|44|6|5) */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0086, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0095, code lost:
        r11.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x009c, code lost:
        r11.close();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x002b */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00a8 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0031 A[Catch:{ SQLiteException -> 0x0088, all -> 0x0086 }] */
    public DataEntity generateDataEntity(int i) {
        String str;
        Cursor cursor;
        ArrayList arrayList = new ArrayList();
        try {
            cursor = this.contentResolver.query(this.mDbParams.getEventUri(), null, null, null, "created_at ASC LIMIT " + i);
            if (cursor != null) {
                str = null;
                while (cursor.moveToNext()) {
                    if (cursor.isLast()) {
                        str = cursor.getString(cursor.getColumnIndex(TransferTable.COLUMN_ID));
                    }
                    String string = cursor.getString(cursor.getColumnIndex("data"));
                    if (!TextUtils.isEmpty(string)) {
                        int lastIndexOf = string.lastIndexOf("\t");
                        if (lastIndexOf > -1) {
                            String replaceFirst = string.substring(lastIndexOf).replaceFirst("\t", "");
                            string = string.substring(0, lastIndexOf);
                            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(replaceFirst)) {
                                if (!replaceFirst.equals(String.valueOf(string.hashCode()))) {
                                }
                            }
                        }
                        arrayList.add(string);
                    }
                }
            } else {
                str = null;
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (SQLiteException unused) {
            cursor = null;
            if (cursor != null) {
            }
            str = null;
            if (str != null) {
            }
        } catch (Throwable th) {
            Throwable th2 = th;
            cursor = null;
            if (cursor != null) {
            }
            throw th2;
        }
        if (str != null) {
            return new DataEntity(str, arrayList);
        }
        return null;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:7|8|9|(1:38)(4:11|(2:13|(2:17|(2:19|41)(1:20)))(1:21)|22|42)|36|5|4) */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007b, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x007f, code lost:
        if (r3 != null) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0086, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x008b, code lost:
        if (r3 != null) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x008d, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0090, code lost:
        return r1;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:4:0x001a */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:4:0x001a A[LOOP:0: B:4:0x001a->B:36:0x001a, LOOP_START, SYNTHETIC, Splitter:B:4:0x001a] */
    public List<JSONObject> generateDataEntity() {
        Cursor cursor;
        JSONObject jSONObject;
        ArrayList arrayList = new ArrayList();
        try {
            cursor = this.contentResolver.query(this.mDbParams.getEventUri(), null, null, null, null);
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    String string = cursor.getString(cursor.getColumnIndex("data"));
                    String string2 = cursor.getString(cursor.getColumnIndex(TransferTable.COLUMN_ID));
                    if (!TextUtils.isEmpty(string)) {
                        int lastIndexOf = string.lastIndexOf("\t");
                        if (lastIndexOf > -1) {
                            String replaceFirst = string.substring(lastIndexOf).replaceFirst("\t", "");
                            String substring = string.substring(0, lastIndexOf);
                            if (!TextUtils.isEmpty(substring) && !TextUtils.isEmpty(replaceFirst)) {
                                if (replaceFirst.equals(String.valueOf(substring.hashCode()))) {
                                    jSONObject = new JSONObject(substring);
                                    jSONObject.put(AopConstants.DB_ID_KEY, string2);
                                }
                            }
                        } else {
                            jSONObject = null;
                        }
                        arrayList.add(jSONObject);
                    }
                }
            }
        } catch (SQLiteException unused) {
            cursor = null;
        } catch (Throwable th) {
            Throwable th2 = th;
            cursor = null;
            if (cursor != null) {
            }
            throw th2;
        }
    }
}
