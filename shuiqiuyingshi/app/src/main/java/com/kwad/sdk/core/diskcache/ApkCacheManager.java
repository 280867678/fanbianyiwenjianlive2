package com.kwad.sdk.core.diskcache;

import com.kwad.sdk.core.threads.b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.kwai.d;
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
public class ApkCacheManager {

    /* renamed from: a  reason: collision with root package name */
    private Future f3198a;

    /* renamed from: b  reason: collision with root package name */
    private File f3199b;
    private final ExecutorService c;
    private final Callable<Void> d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public enum Holder {
        INSTANCE;
        
        private ApkCacheManager mInstance = new ApkCacheManager((byte) 0);

        Holder() {
        }

        final ApkCacheManager getInstance() {
            return this.mInstance;
        }
    }

    private ApkCacheManager() {
        this.c = b.j();
        this.d = new Callable<Void>() { // from class: com.kwad.sdk.core.diskcache.ApkCacheManager.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.concurrent.Callable
            /* renamed from: a */
            public Void call() {
                synchronized (ApkCacheManager.class) {
                    if (ApkCacheManager.this.f3199b != null && ApkCacheManager.this.f3199b.exists() && !ApkCacheManager.this.c()) {
                        ApkCacheManager apkCacheManager = ApkCacheManager.this;
                        for (File file : apkCacheManager.d(apkCacheManager.f3199b)) {
                            if (file.getName().endsWith(".apk")) {
                                ApkCacheManager.this.c(file);
                                if (ApkCacheManager.this.c()) {
                                    return null;
                                }
                            }
                        }
                        return null;
                    }
                    return null;
                }
            }
        };
        if (((d) ServiceProvider.a(d.class)).a() == null) {
            return;
        }
        try {
            this.f3199b = ap.c(((d) ServiceProvider.a(d.class)).a());
        } catch (Throwable unused) {
        }
    }

    /* synthetic */ ApkCacheManager(byte b2) {
        this();
    }

    private int a(File file) {
        return (int) ((((float) b(file)) / 1000.0f) / 1000.0f);
    }

    public static ApkCacheManager a() {
        return Holder.INSTANCE.getInstance();
    }

    private void a(List<File> list) {
        Collections.sort(list, new Comparator<File>() { // from class: com.kwad.sdk.core.diskcache.ApkCacheManager.2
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

    private long b(File file) {
        File[] listFiles = file.listFiles();
        long j = 0;
        if (listFiles != null) {
            int length = listFiles.length;
            for (int i = 0; i < length; i++) {
                j += listFiles[i].isDirectory() ? b(listFiles[i]) : listFiles[i].length();
            }
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(File file) {
        if (file != null && file.exists()) {
            try {
                if (file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        c(file2);
                    }
                    file.delete();
                } else if (file.exists()) {
                    file.delete();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() {
        File file = this.f3199b;
        if (file == null || !file.exists()) {
            return false;
        }
        File[] listFiles = this.f3199b.listFiles();
        if (listFiles.length <= 5) {
            return true;
        }
        return listFiles.length <= 10 && a(this.f3199b) <= 400;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<File> d(File file) {
        ArrayList arrayList = new ArrayList();
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return arrayList;
        }
        arrayList.addAll(Arrays.asList(listFiles));
        a(arrayList);
        return arrayList;
    }

    public final void b() {
        File file = this.f3199b;
        if (file == null || !file.exists()) {
            return;
        }
        Future future = this.f3198a;
        if (future != null && !future.isDone()) {
            return;
        }
        this.f3198a = this.c.submit(this.d);
    }
}
