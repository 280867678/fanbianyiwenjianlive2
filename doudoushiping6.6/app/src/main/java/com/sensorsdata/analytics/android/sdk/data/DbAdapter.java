package com.sensorsdata.analytics.android.sdk.data;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.data.PersistentLoader;
import com.tencent.bugly.BuglyStrategy;
import java.io.File;

/* loaded from: classes4.dex */
public class DbAdapter {
    private static final String TAG = "SA.DbAdapter";
    private static DbAdapter instance;
    private ContentResolver contentResolver;
    private final Context mContext;
    private final File mDatabaseFile;
    private final DbParams mDbParams;
    private int mSessionTime = BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH;
    private long mAppEndTime = 0;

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
        } catch (Exception e) {
            SALog.printStackTrace(e);
            return 33554432L;
        }
    }

    private boolean belowMemThreshold() {
        if (!this.mDatabaseFile.exists()) {
            return false;
        }
        SALog.m33169i("本地数据库的当前大小：" + (this.mDatabaseFile.length() / 1024) + "kb");
        return this.mDatabaseFile.length() >= getMaxCacheSize(this.mContext);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00c9, code lost:
        if (r1 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00cc, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int addJSON(org.json.JSONObject r11) {
        /*
            r10 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "添加到数据库的事件："
            r0.append(r1)
            java.lang.String r1 = r11.toString()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.sensorsdata.analytics.android.sdk.SALog.m33169i(r0)
            r0 = -1
            r1 = 0
            boolean r2 = r10.belowMemThreshold()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            if (r2 == 0) goto L51
            java.lang.String r2 = "SA.DbAdapter"
            java.lang.String r3 = "There is not enough space left on the device to store events, so will delete 100 oldest events"
            com.sensorsdata.analytics.android.sdk.SALog.m33168i(r2, r3)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            java.lang.String r2 = "events"
            r3 = 100
            java.lang.String[] r2 = r10.generateDataString(r2, r3)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r3.<init>()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            java.lang.String r4 = "数据库满了，删除旧数据100条："
            r3.append(r4)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r3.append(r2)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            com.sensorsdata.analytics.android.sdk.SALog.m33169i(r3)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r3 = -2
            if (r2 != 0) goto L47
            return r3
        L47:
            r4 = 0
            r2 = r2[r4]     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            int r0 = r10.cleanupEvents(r2)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            if (r0 > 0) goto L51
            return r3
        L51:
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r2.<init>()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            java.lang.String r3 = "data"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r4.<init>()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            java.lang.String r5 = r11.toString()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r4.append(r5)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            java.lang.String r5 = "\t"
            r4.append(r5)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            int r11 = r11.hashCode()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r4.append(r11)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            java.lang.String r11 = r4.toString()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r2.put(r3, r11)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            java.lang.String r11 = "created_at"
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r2.put(r11, r3)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            android.content.ContentResolver r11 = r10.contentResolver     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            com.sensorsdata.analytics.android.sdk.data.DbParams r3 = r10.mDbParams     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            android.net.Uri r3 = r3.getEventUri()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r11.insert(r3, r2)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            android.content.ContentResolver r4 = r10.contentResolver     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            com.sensorsdata.analytics.android.sdk.data.DbParams r11 = r10.mDbParams     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            android.net.Uri r5 = r11.getEventUri()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r1 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            if (r1 == 0) goto Lbd
            int r0 = r1.getCount()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r11.<init>()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            java.lang.String r2 = "本地数据条数："
            r11.append(r2)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r11.append(r0)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            com.sensorsdata.analytics.android.sdk.SALog.m33169i(r11)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
        Lbd:
            if (r1 == 0) goto Lcc
        Lbf:
            r1.close()
            goto Lcc
        Lc3:
            r11 = move-exception
            goto Lcd
        Lc5:
            r11 = move-exception
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r11)     // Catch: java.lang.Throwable -> Lc3
            if (r1 == 0) goto Lcc
            goto Lbf
        Lcc:
            return r0
        Lcd:
            if (r1 == 0) goto Ld2
            r1.close()
        Ld2:
            goto Ld4
        Ld3:
            throw r11
        Ld4:
            goto Ld3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.data.DbAdapter.addJSON(org.json.JSONObject):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a5, code lost:
        if (r1 == null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a8, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int addJSON(java.util.List<org.json.JSONObject> r11) {
        /*
            r10 = this;
            r0 = -1
            r1 = 0
            boolean r2 = r10.belowMemThreshold()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            r3 = 0
            if (r2 == 0) goto L25
            java.lang.String r2 = "SA.DbAdapter"
            java.lang.String r4 = "There is not enough space left on the device to store events, so will delete 100 oldest events"
            com.sensorsdata.analytics.android.sdk.SALog.m33168i(r2, r4)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            java.lang.String r2 = "events"
            r4 = 100
            java.lang.String[] r2 = r10.generateDataString(r2, r4)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            r4 = -2
            if (r2 != 0) goto L1c
            return r4
        L1c:
            r2 = r2[r3]     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            int r0 = r10.cleanupEvents(r2)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            if (r0 > 0) goto L25
            return r4
        L25:
            int r2 = r11.size()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            android.content.ContentValues[] r2 = new android.content.ContentValues[r2]     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
        L2f:
            boolean r4 = r11.hasNext()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            if (r4 == 0) goto L78
            java.lang.Object r4 = r11.next()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            org.json.JSONObject r4 = (org.json.JSONObject) r4     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            android.content.ContentValues r5 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            r5.<init>()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            java.lang.String r6 = "data"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            r7.<init>()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            java.lang.String r8 = r4.toString()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            r7.append(r8)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            java.lang.String r8 = "\t"
            r7.append(r8)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            int r4 = r4.hashCode()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            r7.append(r4)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            java.lang.String r4 = r7.toString()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            r5.put(r6, r4)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            java.lang.String r4 = "created_at"
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            r5.put(r4, r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            int r4 = r3 + 1
            r2[r3] = r5     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            r3 = r4
            goto L2f
        L78:
            android.content.ContentResolver r11 = r10.contentResolver     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            com.sensorsdata.analytics.android.sdk.data.DbParams r3 = r10.mDbParams     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            android.net.Uri r3 = r3.getEventUri()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            r11.bulkInsert(r3, r2)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            android.content.ContentResolver r4 = r10.contentResolver     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            com.sensorsdata.analytics.android.sdk.data.DbParams r11 = r10.mDbParams     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            android.net.Uri r5 = r11.getEventUri()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r1 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            if (r1 == 0) goto L99
            int r0 = r1.getCount()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
        L99:
            if (r1 == 0) goto La8
        L9b:
            r1.close()
            goto La8
        L9f:
            r11 = move-exception
            goto La9
        La1:
            r11 = move-exception
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r11)     // Catch: java.lang.Throwable -> L9f
            if (r1 == 0) goto La8
            goto L9b
        La8:
            return r0
        La9:
            if (r1 == 0) goto Lae
            r1.close()
        Lae:
            goto Lb0
        Laf:
            throw r11
        Lb0:
            goto Laf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.data.DbAdapter.addJSON(java.util.List):int");
    }

    public void deleteAllEvents() {
        try {
            this.contentResolver.delete(this.mDbParams.getEventUri(), null, null);
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
        if (r0 == null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002b, code lost:
        if (r0 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002d, code lost:
        r0.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int cleanupEvents(java.lang.String r14) {
        /*
            r13 = this;
            r0 = 0
            r1 = -1
            android.content.ContentResolver r2 = r13.contentResolver     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            com.sensorsdata.analytics.android.sdk.data.DbParams r3 = r13.mDbParams     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            android.net.Uri r3 = r3.getEventUri()     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            java.lang.String r4 = "_id <= ?"
            r5 = 1
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            r6 = 0
            r5[r6] = r14     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            r2.delete(r3, r4, r5)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            android.content.ContentResolver r7 = r13.contentResolver     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            com.sensorsdata.analytics.android.sdk.data.DbParams r14 = r13.mDbParams     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            android.net.Uri r8 = r14.getEventUri()     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            android.database.Cursor r0 = r7.query(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            if (r0 == 0) goto L2b
            int r1 = r0.getCount()     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
        L2b:
            if (r0 == 0) goto L3a
        L2d:
            r0.close()     // Catch: java.lang.Exception -> L3a
            goto L3a
        L31:
            r14 = move-exception
            goto L3b
        L33:
            r14 = move-exception
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r14)     // Catch: java.lang.Throwable -> L31
            if (r0 == 0) goto L3a
            goto L2d
        L3a:
            return r1
        L3b:
            if (r0 == 0) goto L40
            r0.close()     // Catch: java.lang.Exception -> L40
        L40:
            goto L42
        L41:
            throw r14
        L42:
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.data.DbAdapter.cleanupEvents(java.lang.String):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005a, code lost:
        if (r11 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
        if (r11 == null) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int cleanupEvents(java.util.List<java.lang.String> r11) {
        /*
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r11 = r11.iterator()
        L9:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L33
            java.lang.Object r1 = r11.next()
            java.lang.String r1 = (java.lang.String) r1
            com.sensorsdata.analytics.android.sdk.data.DbParams r2 = r10.mDbParams
            android.net.Uri r2 = r2.getEventUri()
            android.content.ContentProviderOperation$Builder r2 = android.content.ContentProviderOperation.newDelete(r2)
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]
            r4 = 0
            r3[r4] = r1
            java.lang.String r1 = "_id = ?"
            android.content.ContentProviderOperation$Builder r1 = r2.withSelection(r1, r3)
            android.content.ContentProviderOperation r1 = r1.build()
            r0.add(r1)
            goto L9
        L33:
            r11 = 0
            r1 = -1
            android.content.ContentResolver r2 = r10.contentResolver     // Catch: java.lang.Throwable -> L60 android.os.RemoteException -> L62 android.content.OperationApplicationException -> L69
            java.lang.String r3 = com.sensorsdata.analytics.android.sdk.data.SensorsDataContentProvider.authority     // Catch: java.lang.Throwable -> L60 android.os.RemoteException -> L62 android.content.OperationApplicationException -> L69
            r2.applyBatch(r3, r0)     // Catch: java.lang.Throwable -> L60 android.os.RemoteException -> L62 android.content.OperationApplicationException -> L69
            android.content.ContentResolver r4 = r10.contentResolver     // Catch: java.lang.Throwable -> L60 android.os.RemoteException -> L62 android.content.OperationApplicationException -> L69
            com.sensorsdata.analytics.android.sdk.data.DbParams r0 = r10.mDbParams     // Catch: java.lang.Throwable -> L60 android.os.RemoteException -> L62 android.content.OperationApplicationException -> L69
            android.net.Uri r5 = r0.getEventUri()     // Catch: java.lang.Throwable -> L60 android.os.RemoteException -> L62 android.content.OperationApplicationException -> L69
            r6 = r11
            java.lang.String[] r6 = (java.lang.String[]) r6     // Catch: java.lang.Throwable -> L60 android.os.RemoteException -> L62 android.content.OperationApplicationException -> L69
            r7 = r11
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L60 android.os.RemoteException -> L62 android.content.OperationApplicationException -> L69
            r8 = r11
            java.lang.String[] r8 = (java.lang.String[]) r8     // Catch: java.lang.Throwable -> L60 android.os.RemoteException -> L62 android.content.OperationApplicationException -> L69
            r9 = r11
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L60 android.os.RemoteException -> L62 android.content.OperationApplicationException -> L69
            android.database.Cursor r11 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L60 android.os.RemoteException -> L62 android.content.OperationApplicationException -> L69
            if (r11 == 0) goto L5a
            int r1 = r11.getCount()     // Catch: java.lang.Throwable -> L60 android.os.RemoteException -> L62 android.content.OperationApplicationException -> L69
        L5a:
            if (r11 == 0) goto L70
        L5c:
            r11.close()     // Catch: java.lang.Exception -> L70
            goto L70
        L60:
            r0 = move-exception
            goto L87
        L62:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L60
            if (r11 == 0) goto L70
            goto L5c
        L69:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L60
            if (r11 == 0) goto L70
            goto L5c
        L70:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r0 = "数据库剩余："
            r11.append(r0)
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            java.lang.String r0 = "meme"
            android.util.Log.i(r0, r11)
            return r1
        L87:
            if (r11 == 0) goto L8c
            r11.close()     // Catch: java.lang.Exception -> L8c
        L8c:
            goto L8e
        L8d:
            throw r0
        L8e:
            goto L8d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.data.DbAdapter.cleanupEvents(java.util.List):int");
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
        SALog.m33171d(TAG, "getAppStartTime:" + j);
        return j;
    }

    public void commitAppEndTime(long j) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(PersistentLoader.PersistentName.APP_PAUSED_TIME, Long.valueOf(j));
            this.contentResolver.insert(this.mDbParams.getAppPausedUri(), contentValues);
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
        this.mAppEndTime = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
        if (r0 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
        if (r0 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
        r0.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long getAppEndTime() {
        /*
            r7 = this;
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r7.mAppEndTime
            long r0 = r0 - r2
            int r2 = r7.mSessionTime
            long r2 = (long) r2
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L4a
            r0 = 0
            android.content.ContentResolver r1 = r7.contentResolver     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            com.sensorsdata.analytics.android.sdk.data.DbParams r2 = r7.mDbParams     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            android.net.Uri r2 = r2.getAppPausedUri()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r0 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            if (r0 == 0) goto L35
            int r1 = r0.getCount()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            if (r1 <= 0) goto L35
        L27:
            boolean r1 = r0.moveToNext()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            if (r1 == 0) goto L35
            r1 = 0
            long r1 = r0.getLong(r1)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r7.mAppEndTime = r1     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            goto L27
        L35:
            if (r0 == 0) goto L4a
            goto L40
        L38:
            r1 = move-exception
            goto L44
        L3a:
            r1 = move-exception
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r1)     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L4a
        L40:
            r0.close()
            goto L4a
        L44:
            if (r0 == 0) goto L49
            r0.close()
        L49:
            throw r1
        L4a:
            long r0 = r7.mAppEndTime
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.data.DbAdapter.getAppEndTime():long");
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
        SALog.m33171d(TAG, "getLoginId:" + str);
        return str;
    }

    public void commitSessionIntervalTime(int i) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(PersistentLoader.PersistentName.APP_SESSION_TIME, Integer.valueOf(i));
            this.contentResolver.insert(this.mDbParams.getSessionTimeUri(), contentValues);
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
        if (r0 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
        if (r0 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
        com.sensorsdata.analytics.android.sdk.SALog.m33171d(com.sensorsdata.analytics.android.sdk.data.DbAdapter.TAG, "getSessionIntervalTime:" + r7.mSessionTime);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
        return r7.mSessionTime;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getSessionIntervalTime() {
        /*
            r7 = this;
            r0 = 0
            android.content.ContentResolver r1 = r7.contentResolver     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            com.sensorsdata.analytics.android.sdk.data.DbParams r2 = r7.mDbParams     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            android.net.Uri r2 = r2.getSessionTimeUri()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r0 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            if (r0 == 0) goto L27
            int r1 = r0.getCount()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            if (r1 <= 0) goto L27
        L19:
            boolean r1 = r0.moveToNext()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            if (r1 == 0) goto L27
            r1 = 0
            int r1 = r0.getInt(r1)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            r7.mSessionTime = r1     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            goto L19
        L27:
            if (r0 == 0) goto L35
            goto L32
        L2a:
            r1 = move-exception
            goto L50
        L2c:
            r1 = move-exception
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r1)     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L35
        L32:
            r0.close()
        L35:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "getSessionIntervalTime:"
            r0.append(r1)
            int r1 = r7.mSessionTime
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "SA.DbAdapter"
            com.sensorsdata.analytics.android.sdk.SALog.m33171d(r1, r0)
            int r0 = r7.mSessionTime
            return r0
        L50:
            if (r0 == 0) goto L55
            r0.close()
        L55:
            goto L57
        L56:
            throw r1
        L57:
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.data.DbAdapter.getSessionIntervalTime():int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ea  */
    /* JADX WARN: Type inference failed for: r14v0, types: [int] */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String[] generateDataString(java.lang.String r13, int r14) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.data.DbAdapter.generateDataString(java.lang.String, int):java.lang.String[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c5 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.sensorsdata.analytics.android.sdk.DataEntity generateDataEntity(int r11) {
        /*
            r10 = this;
            java.lang.String r0 = "\t"
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            android.content.ContentResolver r3 = r10.contentResolver     // Catch: java.lang.Throwable -> Lae android.database.sqlite.SQLiteException -> Lb6
            com.sensorsdata.analytics.android.sdk.data.DbParams r4 = r10.mDbParams     // Catch: java.lang.Throwable -> Lae android.database.sqlite.SQLiteException -> Lb6
            android.net.Uri r4 = r4.getEventUri()     // Catch: java.lang.Throwable -> Lae android.database.sqlite.SQLiteException -> Lb6
            r5 = 0
            r6 = 0
            r7 = 0
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lae android.database.sqlite.SQLiteException -> Lb6
            r8.<init>()     // Catch: java.lang.Throwable -> Lae android.database.sqlite.SQLiteException -> Lb6
            java.lang.String r9 = "created_at ASC LIMIT "
            r8.append(r9)     // Catch: java.lang.Throwable -> Lae android.database.sqlite.SQLiteException -> Lb6
            r8.append(r11)     // Catch: java.lang.Throwable -> Lae android.database.sqlite.SQLiteException -> Lb6
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> Lae android.database.sqlite.SQLiteException -> Lb6
            android.database.Cursor r11 = r3.query(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lae android.database.sqlite.SQLiteException -> Lb6
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            r3.<init>()     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            java.lang.String r4 = "取出的数据个数："
            r3.append(r4)     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            int r4 = r11.getCount()     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            r3.append(r4)     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            com.sensorsdata.analytics.android.sdk.SALog.m33169i(r3)     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            if (r11 == 0) goto La3
            r3 = r2
        L43:
            boolean r4 = r11.moveToNext()     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            if (r4 == 0) goto La4
            boolean r4 = r11.isLast()     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            if (r4 == 0) goto L59
            java.lang.String r3 = "_id"
            int r3 = r11.getColumnIndex(r3)     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            java.lang.String r3 = r11.getString(r3)     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
        L59:
            java.lang.String r4 = "data"
            int r4 = r11.getColumnIndex(r4)     // Catch: java.lang.Exception -> L9e java.lang.Throwable -> Laa
            java.lang.String r4 = r11.getString(r4)     // Catch: java.lang.Exception -> L9e java.lang.Throwable -> Laa
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L9e java.lang.Throwable -> Laa
            if (r5 != 0) goto L43
            int r5 = r4.lastIndexOf(r0)     // Catch: java.lang.Exception -> L9e java.lang.Throwable -> Laa
            r6 = -1
            if (r5 <= r6) goto L9a
            java.lang.String r6 = r4.substring(r5)     // Catch: java.lang.Exception -> L9e java.lang.Throwable -> Laa
            java.lang.String r7 = ""
            java.lang.String r6 = r6.replaceFirst(r0, r7)     // Catch: java.lang.Exception -> L9e java.lang.Throwable -> Laa
            r7 = 0
            java.lang.String r4 = r4.substring(r7, r5)     // Catch: java.lang.Exception -> L9e java.lang.Throwable -> Laa
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L9e java.lang.Throwable -> Laa
            if (r5 != 0) goto L43
            boolean r5 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Exception -> L9e java.lang.Throwable -> Laa
            if (r5 != 0) goto L43
            int r5 = r4.hashCode()     // Catch: java.lang.Exception -> L9e java.lang.Throwable -> Laa
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.lang.Exception -> L9e java.lang.Throwable -> Laa
            boolean r5 = r6.equals(r5)     // Catch: java.lang.Exception -> L9e java.lang.Throwable -> Laa
            if (r5 != 0) goto L9a
            goto L43
        L9a:
            r1.add(r4)     // Catch: java.lang.Exception -> L9e java.lang.Throwable -> Laa
            goto L43
        L9e:
            r4 = move-exception
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r4)     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            goto L43
        La3:
            r3 = r2
        La4:
            if (r11 == 0) goto Lbd
            r11.close()
            goto Lbd
        Laa:
            r0 = move-exception
            goto Lb0
        Lac:
            goto Lb7
        Lae:
            r0 = move-exception
            r11 = r2
        Lb0:
            if (r11 == 0) goto Lb5
            r11.close()
        Lb5:
            throw r0
        Lb6:
            r11 = r2
        Lb7:
            if (r11 == 0) goto Lbc
            r11.close()
        Lbc:
            r3 = r2
        Lbd:
            if (r3 == 0) goto Lc5
            com.sensorsdata.analytics.android.sdk.DataEntity r11 = new com.sensorsdata.analytics.android.sdk.DataEntity
            r11.<init>(r3, r1)
            return r11
        Lc5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.data.DbAdapter.generateDataEntity(int):com.sensorsdata.analytics.android.sdk.DataEntity");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
        if (r3 != null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
        if (r3 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0090, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<org.json.JSONObject> generateDataEntity() {
        /*
            r9 = this;
            java.lang.String r0 = "\t"
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            android.content.ContentResolver r3 = r9.contentResolver     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteException -> L8a
            com.sensorsdata.analytics.android.sdk.data.DbParams r4 = r9.mDbParams     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteException -> L8a
            android.net.Uri r4 = r4.getEventUri()     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteException -> L8a
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r3 = r3.query(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteException -> L8a
            if (r3 == 0) goto L7f
        L1a:
            boolean r4 = r3.moveToNext()     // Catch: java.lang.Throwable -> L7b android.database.sqlite.SQLiteException -> L7d
            if (r4 == 0) goto L7f
            java.lang.String r4 = "data"
            int r4 = r3.getColumnIndex(r4)     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            java.lang.String r4 = r3.getString(r4)     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            java.lang.String r5 = "_id"
            int r5 = r3.getColumnIndex(r5)     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            java.lang.String r5 = r3.getString(r5)     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            boolean r6 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            if (r6 != 0) goto L1a
            int r6 = r4.lastIndexOf(r0)     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            r7 = -1
            if (r6 <= r7) goto L76
            java.lang.String r7 = r4.substring(r6)     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            java.lang.String r8 = ""
            java.lang.String r7 = r7.replaceFirst(r0, r8)     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            r8 = 0
            java.lang.String r4 = r4.substring(r8, r6)     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            boolean r6 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            if (r6 != 0) goto L1a
            boolean r6 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            if (r6 != 0) goto L1a
            int r6 = r4.hashCode()     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            boolean r6 = r7.equals(r6)     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            if (r6 != 0) goto L6b
            goto L1a
        L6b:
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            r6.<init>(r4)     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            java.lang.String r4 = "DB_ID_KEY"
            r6.put(r4, r5)     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            goto L77
        L76:
            r6 = r2
        L77:
            r1.add(r6)     // Catch: java.lang.Exception -> L1a java.lang.Throwable -> L7b
            goto L1a
        L7b:
            r0 = move-exception
            goto L84
        L7d:
            goto L8b
        L7f:
            if (r3 == 0) goto L90
            goto L8d
        L82:
            r0 = move-exception
            r3 = r2
        L84:
            if (r3 == 0) goto L89
            r3.close()
        L89:
            throw r0
        L8a:
            r3 = r2
        L8b:
            if (r3 == 0) goto L90
        L8d:
            r3.close()
        L90:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.data.DbAdapter.generateDataEntity():java.util.List");
    }
}
