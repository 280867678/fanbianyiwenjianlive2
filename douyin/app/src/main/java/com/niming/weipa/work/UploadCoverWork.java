package com.niming.weipa.work;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.d;
import com.blankj.utilcode.util.k0;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.request.base.b;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.weipa.db.PostWorkUtil;
import com.niming.weipa.e.c;
import com.niming.weipa.model.PostWork;
import java.io.File;
import okhttp3.d0;

/* loaded from: classes2.dex */
public class UploadCoverWork extends Worker {

    /* loaded from: classes2.dex */
    class a implements b.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PostWork f9395a;

        a(PostWork postWork) {
            this.f9395a = postWork;
        }

        @Override // com.lzy.okgo.request.base.b.c
        public void uploadProgress(Progress progress) {
            Log.d("postwork", "===" + g.a(progress));
            long coverSize = this.f9395a.getCoverSize() + this.f9395a.getVideoSize();
            PostWork postWork = this.f9395a;
            postWork.setProgress((int) ((((double) (postWork.getVideoSize() + progress.currentSize)) / ((double) coverSize)) * 100.0d));
            this.f9395a.setCoverProgress((int) (progress.fraction * 100.0f));
            PostWorkUtil.update(this.f9395a);
        }
    }

    public UploadCoverWork(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    @NonNull
    public ListenableWorker.a s() {
        d0 a2;
        String g = d().g(PostWorkUtil.WORK_PARAMS_KEY);
        Log.d("postwork", "===UploadCoverWork: postWorkId：" + g);
        PostWork byId = PostWorkUtil.getById(g + "");
        Log.d("postwork", "===UploadCoverWork:" + g.a(byId));
        if (byId == null) {
            return ListenableWorker.a.a();
        }
        if (byId.getVideoProgress() < 100 || TextUtils.isEmpty(byId.getRemoteVideoName()) || TextUtils.isEmpty(byId.getRemoteVideoPath())) {
            return ListenableWorker.a.b(new d.a().a(PostWorkUtil.WORK_PARAMS_KEY, g).a());
        }
        if (byId.getCoverProgress() >= 100 && !TextUtils.isEmpty(byId.getRemoteCover())) {
            return ListenableWorker.a.b(new d.a().a(PostWorkUtil.WORK_PARAMS_KEY, g).a());
        }
        try {
            a2 = c.b().a(new File(byId.getLocalCover()), "uc", new a(byId));
        } catch (Exception e) {
            byId.setStatus(3);
            PostWorkUtil.update(byId);
            Log.d("postwork", "===上传封面失败了" + e.getLocalizedMessage());
        }
        if (a2 == null) {
            throw new Exception("");
        } else if (a2.Y()) {
            Result result = (Result) g.b(a2.Q().W(), Result.class);
            if (k0.c(result)) {
                if (result.isOk()) {
                    byId.setStatus(1);
                    byId.setCoverProgress(100);
                    byId.setProgress(100);
                    String replaceAll = result.getResultStr("file_path").replaceAll("\"", "");
                    byId.setRemoteCover(replaceAll);
                    Log.d("postwork", "===file_path = " + replaceAll);
                    PostWorkUtil.update(byId);
                }
                return ListenableWorker.a.b(new d.a().a(PostWorkUtil.WORK_PARAMS_KEY, g).a());
            }
            throw new Exception("");
        } else {
            throw new Exception("");
        }
    }
}
