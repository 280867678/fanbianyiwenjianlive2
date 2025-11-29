package com.umeng.analytics.process;

import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class DBFileTraversalUtil {

    /* renamed from: a */
    private static ExecutorService f26833a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private static FileLockUtil f26834b = new FileLockUtil();

    /* renamed from: com.umeng.analytics.process.DBFileTraversalUtil$a */
    /* loaded from: classes.dex */
    public interface AbstractC6605a {
        /* renamed from: a */
        void mo3464a();
    }

    public static void traverseDBFiles(String str, final FileLockCallback fileLockCallback, final AbstractC6605a abstractC6605a) {
        final File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return;
        }
        f26833a.execute(new Runnable() { // from class: com.umeng.analytics.process.DBFileTraversalUtil.1
            @Override // java.lang.Runnable
            public void run() {
                File[] listFiles;
                try {
                    for (File file2 : file.listFiles()) {
                        if (file2.getName().endsWith(AbstractC6609a.f26856d)) {
                            DBFileTraversalUtil.f26834b.doFileOperateion(file2, fileLockCallback);
                            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> file: " + file2.getName());
                        }
                    }
                    AbstractC6605a abstractC6605a2 = abstractC6605a;
                    if (abstractC6605a2 != null) {
                        abstractC6605a2.mo3464a();
                    }
                } catch (Throwable unused) {
                }
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> end *** ");
            }
        });
    }
}
