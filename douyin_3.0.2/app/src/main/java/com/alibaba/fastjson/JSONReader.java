package com.alibaba.fastjson;

import androidx.core.view.PointerIconCompat;
import com.alibaba.fastjson.p082a.TypeUtils;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.Map;

/* renamed from: com.alibaba.fastjson.c */
/* loaded from: classes.dex */
public class JSONReader implements Closeable {

    /* renamed from: a */
    private final DefaultJSONParser f9140a;

    /* renamed from: b */
    private JSONStreamContext f9141b;

    /* renamed from: c */
    private Reader f9142c;

    public JSONReader(Reader reader) {
        this(new JSONLexer(m29567a(reader)));
        this.f9142c = reader;
    }

    /* renamed from: a */
    static String m29567a(Reader reader) {
        StringBuilder sb = new StringBuilder();
        try {
            char[] cArr = new char[2048];
            while (true) {
                int read = reader.read(cArr, 0, cArr.length);
                if (read < 0) {
                    return sb.toString();
                }
                sb.append(cArr, 0, read);
            }
        } catch (Exception e) {
            throw new JSONException("read string from reader error", e);
        }
    }

    public JSONReader(JSONLexer dVar) {
        this(new DefaultJSONParser(dVar));
    }

    public JSONReader(DefaultJSONParser bVar) {
        this.f9140a = bVar;
    }

    /* renamed from: a */
    public void m29568a(Feature feature, boolean z) {
        this.f9140a.m29522a(feature, z);
    }

    /* renamed from: a */
    public void m29570a() {
        if (this.f9141b == null) {
            this.f9141b = new JSONStreamContext(null, 1001);
        } else {
            m29553k();
            this.f9141b = new JSONStreamContext(this.f9141b, 1001);
        }
        this.f9140a.m29523a(12);
    }

    /* renamed from: b */
    public void m29562b() {
        this.f9140a.m29523a(13);
        m29552l();
    }

    /* renamed from: c */
    public void m29561c() {
        if (this.f9141b == null) {
            this.f9141b = new JSONStreamContext(null, PointerIconCompat.f4178f);
        } else {
            m29553k();
            this.f9141b = new JSONStreamContext(this.f9141b, PointerIconCompat.f4178f);
        }
        this.f9140a.m29523a(14);
    }

    /* renamed from: d */
    public void m29560d() {
        this.f9140a.m29523a(15);
        m29552l();
    }

    /* renamed from: k */
    private void m29553k() {
        switch (this.f9141b.f9149g) {
            case 1001:
            case PointerIconCompat.f4178f /* 1004 */:
                return;
            case 1002:
                this.f9140a.m29523a(17);
                return;
            case 1003:
            case 1005:
                this.f9140a.m29523a(16);
                return;
            default:
                throw new JSONException("illegal state : " + this.f9141b.f9149g);
        }
    }

    /* renamed from: l */
    private void m29552l() {
        int i;
        this.f9141b = this.f9141b.f9148f;
        JSONStreamContext eVar = this.f9141b;
        if (eVar != null) {
            switch (eVar.f9149g) {
                case 1001:
                case 1003:
                    i = 1002;
                    break;
                case 1002:
                    i = 1003;
                    break;
                case PointerIconCompat.f4178f /* 1004 */:
                    i = 1005;
                    break;
                default:
                    i = -1;
                    break;
            }
            if (i != -1) {
                this.f9141b.f9149g = i;
            }
        }
    }

    /* renamed from: e */
    public boolean m29559e() {
        if (this.f9141b != null) {
            int a = this.f9140a.f9166c.m29488a();
            int i = this.f9141b.f9149g;
            switch (i) {
                case 1001:
                case 1003:
                    return a != 13;
                case 1002:
                default:
                    throw new JSONException("illegal state : " + i);
                case PointerIconCompat.f4178f /* 1004 */:
                case 1005:
                    return a != 15;
            }
        } else {
            throw new JSONException("context is null");
        }
    }

    /* renamed from: f */
    public int m29558f() {
        return this.f9140a.f9166c.m29488a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f9140a.f9166c.m29471b();
        Reader reader = this.f9142c;
        if (reader != null) {
            try {
                reader.close();
            } catch (IOException e) {
                throw new JSONException("closed reader error", e);
            }
        }
    }

    /* renamed from: g */
    public Integer m29557g() {
        Object obj;
        if (this.f9141b == null) {
            obj = this.f9140a.m29492h();
        } else {
            m29551m();
            obj = this.f9140a.m29492h();
            m29550n();
        }
        return TypeUtils.m29573k(obj);
    }

    /* renamed from: h */
    public Long m29556h() {
        Object obj;
        if (this.f9141b == null) {
            obj = this.f9140a.m29492h();
        } else {
            m29551m();
            obj = this.f9140a.m29492h();
            m29550n();
        }
        return TypeUtils.m29574j(obj);
    }

    /* renamed from: i */
    public String m29555i() {
        Object obj;
        if (this.f9141b == null) {
            obj = this.f9140a.m29492h();
        } else {
            m29551m();
            obj = this.f9140a.m29492h();
            m29550n();
        }
        return TypeUtils.m29606a(obj);
    }

    /* renamed from: a */
    public <T> T m29569a(TypeReference<T> gVar) {
        return (T) m29564a(gVar.f9154b);
    }

    /* renamed from: a */
    public <T> T m29564a(Type type) {
        if (this.f9141b == null) {
            return (T) this.f9140a.m29514a(type);
        }
        m29551m();
        T t = (T) this.f9140a.m29514a(type);
        m29550n();
        return t;
    }

    /* renamed from: a */
    public <T> T m29566a(Class<T> cls) {
        if (this.f9141b == null) {
            return (T) this.f9140a.m29518a((Class<Object>) cls);
        }
        m29551m();
        T t = (T) this.f9140a.m29518a((Class<Object>) cls);
        m29550n();
        return t;
    }

    /* renamed from: a */
    public void m29565a(Object obj) {
        if (this.f9141b == null) {
            this.f9140a.m29516a(obj);
            return;
        }
        m29551m();
        this.f9140a.m29516a(obj);
        m29550n();
    }

    /* renamed from: j */
    public Object m29554j() {
        if (this.f9141b == null) {
            return this.f9140a.m29492h();
        }
        m29551m();
        Object h = this.f9140a.m29492h();
        m29550n();
        return h;
    }

    /* renamed from: a */
    public Object m29563a(Map map) {
        if (this.f9141b == null) {
            return this.f9140a.m29507a(map);
        }
        m29551m();
        Object a = this.f9140a.m29507a(map);
        m29550n();
        return a;
    }

    /* renamed from: m */
    private void m29551m() {
        int i = this.f9141b.f9149g;
        switch (i) {
            case 1001:
            case PointerIconCompat.f4178f /* 1004 */:
                return;
            case 1002:
                this.f9140a.m29523a(17);
                return;
            case 1003:
            case 1005:
                this.f9140a.m29523a(16);
                return;
            default:
                throw new JSONException("illegal state : " + i);
        }
    }

    /* renamed from: n */
    private void m29550n() {
        int i = this.f9141b.f9149g;
        int i2 = 1002;
        switch (i) {
            case 1001:
            case 1003:
                break;
            case 1002:
                i2 = 1003;
                break;
            case PointerIconCompat.f4178f /* 1004 */:
                i2 = 1005;
                break;
            case 1005:
                i2 = -1;
                break;
            default:
                throw new JSONException("illegal state : " + i);
        }
        if (i2 != -1) {
            this.f9141b.f9149g = i2;
        }
    }
}
