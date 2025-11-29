package com.niming.weipa.work;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.blankj.utilcode.util.FileUtils;
import java.io.File;
import java.io.FilenameFilter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeleteCoverCacheWork.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, m3940d2 = {"Lcom/niming/weipa/work/DeleteCoverCacheWork;", "Landroidx/work/Worker;", "context", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "deleteFileCache", "", "imageCacheParent", "", "filterImageUrl", "deleteAll", "", "doWork", "Landroidx/work/ListenableWorker$Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class DeleteCoverCacheWork extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteCoverCacheWork(@NotNull Context context, @NotNull WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(workerParams, "workerParams");
    }

    @Override // androidx.work.Worker
    @NotNull
    /* renamed from: s */
    public ListenableWorker.AbstractC1286a mo6042s() {
        Data inputData = m35002c();
        Intrinsics.checkExpressionValueIsNotNull(inputData, "inputData");
        try {
            String g = inputData.m34887g("imageCacheParent");
            if (g == null) {
                g = "";
            }
            Intrinsics.checkExpressionValueIsNotNull(g, "inputData.getString(\"imageCacheParent\") ?: \"\"");
            boolean a = inputData.m34902a("deleteAll", false);
            String g2 = inputData.m34887g("filterImageUrl");
            if (g2 == null) {
                g2 = "";
            }
            Intrinsics.checkExpressionValueIsNotNull(g2, "inputData.getString(\"filterImageUrl\") ?: \"\"");
            if (TextUtils.isEmpty(g)) {
                ListenableWorker.AbstractC1286a c = ListenableWorker.AbstractC1286a.m34986c();
                Intrinsics.checkExpressionValueIsNotNull(c, "Result.failure()");
                return c;
            }
            m6043a(g, g2, a);
            ListenableWorker.AbstractC1286a a2 = ListenableWorker.AbstractC1286a.m34990a();
            Intrinsics.checkExpressionValueIsNotNull(a2, "Result.success()");
            return a2;
        } catch (Exception unused) {
            ListenableWorker.AbstractC1286a c2 = ListenableWorker.AbstractC1286a.m34986c();
            Intrinsics.checkExpressionValueIsNotNull(c2, "Result.failure()");
            return c2;
        }
    }

    /* renamed from: a */
    public final void m6043a(@NotNull String imageCacheParent, @NotNull String filterImageUrl, boolean z) {
        Intrinsics.checkParameterIsNotNull(imageCacheParent, "imageCacheParent");
        Intrinsics.checkParameterIsNotNull(filterImageUrl, "filterImageUrl");
        File file = new File(imageCacheParent);
        Log.d("deleteFileCache", "videoPath = " + imageCacheParent);
        Log.d("deleteFileCache", "filterImageUrl = " + filterImageUrl);
        String parent = file.getParent();
        Log.d("deleteFileCache", "parent = " + parent);
        File file2 = new File(parent);
        if (z) {
            FileUtils.m28811g(file2);
            return;
        }
        File[] files1 = file2.listFiles(new C6636a(filterImageUrl));
        Intrinsics.checkExpressionValueIsNotNull(files1, "files1");
        for (File item : files1) {
            if (item.exists()) {
                if (item.delete()) {
                    StringBuilder sb = new StringBuilder();
                    Intrinsics.checkExpressionValueIsNotNull(item, "item");
                    sb.append(item.getPath());
                    sb.append(" delete 成功 ");
                    Log.d("deleteFileCache", sb.toString());
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    Intrinsics.checkExpressionValueIsNotNull(item, "item");
                    sb2.append(item.getPath());
                    sb2.append(" delete 删除");
                    Log.d("deleteFileCache", sb2.toString());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DeleteCoverCacheWork.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, m3940d2 = {"<anonymous>", "", "dir", "Ljava/io/File;", "kotlin.jvm.PlatformType", "name", "", "accept"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.work.DeleteCoverCacheWork$a */
    /* loaded from: classes2.dex */
    public static final class C6636a implements FilenameFilter {

        /* renamed from: a */
        final /* synthetic */ String f33141a;

        C6636a(String str) {
            this.f33141a = str;
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String name) {
            if ((!Intrinsics.areEqual("clip.mp4", name)) && (!Intrinsics.areEqual("compress", name))) {
                String str = this.f33141a;
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                if (!StringsKt.endsWith$default(str, name, false, 2, (Object) null)) {
                    return true;
                }
            }
            return false;
        }
    }
}
