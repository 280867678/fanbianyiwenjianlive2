package com.ksad.download;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a */
    private f f1341a;

    /* loaded from: classes6.dex */
    public static final class a {

        /* renamed from: a */
        private static final e f1342a = new e();
    }

    public static e a() {
        return a.f1342a;
    }

    public final synchronized void a(int i) {
        f fVar = this.f1341a;
        if (fVar != null) {
            fVar.a(i);
        }
    }

    public final synchronized void a(DownloadTask downloadTask) {
        if (downloadTask.isCanceled()) {
            a(downloadTask.getId());
            return;
        }
        f fVar = this.f1341a;
        if (fVar != null) {
            fVar.a(downloadTask);
        }
    }

    public final synchronized void a(DownloadTask downloadTask, boolean z) {
        if (downloadTask.isCanceled()) {
            a(downloadTask.getId());
            return;
        }
        f fVar = this.f1341a;
        if (fVar != null) {
            fVar.a(downloadTask, z);
        }
    }

    public final void a(f fVar) {
        this.f1341a = fVar;
    }

    public final synchronized void a(String str) {
        f fVar = this.f1341a;
        if (fVar != null) {
            fVar.a(str);
        }
    }

    public final synchronized void b(DownloadTask downloadTask) {
        if (downloadTask.isCanceled()) {
            a(downloadTask.getId());
            return;
        }
        f fVar = this.f1341a;
        if (fVar != null) {
            fVar.b(downloadTask);
        }
    }

    public final synchronized void c(DownloadTask downloadTask) {
        f fVar = this.f1341a;
        if (fVar != null) {
            fVar.c(downloadTask);
        }
        downloadTask.getTag();
    }
}
