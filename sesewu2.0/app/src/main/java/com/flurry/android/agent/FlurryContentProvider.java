package com.flurry.android.agent;

import android.app.ActivityManager;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import java.util.Locale;
import tencent.p583s1.outline;
import tencent.p676v1.C5708a;
import tencent.p740x3.C6431h0;
import tencent.p740x3.C6469j7;
import tencent.p740x3.C6483l1;
import tencent.p740x3.C6634w1;
import tencent.p740x3.C6645x1;

/* loaded from: classes.dex */
public class FlurryContentProvider extends ContentProvider {

    /* renamed from: b */
    public static UriMatcher f1448b;

    /* renamed from: c */
    public static final long f1449c = System.nanoTime();

    /* renamed from: a */
    public MatrixCursor f1450a;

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
        String D = outline.m3662D(getContext().getApplicationContext().getPackageName(), ".FlurryContentProvider");
        UriMatcher uriMatcher = new UriMatcher(-1);
        f1448b = uriMatcher;
        uriMatcher.addURI(D, "performance", 1);
        if (!C5708a.m2881n(16)) {
            C6483l1.m1574a(5, "FlurryContentProvider", String.format(Locale.getDefault(), "Device SDK Version older than %d", 16));
            return true;
        }
        Runtime runtime = Runtime.getRuntime();
        ActivityManager.MemoryInfo a = C6645x1.m1487a(getContext());
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"START_TIME", "RUNTIME_USED_MEMORY", "SYSTEM_USED_MEMORY"});
        this.f1450a = matrixCursor;
        matrixCursor.newRow().add(Long.valueOf(f1449c)).add(Long.valueOf(runtime.totalMemory() - runtime.freeMemory())).add(Long.valueOf(a.totalMem - a.availMem));
        C6634w1.m1498a().m1497b(getContext(), this.f1450a);
        C6431h0.f24264a = getContext().getApplicationContext();
        C6469j7.m1580a();
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (f1448b.match(uri) != 1) {
            return null;
        }
        return this.f1450a;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
