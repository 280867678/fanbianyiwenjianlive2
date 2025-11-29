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
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.PostWorkEvent;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p297db.PostWorkUtil;
import java.util.List;
import java.util.UUID;
import okhttp3.C7483ad;

/* loaded from: classes2.dex */
public class SumitDataWork extends Worker {
    public SumitDataWork(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    @NonNull
    /* renamed from: s */
    public ListenableWorker.AbstractC1286a mo6042s() {
        C7483ad a;
        String g = m35002c().m34887g(PostWorkUtil.WORK_PARAMS_KEY);
        UUID b = m35003b();
        Log.d("postwork", "===SumitDataWork:" + b + "postWorkId：" + g);
        StringBuilder sb = new StringBuilder();
        sb.append(g);
        sb.append("");
        PostWork byId = PostWorkUtil.getById(sb.toString());
        Log.d("postwork", "===SumitDataWork:" + JSONUtil.m12170a(byId));
        if (byId == null) {
            return ListenableWorker.AbstractC1286a.m34986c();
        }
        if (TextUtils.isEmpty(byId.getRemoteCover()) || TextUtils.isEmpty(byId.getRemoteVideoName()) || TextUtils.isEmpty(byId.getRemoteVideoPath())) {
            byId.setStatus(3);
            PostWorkUtil.update(byId);
            Log.d("postwork", "===提交视频失败了");
            return ListenableWorker.AbstractC1286a.m34990a();
        }
        try {
            String content = byId.getContent();
            String topic_id = byId.getTopic_id();
            String remoteCover = byId.getRemoteCover();
            long duration = byId.getDuration();
            byId.getRemoteVideoName();
            String remoteVideoPath = byId.getRemoteVideoPath();
            String type = byId.getType();
            int coins = byId.getCoins();
            StringBuilder sb2 = new StringBuilder();
            if (type != null) {
                List b2 = JSONUtil.m12168b(type, LabelTagInfoModel.class);
                for (int i = 0; i < b2.size(); i++) {
                    if (i == b2.size() - 1) {
                        sb2.append(((LabelTagInfoModel) b2.get(i)).getId());
                    } else {
                        sb2.append(((LabelTagInfoModel) b2.get(i)).getId());
                        sb2.append(",");
                    }
                }
            }
            HttpHelper2 a2 = HttpHelper2.m11293a();
            a = a2.m11271a(topic_id, coins, content, remoteCover, duration + "", sb2.toString(), remoteVideoPath);
        } catch (Exception e) {
            byId.setStatus(3);
            PostWorkUtil.update(byId);
            Log.d("postwork", "===提交视频失败了" + e.getLocalizedMessage());
        }
        if (a == null) {
            throw new Exception("");
        } else if (a.m1850d()) {
            Result result = (Result) JSONUtil.m12169a(a.m1846h().m1810h(), Result.class);
            if (!ObjectUtils.m30698b(result)) {
                throw new Exception("");
            } else if (result.isOk()) {
                byId.setStatus(2);
                byId.setWorkId(result.getResult());
                PostWorkUtil.update(byId);
                Log.d("postwork", "===提交视频成功");
                EventUtils.m12180c(new PostWorkEvent(3));
                return ListenableWorker.AbstractC1286a.m34990a();
            } else {
                throw new Exception("");
            }
        } else {
            throw new Exception("");
        }
    }
}
