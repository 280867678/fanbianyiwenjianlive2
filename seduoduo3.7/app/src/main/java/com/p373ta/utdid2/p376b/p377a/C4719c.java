package com.p373ta.utdid2.p376b.p377a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.p373ta.utdid2.p374a.p375a.C4713g;
import com.p373ta.utdid2.p376b.p377a.AbstractC4716b;
import java.io.File;
import java.util.Map;

/* renamed from: com.ta.utdid2.b.a.c */
/* loaded from: classes2.dex */
public class C4719c {

    /* renamed from: a */
    public SharedPreferences f33104a;

    /* renamed from: a */
    public AbstractC4716b f33106a;

    /* renamed from: a */
    public C4720d f33107a;

    /* renamed from: b */
    public String f33108b;

    /* renamed from: c */
    public String f33109c;

    /* renamed from: f */
    public boolean f33110f;

    /* renamed from: g */
    public boolean f33111g;

    /* renamed from: h */
    public boolean f33112h;

    /* renamed from: i */
    public boolean f33113i;
    public Context mContext;

    /* renamed from: a */
    public SharedPreferences.Editor f33103a = null;

    /* renamed from: a */
    public AbstractC4716b.AbstractC4717a f33105a = null;

    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0162 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017e A[Catch: Exception -> 0x018a, TRY_LEAVE, TryCatch #2 {Exception -> 0x018a, blocks: (B:79:0x017a, B:81:0x017e), top: B:92:0x017a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C4719c(android.content.Context r10, java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p373ta.utdid2.p376b.p377a.C4719c.<init>(android.content.Context, java.lang.String, java.lang.String, boolean, boolean):void");
    }

    /* renamed from: a */
    private C4720d m8292a(String str) {
        File a = m8291a(str);
        if (a == null) {
            return null;
        }
        this.f33107a = new C4720d(a.getAbsolutePath());
        return this.f33107a;
    }

    /* renamed from: b */
    private void m8290b() {
        AbstractC4716b bVar;
        SharedPreferences sharedPreferences;
        if (this.f33103a == null && (sharedPreferences = this.f33104a) != null) {
            this.f33103a = sharedPreferences.edit();
        }
        if (this.f33112h && this.f33105a == null && (bVar = this.f33106a) != null) {
            this.f33105a = bVar.mo8281a();
        }
        m8289c();
    }

    /* renamed from: c */
    private boolean m8289c() {
        AbstractC4716b bVar = this.f33106a;
        if (bVar == null) {
            return false;
        }
        boolean b = bVar.mo8274b();
        if (!b) {
            commit();
        }
        return b;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:2|(4:4|(1:8)|9|(9:11|13|(1:17)|18|52|19|22|(4:24|(2:26|(2:28|(3:30|(1:32)(1:33)|34))(3:56|35|(1:37)))|40|(3:54|46|(1:48)))|49))|12|13|(2:15|17)|18|52|19|22|(0)|49|(1:(7:39|40|(2:42|44)|54|46|(0)|49))) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0037, code lost:
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
        r2.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0083, code lost:
        if (r6.f33105a.commit() == false) goto L39;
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
            android.content.SharedPreferences$Editor r2 = r6.f33103a
            r3 = 0
            if (r2 == 0) goto L20
            boolean r4 = r6.f33113i
            if (r4 != 0) goto L16
            android.content.SharedPreferences r4 = r6.f33104a
            if (r4 == 0) goto L16
            java.lang.String r4 = "t"
            r2.putLong(r4, r0)
        L16:
            android.content.SharedPreferences$Editor r0 = r6.f33103a
            boolean r0 = r0.commit()
            if (r0 != 0) goto L20
            r0 = 0
            goto L21
        L20:
            r0 = 1
        L21:
            android.content.SharedPreferences r1 = r6.f33104a
            if (r1 == 0) goto L31
            android.content.Context r1 = r6.mContext
            if (r1 == 0) goto L31
            java.lang.String r2 = r6.f33108b
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r2, r3)
            r6.f33104a = r1
        L31:
            r1 = 0
            java.lang.String r1 = android.os.Environment.getExternalStorageState()     // Catch: java.lang.Exception -> L37
            goto L3b
        L37:
            r2 = move-exception
            r2.printStackTrace()
        L3b:
            boolean r2 = com.p373ta.utdid2.p374a.p375a.C4713g.m8301a(r1)
            if (r2 != 0) goto La6
            java.lang.String r2 = "mounted"
            boolean r4 = r1.equals(r2)
            if (r4 == 0) goto L86
            com.ta.utdid2.b.a.b r4 = r6.f33106a
            if (r4 != 0) goto L79
            java.lang.String r4 = r6.f33109c
            com.ta.utdid2.b.a.d r4 = r6.m8292a(r4)
            if (r4 == 0) goto L86
            java.lang.String r5 = r6.f33108b
            com.ta.utdid2.b.a.b r4 = r4.m8284a(r5, r3)
            r6.f33106a = r4
            boolean r4 = r6.f33113i
            if (r4 != 0) goto L69
            android.content.SharedPreferences r4 = r6.f33104a
            com.ta.utdid2.b.a.b r5 = r6.f33106a
            r6.m8294a(r4, r5)
            goto L70
        L69:
            com.ta.utdid2.b.a.b r4 = r6.f33106a
            android.content.SharedPreferences r5 = r6.f33104a
            r6.m8293a(r4, r5)
        L70:
            com.ta.utdid2.b.a.b r4 = r6.f33106a
            com.ta.utdid2.b.a.b$a r4 = r4.mo8281a()
            r6.f33105a = r4
            goto L86
        L79:
            com.ta.utdid2.b.a.b$a r4 = r6.f33105a     // Catch: java.lang.Exception -> L85
            if (r4 == 0) goto L86
            com.ta.utdid2.b.a.b$a r4 = r6.f33105a     // Catch: java.lang.Exception -> L85
            boolean r4 = r4.commit()     // Catch: java.lang.Exception -> L85
            if (r4 != 0) goto L86
        L85:
            r0 = 0
        L86:
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L98
            java.lang.String r2 = "mounted_ro"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto La6
            com.ta.utdid2.b.a.b r1 = r6.f33106a
            if (r1 == 0) goto La6
        L98:
            com.ta.utdid2.b.a.d r1 = r6.f33107a     // Catch: java.lang.Exception -> La6
            if (r1 == 0) goto La6
            com.ta.utdid2.b.a.d r1 = r6.f33107a     // Catch: java.lang.Exception -> La6
            java.lang.String r2 = r6.f33108b     // Catch: java.lang.Exception -> La6
            com.ta.utdid2.b.a.b r1 = r1.m8284a(r2, r3)     // Catch: java.lang.Exception -> La6
            r6.f33106a = r1     // Catch: java.lang.Exception -> La6
        La6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p373ta.utdid2.p376b.p377a.C4719c.commit():boolean");
    }

    public String getString(String str) {
        m8289c();
        SharedPreferences sharedPreferences = this.f33104a;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!C4713g.m8301a(string)) {
                return string;
            }
        }
        AbstractC4716b bVar = this.f33106a;
        return bVar != null ? bVar.getString(str, "") : "";
    }

    public void putString(String str, String str2) {
        if (!C4713g.m8301a(str) && !str.equals("t")) {
            m8290b();
            SharedPreferences.Editor editor = this.f33103a;
            if (editor != null) {
                editor.putString(str, str2);
            }
            AbstractC4716b.AbstractC4717a aVar = this.f33105a;
            if (aVar != null) {
                aVar.mo8267a(str, str2);
            }
        }
    }

    public void remove(String str) {
        if (!C4713g.m8301a(str) && !str.equals("t")) {
            m8290b();
            SharedPreferences.Editor editor = this.f33103a;
            if (editor != null) {
                editor.remove(str);
            }
            AbstractC4716b.AbstractC4717a aVar = this.f33105a;
            if (aVar != null) {
                aVar.mo8271a(str);
            }
        }
    }

    /* renamed from: a */
    private File m8291a(String str) {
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
    private void m8294a(SharedPreferences sharedPreferences, AbstractC4716b bVar) {
        AbstractC4716b.AbstractC4717a a;
        if (sharedPreferences != null && bVar != null && (a = bVar.mo8281a()) != null) {
            a.mo8265b();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    a.mo8267a(key, (String) value);
                } else if (value instanceof Integer) {
                    a.mo8269a(key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    a.mo8268a(key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    a.mo8270a(key, ((Float) value).floatValue());
                } else if (value instanceof Boolean) {
                    a.mo8266a(key, ((Boolean) value).booleanValue());
                }
            }
            try {
                a.commit();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private void m8293a(AbstractC4716b bVar, SharedPreferences sharedPreferences) {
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
