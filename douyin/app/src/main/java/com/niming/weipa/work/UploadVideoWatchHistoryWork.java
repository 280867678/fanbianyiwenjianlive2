package com.niming.weipa.work;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.d;
import com.blankj.utilcode.util.LogUtils;
import com.niming.framework.net.Result;
import com.niming.weipa.e.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UploadVideoWatchHistoryWork.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/niming/weipa/work/UploadVideoWatchHistoryWork;", "Landroidx/work/Worker;", "context", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class UploadVideoWatchHistoryWork extends Worker {

    /* compiled from: UploadVideoWatchHistoryWork.kt */
    /* loaded from: classes2.dex */
    public static final class a extends com.niming.weipa.e.a {
        a() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            LogUtils.b("UploadVideoWatchHistoryWork data = " + result.getData() + " , message = " + result.getMessage());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadVideoWatchHistoryWork(@NotNull Context context, @NotNull WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(workerParams, "workerParams");
    }

    @Override // androidx.work.Worker
    @NotNull
    public ListenableWorker.a s() {
        d inputData = d();
        Intrinsics.checkExpressionValueIsNotNull(inputData, "inputData");
        try {
            c.b().a(inputData.a("video_id", 0), inputData.a("duration", 0), inputData.a("is_long", 0), inputData.g("type_ids"), new a());
            ListenableWorker.a a2 = ListenableWorker.a.a();
            Intrinsics.checkExpressionValueIsNotNull(a2, "Result.failure()");
            return a2;
        } catch (Exception unused) {
            ListenableWorker.a b2 = ListenableWorker.a.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "Result.retry()");
            return b2;
        }
    }
}
