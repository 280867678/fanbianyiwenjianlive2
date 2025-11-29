package com.bilibili.boxing.model.p127b.p128a;

import android.content.ContentResolver;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.impl.VideoMedia;
import com.bilibili.boxing.model.p126a.IMediaTaskCallback;
import com.bilibili.boxing.model.p127b.IMediaTask;
import com.bilibili.boxing.utils.BoxingExecutor;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.List;

@WorkerThread
/* renamed from: com.bilibili.boxing.model.b.a.c */
/* loaded from: classes.dex */
public class VideoTask implements IMediaTask<VideoMedia> {

    /* renamed from: c */
    private static final String[] f10476c = {"_data", FileDownloadModel.f25357c, "title", "mime_type", "_size", "datetaken", "duration"};

    /* renamed from: b */
    BoxingConfig f10477b;

    public VideoTask(BoxingConfig boxingConfig) {
        this.f10477b = boxingConfig;
    }

    @Override // com.bilibili.boxing.model.p127b.IMediaTask
    /* renamed from: a */
    public void mo27998a(ContentResolver contentResolver, int i, String str, IMediaTaskCallback<VideoMedia> bVar) {
        m27999a(contentResolver, i, bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00cb A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m27999a(android.content.ContentResolver r10, int r11, @androidx.annotation.NonNull com.bilibili.boxing.model.p126a.IMediaTaskCallback<com.bilibili.boxing.model.entity.impl.VideoMedia> r12) {
        /*
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "duration>"
            r1.append(r2)
            com.bilibili.boxing.model.config.BoxingConfig r2 = r9.f10477b
            int r2 = r2.m27989c()
            r1.append(r2)
            java.lang.String r6 = r1.toString()
            android.net.Uri r4 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI
            java.lang.String[] r5 = com.bilibili.boxing.model.p127b.p128a.VideoTask.f10476c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "date_modified desc LIMIT "
            r1.append(r2)
            r2 = 1000(0x3e8, float:1.401E-42)
            int r11 = r11 * 1000
            r1.append(r11)
            java.lang.String r11 = " , "
            r1.append(r11)
            r1.append(r2)
            java.lang.String r8 = r1.toString()
            r7 = 0
            r3 = r10
            android.database.Cursor r10 = r3.query(r4, r5, r6, r7, r8)
            if (r10 == 0) goto L_0x00c5
            boolean r11 = r10.moveToFirst()     // Catch: all -> 0x00cf
            if (r11 == 0) goto L_0x00c5
            int r11 = r10.getCount()     // Catch: all -> 0x00cf
        L_0x004f:
            java.lang.String r1 = "_data"
            int r1 = r10.getColumnIndex(r1)     // Catch: all -> 0x00cf
            java.lang.String r1 = r10.getString(r1)     // Catch: all -> 0x00cf
            java.lang.String r2 = "_id"
            int r2 = r10.getColumnIndex(r2)     // Catch: all -> 0x00cf
            java.lang.String r2 = r10.getString(r2)     // Catch: all -> 0x00cf
            java.lang.String r3 = "title"
            int r3 = r10.getColumnIndex(r3)     // Catch: all -> 0x00cf
            java.lang.String r3 = r10.getString(r3)     // Catch: all -> 0x00cf
            java.lang.String r4 = "mime_type"
            int r4 = r10.getColumnIndex(r4)     // Catch: all -> 0x00cf
            java.lang.String r4 = r10.getString(r4)     // Catch: all -> 0x00cf
            java.lang.String r5 = "_size"
            int r5 = r10.getColumnIndex(r5)     // Catch: all -> 0x00cf
            java.lang.String r5 = r10.getString(r5)     // Catch: all -> 0x00cf
            java.lang.String r6 = "datetaken"
            int r6 = r10.getColumnIndex(r6)     // Catch: all -> 0x00cf
            java.lang.String r6 = r10.getString(r6)     // Catch: all -> 0x00cf
            java.lang.String r7 = "duration"
            int r7 = r10.getColumnIndex(r7)     // Catch: all -> 0x00cf
            java.lang.String r7 = r10.getString(r7)     // Catch: all -> 0x00cf
            com.bilibili.boxing.model.entity.impl.VideoMedia$a r8 = new com.bilibili.boxing.model.entity.impl.VideoMedia$a     // Catch: all -> 0x00cf
            r8.<init>(r2, r1)     // Catch: all -> 0x00cf
            com.bilibili.boxing.model.entity.impl.VideoMedia$a r1 = r8.m27892a(r3)     // Catch: all -> 0x00cf
            com.bilibili.boxing.model.entity.impl.VideoMedia$a r1 = r1.m27890b(r7)     // Catch: all -> 0x00cf
            com.bilibili.boxing.model.entity.impl.VideoMedia$a r1 = r1.m27888c(r5)     // Catch: all -> 0x00cf
            com.bilibili.boxing.model.entity.impl.VideoMedia$a r1 = r1.m27886d(r6)     // Catch: all -> 0x00cf
            com.bilibili.boxing.model.entity.impl.VideoMedia$a r1 = r1.m27884e(r4)     // Catch: all -> 0x00cf
            com.bilibili.boxing.model.entity.impl.VideoMedia r1 = r1.m27894a()     // Catch: all -> 0x00cf
            r0.add(r1)     // Catch: all -> 0x00cf
            boolean r1 = r10.isLast()     // Catch: all -> 0x00cf
            if (r1 != 0) goto L_0x00c1
            boolean r1 = r10.moveToNext()     // Catch: all -> 0x00cf
            if (r1 != 0) goto L_0x004f
        L_0x00c1:
            r9.m27997a(r12, r0, r11)     // Catch: all -> 0x00cf
            goto L_0x00c9
        L_0x00c5:
            r11 = 0
            r9.m27997a(r12, r0, r11)     // Catch: all -> 0x00cf
        L_0x00c9:
            if (r10 == 0) goto L_0x00ce
            r10.close()
        L_0x00ce:
            return
        L_0x00cf:
            r11 = move-exception
            if (r10 == 0) goto L_0x00d5
            r10.close()
        L_0x00d5:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bilibili.boxing.model.p127b.p128a.VideoTask.m27999a(android.content.ContentResolver, int, com.bilibili.boxing.model.a.b):void");
    }

    /* renamed from: a */
    private void m27997a(@NonNull final IMediaTaskCallback<VideoMedia> bVar, final List<VideoMedia> list, final int i) {
        BoxingExecutor.m27856a().m27852b(new Runnable() { // from class: com.bilibili.boxing.model.b.a.c.1
            @Override // java.lang.Runnable
            public void run() {
                bVar.mo28021a(list, i);
            }
        });
    }
}
