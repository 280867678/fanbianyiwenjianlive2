package com.umeng.analytics.process;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6560q;
import com.umeng.analytics.process.AbstractC6582a;
import com.umeng.analytics.process.DBFileTraversalUtil;
import com.umeng.common.C6613a;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class UMProcessDBHelper {
    private static UMProcessDBHelper mInstance;
    private Context mContext;
    private FileLockUtil mFileLock = new FileLockUtil();
    private InsertEventCallback ekvCallBack = new InsertEventCallback();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class InsertEventCallback implements FileLockCallback {
        private InsertEventCallback() {
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(File file, int i) {
            return false;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(String str) {
            return false;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(String str, Object obj) {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            if (str.startsWith(AbstractC6582a.f24694c)) {
                str = str.replaceFirst(AbstractC6582a.f24694c, "");
            }
            UMProcessDBHelper.this.insertEvents(str.replace(AbstractC6582a.f24695d, ""), (JSONArray) obj);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ProcessToMainCallback implements FileLockCallback {
        private ProcessToMainCallback() {
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(File file, int i) {
            return false;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(String str) {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            if (str.startsWith(AbstractC6582a.f24694c)) {
                str = str.replaceFirst(AbstractC6582a.f24694c, "");
            }
            UMProcessDBHelper.this.processToMain(str.replace(AbstractC6582a.f24695d, ""));
            return true;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(String str, Object obj) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.process.UMProcessDBHelper$a */
    /* loaded from: classes.dex */
    public class C6581a implements Serializable {

        /* renamed from: a */
        int f24683a;

        /* renamed from: b */
        String f24684b;

        /* renamed from: c */
        String f24685c;

        /* renamed from: d */
        String f24686d;

        /* renamed from: e */
        int f24687e;

        /* renamed from: f */
        String f24688f;

        /* renamed from: g */
        String f24689g;

        /* renamed from: h */
        String f24690h;

        private C6581a() {
        }
    }

    private UMProcessDBHelper() {
    }

    private UMProcessDBHelper(Context context) {
        C6613a.m28847a().mo23920a(context);
    }

    private List<C6581a> datasAdapter(String str, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                C6581a c6581a = new C6581a();
                c6581a.f24685c = jSONObject.optString("id");
                c6581a.f24689g = UMUtils.getAppVersionName(this.mContext);
                c6581a.f24690h = UMUtils.getAppVersionCode(this.mContext);
                c6581a.f24684b = jSONObject.optString("__i");
                c6581a.f24687e = jSONObject.optInt("__t");
                c6581a.f24688f = str;
                if (jSONObject.has("ds")) {
                    jSONObject.remove("ds");
                }
                jSONObject.put("ds", getDataSource());
                jSONObject.remove("__i");
                jSONObject.remove("__t");
                c6581a.f24686d = C6613a.m28847a().mo23919a(jSONObject.toString());
                jSONObject.remove("ds");
                arrayList.add(c6581a);
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    private boolean dbIsExists(String str) {
        try {
            return new File(C6584b.m28804b(this.mContext, str)).exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    private int getDataSource() {
        return 0;
    }

    public static UMProcessDBHelper getInstance(Context context) {
        if (mInstance == null) {
            synchronized (UMProcessDBHelper.class) {
                if (mInstance == null) {
                    mInstance = new UMProcessDBHelper(context);
                }
            }
        }
        UMProcessDBHelper uMProcessDBHelper = mInstance;
        uMProcessDBHelper.mContext = context;
        return uMProcessDBHelper;
    }

    private boolean insertEvents_(String str, List<C6581a> list) {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return true;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase mo23884a = C6585c.m28805a(this.mContext).mo23884a(str);
            try {
                try {
                    mo23884a.beginTransaction();
                    for (C6581a c6581a : list) {
                        try {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("__i", c6581a.f24684b);
                            contentValues.put("__e", c6581a.f24685c);
                            contentValues.put("__t", Integer.valueOf(c6581a.f24687e));
                            contentValues.put(AbstractC6582a.AbstractC6583a.f24705f, c6581a.f24688f);
                            contentValues.put("__av", c6581a.f24689g);
                            contentValues.put("__vc", c6581a.f24690h);
                            contentValues.put("__s", c6581a.f24686d);
                            mo23884a.insert(AbstractC6582a.AbstractC6583a.f24700a, null, contentValues);
                        } catch (Exception unused) {
                        }
                    }
                    mo23884a.setTransactionSuccessful();
                    try {
                        mo23884a.endTransaction();
                    } catch (Throwable unused2) {
                    }
                    C6585c.m28805a(this.mContext).mo23885b(str);
                    return true;
                } catch (Exception unused3) {
                    sQLiteDatabase = mo23884a;
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Throwable unused4) {
                        }
                    }
                    C6585c.m28805a(this.mContext).mo23885b(str);
                    return false;
                }
            } catch (Throwable th) {
                th = th;
                sQLiteDatabase = mo23884a;
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable unused5) {
                    }
                }
                C6585c.m28805a(this.mContext).mo23885b(str);
                throw th;
            }
        } catch (Exception unused6) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean processIsService(Context context) {
        return context.getPackageManager().getServiceInfo(new ComponentName(context, this.mContext.getClass()), 0) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processToMain(String str) {
        if (!dbIsExists(str)) {
            return;
        }
        List<C6581a> readEventByProcess = readEventByProcess(str);
        if (readEventByProcess.isEmpty() || !insertEvents_(AbstractC6582a.f24699h, readEventByProcess)) {
            return;
        }
        deleteEventDatas(str, null, readEventByProcess);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00aa, code lost:
        if (r2 != null) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2 A[Catch: Exception -> 0x00c5, TRY_LEAVE, TryCatch #6 {Exception -> 0x00c5, blocks: (B:37:0x00bd, B:31:0x00c2), top: B:36:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<C6581a> readEventByProcess(String str) {
        SQLiteDatabase sQLiteDatabase;
        Cursor cursor;
        Exception e;
        ArrayList arrayList = new ArrayList();
        Cursor cursor2 = null;
        try {
            try {
                sQLiteDatabase = C6585c.m28805a(this.mContext).mo23884a(str);
            } catch (Exception unused) {
            }
        } catch (Exception e2) {
            cursor = null;
            e = e2;
            sQLiteDatabase = null;
        } catch (Throwable th) {
            th = th;
            sQLiteDatabase = null;
        }
        try {
            sQLiteDatabase.beginTransaction();
            cursor = sQLiteDatabase.query(AbstractC6582a.AbstractC6583a.f24700a, null, null, null, null, null, null);
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    try {
                        try {
                            C6581a c6581a = new C6581a();
                            c6581a.f24683a = cursor.getInt(0);
                            c6581a.f24684b = cursor.getString(cursor.getColumnIndex("__i"));
                            c6581a.f24685c = cursor.getString(cursor.getColumnIndex("__e"));
                            c6581a.f24686d = cursor.getString(cursor.getColumnIndex("__s"));
                            c6581a.f24687e = cursor.getInt(cursor.getColumnIndex("__t"));
                            c6581a.f24688f = cursor.getString(cursor.getColumnIndex(AbstractC6582a.AbstractC6583a.f24705f));
                            c6581a.f24689g = cursor.getString(cursor.getColumnIndex("__av"));
                            c6581a.f24690h = cursor.getString(cursor.getColumnIndex("__vc"));
                            arrayList.add(c6581a);
                        } catch (Exception e3) {
                            e = e3;
                            e.printStackTrace();
                            if (cursor != null) {
                                cursor.close();
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            try {
                                cursor2.close();
                            } catch (Exception unused2) {
                                C6585c.m28805a(this.mContext).mo23885b(str);
                                throw th;
                            }
                        }
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.endTransaction();
                        }
                        C6585c.m28805a(this.mContext).mo23885b(str);
                        throw th;
                    }
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Exception e4) {
            cursor = null;
            e = e4;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
            }
            if (sQLiteDatabase != null) {
            }
            C6585c.m28805a(this.mContext).mo23885b(str);
            throw th;
        }
        sQLiteDatabase.endTransaction();
        C6585c.m28805a(this.mContext).mo23885b(str);
        return arrayList;
    }

    public void createDBByProcess(String str) {
        try {
            C6585c.m28805a(this.mContext).mo23884a(str);
            C6585c.m28805a(this.mContext).mo23885b(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteEventDatas(String str, String str2, List<C6581a> list) {
        SQLiteDatabase sQLiteDatabase;
        Throwable th;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SQLiteDatabase sQLiteDatabase2 = null;
        try {
            sQLiteDatabase = C6585c.m28805a(this.mContext).mo23884a(str);
        } catch (Exception unused) {
        } catch (Throwable th2) {
            sQLiteDatabase = null;
            th = th2;
        }
        try {
            sQLiteDatabase.beginTransaction();
            int size = list.size();
            if (size > 0) {
                for (int i = 0; i < size; i++) {
                    sQLiteDatabase.execSQL("delete from __et_p where rowid=" + list.get(i).f24683a);
                }
            } else {
                sQLiteDatabase.delete(AbstractC6582a.AbstractC6583a.f24700a, null, null);
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        } catch (Exception unused2) {
            sQLiteDatabase2 = sQLiteDatabase;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.endTransaction();
            }
            C6585c.m28805a(this.mContext).mo23885b(str);
        } catch (Throwable th3) {
            th = th3;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.endTransaction();
            }
            C6585c.m28805a(this.mContext).mo23885b(str);
            throw th;
        }
        C6585c.m28805a(this.mContext).mo23885b(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
        if (r1 == null) goto L10;
     */
    /* renamed from: deleteMainProcessEventDatasByIds */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m32907x8d8cad47(List<Integer> list) {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabase = C6585c.m28805a(this.mContext).mo23884a(AbstractC6582a.f24699h);
            sQLiteDatabase.beginTransaction();
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                sQLiteDatabase.delete(AbstractC6582a.AbstractC6583a.f24700a, "id=?", new String[]{String.valueOf(it.next())});
            }
            sQLiteDatabase.setTransactionSuccessful();
        } catch (Exception unused) {
        } catch (Throwable th) {
            if (sQLiteDatabase != null) {
                sQLiteDatabase.endTransaction();
            }
            C6585c.m28805a(this.mContext).mo23885b(AbstractC6582a.f24699h);
            throw th;
        }
        sQLiteDatabase.endTransaction();
        C6585c.m28805a(this.mContext).mo23885b(AbstractC6582a.f24699h);
    }

    public void insertEvents(String str, JSONArray jSONArray) {
        if (AnalyticsConstants.SUB_PROCESS_EVENT && !TextUtils.isEmpty(str)) {
            insertEvents_(str, datasAdapter(str, jSONArray));
        }
    }

    public void insertEventsInSubProcess(String str, JSONArray jSONArray) {
        if (AnalyticsConstants.SUB_PROCESS_EVENT && !TextUtils.isEmpty(str)) {
            File file = new File(C6584b.m28804b(this.mContext, str));
            if (file.exists()) {
                this.mFileLock.doFileOperateion(file, this.ekvCallBack, jSONArray);
            } else {
                insertEvents(str, jSONArray);
            }
        }
    }

    public void processDBToMain() {
        try {
            DBFileTraversalUtil.traverseDBFiles(C6584b.m28802a(this.mContext), new ProcessToMainCallback(), new DBFileTraversalUtil.AbstractC6578a() { // from class: com.umeng.analytics.process.UMProcessDBHelper.1
                @Override // com.umeng.analytics.process.DBFileTraversalUtil.AbstractC6578a
                /* renamed from: a */
                public void mo23872a() {
                    if (AnalyticsConstants.SUB_PROCESS_EVENT) {
                        UMWorkDispatch.sendEvent(UMProcessDBHelper.this.mContext, UMProcessDBDatasSender.UM_PROCESS_CONSTRUCTMESSAGE, UMProcessDBDatasSender.getInstance(UMProcessDBHelper.this.mContext), null);
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0187 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject readMainEvents(long j, List<Integer> list) {
        SQLiteDatabase sQLiteDatabase;
        Cursor cursor;
        JSONObject jSONObject = new JSONObject();
        Cursor cursor2 = null;
        cursor2 = null;
        cursor2 = null;
        SQLiteDatabase sQLiteDatabase2 = null;
        try {
            try {
                sQLiteDatabase = C6585c.m28805a(this.mContext).mo23884a(AbstractC6582a.f24699h);
            } catch (Throwable unused) {
                C6585c.m28805a(this.mContext).mo23885b(AbstractC6582a.f24699h);
                return jSONObject;
            }
            try {
                sQLiteDatabase.beginTransaction();
                cursor2 = sQLiteDatabase.query(AbstractC6582a.AbstractC6583a.f24700a, null, null, null, null, null, null);
                if (cursor2 != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    String str = "";
                    while (cursor2.moveToNext()) {
                        int i = cursor2.getInt(cursor2.getColumnIndex("id"));
                        int i2 = cursor2.getInt(cursor2.getColumnIndex("__t"));
                        String string = cursor2.getString(cursor2.getColumnIndex("__i"));
                        String string2 = cursor2.getString(cursor2.getColumnIndex("__s"));
                        String string3 = cursor2.getString(cursor2.getColumnIndex(AbstractC6582a.AbstractC6583a.f24705f));
                        String string4 = cursor2.getString(cursor2.getColumnIndex("__av"));
                        if (!TextUtils.isEmpty(string)) {
                            if (TextUtils.isEmpty(str)) {
                                str = string4;
                            }
                            if (!TextUtils.isEmpty(string2) && i2 == 2049) {
                                JSONObject jSONObject3 = new JSONObject(C6613a.m28847a().mo23921b(string2));
                                String optString = jSONObject3.optString("pn");
                                if (TextUtils.isEmpty(optString) || "unknown".equals(optString)) {
                                    jSONObject3.put("pn", this.mContext.getPackageName() + ":" + string3);
                                }
                                JSONArray optJSONArray = jSONObject2.has(string) ? jSONObject2.optJSONArray(string) : new JSONArray();
                                if (C6560q.m28715a(jSONObject3) + C6560q.m28714a(optJSONArray) <= j && str.equalsIgnoreCase(string4)) {
                                    list.add(Integer.valueOf(i));
                                    optJSONArray.put(jSONObject3);
                                    jSONObject2.put(string, optJSONArray);
                                }
                            }
                        }
                    }
                    if (jSONObject2.length() > 0) {
                        JSONArray jSONArray = new JSONArray();
                        Iterator<String> keys = jSONObject2.keys();
                        while (keys.hasNext()) {
                            JSONObject jSONObject4 = new JSONObject();
                            String next = keys.next();
                            jSONObject4.put(next, new JSONArray(jSONObject2.optString(next)));
                            if (jSONObject4.length() > 0) {
                                jSONArray.put(jSONObject4);
                            }
                        }
                        if (jSONArray.length() > 0) {
                            jSONObject.put("ekv", jSONArray);
                        }
                    }
                }
                sQLiteDatabase.setTransactionSuccessful();
                if (cursor2 != null) {
                    cursor2.close();
                }
                sQLiteDatabase.endTransaction();
            } catch (Exception unused2) {
                cursor = cursor2;
                sQLiteDatabase2 = sQLiteDatabase;
                try {
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 构建子进程事件数据异常，清除数据库数据。");
                    sQLiteDatabase2.execSQL("delete from __et_p");
                    sQLiteDatabase2.setTransactionSuccessful();
                    if (cursor != null) {
                        cursor.close();
                    }
                    sQLiteDatabase2.endTransaction();
                    C6585c.m28805a(this.mContext).mo23885b(AbstractC6582a.f24699h);
                    return jSONObject;
                } catch (Throwable th) {
                    th = th;
                    Cursor cursor3 = cursor;
                    sQLiteDatabase = sQLiteDatabase2;
                    cursor2 = cursor3;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Throwable unused3) {
                        }
                    }
                    C6585c.m28805a(this.mContext).mo23885b(AbstractC6582a.f24699h);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                if (cursor2 != null) {
                }
                if (sQLiteDatabase != null) {
                }
                C6585c.m28805a(this.mContext).mo23885b(AbstractC6582a.f24699h);
                throw th;
            }
        } catch (Exception unused4) {
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase = null;
        }
    }

    public JSONObject readVersionInfoFromColumId(Integer num) {
        SQLiteDatabase sQLiteDatabase;
        JSONObject jSONObject;
        Cursor cursor = null;
        r3 = null;
        JSONObject jSONObject2 = null;
        cursor = null;
        cursor = null;
        cursor = null;
        try {
            sQLiteDatabase = C6585c.m28805a(this.mContext).mo23884a(AbstractC6582a.f24699h);
            try {
                try {
                    sQLiteDatabase.beginTransaction();
                    Cursor query = sQLiteDatabase.query(AbstractC6582a.AbstractC6583a.f24700a, null, "rowid=?", new String[]{String.valueOf(num)}, null, null, null);
                    if (query != null) {
                        try {
                            try {
                                if (query.moveToNext()) {
                                    jSONObject = new JSONObject();
                                    try {
                                        String string = query.getString(query.getColumnIndex("__av"));
                                        String string2 = query.getString(query.getColumnIndex("__vc"));
                                        if (!TextUtils.isEmpty(string)) {
                                            jSONObject.put("__av", string);
                                        }
                                        if (!TextUtils.isEmpty(string2)) {
                                            jSONObject.put("__vc", string2);
                                        }
                                        jSONObject2 = jSONObject;
                                    } catch (Exception e) {
                                        e = e;
                                        cursor = query;
                                        e.printStackTrace();
                                        if (cursor != null) {
                                            try {
                                                cursor.close();
                                            } catch (Exception unused) {
                                                C6585c.m28805a(this.mContext).mo23885b(AbstractC6582a.f24699h);
                                                return jSONObject;
                                            }
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                        C6585c.m28805a(this.mContext).mo23885b(AbstractC6582a.f24699h);
                                        return jSONObject;
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                cursor = query;
                                if (cursor != null) {
                                    try {
                                        cursor.close();
                                    } catch (Exception unused2) {
                                        C6585c.m28805a(this.mContext).mo23885b(AbstractC6582a.f24699h);
                                        throw th;
                                    }
                                }
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.endTransaction();
                                }
                                C6585c.m28805a(this.mContext).mo23885b(AbstractC6582a.f24699h);
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            jSONObject = null;
                        }
                    }
                    if (query != null) {
                        try {
                            query.close();
                        } catch (Exception unused3) {
                        }
                    }
                    sQLiteDatabase.endTransaction();
                    C6585c.m28805a(this.mContext).mo23885b(AbstractC6582a.f24699h);
                    return jSONObject2;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
                jSONObject = null;
            }
        } catch (Exception e4) {
            e = e4;
            sQLiteDatabase = null;
            jSONObject = null;
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase = null;
        }
    }
}
