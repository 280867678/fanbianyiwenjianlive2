package com.kwad.sdk.core.diskcache;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.ksad.download.f;
import com.kwad.sdk.core.threads.b;
import com.kwad.sdk.utils.ap;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* loaded from: classes6.dex */
public class a {
    private static volatile a g;

    /* renamed from: a  reason: collision with root package name */
    private Future f3202a;

    /* renamed from: b  reason: collision with root package name */
    private File f3203b;
    private PackageManager d;
    private final f e;
    private volatile boolean f;
    private final ExecutorService c = b.j();
    private final Callable<PackageInfo> h = new Callable<PackageInfo>() { // from class: com.kwad.sdk.core.diskcache.a.1
        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public PackageInfo call() {
            PackageInfo a2;
            synchronized (a.class) {
                if (a.this.f3203b != null && a.this.f3203b.exists()) {
                    a aVar = a.this;
                    for (File file : aVar.b(aVar.f3203b)) {
                        if (file.getName().endsWith(".apk") && com.kwad.sdk.core.a.a().a(file.getAbsolutePath()) != null && (a2 = a.this.a(file)) != null) {
                            a.this.e.a(file);
                            return a2;
                        }
                    }
                    return null;
                }
                return null;
            }
        }
    };

    private a(Context context) {
        this.f = false;
        this.e = new com.kwad.sdk.core.download.a.a(context);
        try {
            File c = ap.c(context);
            this.f3203b = c;
            c.mkdirs();
            this.d = context.getPackageManager();
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.a(th);
        }
        this.f = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PackageInfo a(File file) {
        if (file != null && file.exists()) {
            try {
                if (file.exists() & (!file.isDirectory())) {
                    PackageInfo packageArchiveInfo = this.d.getPackageArchiveInfo(file.getPath(), 65);
                    if (this.d.getPackageInfo(packageArchiveInfo.packageName, 1) == null) {
                        return packageArchiveInfo;
                    }
                    return null;
                }
            } catch (Exception e) {
                com.kwad.sdk.core.d.b.a(e);
            }
        }
        return null;
    }

    public static a a(Context context) {
        if (g == null) {
            synchronized (a.class) {
                if (g == null) {
                    g = new a(context);
                }
            }
        }
        return g;
    }

    private void a(List<File> list) {
        Collections.sort(list, new Comparator<File>() { // from class: com.kwad.sdk.core.diskcache.a.2
            private static int a(File file, File file2) {
                if (file.lastModified() >= file2.lastModified()) {
                    return file.lastModified() == file2.lastModified() ? 0 : 1;
                }
                return -1;
            }

            @Override // java.util.Comparator
            public final /* synthetic */ int compare(File file, File file2) {
                return a(file, file2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<File> b(File file) {
        ArrayList arrayList = new ArrayList();
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return arrayList;
        }
        arrayList.addAll(Arrays.asList(listFiles));
        a(arrayList);
        return arrayList;
    }

    public final void a() {
        File file;
        if (!this.f || (file = this.f3203b) == null || !file.exists()) {
            return;
        }
        Future future = this.f3202a;
        if (future != null && !future.isDone()) {
            return;
        }
        this.f3202a = this.c.submit(this.h);
    }
}
