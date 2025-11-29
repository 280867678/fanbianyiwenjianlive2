package androidx.startup;

import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.HashSet;
import java.util.Objects;
import tencent.p397m1.AppInitializer;
import tencent.p397m1.Initializer;
import tencent.p397m1.StartupException;

/* loaded from: classes.dex */
public final class InitializationProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new IllegalStateException("Not allowed.");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (context != null) {
            if (AppInitializer.f13634d == null) {
                synchronized (AppInitializer.f13635e) {
                    if (AppInitializer.f13634d == null) {
                        AppInitializer.f13634d = new AppInitializer(context);
                    }
                }
            }
            AppInitializer aVar = AppInitializer.f13634d;
            Objects.requireNonNull(aVar);
            try {
                try {
                    Trace.beginSection("Startup");
                    Bundle bundle = aVar.f13638c.getPackageManager().getProviderInfo(new ComponentName(aVar.f13638c.getPackageName(), InitializationProvider.class.getName()), RecyclerView.AbstractC0155d0.FLAG_IGNORE).metaData;
                    String string = aVar.f13638c.getString(R.string.androidx_startup);
                    if (bundle != null) {
                        HashSet hashSet = new HashSet();
                        for (String str : bundle.keySet()) {
                            if (string.equals(bundle.getString(str, null))) {
                                Class<?> cls = Class.forName(str);
                                if (Initializer.class.isAssignableFrom(cls)) {
                                    aVar.f13637b.add(cls);
                                    aVar.m7077a(cls, hashSet);
                                }
                            }
                        }
                    }
                    Trace.endSection();
                    return true;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } catch (PackageManager.NameNotFoundException | ClassNotFoundException e) {
                throw new StartupException(e);
            }
        } else {
            throw new StartupException("Context cannot be null");
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }
}
