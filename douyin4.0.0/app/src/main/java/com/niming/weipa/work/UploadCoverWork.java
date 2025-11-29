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
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p297db.PostWorkUtil;
import java.io.File;
import okhttp3.C7483ad;

/* loaded from: classes2.dex */
public class UploadCoverWork extends Worker {
    public UploadCoverWork(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    @NonNull
    /* renamed from: s */
    public ListenableWorker.AbstractC1286a mo6042s() {
        C7483ad a;
        String g = m35002c().m34887g(PostWorkUtil.WORK_PARAMS_KEY);
        Log.d("postwork", "===UploadCoverWork: postWorkId：" + g);
        final PostWork byId = PostWorkUtil.getById(g + "");
        Log.d("postwork", "===UploadCoverWork:" + JSONUtil.m12170a(byId));
        if (byId == null) {
            return ListenableWorker.AbstractC1286a.m34986c();
        }
        if (byId.getVideoProgress() < 100 || TextUtils.isEmpty(byId.getRemoteVideoName()) || TextUtils.isEmpty(byId.getRemoteVideoPath())) {
            return ListenableWorker.AbstractC1286a.m34989a(new Data.C1300a().m34877a(PostWorkUtil.WORK_PARAMS_KEY, g).m34885a());
        }
        if (byId.getCoverProgress() >= 100 && !TextUtils.isEmpty(byId.getRemoteCover())) {
            return ListenableWorker.AbstractC1286a.m34989a(new Data.C1300a().m34877a(PostWorkUtil.WORK_PARAMS_KEY, g).m34885a());
        }
        try {
            a = HttpHelper2.m11293a().m11276a(new File(byId.getLocalCover()), "uc", new ProgressRequestBody.AbstractC5028b() { // from class: com.niming.weipa.work.UploadCoverWork.1
                @Override // com.lzy.okgo.request.base.ProgressRequestBody.AbstractC5028b
                /* renamed from: a */
                public void mo6041a(Progress progress) {
                    Log.d("postwork", "===" + JSONUtil.m12170a(progress));
                    long coverSize = byId.getCoverSize() + byId.getVideoSize();
                    PostWork postWork = byId;
                    postWork.setProgress((int) ((((double) (postWork.getVideoSize() + progress.currentSize)) / ((double) coverSize)) * 100.0d));
                    byId.setCoverProgress((int) (progress.fraction * 100.0f));
                    PostWorkUtil.update(byId);
                }
            });
        } catch (Exception e) {
            byId.setStatus(3);
            PostWorkUtil.update(byId);
            Log.d("postwork", "===上传封面失败了" + e.getLocalizedMessage());
        }
        if (a == null) {
            throw new Exception("");
        } else if (a.m1850d()) {
            Result result = (Result) JSONUtil.m12169a(a.m1846h().m1810h(), Result.class);
            if (ObjectUtils.m30698b(result)) {
                if (result.isOk()) {
                    byId.setStatus(1);
                    byId.setCoverProgress(100);
                    byId.setProgress(100);
                    String replaceAll = result.getResultStr("file_path").replaceAll("\"", "");
                    byId.setRemoteCover(replaceAll);
                    Log.d("postwork", "===file_path = " + replaceAll);
                    PostWorkUtil.update(byId);
                }
                return ListenableWorker.AbstractC1286a.m34989a(new Data.C1300a().m34877a(PostWorkUtil.WORK_PARAMS_KEY, g).m34885a());
            }
            throw new Exception("");
        } else {
            throw new Exception("");
        }
    }
}
