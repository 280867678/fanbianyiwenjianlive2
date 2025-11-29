package com.tencent.open.p413a;

import android.annotation.SuppressLint;
import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import java.text.SimpleDateFormat;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.a.d */
/* loaded from: classes.dex */
public class C4189d {

    /* compiled from: ProGuard */
    /* renamed from: com.tencent.open.a.d$a */
    /* loaded from: classes.dex */
    public static final class C4190a {
        /* renamed from: a */
        public static final boolean m5610a(int i, int i2) {
            return i2 == (i & i2);
        }
    }

    /* compiled from: ProGuard */
    /* renamed from: com.tencent.open.a.d$d */
    /* loaded from: classes.dex */
    public static final class C4193d {
        @SuppressLint({"SimpleDateFormat"})
        /* renamed from: a */
        public static SimpleDateFormat m5600a(String str) {
            return new SimpleDateFormat(str);
        }
    }

    /* compiled from: ProGuard */
    /* renamed from: com.tencent.open.a.d$b */
    /* loaded from: classes.dex */
    public static final class C4191b {
        /* renamed from: a */
        public static boolean m5609a() {
            String externalStorageState = Environment.getExternalStorageState();
            return "mounted".equals(externalStorageState) || "mounted_ro".equals(externalStorageState);
        }

        /* renamed from: b */
        public static C4192c m5608b() {
            if (!m5609a()) {
                return null;
            }
            return C4192c.m5602b(Environment.getExternalStorageDirectory());
        }
    }

    /* compiled from: ProGuard */
    /* renamed from: com.tencent.open.a.d$c */
    /* loaded from: classes.dex */
    public static class C4192c {

        /* renamed from: a */
        private File f18893a;

        /* renamed from: b */
        private long f18894b;

        /* renamed from: c */
        private long f18895c;

        /* renamed from: a */
        public File m5607a() {
            return this.f18893a;
        }

        /* renamed from: a */
        public void m5605a(File file) {
            this.f18893a = file;
        }

        /* renamed from: b */
        public long m5604b() {
            return this.f18894b;
        }

        /* renamed from: a */
        public void m5606a(long j) {
            this.f18894b = j;
        }

        /* renamed from: c */
        public long m5601c() {
            return this.f18895c;
        }

        /* renamed from: b */
        public void m5603b(long j) {
            this.f18895c = j;
        }

        /* renamed from: b */
        public static C4192c m5602b(File file) {
            StatFs statFs;
            C4192c cVar = new C4192c();
            cVar.m5605a(file);
            long blockSize = new StatFs(file.getAbsolutePath()).getBlockSize();
            cVar.m5606a(statFs.getBlockCount() * blockSize);
            cVar.m5603b(statFs.getAvailableBlocks() * blockSize);
            return cVar;
        }

        public String toString() {
            return String.format("[%s : %d / %d]", m5607a().getAbsolutePath(), Long.valueOf(m5601c()), Long.valueOf(m5604b()));
        }
    }
}
