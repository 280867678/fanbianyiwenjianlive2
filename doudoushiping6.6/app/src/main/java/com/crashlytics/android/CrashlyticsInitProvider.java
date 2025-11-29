package com.crashlytics.android;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.C17630o;

/* loaded from: classes2.dex */
public class CrashlyticsInitProvider extends ContentProvider {

    /* renamed from: a */
    private static final String f11981a = "CrashlyticsInitProvider";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.crashlytics.android.CrashlyticsInitProvider$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4116a {
        /* renamed from: a */
        boolean mo56691a(Context context);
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
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (m56884a(context, new C17630o(), new C4179c())) {
            try {
                C17558d.m18083a(context, new C4177b());
                C17558d.m18063i().mo17997c(f11981a, "CrashlyticsInitProvider initialization successful");
            } catch (IllegalStateException unused) {
                C17558d.m18063i().mo17997c(f11981a, "CrashlyticsInitProvider initialization unsuccessful");
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    boolean m56884a(Context context, C17630o oVar, AbstractC4116a aVar) {
        return oVar.m17796b(context) && aVar.mo56691a(context);
    }
}
