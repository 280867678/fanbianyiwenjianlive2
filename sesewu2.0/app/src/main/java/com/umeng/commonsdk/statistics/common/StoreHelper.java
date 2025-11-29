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
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.statistics.common.d */
/* loaded from: classes.dex */
public final class StoreHelper {

    /* renamed from: a */
    private static StoreHelper f4606a = null;

    /* renamed from: b */
    private static Context f4607b = null;

    /* renamed from: c */
    private static String f4608c = null;

    /* renamed from: e */
    private static final String f4609e = "mobclick_agent_user_";

    /* renamed from: f */
    private static final String f4610f = "mobclick_agent_header_";

    /* renamed from: g */
    private static final String f4611g = "mobclick_agent_cached_";

    /* renamed from: d */
    private C0727a f4612d;

    /* compiled from: StoreHelper.java */
    /* renamed from: com.umeng.commonsdk.statistics.common.d$a */
    /* loaded from: classes.dex */
    public static class C0727a {

        /* renamed from: a */
        private final int f4613a;

        /* renamed from: b */
        private File f4614b;

        /* renamed from: c */
        private FilenameFilter f4615c;

        public C0727a(Context context) {
            this(context, ".um");
        }

        /* renamed from: a */
        public boolean m10286a() {
            File[] listFiles = this.f4614b.listFiles();
            return listFiles != null && listFiles.length > 0;
        }

        /* renamed from: b */
        public void m10283b() {
            File[] listFiles = this.f4614b.listFiles(this.f4615c);
            if (listFiles != null && listFiles.length > 0) {
                for (File file : listFiles) {
                    file.delete();
                }
            }
        }

        /* renamed from: c */
        public int m10282c() {
            File[] listFiles = this.f4614b.listFiles(this.f4615c);
            if (listFiles == null || listFiles.length <= 0) {
                return 0;
            }
            return listFiles.length;
        }

        public C0727a(Context context, String str) {
            this.f4613a = 10;
            this.f4615c = new FilenameFilter() { // from class: com.umeng.commonsdk.statistics.common.d.a.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str2) {
                    return str2.startsWith("um");
                }
            };
            File file = new File(context.getFilesDir(), str);
            this.f4614b = file;
            if (!file.exists() || !this.f4614b.isDirectory()) {
                this.f4614b.mkdir();
            }
        }

        /* renamed from: a */
        public void m10285a(AbstractC0729b bVar) {
            File file;
            File[] listFiles = this.f4614b.listFiles(this.f4615c);
            if (listFiles != null && listFiles.length >= 10) {
                Arrays.sort(listFiles);
                int length = listFiles.length - 10;
                for (int i = 0; i < length; i++) {
                    listFiles[i].delete();
                }
            }
            if (listFiles != null && listFiles.length > 0) {
                bVar.m10281a(this.f4614b);
                int length2 = listFiles.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    try {
                    } catch (Throwable unused) {
                        file = listFiles[i2];
                    }
                    if (bVar.m10280b(listFiles[i2])) {
                        file = listFiles[i2];
                        file.delete();
                    }
                }
                bVar.m10279c(this.f4614b);
            }
        }

        /* renamed from: a */
        public void m10284a(byte[] bArr) {
            if (bArr != null && bArr.length != 0) {
                try {
                    HelperUtils.writeFile(new File(this.f4614b, String.format(Locale.US, "um_cache_%d.env", Long.valueOf(System.currentTimeMillis()))), bArr);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: StoreHelper.java */
    /* renamed from: com.umeng.commonsdk.statistics.common.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC0729b {
        /* renamed from: a */
        void m10281a(File file);

        /* renamed from: b */
        boolean m10280b(File file);

        /* renamed from: c */
        void m10279c(File file);
    }

    public StoreHelper(Context context) {
        this.f4612d = new C0727a(context);
    }

    /* renamed from: a */
    public static synchronized StoreHelper m10294a(Context context) {
        StoreHelper dVar;
        synchronized (StoreHelper.class) {
            f4607b = context.getApplicationContext();
            f4608c = context.getPackageName();
            if (f4606a == null) {
                f4606a = new StoreHelper(context);
            }
            dVar = f4606a;
        }
        return dVar;
    }

    /* renamed from: f */
    private SharedPreferences m10287f() {
        Context context = f4607b;
        StringBuilder T = outline.m3646T(f4609e);
        T.append(f4608c);
        return context.getSharedPreferences(T.toString(), 0);
    }

    /* renamed from: b */
    public String m10291b() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f4607b);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("st", null);
        }
        return null;
    }

    /* renamed from: c */
    public boolean m10290c() {
        return UMFrUtils.envelopeFileNumber(f4607b) > 0;
    }

    /* renamed from: d */
    public String[] m10289d() {
        try {
            SharedPreferences f = m10287f();
            String string = f.getString("au_p", null);
            String string2 = f.getString("au_u", null);
            if (!(string == null || string2 == null)) {
                return new String[]{string, string2};
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: e */
    public void m10288e() {
        m10287f().edit().remove("au_p").remove("au_u").commit();
    }

    /* renamed from: a */
    public void m10295a(int i) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f4607b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("vt", i).commit();
        }
    }

    /* renamed from: a */
    public int m10296a() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f4607b);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("vt", 0);
        }
        return 0;
    }

    /* renamed from: a */
    public void m10293a(String str) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f4607b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("st", str).commit();
        }
    }

    /* renamed from: a */
    public void m10292a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            SharedPreferences.Editor edit = m10287f().edit();
            edit.putString("au_p", str);
            edit.putString("au_u", str2);
            edit.commit();
        }
    }
}
