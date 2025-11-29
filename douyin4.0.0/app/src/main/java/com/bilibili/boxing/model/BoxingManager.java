package com.bilibili.boxing.model;

import android.content.ContentResolver;
import androidx.annotation.NonNull;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.p133a.IAlbumTaskCallback;
import com.bilibili.boxing.model.p133a.IMediaTaskCallback;
import com.bilibili.boxing.model.p134b.IMediaTask;
import com.bilibili.boxing.model.p134b.p135a.AlbumTask;
import com.bilibili.boxing.model.p134b.p135a.ImageTask;
import com.bilibili.boxing.model.p134b.p135a.VideoTask;
import com.bilibili.boxing.utils.BoxingExecutor;

/* renamed from: com.bilibili.boxing.model.b */
/* loaded from: classes.dex */
public class BoxingManager {

    /* renamed from: a */
    private static final BoxingManager f11962a = new BoxingManager();

    /* renamed from: b */
    private BoxingConfig f11963b;

    private BoxingManager() {
    }

    /* renamed from: a */
    public static BoxingManager m31870a() {
        return f11962a;
    }

    /* renamed from: a */
    public void m31867a(BoxingConfig boxingConfig) {
        this.f11963b = boxingConfig;
    }

    /* renamed from: b */
    public BoxingConfig m31866b() {
        return this.f11963b;
    }

    /* renamed from: a */
    public void m31869a(@NonNull final ContentResolver contentResolver, final int i, final String str, @NonNull final IMediaTaskCallback bVar) {
        final IMediaTask cVar = this.f11963b.m31815r() ? new VideoTask(this.f11963b) : new ImageTask();
        BoxingExecutor.m31735a().m31734a(new Runnable() { // from class: com.bilibili.boxing.model.b.1
            @Override // java.lang.Runnable
            public void run() {
                cVar.mo31848a(contentResolver, i, str, bVar);
            }
        });
    }

    /* renamed from: a */
    public void m31868a(@NonNull final ContentResolver contentResolver, @NonNull final IAlbumTaskCallback aVar) {
        BoxingExecutor.m31735a().m31734a(new Runnable() { // from class: com.bilibili.boxing.model.b.2
            @Override // java.lang.Runnable
            public void run() {
                new AlbumTask().m31863a(contentResolver, aVar);
            }
        });
    }
}
