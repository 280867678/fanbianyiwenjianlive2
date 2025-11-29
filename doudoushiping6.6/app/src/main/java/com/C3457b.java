package com;

import android.app.Activity;
import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import arm.model.soft.SoftInfo;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ۖۢۢۖۢۢۖۖۢۢۖۖۢۢۖۖۖۢۖۢۢۢۢۢۢۖۢۖۖۖ */
/* renamed from: com.b */
/* loaded from: classes6.dex */
public class C3457b extends ContentProvider implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public final AtomicReference<SoftInfo> f10327a = new AtomicReference<>();

    /* renamed from: a */
    public /* synthetic */ void m60408a(Activity activity, C7731jX jXVar) {
        this.f10327a.set(jXVar);
        C11426rF c = C11426rF.m33600c();
        c.m33633a(activity);
        c.f39113c.set(jXVar);
        c.m33613b();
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(final Activity activity, Bundle bundle) {
        if (this.f10327a.get() == null) {
            C7706iz.m44029b().m44035a(new AbstractC3278aq() { // from class: com.bm
                @Override // com.AbstractC3278aq
                /* renamed from: a */
                public final void mo33536a(Object obj) {
                    C3457b.this.m60408a(activity, (C7731jX) obj);
                }
            }, C7715jH.appkey.get());
            return;
        }
        C11426rF c = C11426rF.m33600c();
        c.m33633a(activity);
        c.f39113c.set((C7731jX) this.f10327a.get());
        c.m33613b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        ((Application) ((Context) Objects.requireNonNull(getContext())).getApplicationContext()).registerActivityLifecycleCallbacks(this);
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
