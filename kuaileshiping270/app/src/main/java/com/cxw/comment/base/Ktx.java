package com.cxw.comment.base;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.cxw.comment.ext.lifecycle.KtxAppLifeObserver;
import com.google.android.exoplayer2.util.C1413g;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class Ktx extends ContentProvider {
    public static Application OooO0Oo;
    public static final OooO00o OooO0o0 = new OooO00o(null);

    /* loaded from: classes3.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final Application OooO00o() {
            Application application = Ktx.OooO0Oo;
            if (application != null) {
                return application;
            }
            C1907tw.OooOo00("app");
            throw null;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    public final void OooO0O0(Application application) {
        OooO0Oo = application;
        application.registerActivityLifecycleCallbacks(new C1413g());
        LifecycleOwner lifecycleOwner = ProcessLifecycleOwner.get();
        C1907tw.OooO0Oo(lifecycleOwner, "ProcessLifecycleOwner.get()");
        lifecycleOwner.getLifecycle().addObserver(KtxAppLifeObserver.OooO0o0);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        C1907tw.OooO0o0(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        C1907tw.OooO0o0(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        C1907tw.OooO0o0(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        C1907tw.OooO0OO(context);
        C1907tw.OooO0Oo(context, "context!!");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            OooO0O0((Application) applicationContext);
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        C1907tw.OooO0o0(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        C1907tw.OooO0o0(uri, "uri");
        return 0;
    }
}
