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
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.utils.AESUtils;
import java.io.File;
import okhttp3.C7483ad;

/* loaded from: classes2.dex */
public class UploadLogWork extends Worker {
    public UploadLogWork(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    @NonNull
    /* renamed from: s */
    public ListenableWorker.AbstractC1286a mo6042s() {
        try {
            String g = m35002c().m34887g("file_name");
            File file = new File(g);
            if (!file.exists()) {
                return ListenableWorker.AbstractC1286a.m34986c();
            }
            String b = FileIOUtils.m28877b(g);
            LogUtils.m31414b("logwork", "=====日志上传服务器开始:" + b);
            C7483ad b2 = HttpHelper2.m11293a().m11251b(EncodeUtils.m28999a(b));
            LogUtils.m31414b("logwork", "=====日志上传服务器返回数据:");
            if (b2 == null) {
                LogUtils.m31414b("logwork", "=====日志上传失败3:" + g);
                return ListenableWorker.AbstractC1286a.m34988b();
            } else if (b2.m1850d()) {
                Result result = (Result) JSONUtil.m12169a(b2.m1846h().m1810h(), Result.class);
                if (ObjectUtils.m30698b(result)) {
                    String result2 = result.getResult();
                    LogUtils.m31413b("===decrypt resultResult:" + result2);
                    String b3 = EncodeUtils.m28996b(result2);
                    LogUtils.m31413b("===decrypt resultResult urlDecode:" + b3);
                    String a = AESUtils.m6659a(b3);
                    LogUtils.m31413b("===decrypt:" + a);
                    result.setResult(a);
                }
                if (ObjectUtils.m30698b(result)) {
                    if (result.isOk()) {
                        LogUtils.m31414b("logwork", "=====日志上传成功:" + g);
                        boolean delete = file.delete();
                        LogUtils.m31414b("logwork", "=====日志上传成功删除:" + delete);
                    }
                    return ListenableWorker.AbstractC1286a.m34986c();
                }
                LogUtils.m31414b("logwork", "=====日志上传失败1:" + g);
                return ListenableWorker.AbstractC1286a.m34988b();
            } else {
                LogUtils.m31414b("logwork", "=====日志上传失败2:" + g);
                return ListenableWorker.AbstractC1286a.m34988b();
            }
        } catch (Exception unused) {
            return ListenableWorker.AbstractC1286a.m34988b();
        }
    }
}
