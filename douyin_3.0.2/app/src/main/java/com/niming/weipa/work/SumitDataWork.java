package com.niming.weipa.work;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.PostWorkEvent;
import com.niming.weipa.model.VideoType;
import com.niming.weipa.p272d.HttpHelper;
import com.niming.weipa.p273db.PostWorkUtil;
import com.niming.weipa.utils.L;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import okhttp3.C6415ad;

/* loaded from: classes2.dex */
public class SumitDataWork extends Worker {
    public SumitDataWork(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    @NonNull
    /* renamed from: r */
    public ListenableWorker.AbstractC1103a mo6118r() {
        C6415ad a;
        String f = m31019c().m30920f(PostWorkUtil.WORK_PARAMS_KEY);
        UUID b = m31020b();
        Log.d("postwork", "===SumitDataWork:" + b + "postWorkId：" + f);
        StringBuilder sb = new StringBuilder();
        sb.append(f);
        sb.append("");
        PostWork byId = PostWorkUtil.getById(sb.toString());
        Log.d("postwork", "===SumitDataWork:" + JSONUtil.m9780a(byId));
        if (TextUtils.isEmpty(byId.getRemoteCover()) || TextUtils.isEmpty(byId.getRemoteVideoName()) || TextUtils.isEmpty(byId.getRemoteVideoPath())) {
            byId.setStatus(3);
            PostWorkUtil.update(byId);
            Log.d("postwork", "===提交视频失败了");
            return ListenableWorker.AbstractC1103a.m31006a();
        }
        try {
            String content = byId.getContent();
            String topic_id = byId.getTopic_id();
            String remoteCover = byId.getRemoteCover();
            long duration = byId.getDuration();
            String remoteVideoName = byId.getRemoteVideoName();
            String remoteVideoPath = byId.getRemoteVideoPath();
            int coins = byId.getCoins();
            L.m6387a("SumitDataWork", "coins = " + coins);
            List<VideoType> b2 = JSONUtil.m9778b(byId.getType(), VideoType.class);
            ArrayList arrayList = new ArrayList();
            for (VideoType videoType : b2) {
                arrayList.add(videoType.getId());
            }
            a = HttpHelper.m9008a().m8990a(content, remoteCover, duration, arrayList, remoteVideoName, remoteVideoPath, topic_id, coins);
        } catch (Exception e) {
            byId.setStatus(3);
            PostWorkUtil.update(byId);
            Log.d("postwork", "===提交视频失败了" + e.getLocalizedMessage());
        }
        if (a == null) {
            throw new Exception("");
        } else if (a.m1850d()) {
            Result result = (Result) JSONUtil.m9779a(a.m1846h().m1810h(), Result.class);
            if (!ObjectUtils.m27072b(result)) {
                throw new Exception("");
            } else if (result.isOk()) {
                byId.setStatus(2);
                byId.setWorkId(result.getResult());
                PostWorkUtil.update(byId);
                EventUtils.m9790c(new PostWorkEvent(3));
                return ListenableWorker.AbstractC1103a.m31006a();
            } else {
                throw new Exception("");
            }
        } else {
            throw new Exception("");
        }
    }
}
