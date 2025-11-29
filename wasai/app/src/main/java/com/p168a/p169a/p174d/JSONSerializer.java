package com.p168a.p169a.p174d;

import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONException;
import com.p168a.p169a.p177f.IOUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.GZIPOutputStream;

/* renamed from: com.a.a.d.ag */
/* loaded from: classes.dex */
public class JSONSerializer extends SerializeFilterable {

    /* renamed from: a */
    protected final SerializeConfig f7632a;

    /* renamed from: b */
    public final SerializeWriter f7633b;

    /* renamed from: c */
    protected IdentityHashMap<Object, SerialContext> f7634c;

    /* renamed from: d */
    protected SerialContext f7635d;

    /* renamed from: e */
    protected TimeZone f7636e;

    /* renamed from: f */
    protected Locale f7637f;

    /* renamed from: p */
    private int f7638p;

    /* renamed from: q */
    private String f7639q;

    /* renamed from: r */
    private String f7640r;

    /* renamed from: s */
    private DateFormat f7641s;

    public JSONSerializer() {
        this(new SerializeWriter(), SerializeConfig.m17049a());
    }

    public JSONSerializer(SerializeWriter baVar) {
        this(baVar, SerializeConfig.m17049a());
    }

    public JSONSerializer(SerializeWriter baVar, SerializeConfig axVar) {
        this.f7638p = 0;
        this.f7639q = "\t";
        this.f7634c = null;
        this.f7636e = JSON.f7380a;
        this.f7637f = JSON.f7381b;
        this.f7633b = baVar;
        this.f7632a = axVar;
    }

    /* renamed from: a */
    public String m17089a() {
        DateFormat dateFormat = this.f7641s;
        if (dateFormat instanceof SimpleDateFormat) {
            return ((SimpleDateFormat) dateFormat).toPattern();
        }
        return this.f7640r;
    }

    /* renamed from: b */
    public DateFormat m17077b() {
        String str;
        if (this.f7641s == null && (str = this.f7640r) != null) {
            this.f7641s = new SimpleDateFormat(str, this.f7637f);
            this.f7641s.setTimeZone(this.f7636e);
        }
        return this.f7641s;
    }

    /* renamed from: a */
    public void m17079a(String str) {
        this.f7640r = str;
        if (this.f7641s != null) {
            this.f7641s = null;
        }
    }

    /* renamed from: a */
    public void m17088a(SerialContext avVar, Object obj, Object obj2, int i) {
        m17087a(avVar, obj, obj2, i, 0);
    }

    /* renamed from: a */
    public void m17087a(SerialContext avVar, Object obj, Object obj2, int i, int i2) {
        if (!this.f7633b.f7697g) {
            this.f7635d = new SerialContext(avVar, obj, obj2, i, i2);
            if (this.f7634c == null) {
                this.f7634c = new IdentityHashMap<>();
            }
            this.f7634c.put(obj, this.f7635d);
        }
    }

    /* renamed from: a */
    public final boolean m17078a(Type type, Object obj) {
        return this.f7633b.m17017a(SerializerFeature.WriteClassName) && !(type == null && this.f7633b.m17017a(SerializerFeature.NotWriteRootClassName) && this.f7635d.f7654a == null);
    }

    /* renamed from: a */
    public boolean m17083a(Object obj) {
        SerialContext avVar;
        IdentityHashMap<Object, SerialContext> identityHashMap = this.f7634c;
        if (identityHashMap == null || (avVar = identityHashMap.get(obj)) == null) {
            return false;
        }
        Object obj2 = avVar.f7656c;
        return obj2 == null || (obj2 instanceof Integer) || (obj2 instanceof String);
    }

    /* renamed from: b */
    public void m17076b(Object obj) {
        SerialContext avVar = this.f7635d;
        if (obj == avVar.f7655b) {
            this.f7633b.write("{\"$ref\":\"@\"}");
            return;
        }
        SerialContext avVar2 = avVar.f7654a;
        if (avVar2 == null || obj != avVar2.f7655b) {
            while (avVar.f7654a != null) {
                avVar = avVar.f7654a;
            }
            if (obj == avVar.f7655b) {
                this.f7633b.write("{\"$ref\":\"$\"}");
                return;
            }
            this.f7633b.write("{\"$ref\":\"");
            this.f7633b.write(this.f7634c.get(obj).toString());
            this.f7633b.write("\"}");
            return;
        }
        this.f7633b.write("{\"$ref\":\"..\"}");
    }

    /* renamed from: c */
    public void m17074c() {
        this.f7638p++;
    }

    /* renamed from: d */
    public void m17072d() {
        this.f7638p--;
    }

    /* renamed from: e */
    public void m17071e() {
        this.f7633b.write(10);
        for (int i = 0; i < this.f7638p; i++) {
            this.f7633b.write(this.f7639q);
        }
    }

    /* renamed from: f */
    public SerializeWriter m17070f() {
        return this.f7633b;
    }

    public String toString() {
        return this.f7633b.toString();
    }

    /* renamed from: a */
    public void m17085a(SerializerFeature bbVar, boolean z) {
        this.f7633b.m17016a(bbVar, z);
    }

    /* renamed from: a */
    public boolean m17086a(SerializerFeature bbVar) {
        return this.f7633b.m17017a(bbVar);
    }

    /* renamed from: g */
    public void m17069g() {
        this.f7633b.m17007b();
    }

    /* renamed from: c */
    public final void m17073c(Object obj) {
        if (obj == null) {
            this.f7633b.m17007b();
            return;
        }
        try {
            m17084a(obj.getClass()).mo16958a(this, obj, null, null, 0);
        } catch (IOException e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public final void m17082a(Object obj, Object obj2) {
        m17081a(obj, obj2, (Type) null, 0);
    }

    /* renamed from: a */
    public final void m17081a(Object obj, Object obj2, Type type, int i) {
        try {
            if (obj == null) {
                this.f7633b.m17007b();
            } else {
                m17084a(obj.getClass()).mo16958a(this, obj, obj2, type, i);
            }
        } catch (IOException e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public final void m17080a(Object obj, String str) {
        if (obj instanceof Date) {
            DateFormat b = m17077b();
            if (b == null) {
                b = new SimpleDateFormat(str, this.f7637f);
                b.setTimeZone(this.f7636e);
            }
            this.f7633b.m17012a(b.format((Date) obj));
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if ("gzip".equals(str) || "gzip,base64".equals(str)) {
                GZIPOutputStream gZIPOutputStream = null;
                try {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        if (bArr.length < 512) {
                            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream, bArr.length);
                        } else {
                            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                        }
                        gZIPOutputStream.write(bArr);
                        gZIPOutputStream.finish();
                        this.f7633b.m17008a(byteArrayOutputStream.toByteArray());
                    } catch (IOException e) {
                        throw new JSONException("write gzipBytes error", e);
                    }
                } finally {
                    IOUtils.m16928a(gZIPOutputStream);
                }
            } else if ("hex".equals(str)) {
                this.f7633b.m17002b(bArr);
            } else {
                this.f7633b.m17008a(bArr);
            }
        } else {
            m17073c(obj);
        }
    }

    /* renamed from: b */
    public final void m17075b(String str) {
        StringCodec.f7741a.m16995a(this, str);
    }

    /* renamed from: a */
    public ObjectSerializer m17084a(Class<?> cls) {
        return this.f7632a.m17047a(cls);
    }
}
