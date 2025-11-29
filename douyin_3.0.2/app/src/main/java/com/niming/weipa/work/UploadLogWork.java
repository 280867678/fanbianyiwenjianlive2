package com.niming.weipa.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.blankj.utilcode.util.EncodeUtils;
import com.blankj.utilcode.util.FileIOUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.utils.AESUtils;
import java.io.File;
import okhttp3.C6415ad;

/* loaded from: classes2.dex */
public class UploadLogWork extends Worker {
    public UploadLogWork(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    @NonNull
    /* renamed from: r */
    public ListenableWorker.AbstractC1103a mo6118r() {
        try {
            String f = m31019c().m30920f("file_name");
            File file = new File(f);
            if (!file.exists()) {
                return ListenableWorker.AbstractC1103a.m31002c();
            }
            String b = FileIOUtils.m25859b(f);
            LogUtils.m27672b("logwork", "=====日志上传服务器开始:" + b);
            C6415ad b2 = HttpHelper2.m8877a().m8856b(EncodeUtils.m25977a(b));
            LogUtils.m27672b("logwork", "=====日志上传服务器返回数据:");
            if (b2 == null) {
                LogUtils.m27672b("logwork", "=====日志上传失败3:" + f);
                return ListenableWorker.AbstractC1103a.m31004b();
            } else if (b2.m1850d()) {
                Result result = (Result) JSONUtil.m9779a(b2.m1846h().m1810h(), Result.class);
                if (ObjectUtils.m27072b(result)) {
                    String result2 = result.getResult();
                    LogUtils.m27671b("===decrypt resultResult:" + result2);
                    String b3 = EncodeUtils.m25974b(result2);
                    LogUtils.m27671b("===decrypt resultResult urlDecode:" + b3);
                    String a = AESUtils.m6497a(b3);
                    LogUtils.m27671b("===decrypt:" + a);
                    result.setResult(a);
                }
                if (ObjectUtils.m27072b(result)) {
                    if (result.isOk()) {
                        LogUtils.m27672b("logwork", "=====日志上传成功:" + f);
                        boolean delete = file.delete();
                        LogUtils.m27672b("logwork", "=====日志上传成功删除:" + delete);
                    }
                    return ListenableWorker.AbstractC1103a.m31002c();
                }
                LogUtils.m27672b("logwork", "=====日志上传失败1:" + f);
                return ListenableWorker.AbstractC1103a.m31004b();
            } else {
                LogUtils.m27672b("logwork", "=====日志上传失败2:" + f);
                return ListenableWorker.AbstractC1103a.m31004b();
            }
        } catch (Exception unused) {
            return ListenableWorker.AbstractC1103a.m31004b();
        }
    }
}
