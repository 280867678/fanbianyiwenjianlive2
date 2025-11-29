package com.p302ta.utdid2.p305b.p306a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.p302ta.utdid2.p303a.p304a.C5726g;
import com.p302ta.utdid2.p305b.p306a.AbstractC5729b;
import java.io.File;
import java.util.Map;

/* renamed from: com.ta.utdid2.b.a.c */
/* loaded from: classes2.dex */
public class C5732c {

    /* renamed from: a */
    private SharedPreferences f30727a;

    /* renamed from: a */
    private AbstractC5729b f30729a;

    /* renamed from: a */
    private C5733d f30730a;

    /* renamed from: b */
    private String f30731b;

    /* renamed from: c */
    private String f30732c;

    /* renamed from: f */
    private boolean f30733f;

    /* renamed from: g */
    private boolean f30734g;

    /* renamed from: h */
    private boolean f30735h;

    /* renamed from: i */
    private boolean f30736i;
    private Context mContext;

    /* renamed from: a */
    private SharedPreferences.Editor f30726a = null;

    /* renamed from: a */
    private AbstractC5729b.AbstractC5730a f30728a = null;

    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x018c A[Catch: Exception -> 0x019a, TRY_LEAVE, TryCatch #1 {Exception -> 0x019a, blocks: (B:81:0x0188, B:83:0x018c), top: B:90:0x0188 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C5732c(android.content.Context r9, java.lang.String r10, java.lang.String r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p302ta.utdid2.p305b.p306a.C5732c.<init>(android.content.Context, java.lang.String, java.lang.String, boolean, boolean):void");
    }

    /* renamed from: a */
    private C5733d m4932a(String str) {
        File a = m4931a(str);
        if (a == null) {
            return null;
        }
        this.f30730a = new C5733d(a.getAbsolutePath());
        return this.f30730a;
    }

    /* renamed from: a */
    private File m4931a(String str) {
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
    private void m4934a(SharedPreferences sharedPreferences, AbstractC5729b bVar) {
        AbstractC5729b.AbstractC5730a a;
        if (sharedPreferences != null && bVar != null && (a = bVar.mo4921a()) != null) {
            a.mo4905b();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    a.mo4907a(key, (String) value);
                } else if (value instanceof Integer) {
                    a.mo4909a(key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    a.mo4908a(key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    a.mo4910a(key, ((Float) value).floatValue());
                } else if (value instanceof Boolean) {
                    a.mo4906a(key, ((Boolean) value).booleanValue());
                }
            }
            try {
                a.commit();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private void m4933a(AbstractC5729b bVar, SharedPreferences sharedPreferences) {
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
    private boolean m4929c() {
        AbstractC5729b bVar = this.f30729a;
        if (bVar == null) {
            return false;
        }
        boolean b = bVar.mo4914b();
        if (!b) {
            commit();
        }
        return b;
    }

    /* renamed from: b */
    private void m4930b() {
        AbstractC5729b bVar;
        SharedPreferences sharedPreferences;
        if (this.f30726a == null && (sharedPreferences = this.f30727a) != null) {
            this.f30726a = sharedPreferences.edit();
        }
        if (this.f30735h && this.f30728a == null && (bVar = this.f30729a) != null) {
            this.f30728a = bVar.mo4921a();
        }
        m4929c();
    }

    public void putString(String str, String str2) {
        if (!C5726g.m4941a(str) && !str.equals("t")) {
            m4930b();
            SharedPreferences.Editor editor = this.f30726a;
            if (editor != null) {
                editor.putString(str, str2);
            }
            AbstractC5729b.AbstractC5730a aVar = this.f30728a;
            if (aVar != null) {
                aVar.mo4907a(str, str2);
            }
        }
    }

    public void remove(String str) {
        if (!C5726g.m4941a(str) && !str.equals("t")) {
            m4930b();
            SharedPreferences.Editor editor = this.f30726a;
            if (editor != null) {
                editor.remove(str);
            }
            AbstractC5729b.AbstractC5730a aVar = this.f30728a;
            if (aVar != null) {
                aVar.mo4911a(str);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:2|(4:4|(1:8)|9|(9:11|13|(1:17)|18|56|19|22|(4:24|(2:26|(2:28|(3:30|(1:32)(1:33)|34))(3:54|35|(2:37|(1:39))))|41|(3:52|47|(1:49)))|50))|12|13|(2:15|17)|18|56|19|22|(0)|50) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0037, code lost:
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
        r2.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean commit() {
        /*
            r5 = this;
            long r0 = java.lang.System.currentTimeMillis()
            android.content.SharedPreferences$Editor r2 = r5.f30726a
            r3 = 0
            if (r2 == 0) goto L_0x0020
            boolean r4 = r5.f30736i
            if (r4 != 0) goto L_0x0016
            android.content.SharedPreferences r4 = r5.f30727a
            if (r4 == 0) goto L_0x0016
            java.lang.String r4 = "t"
            r2.putLong(r4, r0)
        L_0x0016:
            android.content.SharedPreferences$Editor r0 = r5.f30726a
            boolean r0 = r0.commit()
            if (r0 != 0) goto L_0x0020
            r0 = 0
            goto L_0x0021
        L_0x0020:
            r0 = 1
        L_0x0021:
            android.content.SharedPreferences r1 = r5.f30727a
            if (r1 == 0) goto L_0x0031
            android.content.Context r1 = r5.mContext
            if (r1 == 0) goto L_0x0031
            java.lang.String r2 = r5.f30731b
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r2, r3)
            r5.f30727a = r1
        L_0x0031:
            r1 = 0
            java.lang.String r1 = android.os.Environment.getExternalStorageState()     // Catch: Exception -> 0x0037
            goto L_0x003b
        L_0x0037:
            r2 = move-exception
            r2.printStackTrace()
        L_0x003b:
            boolean r2 = com.p302ta.utdid2.p303a.p304a.C5726g.m4941a(r1)
            if (r2 != 0) goto L_0x00aa
            java.lang.String r2 = "mounted"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0088
            com.ta.utdid2.b.a.b r2 = r5.f30729a
            if (r2 != 0) goto L_0x0079
            java.lang.String r2 = r5.f30732c
            com.ta.utdid2.b.a.d r2 = r5.m4932a(r2)
            if (r2 == 0) goto L_0x0088
            java.lang.String r4 = r5.f30731b
            com.ta.utdid2.b.a.b r2 = r2.m4924a(r4, r3)
            r5.f30729a = r2
            boolean r2 = r5.f30736i
            if (r2 != 0) goto L_0x0069
            android.content.SharedPreferences r2 = r5.f30727a
            com.ta.utdid2.b.a.b r4 = r5.f30729a
            r5.m4934a(r2, r4)
            goto L_0x0070
        L_0x0069:
            com.ta.utdid2.b.a.b r2 = r5.f30729a
            android.content.SharedPreferences r4 = r5.f30727a
            r5.m4933a(r2, r4)
        L_0x0070:
            com.ta.utdid2.b.a.b r2 = r5.f30729a
            com.ta.utdid2.b.a.b$a r2 = r2.mo4921a()
            r5.f30728a = r2
            goto L_0x0088
        L_0x0079:
            com.ta.utdid2.b.a.b$a r2 = r5.f30728a     // Catch: Exception -> 0x0087
            if (r2 == 0) goto L_0x0088
            com.ta.utdid2.b.a.b$a r2 = r5.f30728a     // Catch: Exception -> 0x0087
            boolean r2 = r2.commit()     // Catch: Exception -> 0x0087
            if (r2 != 0) goto L_0x0088
            r0 = 0
            goto L_0x0088
        L_0x0087:
            r0 = 0
        L_0x0088:
            java.lang.String r2 = "mounted"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x009c
            java.lang.String r2 = "mounted_ro"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00aa
            com.ta.utdid2.b.a.b r1 = r5.f30729a
            if (r1 == 0) goto L_0x00aa
        L_0x009c:
            com.ta.utdid2.b.a.d r1 = r5.f30730a     // Catch: Exception -> 0x00aa
            if (r1 == 0) goto L_0x00aa
            com.ta.utdid2.b.a.d r1 = r5.f30730a     // Catch: Exception -> 0x00aa
            java.lang.String r2 = r5.f30731b     // Catch: Exception -> 0x00aa
            com.ta.utdid2.b.a.b r1 = r1.m4924a(r2, r3)     // Catch: Exception -> 0x00aa
            r5.f30729a = r1     // Catch: Exception -> 0x00aa
        L_0x00aa:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p302ta.utdid2.p305b.p306a.C5732c.commit():boolean");
    }

    public String getString(String str) {
        m4929c();
        SharedPreferences sharedPreferences = this.f30727a;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!C5726g.m4941a(string)) {
                return string;
            }
        }
        AbstractC5729b bVar = this.f30729a;
        return bVar != null ? bVar.getString(str, "") : "";
    }
}
