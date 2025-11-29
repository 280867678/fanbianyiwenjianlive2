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
public final class C6731d {

    /* renamed from: a */
    private static C6731d f27995a = null;

    /* renamed from: b */
    private static Context f27996b = null;

    /* renamed from: c */
    private static String f27997c = null;

    /* renamed from: e */
    private static final String f27998e = "mobclick_agent_user_";

    /* renamed from: f */
    private static final String f27999f = "mobclick_agent_header_";

    /* renamed from: g */
    private static final String f28000g = "mobclick_agent_cached_";

    /* renamed from: d */
    private C6732a f28001d;

    /* renamed from: com.umeng.commonsdk.statistics.common.d$a */
    /* loaded from: classes.dex */
    public static class C6732a {

        /* renamed from: a */
        private final int f28002a;

        /* renamed from: b */
        private File f28003b;

        /* renamed from: c */
        private FilenameFilter f28004c;

        public C6732a(Context context) {
            this(context, ".um");
        }

        public C6732a(Context context, String str) {
            this.f28002a = 10;
            this.f28004c = new FilenameFilter() { // from class: com.umeng.commonsdk.statistics.common.d.a.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str2) {
                    return str2.startsWith("um");
                }
            };
            File file = new File(context.getFilesDir(), str);
            this.f28003b = file;
            if (!file.exists() || !this.f28003b.isDirectory()) {
                this.f28003b.mkdir();
            }
        }

        /* renamed from: a */
        public void m3084a(AbstractC6734b abstractC6734b) {
            File file;
            File[] listFiles = this.f28003b.listFiles(this.f28004c);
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
            abstractC6734b.m3080a(this.f28003b);
            int length2 = listFiles.length;
            for (int i2 = 0; i2 < length2; i2++) {
                try {
                } catch (Throwable unused) {
                    file = listFiles[i2];
                }
                if (abstractC6734b.m3079b(listFiles[i2])) {
                    file = listFiles[i2];
                    file.delete();
                }
            }
            abstractC6734b.m3078c(this.f28003b);
        }

        /* renamed from: a */
        public void m3083a(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return;
            }
            try {
                HelperUtils.writeFile(new File(this.f28003b, String.format(Locale.US, "um_cache_%d.env", Long.valueOf(System.currentTimeMillis()))), bArr);
            } catch (Exception unused) {
            }
        }

        /* renamed from: a */
        public boolean m3085a() {
            File[] listFiles = this.f28003b.listFiles();
            return listFiles != null && listFiles.length > 0;
        }

        /* renamed from: b */
        public void m3082b() {
            File[] listFiles = this.f28003b.listFiles(this.f28004c);
            if (listFiles == null || listFiles.length <= 0) {
                return;
            }
            for (File file : listFiles) {
                file.delete();
            }
        }

        /* renamed from: c */
        public int m3081c() {
            File[] listFiles = this.f28003b.listFiles(this.f28004c);
            if (listFiles == null || listFiles.length <= 0) {
                return 0;
            }
            return listFiles.length;
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.common.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC6734b {
        /* renamed from: a */
        void m3080a(File file);

        /* renamed from: b */
        boolean m3079b(File file);

        /* renamed from: c */
        void m3078c(File file);
    }

    public C6731d(Context context) {
        this.f28001d = new C6732a(context);
    }

    /* renamed from: a */
    public static synchronized C6731d m3093a(Context context) {
        C6731d c6731d;
        synchronized (C6731d.class) {
            f27996b = context.getApplicationContext();
            f27997c = context.getPackageName();
            if (f27995a == null) {
                f27995a = new C6731d(context);
            }
            c6731d = f27995a;
        }
        return c6731d;
    }

    /* renamed from: f */
    private SharedPreferences m3086f() {
        Context context = f27996b;
        return context.getSharedPreferences(f27998e + f27997c, 0);
    }

    /* renamed from: a */
    public int m3095a() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f27996b);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("vt", 0);
        }
        return 0;
    }

    /* renamed from: a */
    public void m3094a(int i) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f27996b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("vt", i).commit();
        }
    }

    /* renamed from: a */
    public void m3092a(String str) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f27996b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("st", str).commit();
        }
    }

    /* renamed from: a */
    public void m3091a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor edit = m3086f().edit();
        edit.putString("au_p", str);
        edit.putString("au_u", str2);
        edit.commit();
    }

    /* renamed from: b */
    public String m3090b() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f27996b);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("st", null);
        }
        return null;
    }

    /* renamed from: c */
    public boolean m3089c() {
        return UMFrUtils.envelopeFileNumber(f27996b) > 0;
    }

    /* renamed from: d */
    public String[] m3088d() {
        try {
            SharedPreferences m3086f = m3086f();
            String string = m3086f.getString("au_p", null);
            String string2 = m3086f.getString("au_u", null);
            if (string != null && string2 != null) {
                return new String[]{string, string2};
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: e */
    public void m3087e() {
        m3086f().edit().remove("au_p").remove("au_u").commit();
    }
}
