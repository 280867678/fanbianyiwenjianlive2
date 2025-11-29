package com.umeng.commonsdk.statistics.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.umeng.commonsdk.statistics.common.d */
/* loaded from: classes2.dex */
public final class C7073d {

    /* renamed from: a */
    private static C7073d f28753a = null;

    /* renamed from: b */
    private static Context f28754b = null;

    /* renamed from: c */
    private static String f28755c = null;

    /* renamed from: e */
    private static final String f28756e = "mobclick_agent_user_";

    /* renamed from: f */
    private static final String f28757f = "mobclick_agent_header_";

    /* renamed from: g */
    private static final String f28758g = "mobclick_agent_cached_";

    /* renamed from: d */
    private C7074a f28759d;

    /* renamed from: com.umeng.commonsdk.statistics.common.d$a */
    /* loaded from: classes2.dex */
    public static class C7074a {

        /* renamed from: a */
        private final int f28760a;

        /* renamed from: b */
        private File f28761b;

        /* renamed from: c */
        private FilenameFilter f28762c;

        public C7074a(Context context) {
            this(context, ".um");
        }

        public C7074a(Context context, String str) {
            this.f28760a = 10;
            this.f28762c = new FilenameFilter() { // from class: com.umeng.commonsdk.statistics.common.d.a.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str2) {
                    return str2.startsWith("um");
                }
            };
            File file = new File(context.getFilesDir(), str);
            this.f28761b = file;
            if (!file.exists() || !this.f28761b.isDirectory()) {
                this.f28761b.mkdir();
            }
        }

        /* renamed from: a */
        public void m3213a(AbstractC7076b abstractC7076b) {
            File file;
            File[] listFiles = this.f28761b.listFiles(this.f28762c);
            if (listFiles != null && listFiles.length >= 10) {
                Arrays.sort(listFiles);
                int length = listFiles.length - 10;
                for (int i = 0; i < length; i++) {
                    listFiles[i].delete();
                }
            }
            if (listFiles == null || listFiles.length <= 0) {
                return;
            }
            abstractC7076b.m3209a(this.f28761b);
            int length2 = listFiles.length;
            for (int i2 = 0; i2 < length2; i2++) {
                try {
                } catch (Throwable unused) {
                    file = listFiles[i2];
                }
                if (abstractC7076b.m3208b(listFiles[i2])) {
                    file = listFiles[i2];
                    file.delete();
                }
            }
            abstractC7076b.m3207c(this.f28761b);
        }

        /* renamed from: a */
        public void m3212a(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return;
            }
            try {
                HelperUtils.writeFile(new File(this.f28761b, String.format(Locale.US, "um_cache_%d.env", Long.valueOf(System.currentTimeMillis()))), bArr);
            } catch (Exception unused) {
            }
        }

        /* renamed from: a */
        public boolean m3214a() {
            File[] listFiles = this.f28761b.listFiles();
            return listFiles != null && listFiles.length > 0;
        }

        /* renamed from: b */
        public void m3211b() {
            File[] listFiles = this.f28761b.listFiles(this.f28762c);
            if (listFiles == null || listFiles.length <= 0) {
                return;
            }
            for (File file : listFiles) {
                file.delete();
            }
        }

        /* renamed from: c */
        public int m3210c() {
            File[] listFiles = this.f28761b.listFiles(this.f28762c);
            if (listFiles == null || listFiles.length <= 0) {
                return 0;
            }
            return listFiles.length;
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.common.d$b */
    /* loaded from: classes2.dex */
    public interface AbstractC7076b {
        /* renamed from: a */
        void m3209a(File file);

        /* renamed from: b */
        boolean m3208b(File file);

        /* renamed from: c */
        void m3207c(File file);
    }

    public C7073d(Context context) {
        this.f28759d = new C7074a(context);
    }

    /* renamed from: a */
    public static synchronized C7073d m3222a(Context context) {
        C7073d c7073d;
        synchronized (C7073d.class) {
            f28754b = context.getApplicationContext();
            f28755c = context.getPackageName();
            if (f28753a == null) {
                f28753a = new C7073d(context);
            }
            c7073d = f28753a;
        }
        return c7073d;
    }

    /* renamed from: f */
    private SharedPreferences m3215f() {
        Context context = f28754b;
        return context.getSharedPreferences(f28756e + f28755c, 0);
    }

    /* renamed from: a */
    public int m3224a() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f28754b);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("vt", 0);
        }
        return 0;
    }

    /* renamed from: a */
    public void m3223a(int i) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f28754b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("vt", i).commit();
        }
    }

    /* renamed from: a */
    public void m3221a(String str) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f28754b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("st", str).commit();
        }
    }

    /* renamed from: a */
    public void m3220a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor edit = m3215f().edit();
        edit.putString("au_p", str);
        edit.putString("au_u", str2);
        edit.commit();
    }

    /* renamed from: b */
    public String m3219b() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f28754b);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("st", null);
        }
        return null;
    }

    /* renamed from: c */
    public boolean m3218c() {
        return UMFrUtils.envelopeFileNumber(f28754b) > 0;
    }

    /* renamed from: d */
    public String[] m3217d() {
        try {
            SharedPreferences m3215f = m3215f();
            String string = m3215f.getString("au_p", null);
            String string2 = m3215f.getString("au_u", null);
            if (string != null && string2 != null) {
                return new String[]{string, string2};
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: e */
    public void m3216e() {
        m3215f().edit().remove("au_p").remove("au_u").commit();
    }
}
