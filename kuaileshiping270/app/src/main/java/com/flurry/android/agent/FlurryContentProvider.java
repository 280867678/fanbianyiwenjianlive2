package com.flurry.android.agent;

import android.app.ActivityManager;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.google.android.exoplayer2.util.C1280cb;
import com.google.android.exoplayer2.util.C1317db;
import com.google.android.exoplayer2.util.C1742p9;
import com.google.android.exoplayer2.util.C1779qa;
import com.google.android.exoplayer2.util.C1780qb;
import com.google.android.exoplayer2.util.C1856sg;
import java.util.Locale;

/* loaded from: classes6.dex */
public class FlurryContentProvider extends ContentProvider {
    public static final long OooO0o = System.nanoTime();
    public static UriMatcher OooO0o0;
    public MatrixCursor OooO0Oo;

    public static String OooO00o(Context context) {
        String packageName = context.getApplicationContext().getPackageName();
        return packageName + ".FlurryContentProvider";
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        String OooO00o = OooO00o(getContext());
        UriMatcher uriMatcher = new UriMatcher(-1);
        OooO0o0 = uriMatcher;
        uriMatcher.addURI(OooO00o, "performance", 1);
        if (!C1780qb.OooO0oO(16)) {
            C1779qa.OooOOOO("FlurryContentProvider", String.format(Locale.getDefault(), "Device SDK Version older than %d", 16));
            return true;
        }
        Runtime runtime = Runtime.getRuntime();
        ActivityManager.MemoryInfo OooO00o2 = C1317db.OooO00o(getContext());
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"START_TIME", "RUNTIME_USED_MEMORY", "SYSTEM_USED_MEMORY"});
        this.OooO0Oo = matrixCursor;
        matrixCursor.newRow().add(Long.valueOf(OooO0o)).add(Long.valueOf(runtime.totalMemory() - runtime.freeMemory())).add(Long.valueOf(OooO00o2.totalMem - OooO00o2.availMem));
        C1280cb.OooO00o().OooO0O0(getContext(), this.OooO0Oo);
        C1742p9.OooO0O0(getContext());
        C1856sg.OooO00o();
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (OooO0o0.match(uri) != 1) {
            return null;
        }
        return this.OooO0Oo;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
