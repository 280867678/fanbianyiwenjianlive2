package com.ta.utdid2.b.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.ta.utdid2.a.a.g;
import com.ta.utdid2.b.a.b;
import java.io.File;
import java.util.Map;

/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with other field name */
    private SharedPreferences f11a;

    /* renamed from: a  reason: collision with other field name */
    private b f13a;

    /* renamed from: a  reason: collision with other field name */
    private d f14a;

    /* renamed from: b  reason: collision with root package name */
    private String f9619b;

    /* renamed from: c  reason: collision with root package name */
    private String f9620c;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private Context mContext;

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences.Editor f9618a = null;

    /* renamed from: a  reason: collision with other field name */
    private b.a f12a = null;

    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0162 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017e A[Catch: Exception -> 0x018a, TRY_LEAVE, TryCatch #2 {Exception -> 0x018a, blocks: (B:79:0x017a, B:81:0x017e), top: B:92:0x017a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c(android.content.Context r10, java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.b.a.c.<init>(android.content.Context, java.lang.String, java.lang.String, boolean, boolean):void");
    }

    private d a(String str) {
        File a2 = m15a(str);
        if (a2 == null) {
            return null;
        }
        this.f14a = new d(a2.getAbsolutePath());
        return this.f14a;
    }

    private void b() {
        b bVar;
        SharedPreferences sharedPreferences;
        if (this.f9618a == null && (sharedPreferences = this.f11a) != null) {
            this.f9618a = sharedPreferences.edit();
        }
        if (this.h && this.f12a == null && (bVar = this.f13a) != null) {
            this.f12a = bVar.a();
        }
        c();
    }

    private boolean c() {
        b bVar = this.f13a;
        if (bVar == null) {
            return false;
        }
        boolean b2 = bVar.b();
        if (!b2) {
            commit();
        }
        return b2;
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean commit() {
        /*
            r6 = this;
            long r0 = java.lang.System.currentTimeMillis()
            android.content.SharedPreferences$Editor r2 = r6.f9618a
            r3 = 0
            if (r2 == 0) goto L_0x0020
            boolean r4 = r6.i
            if (r4 != 0) goto L_0x0016
            android.content.SharedPreferences r4 = r6.f11a
            if (r4 == 0) goto L_0x0016
            java.lang.String r4 = "t"
            r2.putLong(r4, r0)
        L_0x0016:
            android.content.SharedPreferences$Editor r0 = r6.f9618a
            boolean r0 = r0.commit()
            if (r0 != 0) goto L_0x0020
            r0 = 0
            goto L_0x0021
        L_0x0020:
            r0 = 1
        L_0x0021:
            android.content.SharedPreferences r1 = r6.f11a
            if (r1 == 0) goto L_0x0031
            android.content.Context r1 = r6.mContext
            if (r1 == 0) goto L_0x0031
            java.lang.String r2 = r6.f9619b
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r2, r3)
            r6.f11a = r1
        L_0x0031:
            r1 = 0
            java.lang.String r1 = android.os.Environment.getExternalStorageState()     // Catch: Exception -> 0x0037
            goto L_0x003b
        L_0x0037:
            r2 = move-exception
            r2.printStackTrace()
        L_0x003b:
            boolean r2 = com.ta.utdid2.a.a.g.m14a(r1)
            if (r2 != 0) goto L_0x00a6
            java.lang.String r2 = "mounted"
            boolean r4 = r1.equals(r2)
            if (r4 == 0) goto L_0x0086
            com.ta.utdid2.b.a.b r4 = r6.f13a
            if (r4 != 0) goto L_0x0079
            java.lang.String r4 = r6.f9620c
            com.ta.utdid2.b.a.d r4 = r6.a(r4)
            if (r4 == 0) goto L_0x0086
            java.lang.String r5 = r6.f9619b
            com.ta.utdid2.b.a.b r4 = r4.a(r5, r3)
            r6.f13a = r4
            boolean r4 = r6.i
            if (r4 != 0) goto L_0x0069
            android.content.SharedPreferences r4 = r6.f11a
            com.ta.utdid2.b.a.b r5 = r6.f13a
            r6.a(r4, r5)
            goto L_0x0070
        L_0x0069:
            com.ta.utdid2.b.a.b r4 = r6.f13a
            android.content.SharedPreferences r5 = r6.f11a
            r6.a(r4, r5)
        L_0x0070:
            com.ta.utdid2.b.a.b r4 = r6.f13a
            com.ta.utdid2.b.a.b$a r4 = r4.a()
            r6.f12a = r4
            goto L_0x0086
        L_0x0079:
            com.ta.utdid2.b.a.b$a r4 = r6.f12a     // Catch: Exception -> 0x0085
            if (r4 == 0) goto L_0x0086
            com.ta.utdid2.b.a.b$a r4 = r6.f12a     // Catch: Exception -> 0x0085
            boolean r4 = r4.commit()     // Catch: Exception -> 0x0085
            if (r4 != 0) goto L_0x0086
        L_0x0085:
            r0 = 0
        L_0x0086:
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x0098
            java.lang.String r2 = "mounted_ro"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00a6
            com.ta.utdid2.b.a.b r1 = r6.f13a
            if (r1 == 0) goto L_0x00a6
        L_0x0098:
            com.ta.utdid2.b.a.d r1 = r6.f14a     // Catch: Exception -> 0x00a6
            if (r1 == 0) goto L_0x00a6
            com.ta.utdid2.b.a.d r1 = r6.f14a     // Catch: Exception -> 0x00a6
            java.lang.String r2 = r6.f9619b     // Catch: Exception -> 0x00a6
            com.ta.utdid2.b.a.b r1 = r1.a(r2, r3)     // Catch: Exception -> 0x00a6
            r6.f13a = r1     // Catch: Exception -> 0x00a6
        L_0x00a6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.b.a.c.commit():boolean");
    }

    public String getString(String str) {
        c();
        SharedPreferences sharedPreferences = this.f11a;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!g.m14a(string)) {
                return string;
            }
        }
        b bVar = this.f13a;
        return bVar != null ? bVar.getString(str, "") : "";
    }

    public void putString(String str, String str2) {
        if (!g.m14a(str) && !str.equals("t")) {
            b();
            SharedPreferences.Editor editor = this.f9618a;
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
        if (!g.m14a(str) && !str.equals("t")) {
            b();
            SharedPreferences.Editor editor = this.f9618a;
            if (editor != null) {
                editor.remove(str);
            }
            b.a aVar = this.f12a;
            if (aVar != null) {
                aVar.a(str);
            }
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private File m15a(String str) {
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
        b.a a2;
        if (sharedPreferences != null && bVar != null && (a2 = bVar.a()) != null) {
            a2.b();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    a2.a(key, (String) value);
                } else if (value instanceof Integer) {
                    a2.a(key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    a2.a(key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    a2.a(key, ((Float) value).floatValue());
                } else if (value instanceof Boolean) {
                    a2.a(key, ((Boolean) value).booleanValue());
                }
            }
            try {
                a2.commit();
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
}
