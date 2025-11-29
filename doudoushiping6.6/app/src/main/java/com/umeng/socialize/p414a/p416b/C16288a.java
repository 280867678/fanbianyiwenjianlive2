package com.umeng.socialize.p414a.p416b;

import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16508g;
import java.io.File;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: com.umeng.socialize.a.b.a */
/* loaded from: classes5.dex */
public class C16288a {
    /* renamed from: a */
    public static void m23302a() {
        if (Environment.getExternalStorageDirectory() != null && !TextUtils.isEmpty(Environment.getExternalStorageDirectory().getPath())) {
            C16292c.f50770d = Environment.getExternalStorageDirectory().getPath() + File.separator + C16292c.f50771e + File.separator;
        } else {
            C16292c.f50770d = Environment.getDataDirectory().getPath() + File.separator + C16292c.f50771e + File.separator;
        }
        File file = new File(C16292c.f50770d);
        if (!file.exists()) {
            file.mkdir();
        }
        try {
            m23301a(C16292c.f50770d);
        } catch (Exception e) {
            C16504c.m22575c(C16508g.f51772e + e.toString());
        }
    }

    /* renamed from: a */
    private static void m23301a(String str) {
        File[] listFiles = new File(str).listFiles();
        if (!(listFiles == null || listFiles.length == 0)) {
            int i = 0;
            for (File file : listFiles) {
                i = (int) (i + file.length());
            }
            if (i > 0 || 40 > m23299c()) {
                Arrays.sort(listFiles, new C16290a());
                for (File file2 : listFiles) {
                    file2.delete();
                }
            }
        }
    }

    /* renamed from: c */
    private static int m23299c() {
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        double availableBlocks = statFs.getAvailableBlocks();
        double blockSize = statFs.getBlockSize();
        Double.isNaN(availableBlocks);
        Double.isNaN(blockSize);
        return (int) ((availableBlocks * blockSize) / 1048576.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.socialize.a.b.a$a */
    /* loaded from: classes5.dex */
    public static class C16290a implements Comparator<File> {
        private C16290a() {
        }

        /* renamed from: a */
        public int compare(File file, File file2) {
            if (file.lastModified() > file2.lastModified()) {
                return 1;
            }
            return file.lastModified() == file2.lastModified() ? 0 : -1;
        }
    }

    /* renamed from: b */
    public static void m23300b() {
        m23302a();
    }
}
