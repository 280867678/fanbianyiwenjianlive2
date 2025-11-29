package com.ta.utdid2.b.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.ta.utdid2.a.a.g;
import com.ta.utdid2.b.a.b;
import java.io.File;
import java.util.Map;

/* loaded from: classes12.dex */
public class c {

    /* renamed from: a  reason: collision with other field name */
    private SharedPreferences f11a;

    /* renamed from: a  reason: collision with other field name */
    private b f13a;

    /* renamed from: a  reason: collision with other field name */
    private d f14a;
    private String b;
    private String c;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private Context mContext;
    private SharedPreferences.Editor a = null;

    /* renamed from: a  reason: collision with other field name */
    private b.a f12a = null;

    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0188 A[Catch: Exception -> 0x0194, TRY_LEAVE, TryCatch #2 {Exception -> 0x0194, blocks: (B:84:0x0184, B:86:0x0188), top: B:97:0x0184 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c(Context context, String str, String str2, boolean z, boolean z2) {
        long j;
        long j2;
        boolean z3;
        SharedPreferences sharedPreferences;
        long j3;
        this.b = "";
        this.c = "";
        this.f = false;
        this.g = false;
        this.h = false;
        String str3 = null;
        this.f11a = null;
        this.f13a = null;
        this.mContext = null;
        this.f14a = null;
        this.i = false;
        this.f = z;
        this.i = z2;
        this.b = str2;
        this.c = str;
        this.mContext = context;
        if (context != null) {
            this.f11a = context.getSharedPreferences(str2, 0);
            j = this.f11a.getLong("t", 0L);
        } else {
            j = 0;
        }
        try {
            str3 = Environment.getExternalStorageState();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (g.m3a(str3)) {
            this.h = false;
            this.g = false;
        } else if (str3.equals("mounted")) {
            this.h = true;
            this.g = true;
        } else if (str3.equals("mounted_ro")) {
            this.g = true;
            this.h = false;
        } else {
            this.h = false;
            this.g = false;
        }
        try {
            if ((this.g || this.h) && context != null && !g.m3a(str)) {
                this.f14a = a(str);
                d dVar = this.f14a;
                if (dVar != null) {
                    try {
                        this.f13a = dVar.a(str2, 0);
                        j2 = this.f13a.getLong("t", 0L);
                    } catch (Exception unused) {
                    }
                    if (z2) {
                        long j4 = this.f11a.getLong("t2", 0L);
                        try {
                            j3 = this.f13a.getLong("t2", 0L);
                        } catch (Exception unused2) {
                        }
                        if (j4 < j3 && j4 > 0) {
                            a(this.f11a, this.f13a);
                            this.f13a = this.f14a.a(str2, 0);
                        } else if (j4 > j3 && j3 > 0) {
                            a(this.f13a, this.f11a);
                            this.f11a = context.getSharedPreferences(str2, 0);
                        } else if (j4 == 0 && j3 > 0) {
                            a(this.f13a, this.f11a);
                            this.f11a = context.getSharedPreferences(str2, 0);
                        } else if (j3 != 0 || j4 <= 0) {
                            if (j4 == j3) {
                                a(this.f11a, this.f13a);
                                this.f13a = this.f14a.a(str2, 0);
                            }
                            j2 = j3;
                            j = j4;
                        } else {
                            a(this.f11a, this.f13a);
                            this.f13a = this.f14a.a(str2, 0);
                        }
                        j2 = j3;
                        j = j4;
                    } else if (j > j2) {
                        a(this.f11a, this.f13a);
                        this.f13a = this.f14a.a(str2, 0);
                    } else if (j < j2) {
                        a(this.f13a, this.f11a);
                        this.f11a = context.getSharedPreferences(str2, 0);
                    } else {
                        if (j == j2) {
                            a(this.f11a, this.f13a);
                            this.f13a = this.f14a.a(str2, 0);
                        }
                        if (j == j2 || (j == 0 && j2 == 0)) {
                            long currentTimeMillis = System.currentTimeMillis();
                            z3 = this.i;
                            if (z3 || (z3 && j == 0 && j2 == 0)) {
                                sharedPreferences = this.f11a;
                                if (sharedPreferences != null) {
                                    SharedPreferences.Editor edit = sharedPreferences.edit();
                                    edit.putLong("t2", currentTimeMillis);
                                    edit.commit();
                                }
                                if (this.f13a != null) {
                                    b.a a = this.f13a.a();
                                    a.a("t2", currentTimeMillis);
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
                    z3 = this.i;
                    if (z3) {
                    }
                    sharedPreferences = this.f11a;
                    if (sharedPreferences != null) {
                    }
                    if (this.f13a != null) {
                    }
                }
            }
            if (this.f13a != null) {
            }
        } catch (Exception unused3) {
            return;
        }
        j2 = 0;
        if (j == j2) {
        }
        long currentTimeMillis22 = System.currentTimeMillis();
        z3 = this.i;
        if (z3) {
        }
        sharedPreferences = this.f11a;
        if (sharedPreferences != null) {
        }
    }

    private d a(String str) {
        File a = m4a(str);
        if (a == null) {
            return null;
        }
        this.f14a = new d(a.getAbsolutePath());
        return this.f14a;
    }

    /* renamed from: a  reason: collision with other method in class */
    private File m4a(String str) {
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

    private void a(SharedPreferences sharedPreferences, b bVar) {
        b.a a;
        if (sharedPreferences != null && bVar != null && (a = bVar.a()) != null) {
            a.b();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    a.a(key, (String) value);
                } else if (value instanceof Integer) {
                    a.a(key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    a.a(key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    a.a(key, ((Float) value).floatValue());
                } else if (value instanceof Boolean) {
                    a.a(key, ((Boolean) value).booleanValue());
                }
            }
            try {
                a.commit();
            } catch (Exception unused) {
            }
        }
    }

    private void a(b bVar, SharedPreferences sharedPreferences) {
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

    private boolean c() {
        b bVar = this.f13a;
        if (bVar == null) {
            return false;
        }
        boolean b = bVar.b();
        if (!b) {
            commit();
        }
        return b;
    }

    private void b() {
        b bVar;
        SharedPreferences sharedPreferences;
        if (this.a == null && (sharedPreferences = this.f11a) != null) {
            this.a = sharedPreferences.edit();
        }
        if (this.h && this.f12a == null && (bVar = this.f13a) != null) {
            this.f12a = bVar.a();
        }
        c();
    }

    public void putString(String str, String str2) {
        if (!g.m3a(str) && !str.equals("t")) {
            b();
            SharedPreferences.Editor editor = this.a;
            if (editor != null) {
                editor.putString(str, str2);
            }
            b.a aVar = this.f12a;
            if (aVar != null) {
                aVar.a(str, str2);
            }
        }
    }

    public void remove(String str) {
        if (!g.m3a(str) && !str.equals("t")) {
            b();
            SharedPreferences.Editor editor = this.a;
            if (editor != null) {
                editor.remove(str);
            }
            b.a aVar = this.f12a;
            if (aVar != null) {
                aVar.a(str);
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
        if (r6.f12a.commit() == false) goto L_0x0085;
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
        SharedPreferences.Editor editor = this.a;
        if (editor != null) {
            if (!this.i && this.f11a != null) {
                editor.putLong("t", currentTimeMillis);
            }
            if (!this.a.commit()) {
                z = false;
                if (!(this.f11a == null || (context = this.mContext) == null)) {
                    this.f11a = context.getSharedPreferences(this.b, 0);
                }
                str = null;
                str = Environment.getExternalStorageState();
                if (!g.m3a(str)) {
                    if (str.equals("mounted")) {
                        if (this.f13a == null) {
                            d a = a(this.c);
                            if (a != null) {
                                this.f13a = a.a(this.b, 0);
                                if (!this.i) {
                                    a(this.f11a, this.f13a);
                                } else {
                                    a(this.f13a, this.f11a);
                                }
                                this.f12a = this.f13a.a();
                            }
                        } else {
                            try {
                                if (this.f12a != null) {
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                    if (!str.equals("mounted") || (str.equals("mounted_ro") && this.f13a != null)) {
                        try {
                            if (this.f14a != null) {
                                this.f13a = this.f14a.a(this.b, 0);
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
                return z;
            }
        }
        z = true;
        if (this.f11a == null) {
            this.f11a = context.getSharedPreferences(this.b, 0);
        }
        str = null;
        str = Environment.getExternalStorageState();
        if (!g.m3a(str)) {
        }
        return z;
        z = false;
        if (!str.equals("mounted")) {
        }
        if (this.f14a != null) {
        }
        return z;
    }

    public String getString(String str) {
        c();
        SharedPreferences sharedPreferences = this.f11a;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!g.m3a(string)) {
                return string;
            }
        }
        b bVar = this.f13a;
        return bVar != null ? bVar.getString(str, "") : "";
    }
}
