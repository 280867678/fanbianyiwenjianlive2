package com.p122ta.utdid2.p125b.p126a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.p122ta.utdid2.p123a.p124a.C8434g;
import com.p122ta.utdid2.p125b.p126a.AbstractC8437b;
import java.io.File;
import java.util.Map;

/* renamed from: com.ta.utdid2.b.a.c */
/* loaded from: classes9.dex */
public class C8440c {

    /* renamed from: a */
    private SharedPreferences f3281a;

    /* renamed from: a */
    private AbstractC8437b f3283a;

    /* renamed from: a */
    private C8441d f3284a;

    /* renamed from: b */
    private String f3285b;

    /* renamed from: c */
    private String f3286c;

    /* renamed from: f */
    private boolean f3287f;

    /* renamed from: g */
    private boolean f3288g;

    /* renamed from: h */
    private boolean f3289h;

    /* renamed from: i */
    private boolean f3290i;
    private Context mContext;

    /* renamed from: a */
    private SharedPreferences.Editor f3280a = null;

    /* renamed from: a */
    private AbstractC8437b.AbstractC8438a f3282a = null;

    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0188 A[Catch: Exception -> 0x0194, TRY_LEAVE, TryCatch #2 {Exception -> 0x0194, blocks: (B:84:0x0184, B:86:0x0188), top: B:97:0x0184 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C8440c(Context context, String str, String str2, boolean z, boolean z2) {
        long j;
        long j2;
        boolean z3;
        SharedPreferences sharedPreferences;
        long j3;
        this.f3285b = "";
        this.f3286c = "";
        this.f3287f = false;
        this.f3288g = false;
        this.f3289h = false;
        String str3 = null;
        this.f3281a = null;
        this.f3283a = null;
        this.mContext = null;
        this.f3284a = null;
        this.f3290i = false;
        this.f3287f = z;
        this.f3290i = z2;
        this.f3285b = str2;
        this.f3286c = str;
        this.mContext = context;
        if (context != null) {
            this.f3281a = context.getSharedPreferences(str2, 0);
            j = this.f3281a.getLong("t", 0L);
        } else {
            j = 0;
        }
        try {
            str3 = Environment.getExternalStorageState();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (C8434g.m1156a(str3)) {
            this.f3289h = false;
            this.f3288g = false;
        } else if (str3.equals("mounted")) {
            this.f3289h = true;
            this.f3288g = true;
        } else if (str3.equals("mounted_ro")) {
            this.f3288g = true;
            this.f3289h = false;
        } else {
            this.f3289h = false;
            this.f3288g = false;
        }
        try {
            if ((this.f3288g || this.f3289h) && context != null && !C8434g.m1156a(str)) {
                this.f3284a = m1147a(str);
                C8441d dVar = this.f3284a;
                if (dVar != null) {
                    try {
                        this.f3283a = dVar.m1139a(str2, 0);
                        j2 = this.f3283a.getLong("t", 0L);
                    } catch (Exception unused) {
                    }
                    if (z2) {
                        long j4 = this.f3281a.getLong("t2", 0L);
                        try {
                            j3 = this.f3283a.getLong("t2", 0L);
                        } catch (Exception unused2) {
                        }
                        if (j4 < j3 && j4 > 0) {
                            m1149a(this.f3281a, this.f3283a);
                            this.f3283a = this.f3284a.m1139a(str2, 0);
                        } else if (j4 > j3 && j3 > 0) {
                            m1148a(this.f3283a, this.f3281a);
                            this.f3281a = context.getSharedPreferences(str2, 0);
                        } else if (j4 == 0 && j3 > 0) {
                            m1148a(this.f3283a, this.f3281a);
                            this.f3281a = context.getSharedPreferences(str2, 0);
                        } else if (j3 != 0 || j4 <= 0) {
                            if (j4 == j3) {
                                m1149a(this.f3281a, this.f3283a);
                                this.f3283a = this.f3284a.m1139a(str2, 0);
                            }
                            j2 = j3;
                            j = j4;
                        } else {
                            m1149a(this.f3281a, this.f3283a);
                            this.f3283a = this.f3284a.m1139a(str2, 0);
                        }
                        j2 = j3;
                        j = j4;
                    } else if (j > j2) {
                        m1149a(this.f3281a, this.f3283a);
                        this.f3283a = this.f3284a.m1139a(str2, 0);
                    } else if (j < j2) {
                        m1148a(this.f3283a, this.f3281a);
                        this.f3281a = context.getSharedPreferences(str2, 0);
                    } else {
                        if (j == j2) {
                            m1149a(this.f3281a, this.f3283a);
                            this.f3283a = this.f3284a.m1139a(str2, 0);
                        }
                        if (j == j2 || (j == 0 && j2 == 0)) {
                            long currentTimeMillis = System.currentTimeMillis();
                            z3 = this.f3290i;
                            if (z3 || (z3 && j == 0 && j2 == 0)) {
                                sharedPreferences = this.f3281a;
                                if (sharedPreferences != null) {
                                    SharedPreferences.Editor edit = sharedPreferences.edit();
                                    edit.putLong("t2", currentTimeMillis);
                                    edit.commit();
                                }
                                if (this.f3283a != null) {
                                    AbstractC8437b.AbstractC8438a a = this.f3283a.mo1136a();
                                    a.mo1123a("t2", currentTimeMillis);
                                    a.commit();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (j == j2) {
                    }
                    long currentTimeMillis2 = System.currentTimeMillis();
                    z3 = this.f3290i;
                    if (z3) {
                    }
                    sharedPreferences = this.f3281a;
                    if (sharedPreferences != null) {
                    }
                    if (this.f3283a != null) {
                    }
                }
            }
            if (this.f3283a != null) {
            }
        } catch (Exception unused3) {
            return;
        }
        j2 = 0;
        if (j == j2) {
        }
        long currentTimeMillis22 = System.currentTimeMillis();
        z3 = this.f3290i;
        if (z3) {
        }
        sharedPreferences = this.f3281a;
        if (sharedPreferences != null) {
        }
    }

    /* renamed from: a */
    private C8441d m1147a(String str) {
        File a = m1146a(str);
        if (a == null) {
            return null;
        }
        this.f3284a = new C8441d(a.getAbsolutePath());
        return this.f3284a;
    }

    /* renamed from: a */
    private File m1146a(String str) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return null;
        }
        File file = new File(String.format("%s%s%s", externalStorageDirectory.getAbsolutePath(), File.separator, str));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: a */
    private void m1149a(SharedPreferences sharedPreferences, AbstractC8437b bVar) {
        AbstractC8437b.AbstractC8438a a;
        if (sharedPreferences != null && bVar != null && (a = bVar.mo1136a()) != null) {
            a.mo1120b();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    a.mo1122a(key, (String) value);
                } else if (value instanceof Integer) {
                    a.mo1124a(key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    a.mo1123a(key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    a.mo1125a(key, ((Float) value).floatValue());
                } else if (value instanceof Boolean) {
                    a.mo1121a(key, ((Boolean) value).booleanValue());
                }
            }
            try {
                a.commit();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private void m1148a(AbstractC8437b bVar, SharedPreferences sharedPreferences) {
        SharedPreferences.Editor edit;
        if (!(bVar == null || sharedPreferences == null || (edit = sharedPreferences.edit()) == null)) {
            edit.clear();
            for (Map.Entry<String, ?> entry : bVar.getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    edit.putString(key, (String) value);
                } else if (value instanceof Integer) {
                    edit.putInt(key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    edit.putLong(key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    edit.putFloat(key, ((Float) value).floatValue());
                } else if (value instanceof Boolean) {
                    edit.putBoolean(key, ((Boolean) value).booleanValue());
                }
            }
            edit.commit();
        }
    }

    /* renamed from: c */
    private boolean m1144c() {
        AbstractC8437b bVar = this.f3283a;
        if (bVar == null) {
            return false;
        }
        boolean b = bVar.mo1129b();
        if (!b) {
            commit();
        }
        return b;
    }

    /* renamed from: b */
    private void m1145b() {
        AbstractC8437b bVar;
        SharedPreferences sharedPreferences;
        if (this.f3280a == null && (sharedPreferences = this.f3281a) != null) {
            this.f3280a = sharedPreferences.edit();
        }
        if (this.f3289h && this.f3282a == null && (bVar = this.f3283a) != null) {
            this.f3282a = bVar.mo1136a();
        }
        m1144c();
    }

    public void putString(String str, String str2) {
        if (!C8434g.m1156a(str) && !str.equals("t")) {
            m1145b();
            SharedPreferences.Editor editor = this.f3280a;
            if (editor != null) {
                editor.putString(str, str2);
            }
            AbstractC8437b.AbstractC8438a aVar = this.f3282a;
            if (aVar != null) {
                aVar.mo1122a(str, str2);
            }
        }
    }

    public void remove(String str) {
        if (!C8434g.m1156a(str) && !str.equals("t")) {
            m1145b();
            SharedPreferences.Editor editor = this.f3280a;
            if (editor != null) {
                editor.remove(str);
            }
            AbstractC8437b.AbstractC8438a aVar = this.f3282a;
            if (aVar != null) {
                aVar.mo1126a(str);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:2|(4:4|(1:8)|9|(9:11|13|(1:17)|18|52|19|22|(4:24|(2:26|(2:28|(3:30|(1:32)(1:33)|34))(3:56|35|(1:37)))|40|(3:54|46|(1:48)))|49))|12|13|(2:15|17)|18|52|19|22|(0)|49|(1:(7:39|40|(2:42|44)|54|46|(0)|49))) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0037, code lost:
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
        r2.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0083, code lost:
        if (r6.f3282a.commit() == false) goto L_0x0085;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009c A[Catch: Exception -> 0x00a6, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a6, blocks: (B:46:0x0098, B:48:0x009c), top: B:54:0x0098 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean commit() {
        boolean z;
        String str;
        Context context;
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editor = this.f3280a;
        if (editor != null) {
            if (!this.f3290i && this.f3281a != null) {
                editor.putLong("t", currentTimeMillis);
            }
            if (!this.f3280a.commit()) {
                z = false;
                if (!(this.f3281a == null || (context = this.mContext) == null)) {
                    this.f3281a = context.getSharedPreferences(this.f3285b, 0);
                }
                str = null;
                str = Environment.getExternalStorageState();
                if (!C8434g.m1156a(str)) {
                    if (str.equals("mounted")) {
                        if (this.f3283a == null) {
                            C8441d a = m1147a(this.f3286c);
                            if (a != null) {
                                this.f3283a = a.m1139a(this.f3285b, 0);
                                if (!this.f3290i) {
                                    m1149a(this.f3281a, this.f3283a);
                                } else {
                                    m1148a(this.f3283a, this.f3281a);
                                }
                                this.f3282a = this.f3283a.mo1136a();
                            }
                        } else {
                            try {
                                if (this.f3282a != null) {
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                    if (!str.equals("mounted") || (str.equals("mounted_ro") && this.f3283a != null)) {
                        try {
                            if (this.f3284a != null) {
                                this.f3283a = this.f3284a.m1139a(this.f3285b, 0);
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
                return z;
            }
        }
        z = true;
        if (this.f3281a == null) {
            this.f3281a = context.getSharedPreferences(this.f3285b, 0);
        }
        str = null;
        str = Environment.getExternalStorageState();
        if (!C8434g.m1156a(str)) {
        }
        return z;
        z = false;
        if (!str.equals("mounted")) {
        }
        if (this.f3284a != null) {
        }
        return z;
    }

    public String getString(String str) {
        m1144c();
        SharedPreferences sharedPreferences = this.f3281a;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!C8434g.m1156a(string)) {
                return string;
            }
        }
        AbstractC8437b bVar = this.f3283a;
        return bVar != null ? bVar.getString(str, "") : "";
    }
}
