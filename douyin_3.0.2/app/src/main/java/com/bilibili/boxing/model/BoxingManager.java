package com.bilibili.boxing.model;

import android.content.ContentResolver;
import androidx.annotation.NonNull;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.p126a.IAlbumTaskCallback;
import com.bilibili.boxing.model.p126a.IMediaTaskCallback;
import com.bilibili.boxing.model.p127b.IMediaTask;
import com.bilibili.boxing.model.p127b.p128a.AlbumTask;
import com.bilibili.boxing.model.p127b.p128a.ImageTask;
import com.bilibili.boxing.model.p127b.p128a.VideoTask;
import com.bilibili.boxing.utils.BoxingExecutor;

/* renamed from: com.bilibili.boxing.model.b */
/* loaded from: classes.dex */
public class BoxingManager {

    /* renamed from: a */
    private static final BoxingManager f10432a = new BoxingManager();

    /* renamed from: b */
    private BoxingConfig f10433b;

    private BoxingManager() {
    }

    /* renamed from: a */
    public static BoxingManager m28020a() {
        return f10432a;
    }

    /* renamed from: a */
    public void m28017a(BoxingConfig boxingConfig) {
        this.f10433b = boxingConfig;
    }

    /* renamed from: b */
    public BoxingConfig m28016b() {
        return this.f10433b;
    }

    /* renamed from: a */
    public void m28019a(@NonNull final ContentResolver contentResolver, final int i, final String str, @NonNull final IMediaTaskCallback bVar) {
        final IMediaTask cVar = this.f10433b.m27969p() ? new VideoTask(this.f10433b) : new ImageTask();
        BoxingExecutor.m27856a().m27855a(new Runnable() { // from class: com.bilibili.boxing.model.b.1
            @Override // java.lang.Runnable
            public void run() {
                cVar.mo27998a(contentResolver, i, str, bVar);
            }
        });
    }

    /* renamed from: a */
    public void m28018a(@NonNull final ContentResolver contentResolver, @NonNull final IAlbumTaskCallback aVar) {
        BoxingExecutor.m27856a().m27855a(new Runnable() { // from class: com.bilibili.boxing.model.b.2
            @Override // java.lang.Runnable
            public void run() {
                new AlbumTask().m28013a(contentResolver, aVar);
            }
        });
    }
}
