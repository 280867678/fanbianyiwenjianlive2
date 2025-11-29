package com.bilibili.boxing.utils;

import android.content.Context;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* renamed from: com.bilibili.boxing.utils.e */
/* loaded from: classes.dex */
public class CompressTask {
    /* renamed from: a */
    public static boolean m31720a(Context context, ImageMedia imageMedia) {
        return m31719a(new ImageCompressor(context), imageMedia, 1048576L);
    }

    /* renamed from: a */
    public static boolean m31719a(final ImageCompressor fVar, final ImageMedia imageMedia, final long j) {
        FutureTask<Boolean> a;
        if (fVar == null || imageMedia == null || j <= 0 || (a = BoxingExecutor.m31735a().m31733a(new Callable<Boolean>() { // from class: com.bilibili.boxing.utils.e.1
            /* renamed from: a */
            public Boolean call() throws Exception {
                String path = ImageMedia.this.getPath();
                File a2 = fVar.m31710a(path);
                File file = new File(path);
                if (BoxingFileHelper.m31725a(a2)) {
                    ImageMedia.this.setCompressPath(a2.getAbsolutePath());
                    return true;
                } else if (!BoxingFileHelper.m31725a(file)) {
                    return false;
                } else {
                    long size = ImageMedia.this.getSize();
                    long j2 = j;
                    if (size < j2) {
                        ImageMedia.this.setCompressPath(path);
                        return true;
                    }
                    try {
                        File a3 = fVar.m31713a(file, j2);
                        boolean a4 = BoxingFileHelper.m31725a(a3);
                        ImageMedia.this.setCompressPath(a4 ? a3.getAbsolutePath() : null);
                        return Boolean.valueOf(a4);
                    } catch (IOException | IllegalArgumentException | NullPointerException | OutOfMemoryError unused) {
                        ImageMedia.this.setCompressPath(null);
                        BoxingLog.m31721a("image compress fail!");
                        return false;
                    }
                }
            }
        })) == null) {
            return false;
        }
        try {
            return a.get().booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            return false;
        }
    }
}
