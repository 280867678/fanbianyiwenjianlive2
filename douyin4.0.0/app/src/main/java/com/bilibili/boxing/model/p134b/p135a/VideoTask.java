package com.bilibili.boxing.model.p134b.p135a;

import android.content.ContentResolver;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.impl.VideoMedia;
import com.bilibili.boxing.model.p133a.IMediaTaskCallback;
import com.bilibili.boxing.model.p134b.IMediaTask;
import com.bilibili.boxing.utils.BoxingExecutor;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.List;

@WorkerThread
/* renamed from: com.bilibili.boxing.model.b.a.c */
/* loaded from: classes.dex */
public class VideoTask implements IMediaTask<VideoMedia> {

    /* renamed from: c */
    private static final String[] f12006c = {"_data", FileDownloadModel.f27541c, "title", "mime_type", "_size", "datetaken", "duration"};

    /* renamed from: b */
    BoxingConfig f12007b;

    public VideoTask(BoxingConfig boxingConfig) {
        this.f12007b = boxingConfig;
    }

    @Override // com.bilibili.boxing.model.p134b.IMediaTask
    /* renamed from: a */
    public void mo31848a(ContentResolver contentResolver, int i, String str, IMediaTaskCallback<VideoMedia> bVar) {
        m31849a(contentResolver, i, bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0127 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m31849a(android.content.ContentResolver r18, int r19, @androidx.annotation.NonNull com.bilibili.boxing.model.p133a.IMediaTaskCallback<com.bilibili.boxing.model.entity.impl.VideoMedia> r20) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bilibili.boxing.model.p134b.p135a.VideoTask.m31849a(android.content.ContentResolver, int, com.bilibili.boxing.model.a.b):void");
    }

    /* renamed from: a */
    private void m31847a(@NonNull final IMediaTaskCallback<VideoMedia> bVar, final List<VideoMedia> list, final int i) {
        BoxingExecutor.m31735a().m31731b(new Runnable() { // from class: com.bilibili.boxing.model.b.a.c.1
            @Override // java.lang.Runnable
            public void run() {
                bVar.mo31871a(list, i);
            }
        });
    }
}
