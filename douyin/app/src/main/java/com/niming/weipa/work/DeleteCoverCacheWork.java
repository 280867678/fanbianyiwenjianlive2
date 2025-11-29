package com.niming.weipa.work;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.d;
import com.blankj.utilcode.util.a0;
import java.io.File;
import java.io.FilenameFilter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeleteCoverCacheWork.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/niming/weipa/work/DeleteCoverCacheWork;", "Landroidx/work/Worker;", "context", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "deleteFileCache", "", "imageCacheParent", "", "filterImageUrl", "deleteAll", "", "doWork", "Landroidx/work/ListenableWorker$Result;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class DeleteCoverCacheWork extends Worker {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DeleteCoverCacheWork.kt */
    /* loaded from: classes2.dex */
    public static final class a implements FilenameFilter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9394a;

        a(String str) {
            this.f9394a = str;
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String name) {
            boolean endsWith$default;
            if ((!Intrinsics.areEqual("clip.mp4", name)) && (!Intrinsics.areEqual("compress", name))) {
                String str = this.f9394a;
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                endsWith$default = StringsKt__StringsJVMKt.endsWith$default(str, name, false, 2, null);
                if (!endsWith$default) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteCoverCacheWork(@NotNull Context context, @NotNull WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(workerParams, "workerParams");
    }

    public final void a(@NotNull String imageCacheParent, @NotNull String filterImageUrl, boolean z) {
        Intrinsics.checkParameterIsNotNull(imageCacheParent, "imageCacheParent");
        Intrinsics.checkParameterIsNotNull(filterImageUrl, "filterImageUrl");
        File file = new File(imageCacheParent);
        Log.d("deleteFileCache", "videoPath = " + imageCacheParent);
        Log.d("deleteFileCache", "filterImageUrl = " + filterImageUrl);
        String parent = file.getParent();
        Log.d("deleteFileCache", "parent = " + parent);
        File file2 = new File(parent);
        if (z) {
            a0.d(file2);
            return;
        }
        File[] files1 = file2.listFiles(new a(filterImageUrl));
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

    @Override // androidx.work.Worker
    @NotNull
    public ListenableWorker.a s() {
        d inputData = d();
        Intrinsics.checkExpressionValueIsNotNull(inputData, "inputData");
        try {
            String g = inputData.g("imageCacheParent");
            if (g == null) {
                g = "";
            }
            Intrinsics.checkExpressionValueIsNotNull(g, "inputData.getString(\"imageCacheParent\") ?: \"\"");
            boolean a2 = inputData.a("deleteAll", false);
            String g2 = inputData.g("filterImageUrl");
            if (g2 == null) {
                g2 = "";
            }
            Intrinsics.checkExpressionValueIsNotNull(g2, "inputData.getString(\"filterImageUrl\") ?: \"\"");
            if (TextUtils.isEmpty(g)) {
                ListenableWorker.a a3 = ListenableWorker.a.a();
                Intrinsics.checkExpressionValueIsNotNull(a3, "Result.failure()");
                return a3;
            }
            a(g, g2, a2);
            ListenableWorker.a c2 = ListenableWorker.a.c();
            Intrinsics.checkExpressionValueIsNotNull(c2, "Result.success()");
            return c2;
        } catch (Exception unused) {
            ListenableWorker.a a4 = ListenableWorker.a.a();
            Intrinsics.checkExpressionValueIsNotNull(a4, "Result.failure()");
            return a4;
        }
    }
}
