package com.p401ta.utdid2.p404b.p405a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.p401ta.utdid2.p402a.p403a.C3826f;
import com.p401ta.utdid2.p404b.p405a.AbstractC3829b;
import java.io.File;
import java.util.Map;

/* renamed from: com.ta.utdid2.b.a.c */
/* loaded from: classes.dex */
public class C3832c {

    /* renamed from: a */
    private SharedPreferences f17919a;

    /* renamed from: a */
    private AbstractC3829b f17921a;

    /* renamed from: a */
    private C3833d f17922a;

    /* renamed from: a */
    private String f17923a;

    /* renamed from: b */
    private String f17924b;

    /* renamed from: c */
    private boolean f17925c;

    /* renamed from: d */
    private boolean f17926d;

    /* renamed from: e */
    private boolean f17927e;

    /* renamed from: f */
    private boolean f17928f;
    private Context mContext;

    /* renamed from: a */
    private SharedPreferences.Editor f17918a = null;

    /* renamed from: a */
    private AbstractC3829b.AbstractC3830a f17920a = null;

    /* JADX WARN: Removed duplicated region for block: B:65:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0166 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0184 A[Catch: Exception -> 0x0193, TRY_LEAVE, TryCatch #4 {Exception -> 0x0193, blocks: (B:79:0x0180, B:81:0x0184), top: B:94:0x0180 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C3832c(android.content.Context r9, java.lang.String r10, java.lang.String r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p401ta.utdid2.p404b.p405a.C3832c.<init>(android.content.Context, java.lang.String, java.lang.String, boolean, boolean):void");
    }

    /* renamed from: a */
    private C3833d m6390a(String str) {
        File a = m6389a(str);
        if (a == null) {
            return null;
        }
        this.f17922a = new C3833d(a.getAbsolutePath());
        return this.f17922a;
    }

    /* renamed from: a */
    private File m6389a(String str) {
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
    private void m6392a(SharedPreferences sharedPreferences, AbstractC3829b bVar) {
        AbstractC3829b.AbstractC3830a a;
        if (!(sharedPreferences == null || bVar == null || (a = bVar.mo26288a()) == null)) {
            a.mo6364b();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    a.mo6366a(key, (String) value);
                } else if (value instanceof Integer) {
                    a.mo6368a(key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    a.mo6367a(key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    a.mo6369a(key, ((Float) value).floatValue());
                } else if (value instanceof Boolean) {
                    a.mo6365a(key, ((Boolean) value).booleanValue());
                }
            }
            a.commit();
        }
    }

    /* renamed from: a */
    private void m6391a(AbstractC3829b bVar, SharedPreferences sharedPreferences) {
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

    /* renamed from: b */
    private boolean m6387b() {
        AbstractC3829b bVar = this.f17921a;
        if (bVar == null) {
            return false;
        }
        boolean a = bVar.m6394a();
        if (!a) {
            commit();
        }
        return a;
    }

    /* renamed from: b */
    private void m6388b() {
        AbstractC3829b bVar;
        SharedPreferences sharedPreferences;
        if (this.f17918a == null && (sharedPreferences = this.f17919a) != null) {
            this.f17918a = sharedPreferences.edit();
        }
        if (this.f17927e && this.f17920a == null && (bVar = this.f17921a) != null) {
            this.f17920a = bVar.mo26288a();
        }
        m6387b();
    }

    public void putString(String str, String str2) {
        if (!C3826f.isEmpty(str) && !str.equals("t")) {
            m6388b();
            SharedPreferences.Editor editor = this.f17918a;
            if (editor != null) {
                editor.putString(str, str2);
            }
            AbstractC3829b.AbstractC3830a aVar = this.f17920a;
            if (aVar != null) {
                aVar.mo6366a(str, str2);
            }
        }
    }

    public void remove(String str) {
        if (!C3826f.isEmpty(str) && !str.equals("t")) {
            m6388b();
            SharedPreferences.Editor editor = this.f17918a;
            if (editor != null) {
                editor.remove(str);
            }
            AbstractC3829b.AbstractC3830a aVar = this.f17920a;
            if (aVar != null) {
                aVar.mo6370a(str);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:2|(4:4|(1:8)|9|(9:11|13|(1:17)|18|51|19|22|(4:24|(2:26|(2:28|(3:30|(1:32)(1:33)|34))(2:35|(1:39)))|40|(3:53|46|(1:48)))|49))|12|13|(2:15|17)|18|51|19|22|(0)|49) */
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
            android.content.SharedPreferences$Editor r2 = r5.f17918a
            r3 = 0
            if (r2 == 0) goto L_0x0020
            boolean r4 = r5.f17928f
            if (r4 != 0) goto L_0x0016
            android.content.SharedPreferences r4 = r5.f17919a
            if (r4 == 0) goto L_0x0016
            java.lang.String r4 = "t"
            r2.putLong(r4, r0)
        L_0x0016:
            android.content.SharedPreferences$Editor r0 = r5.f17918a
            boolean r0 = r0.commit()
            if (r0 != 0) goto L_0x0020
            r0 = 0
            goto L_0x0021
        L_0x0020:
            r0 = 1
        L_0x0021:
            android.content.SharedPreferences r1 = r5.f17919a
            if (r1 == 0) goto L_0x0031
            android.content.Context r1 = r5.mContext
            if (r1 == 0) goto L_0x0031
            java.lang.String r2 = r5.f17923a
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r2, r3)
            r5.f17919a = r1
        L_0x0031:
            r1 = 0
            java.lang.String r1 = android.os.Environment.getExternalStorageState()     // Catch: Exception -> 0x0037
            goto L_0x003b
        L_0x0037:
            r2 = move-exception
            r2.printStackTrace()
        L_0x003b:
            boolean r2 = com.p401ta.utdid2.p402a.p403a.C3826f.isEmpty(r1)
            if (r2 != 0) goto L_0x00a6
            java.lang.String r2 = "mounted"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0084
            com.ta.utdid2.b.a.b r2 = r5.f17921a
            if (r2 != 0) goto L_0x0079
            java.lang.String r2 = r5.f17924b
            com.ta.utdid2.b.a.d r2 = r5.m6390a(r2)
            if (r2 == 0) goto L_0x0084
            java.lang.String r4 = r5.f17923a
            com.ta.utdid2.b.a.b r2 = r2.m6382a(r4, r3)
            r5.f17921a = r2
            boolean r2 = r5.f17928f
            if (r2 != 0) goto L_0x0069
            android.content.SharedPreferences r2 = r5.f17919a
            com.ta.utdid2.b.a.b r4 = r5.f17921a
            r5.m6392a(r2, r4)
            goto L_0x0070
        L_0x0069:
            com.ta.utdid2.b.a.b r2 = r5.f17921a
            android.content.SharedPreferences r4 = r5.f17919a
            r5.m6391a(r2, r4)
        L_0x0070:
            com.ta.utdid2.b.a.b r2 = r5.f17921a
            com.ta.utdid2.b.a.b$a r2 = r2.mo26288a()
            r5.f17920a = r2
            goto L_0x0084
        L_0x0079:
            com.ta.utdid2.b.a.b$a r2 = r5.f17920a
            if (r2 == 0) goto L_0x0084
            boolean r2 = r2.commit()
            if (r2 != 0) goto L_0x0084
            r0 = 0
        L_0x0084:
            java.lang.String r2 = "mounted"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x0098
            java.lang.String r2 = "mounted_ro"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00a6
            com.ta.utdid2.b.a.b r1 = r5.f17921a
            if (r1 == 0) goto L_0x00a6
        L_0x0098:
            com.ta.utdid2.b.a.d r1 = r5.f17922a     // Catch: Exception -> 0x00a6
            if (r1 == 0) goto L_0x00a6
            com.ta.utdid2.b.a.d r1 = r5.f17922a     // Catch: Exception -> 0x00a6
            java.lang.String r2 = r5.f17923a     // Catch: Exception -> 0x00a6
            com.ta.utdid2.b.a.b r1 = r1.m6382a(r2, r3)     // Catch: Exception -> 0x00a6
            r5.f17921a = r1     // Catch: Exception -> 0x00a6
        L_0x00a6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p401ta.utdid2.p404b.p405a.C3832c.commit():boolean");
    }

    public String getString(String str) {
        m6387b();
        SharedPreferences sharedPreferences = this.f17919a;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!C3826f.isEmpty(string)) {
                return string;
            }
        }
        AbstractC3829b bVar = this.f17921a;
        return bVar != null ? bVar.getString(str, "") : "";
    }
}
