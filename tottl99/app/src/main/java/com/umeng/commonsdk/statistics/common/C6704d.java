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
/* loaded from: classes.dex */
public final class C6704d {

    /* renamed from: a */
    private static C6704d f25146a = null;

    /* renamed from: b */
    private static Context f25147b = null;

    /* renamed from: c */
    private static String f25148c = null;

    /* renamed from: e */
    private static final String f25149e = "mobclick_agent_user_";

    /* renamed from: f */
    private static final String f25150f = "mobclick_agent_header_";

    /* renamed from: g */
    private static final String f25151g = "mobclick_agent_cached_";

    /* renamed from: d */
    private C6705a f25152d;

    /* renamed from: com.umeng.commonsdk.statistics.common.d$a */
    /* loaded from: classes.dex */
    public static class C6705a {

        /* renamed from: a */
        private final int f25153a;

        /* renamed from: b */
        private File f25154b;

        /* renamed from: c */
        private FilenameFilter f25155c;

        public C6705a(Context context) {
            this(context, ".um");
        }

        public C6705a(Context context, String str) {
            this.f25153a = 10;
            this.f25155c = new FilenameFilter() { // from class: com.umeng.commonsdk.statistics.common.d.a.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str2) {
                    return str2.startsWith("um");
                }
            };
            File file = new File(context.getFilesDir(), str);
            this.f25154b = file;
            if (!file.exists() || !this.f25154b.isDirectory()) {
                this.f25154b.mkdir();
            }
        }

        /* renamed from: a */
        public void mo24017a(AbstractC6707b abstractC6707b) {
            File file;
            File[] listFiles = this.f25154b.listFiles(this.f25155c);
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
            abstractC6707b.mo24023a(this.f25154b);
            int length2 = listFiles.length;
            for (int i2 = 0; i2 < length2; i2++) {
                try {
                } catch (Throwable unused) {
                    file = listFiles[i2];
                }
                if (abstractC6707b.mo24024b(listFiles[i2])) {
                    file = listFiles[i2];
                    file.delete();
                }
            }
            abstractC6707b.mo24025c(this.f25154b);
        }

        /* renamed from: a */
        public void mo24018a(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return;
            }
            try {
                HelperUtils.writeFile(new File(this.f25154b, String.format(Locale.US, "um_cache_%d.env", Long.valueOf(System.currentTimeMillis()))), bArr);
            } catch (Exception unused) {
            }
        }

        /* renamed from: a */
        public boolean mo24019a() {
            File[] listFiles = this.f25154b.listFiles();
            return listFiles != null && listFiles.length > 0;
        }

        /* renamed from: b */
        public void mo24020b() {
            File[] listFiles = this.f25154b.listFiles(this.f25155c);
            if (listFiles == null || listFiles.length <= 0) {
                return;
            }
            for (File file : listFiles) {
                file.delete();
            }
        }

        /* renamed from: c */
        public int mo24021c() {
            File[] listFiles = this.f25154b.listFiles(this.f25155c);
            if (listFiles == null || listFiles.length <= 0) {
                return 0;
            }
            return listFiles.length;
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.common.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC6707b {
        /* renamed from: a */
        void mo24023a(File file);

        /* renamed from: b */
        boolean mo24024b(File file);

        /* renamed from: c */
        void mo24025c(File file);
    }

    public C6704d(Context context) {
        this.f25152d = new C6705a(context);
    }

    /* renamed from: a */
    public static synchronized C6704d m29171a(Context context) {
        C6704d c6704d;
        synchronized (C6704d.class) {
            f25147b = context.getApplicationContext();
            f25148c = context.getPackageName();
            if (f25146a == null) {
                f25146a = new C6704d(context);
            }
            c6704d = f25146a;
        }
        return c6704d;
    }

    /* renamed from: f */
    private SharedPreferences m29172f() {
        Context context = f25147b;
        return context.getSharedPreferences(f25149e + f25148c, 0);
    }

    /* renamed from: a */
    public int mo24009a() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f25147b);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("vt", 0);
        }
        return 0;
    }

    /* renamed from: a */
    public void mo24010a(int i) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f25147b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("vt", i).commit();
        }
    }

    /* renamed from: a */
    public void mo24011a(String str) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f25147b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("st", str).commit();
        }
    }

    /* renamed from: a */
    public void mo24012a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor edit = m29172f().edit();
        edit.putString("au_p", str);
        edit.putString("au_u", str2);
        edit.commit();
    }

    /* renamed from: b */
    public String mo24013b() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f25147b);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("st", null);
        }
        return null;
    }

    /* renamed from: c */
    public boolean mo24014c() {
        return UMFrUtils.envelopeFileNumber(f25147b) > 0;
    }

    /* renamed from: d */
    public String[] mo24015d() {
        try {
            SharedPreferences m29172f = m29172f();
            String string = m29172f.getString("au_p", null);
            String string2 = m29172f.getString("au_u", null);
            if (string != null && string2 != null) {
                return new String[]{string, string2};
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: e */
    public void mo24016e() {
        m29172f().edit().remove("au_p").remove("au_u").commit();
    }
}
