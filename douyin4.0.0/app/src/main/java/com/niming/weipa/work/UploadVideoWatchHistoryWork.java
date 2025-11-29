package com.niming.weipa.work;

import android.content.Context;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.LogUtils;
import com.niming.framework.net.Result;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UploadVideoWatchHistoryWork.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/work/UploadVideoWatchHistoryWork;", "Landroidx/work/Worker;", "context", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class UploadVideoWatchHistoryWork extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadVideoWatchHistoryWork(@NotNull Context context, @NotNull WorkerParameters workerParams) {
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
            HttpHelper2.m11293a().m11292a(inputData.m34905a("video_id", 0), inputData.m34905a("duration", 0), inputData.m34905a("is_long", 0), inputData.m34887g("type_ids"), new C6638a());
            ListenableWorker.AbstractC1286a c = ListenableWorker.AbstractC1286a.m34986c();
            Intrinsics.checkExpressionValueIsNotNull(c, "Result.failure()");
            return c;
        } catch (Exception unused) {
            ListenableWorker.AbstractC1286a b = ListenableWorker.AbstractC1286a.m34988b();
            Intrinsics.checkExpressionValueIsNotNull(b, "Result.retry()");
            return b;
        }
    }

    /* compiled from: UploadVideoWatchHistoryWork.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/work/UploadVideoWatchHistoryWork$doWork$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.work.UploadVideoWatchHistoryWork$a */
    /* loaded from: classes2.dex */
    public static final class C6638a extends AbsHttpCallback {
        C6638a() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            LogUtils.m31413b("UploadVideoWatchHistoryWork data = " + result.getData() + " , message = " + result.getMessage());
        }
    }
}
