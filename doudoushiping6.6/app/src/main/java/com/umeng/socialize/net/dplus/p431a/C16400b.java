package com.umeng.socialize.net.dplus.p431a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.alipay.sdk.util.C2794j;
import com.umeng.socialize.utils.C16502a;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.dplus.a.b */
/* loaded from: classes5.dex */
public class C16400b {

    /* renamed from: a */
    private static C16400b f51350a;

    /* renamed from: b */
    private static C16401c f51351b;

    /* renamed from: a */
    public static synchronized C16400b m22945a(Context context) {
        C16400b bVar;
        synchronized (C16400b.class) {
            if (f51350a == null) {
                f51350a = new C16400b();
            }
            bVar = f51350a;
        }
        return bVar;
    }

    private C16400b() {
        f51351b = new C16401c(C16502a.m22599a());
    }

    /* renamed from: a */
    public synchronized void m22941a(JSONObject jSONObject) {
        if (jSONObject != null) {
            SQLiteDatabase writableDatabase = f51351b.getWritableDatabase();
            writableDatabase.beginTransaction();
            ContentValues contentValues = new ContentValues();
            contentValues.put(C16399a.f51349l, jSONObject.toString());
            writableDatabase.insert("s_e", null, contentValues);
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
        }
    }

    /* renamed from: b */
    public synchronized void m22940b(JSONObject jSONObject) {
        if (jSONObject != null) {
            SQLiteDatabase writableDatabase = f51351b.getWritableDatabase();
            writableDatabase.beginTransaction();
            ContentValues contentValues = new ContentValues();
            contentValues.put(C16399a.f51349l, jSONObject.toString());
            writableDatabase.insert("auth", null, contentValues);
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
        }
    }

    /* renamed from: c */
    public synchronized void m22939c(JSONObject jSONObject) {
        if (jSONObject != null) {
            SQLiteDatabase writableDatabase = f51351b.getWritableDatabase();
            writableDatabase.beginTransaction();
            ContentValues contentValues = new ContentValues();
            contentValues.put(C16399a.f51349l, jSONObject.toString());
            writableDatabase.insert("userinfo", null, contentValues);
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
        }
    }

    /* renamed from: d */
    public synchronized void m22938d(JSONObject jSONObject) {
        if (jSONObject != null) {
            SQLiteDatabase writableDatabase = f51351b.getWritableDatabase();
            writableDatabase.beginTransaction();
            ContentValues contentValues = new ContentValues();
            contentValues.put(C16399a.f51349l, jSONObject.toString());
            writableDatabase.insert("dau", null, contentValues);
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
        }
    }

    /* renamed from: e */
    public synchronized void m22937e(JSONObject jSONObject) {
        if (jSONObject != null) {
            SQLiteDatabase writableDatabase = f51351b.getWritableDatabase();
            writableDatabase.beginTransaction();
            ContentValues contentValues = new ContentValues();
            contentValues.put(C16399a.f51349l, jSONObject.toString());
            writableDatabase.insert("stats", null, contentValues);
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
        }
    }

    /* renamed from: a */
    public synchronized void m22944a(String str) {
        SQLiteDatabase writableDatabase = f51351b.getWritableDatabase();
        writableDatabase.beginTransaction();
        writableDatabase.execSQL("DELETE FROM " + str + C2794j.f5764b);
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
    }

    /* renamed from: a */
    public synchronized void m22942a(ArrayList<Integer> arrayList, String str) {
        SQLiteDatabase writableDatabase = f51351b.getWritableDatabase();
        writableDatabase.beginTransaction();
        for (int i = 0; i < arrayList.size(); i++) {
            writableDatabase.execSQL("delete from " + str + " where Id='" + arrayList.get(i) + "' ");
        }
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
    }

    /* renamed from: a */
    public synchronized JSONArray m22943a(String str, ArrayList<Integer> arrayList, double d, boolean z) throws JSONException {
        JSONArray jSONArray;
        SQLiteDatabase writableDatabase = f51351b.getWritableDatabase();
        jSONArray = new JSONArray();
        writableDatabase.beginTransaction();
        Cursor rawQuery = writableDatabase.rawQuery("select * from " + str, null);
        while (rawQuery.moveToNext()) {
            int i = rawQuery.getInt(0);
            String string = rawQuery.getString(1);
            if (z && jSONArray.toString().getBytes().length + string.getBytes().length > d) {
                break;
            }
            jSONArray.put(new JSONObject(string));
            if (!arrayList.contains(Integer.valueOf(i))) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        rawQuery.close();
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        return jSONArray;
    }

    /* renamed from: a */
    public synchronized void m22946a() {
        f51351b.close();
    }
}
