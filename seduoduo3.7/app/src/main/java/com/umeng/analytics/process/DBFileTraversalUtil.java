package com.umeng.analytics.process;

import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public class DBFileTraversalUtil {

    /* renamed from: a */
    public static ExecutorService f34260a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    public static FileLockUtil f34261b = new FileLockUtil();

    /* renamed from: com.umeng.analytics.process.DBFileTraversalUtil$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4983a {
        /* renamed from: a */
        void mo7149a();
    }

    /* renamed from: a */
    public static void m7172a(String str, final FileLockCallback fileLockCallback, final AbstractC4983a aVar) {
        final File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            f34260a.execute(new Runnable() { // from class: com.umeng.analytics.process.DBFileTraversalUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    File[] listFiles;
                    try {
                        for (File file2 : file.listFiles()) {
                            if (file2.getName().endsWith(".db")) {
                                DBFileTraversalUtil.f34261b.m6338a(file2, fileLockCallback);
                                UMRTLog.m7104c("MobclickRT", "--->>> file: " + file2.getName());
                            }
                        }
                        if (aVar != null) {
                            aVar.mo7149a();
                        }
                    } catch (Throwable unused) {
                    }
                    UMRTLog.m7104c("MobclickRT", "--->>> end *** ");
                }
            });
        }
    }
}
