package com.p100ta.utdid2.p103b.p104a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.p100ta.utdid2.p101a.p102a.C4550g;
import com.p100ta.utdid2.p103b.p104a.AbstractC4553b;
import java.io.File;
import java.util.Map;

/* renamed from: com.ta.utdid2.b.a.c */
public class C4556c {

    /* renamed from: a */
    private SharedPreferences.Editor f2031a;

    /* renamed from: a */
    private SharedPreferences f2032a;

    /* renamed from: a */
    private AbstractC4553b.AbstractC4554a f2033a;

    /* renamed from: a */
    private AbstractC4553b f2034a;

    /* renamed from: a */
    private C4557d f2035a;

    /* renamed from: b */
    private String f2036b = "";

    /* renamed from: c */
    private String f2037c = "";

    /* renamed from: f */
    private boolean f2038f = false;

    /* renamed from: g */
    private boolean f2039g = false;

    /* renamed from: h */
    private boolean f2040h = false;

    /* renamed from: i */
    private boolean f2041i;
    private Context mContext;

    /* JADX WARNING: Removed duplicated region for block: B:84:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0183 A[Catch:{ Exception -> 0x018f }] */
    /* JADX WARNING: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    public C4556c(Context context, String str, String str2, boolean z, boolean z2) {
        long j;
        long j2;
        boolean z3;
        SharedPreferences sharedPreferences;
        String str3 = null;
        this.f2032a = null;
        this.f2034a = null;
        this.f2031a = null;
        this.f2033a = null;
        this.mContext = null;
        this.f2035a = null;
        this.f2041i = false;
        this.f2038f = z;
        this.f2041i = z2;
        this.f2036b = str2;
        this.f2037c = str;
        this.mContext = context;
        if (context != null) {
            this.f2032a = context.getSharedPreferences(str2, 0);
            j = this.f2032a.getLong("t", 0);
        } else {
            j = 0;
        }
        try {
            str3 = Environment.getExternalStorageState();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (C4550g.m2205a(str3)) {
            this.f2040h = false;
            this.f2039g = false;
        } else if (str3.equals("mounted")) {
            this.f2040h = true;
            this.f2039g = true;
        } else if (str3.equals("mounted_ro")) {
            this.f2039g = true;
            this.f2040h = false;
        } else {
            this.f2040h = false;
            this.f2039g = false;
        }
        if ((this.f2039g || this.f2040h) && context != null && !C4550g.m2205a(str)) {
            this.f2035a = m2221a(str);
            C4557d dVar = this.f2035a;
            if (dVar != null) {
                try {
                    this.f2034a = dVar.mo50710a(str2, 0);
                    j2 = this.f2034a.getLong("t", 0);
                    if (!z2) {
                        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                        if (i > 0) {
                            try {
                                m2223a(this.f2032a, this.f2034a);
                                this.f2034a = this.f2035a.mo50710a(str2, 0);
                            } catch (Exception unused) {
                            }
                        } else if (i < 0) {
                            m2224a(this.f2034a, this.f2032a);
                            this.f2032a = context.getSharedPreferences(str2, 0);
                        } else if (i == 0) {
                            m2223a(this.f2032a, this.f2034a);
                            this.f2034a = this.f2035a.mo50710a(str2, 0);
                        }
                    } else {
                        long j3 = this.f2032a.getLong("t2", 0);
                        try {
                            long j4 = this.f2034a.getLong("t2", 0);
                            int i2 = (j3 > j4 ? 1 : (j3 == j4 ? 0 : -1));
                            if (i2 < 0 && j3 > 0) {
                                try {
                                    m2223a(this.f2032a, this.f2034a);
                                    this.f2034a = this.f2035a.mo50710a(str2, 0);
                                } catch (Exception unused2) {
                                }
                            } else if (i2 <= 0 || j4 <= 0) {
                                int i3 = (j3 > 0 ? 1 : (j3 == 0 ? 0 : -1));
                                if (i3 == 0 && j4 > 0) {
                                    m2224a(this.f2034a, this.f2032a);
                                    this.f2032a = context.getSharedPreferences(str2, 0);
                                } else if (j4 == 0 && i3 > 0) {
                                    m2223a(this.f2032a, this.f2034a);
                                    this.f2034a = this.f2035a.mo50710a(str2, 0);
                                } else if (i2 == 0) {
                                    m2223a(this.f2032a, this.f2034a);
                                    this.f2034a = this.f2035a.mo50710a(str2, 0);
                                }
                            } else {
                                m2224a(this.f2034a, this.f2032a);
                                this.f2032a = context.getSharedPreferences(str2, 0);
                            }
                            j2 = j4;
                        } catch (Exception unused3) {
                        }
                        j = j3;
                    }
                } catch (Exception unused4) {
                }
                if (j == j2 || (j == 0 && j2 == 0)) {
                    long currentTimeMillis = System.currentTimeMillis();
                    z3 = this.f2041i;
                    if (z3 || (z3 && j == 0 && j2 == 0)) {
                        sharedPreferences = this.f2032a;
                        if (sharedPreferences != null) {
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            edit.putLong("t2", currentTimeMillis);
                            edit.commit();
                        }
                        if (this.f2034a == null) {
                            AbstractC4553b.AbstractC4554a a = this.f2034a.mo50692a();
                            a.mo50700a("t2", currentTimeMillis);
                            a.commit();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        j2 = 0;
        if (j == j2) {
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        z3 = this.f2041i;
        if (z3) {
        }
        sharedPreferences = this.f2032a;
        if (sharedPreferences != null) {
        }
        try {
            if (this.f2034a == null) {
            }
        } catch (Exception unused5) {
        }
    }

    /* renamed from: a */
    private C4557d m2221a(String str) {
        File a = m2222a(str);
        if (a == null) {
            return null;
        }
        this.f2035a = new C4557d(a.getAbsolutePath());
        return this.f2035a;
    }

    /* renamed from: a */
    private File m2222a(String str) {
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
    private void m2223a(SharedPreferences sharedPreferences, AbstractC4553b bVar) {
        AbstractC4553b.AbstractC4554a a;
        if (sharedPreferences != null && bVar != null && (a = bVar.mo50692a()) != null) {
            a.mo50703b();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    a.mo50701a(key, (String) value);
                } else if (value instanceof Integer) {
                    a.mo50699a(key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    a.mo50700a(key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    a.mo50698a(key, ((Float) value).floatValue());
                } else if (value instanceof Boolean) {
                    a.mo50702a(key, ((Boolean) value).booleanValue());
                }
            }
            try {
                a.commit();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private void m2224a(AbstractC4553b bVar, SharedPreferences sharedPreferences) {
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
    private boolean m2226c() {
        AbstractC4553b bVar = this.f2034a;
        if (bVar == null) {
            return false;
        }
        boolean b = bVar.mo50693b();
        if (!b) {
            commit();
        }
        return b;
    }

    /* renamed from: b */
    private void m2225b() {
        AbstractC4553b bVar;
        SharedPreferences sharedPreferences;
        if (this.f2031a == null && (sharedPreferences = this.f2032a) != null) {
            this.f2031a = sharedPreferences.edit();
        }
        if (this.f2040h && this.f2033a == null && (bVar = this.f2034a) != null) {
            this.f2033a = bVar.mo50692a();
        }
        m2226c();
    }

    public void putString(String str, String str2) {
        if (!C4550g.m2205a(str) && !str.equals("t")) {
            m2225b();
            SharedPreferences.Editor editor = this.f2031a;
            if (editor != null) {
                editor.putString(str, str2);
            }
            AbstractC4553b.AbstractC4554a aVar = this.f2033a;
            if (aVar != null) {
                aVar.mo50701a(str, str2);
            }
        }
    }

    public void remove(String str) {
        if (!C4550g.m2205a(str) && !str.equals("t")) {
            m2225b();
            SharedPreferences.Editor editor = this.f2031a;
            if (editor != null) {
                editor.remove(str);
            }
            AbstractC4553b.AbstractC4554a aVar = this.f2033a;
            if (aVar != null) {
                aVar.mo50697a(str);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0085, code lost:
        if (r6.f2033a.commit() == false) goto L_0x0087;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x009f A[Catch:{ Exception -> 0x00a9 }] */
    public boolean commit() {
        boolean z;
        String str;
        Context context;
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editor = this.f2031a;
        if (editor != null) {
            if (!this.f2041i && this.f2032a != null) {
                editor.putLong("t", currentTimeMillis);
            }
            if (!this.f2031a.commit()) {
                z = false;
                if (!(this.f2032a == null || (context = this.mContext) == null)) {
                    this.f2032a = context.getSharedPreferences(this.f2036b, 0);
                }
                str = null;
                str = Environment.getExternalStorageState();
                if (!C4550g.m2205a(str)) {
                    if (str.equals("mounted")) {
                        if (this.f2034a == null) {
                            C4557d a = m2221a(this.f2037c);
                            if (a != null) {
                                this.f2034a = a.mo50710a(this.f2036b, 0);
                                if (!this.f2041i) {
                                    m2223a(this.f2032a, this.f2034a);
                                } else {
                                    m2224a(this.f2034a, this.f2032a);
                                }
                                this.f2033a = this.f2034a.mo50692a();
                            }
                        } else {
                            try {
                                if (this.f2033a != null) {
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                    if (str.equals("mounted") || (str.equals("mounted_ro") && this.f2034a != null)) {
                        try {
                            if (this.f2035a != null) {
                                this.f2034a = this.f2035a.mo50710a(this.f2036b, 0);
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
                return z;
            }
        }
        z = true;
        this.f2032a = context.getSharedPreferences(this.f2036b, 0);
        str = null;
        try {
            str = Environment.getExternalStorageState();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!C4550g.m2205a(str)) {
        }
        return z;
        z = false;
        if (this.f2035a != null) {
        }
        return z;
    }

    public String getString(String str) {
        m2226c();
        SharedPreferences sharedPreferences = this.f2032a;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!C4550g.m2205a(string)) {
                return string;
            }
        }
        AbstractC4553b bVar = this.f2034a;
        if (bVar != null) {
            return bVar.getString(str, "");
        }
        return "";
    }
}
