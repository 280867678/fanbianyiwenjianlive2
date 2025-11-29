package com.bilibili.boxing.g.d.b;

import android.content.ContentResolver;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.bilibili.boxing.g.c.b;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.impl.VideoMedia;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.List;

/* compiled from: VideoTask.java */
@WorkerThread
/* loaded from: classes.dex */
public class c implements com.bilibili.boxing.g.d.a<VideoMedia> {

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f3369c = {"_data", FileDownloadModel.C0, "title", "mime_type", "_size", "datetaken", "duration"};

    /* renamed from: b  reason: collision with root package name */
    BoxingConfig f3370b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoTask.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        final /* synthetic */ b o0;
        final /* synthetic */ List p0;
        final /* synthetic */ int q0;

        a(b bVar, List list, int i) {
            this.o0 = bVar;
            this.p0 = list;
            this.q0 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o0.a(this.p0, this.q0);
        }
    }

    public c(BoxingConfig boxingConfig) {
        this.f3370b = boxingConfig;
    }

    @Override // com.bilibili.boxing.g.d.a
    public void a(ContentResolver contentResolver, int i, String str, b<VideoMedia> bVar) {
        a(contentResolver, i, bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0125 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(android.content.ContentResolver r18, int r19, @androidx.annotation.NonNull com.bilibili.boxing.g.c.b<com.bilibili.boxing.model.entity.impl.VideoMedia> r20) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bilibili.boxing.g.d.b.c.a(android.content.ContentResolver, int, com.bilibili.boxing.g.c.b):void");
    }

    private void a(@NonNull b<VideoMedia> bVar, List<VideoMedia> list, int i) {
        com.bilibili.boxing.utils.a.c().a(new a(bVar, list, i));
    }
}
