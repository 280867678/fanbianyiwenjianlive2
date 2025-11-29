package com.bilibili.boxing.utils;

import android.content.Context;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* compiled from: CompressTask.java */
/* loaded from: classes.dex */
public class e {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CompressTask.java */
    /* loaded from: classes.dex */
    public static class a implements Callable<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ImageMedia f3396a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f3397b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ long f3398c;

        a(ImageMedia imageMedia, f fVar, long j) {
            this.f3396a = imageMedia;
            this.f3397b = fVar;
            this.f3398c = j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            String path = this.f3396a.getPath();
            File a2 = this.f3397b.a(path);
            File file = new File(path);
            if (c.a(a2)) {
                this.f3396a.setCompressPath(a2.getAbsolutePath());
                return true;
            } else if (!c.a(file)) {
                return false;
            } else {
                long size = this.f3396a.getSize();
                long j = this.f3398c;
                if (size < j) {
                    this.f3396a.setCompressPath(path);
                    return true;
                }
                try {
                    File a3 = this.f3397b.a(file, j);
                    boolean a4 = c.a(a3);
                    this.f3396a.setCompressPath(a4 ? a3.getAbsolutePath() : null);
                    return Boolean.valueOf(a4);
                } catch (IOException | IllegalArgumentException | NullPointerException | OutOfMemoryError unused) {
                    this.f3396a.setCompressPath(null);
                    d.a("image compress fail!");
                    return false;
                }
            }
        }
    }

    public static boolean a(Context context, ImageMedia imageMedia) {
        return a(new f(context), imageMedia, 1048576L);
    }

    public static boolean a(f fVar, ImageMedia imageMedia, long j) {
        FutureTask<Boolean> a2;
        if (fVar == null || imageMedia == null || j <= 0 || (a2 = com.bilibili.boxing.utils.a.c().a(new a(imageMedia, fVar, j))) == null) {
            return false;
        }
        try {
            return a2.get().booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            return false;
        }
    }
}
