package com.niming.weipa.work;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.blankj.utilcode.util.ObjectUtils;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.request.base.ProgressRequestBody;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.p272d.HttpHelper;
import com.niming.weipa.p273db.PostWorkUtil;
import java.io.File;
import okhttp3.C6415ad;

/* loaded from: classes2.dex */
public class UploadCoverWork extends Worker {
    public UploadCoverWork(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    @NonNull
    /* renamed from: r */
    public ListenableWorker.AbstractC1103a mo6118r() {
        C6415ad c;
        String f = m31019c().m30920f(PostWorkUtil.WORK_PARAMS_KEY);
        Log.d("postwork", "===UploadCoverWork: postWorkId：" + f);
        final PostWork byId = PostWorkUtil.getById(f + "");
        Log.d("postwork", "===UploadCoverWork:" + JSONUtil.m9780a(byId));
        if (byId.getVideoProgress() < 100 || TextUtils.isEmpty(byId.getRemoteVideoName()) || TextUtils.isEmpty(byId.getRemoteVideoPath())) {
            return ListenableWorker.AbstractC1103a.m31005a(new Data.C1116a().m30911a(PostWorkUtil.WORK_PARAMS_KEY, f).m30918a());
        }
        if (byId.getCoverProgress() >= 100 && !TextUtils.isEmpty(byId.getRemoteCover())) {
            return ListenableWorker.AbstractC1103a.m31005a(new Data.C1116a().m30911a(PostWorkUtil.WORK_PARAMS_KEY, f).m30918a());
        }
        try {
            c = HttpHelper.m9008a().m8963c(new File(byId.getLocalCover()), new ProgressRequestBody.AbstractC4639b() { // from class: com.niming.weipa.work.UploadCoverWork.1
                @Override // com.lzy.okgo.request.base.ProgressRequestBody.AbstractC4639b
                /* renamed from: a */
                public void mo6117a(Progress progress) {
                    Log.d("postwork", "===" + JSONUtil.m9780a(progress));
                    long coverSize = byId.getCoverSize() + byId.getVideoSize();
                    PostWork postWork = byId;
                    postWork.setProgress((int) (((postWork.getVideoSize() + progress.currentSize) / coverSize) * 100));
                    byId.setCoverProgress((int) (progress.fraction * 100.0f));
                    PostWorkUtil.update(byId);
                }
            });
        } catch (Exception e) {
            byId.setStatus(3);
            PostWorkUtil.update(byId);
            Log.d("postwork", "===上传封面失败了" + e.getLocalizedMessage());
        }
        if (c == null) {
            throw new Exception("");
        } else if (c.m1850d()) {
            Result result = (Result) JSONUtil.m9779a(c.m1846h().m1810h(), Result.class);
            if (ObjectUtils.m27072b(result)) {
                if (result.isOk()) {
                    byId.setStatus(1);
                    byId.setCoverProgress(100);
                    byId.setProgress(100);
                    byId.setRemoteCover(result.getResult().replaceAll("\"", ""));
                    PostWorkUtil.update(byId);
                }
                return ListenableWorker.AbstractC1103a.m31005a(new Data.C1116a().m30911a(PostWorkUtil.WORK_PARAMS_KEY, f).m30918a());
            }
            throw new Exception("");
        } else {
            throw new Exception("");
        }
    }
}
