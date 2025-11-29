package com.alibaba.fastjson;

import androidx.core.view.PointerIconCompat;
import com.alibaba.fastjson.p089a.TypeUtils;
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
    private final DefaultJSONParser f10670a;

    /* renamed from: b */
    private JSONStreamContext f10671b;

    /* renamed from: c */
    private Reader f10672c;

    public JSONReader(Reader reader) {
        this(new JSONLexer(m33411a(reader)));
        this.f10672c = reader;
    }

    /* renamed from: a */
    static String m33411a(Reader reader) {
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
        this.f10670a = bVar;
    }

    /* renamed from: a */
    public void m33412a(Feature feature, boolean z) {
        this.f10670a.m33366a(feature, z);
    }

    /* renamed from: a */
    public void m33414a() {
        if (this.f10671b == null) {
            this.f10671b = new JSONStreamContext(null, 1001);
        } else {
            m33397k();
            this.f10671b = new JSONStreamContext(this.f10671b, 1001);
        }
        this.f10670a.m33367a(12);
    }

    /* renamed from: b */
    public void m33406b() {
        this.f10670a.m33367a(13);
        m33396l();
    }

    /* renamed from: c */
    public void m33405c() {
        if (this.f10671b == null) {
            this.f10671b = new JSONStreamContext(null, PointerIconCompat.f5357f);
        } else {
            m33397k();
            this.f10671b = new JSONStreamContext(this.f10671b, PointerIconCompat.f5357f);
        }
        this.f10670a.m33367a(14);
    }

    /* renamed from: d */
    public void m33404d() {
        this.f10670a.m33367a(15);
        m33396l();
    }

    /* renamed from: k */
    private void m33397k() {
        switch (this.f10671b.f10679g) {
            case 1001:
            case PointerIconCompat.f5357f /* 1004 */:
                return;
            case 1002:
                this.f10670a.m33367a(17);
                return;
            case 1003:
            case 1005:
                this.f10670a.m33367a(16);
                return;
            default:
                throw new JSONException("illegal state : " + this.f10671b.f10679g);
        }
    }

    /* renamed from: l */
    private void m33396l() {
        int i;
        this.f10671b = this.f10671b.f10678f;
        JSONStreamContext eVar = this.f10671b;
        if (eVar != null) {
            switch (eVar.f10679g) {
                case 1001:
                case 1003:
                    i = 1002;
                    break;
                case 1002:
                    i = 1003;
                    break;
                case PointerIconCompat.f5357f /* 1004 */:
                    i = 1005;
                    break;
                default:
                    i = -1;
                    break;
            }
            if (i != -1) {
                this.f10671b.f10679g = i;
            }
        }
    }

    /* renamed from: e */
    public boolean m33403e() {
        if (this.f10671b != null) {
            int a = this.f10670a.f10696c.m33332a();
            int i = this.f10671b.f10679g;
            switch (i) {
                case 1001:
                case 1003:
                    return a != 13;
                case 1002:
                default:
                    throw new JSONException("illegal state : " + i);
                case PointerIconCompat.f5357f /* 1004 */:
                case 1005:
                    return a != 15;
            }
        } else {
            throw new JSONException("context is null");
        }
    }

    /* renamed from: f */
    public int m33402f() {
        return this.f10670a.f10696c.m33332a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f10670a.f10696c.m33315b();
        Reader reader = this.f10672c;
        if (reader != null) {
            try {
                reader.close();
            } catch (IOException e) {
                throw new JSONException("closed reader error", e);
            }
        }
    }

    /* renamed from: g */
    public Integer m33401g() {
        Object obj;
        if (this.f10671b == null) {
            obj = this.f10670a.m33336h();
        } else {
            m33395m();
            obj = this.f10670a.m33336h();
            m33394n();
        }
        return TypeUtils.m33417k(obj);
    }

    /* renamed from: h */
    public Long m33400h() {
        Object obj;
        if (this.f10671b == null) {
            obj = this.f10670a.m33336h();
        } else {
            m33395m();
            obj = this.f10670a.m33336h();
            m33394n();
        }
        return TypeUtils.m33418j(obj);
    }

    /* renamed from: i */
    public String m33399i() {
        Object obj;
        if (this.f10671b == null) {
            obj = this.f10670a.m33336h();
        } else {
            m33395m();
            obj = this.f10670a.m33336h();
            m33394n();
        }
        return TypeUtils.m33450a(obj);
    }

    /* renamed from: a */
    public <T> T m33413a(TypeReference<T> gVar) {
        return (T) m33408a(gVar.f10684b);
    }

    /* renamed from: a */
    public <T> T m33408a(Type type) {
        if (this.f10671b == null) {
            return (T) this.f10670a.m33358a(type);
        }
        m33395m();
        T t = (T) this.f10670a.m33358a(type);
        m33394n();
        return t;
    }

    /* renamed from: a */
    public <T> T m33410a(Class<T> cls) {
        if (this.f10671b == null) {
            return (T) this.f10670a.m33362a((Class<Object>) cls);
        }
        m33395m();
        T t = (T) this.f10670a.m33362a((Class<Object>) cls);
        m33394n();
        return t;
    }

    /* renamed from: a */
    public void m33409a(Object obj) {
        if (this.f10671b == null) {
            this.f10670a.m33360a(obj);
            return;
        }
        m33395m();
        this.f10670a.m33360a(obj);
        m33394n();
    }

    /* renamed from: j */
    public Object m33398j() {
        if (this.f10671b == null) {
            return this.f10670a.m33336h();
        }
        m33395m();
        Object h = this.f10670a.m33336h();
        m33394n();
        return h;
    }

    /* renamed from: a */
    public Object m33407a(Map map) {
        if (this.f10671b == null) {
            return this.f10670a.m33351a(map);
        }
        m33395m();
        Object a = this.f10670a.m33351a(map);
        m33394n();
        return a;
    }

    /* renamed from: m */
    private void m33395m() {
        int i = this.f10671b.f10679g;
        switch (i) {
            case 1001:
            case PointerIconCompat.f5357f /* 1004 */:
                return;
            case 1002:
                this.f10670a.m33367a(17);
                return;
            case 1003:
            case 1005:
                this.f10670a.m33367a(16);
                return;
            default:
                throw new JSONException("illegal state : " + i);
        }
    }

    /* renamed from: n */
    private void m33394n() {
        int i = this.f10671b.f10679g;
        int i2 = 1002;
        switch (i) {
            case 1001:
            case 1003:
                break;
            case 1002:
                i2 = 1003;
                break;
            case PointerIconCompat.f5357f /* 1004 */:
                i2 = 1005;
                break;
            case 1005:
                i2 = -1;
                break;
            default:
                throw new JSONException("illegal state : " + i);
        }
        if (i2 != -1) {
            this.f10671b.f10679g = i2;
        }
    }
}
