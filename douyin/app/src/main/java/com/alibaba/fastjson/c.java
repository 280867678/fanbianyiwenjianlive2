package com.alibaba.fastjson;

import androidx.core.view.a0;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.b;
import com.alibaba.fastjson.parser.d;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.Map;

/* compiled from: JSONReader.java */
/* loaded from: classes.dex */
public class c implements Closeable {
    private final b o0;
    private e p0;
    private Reader q0;

    public c(Reader reader) {
        this(new d(a(reader)));
        this.q0 = reader;
    }

    private void Z() {
        int i;
        this.p0 = this.p0.f2926a;
        e eVar = this.p0;
        if (eVar != null) {
            switch (eVar.f2927b) {
                case 1001:
                case 1003:
                    i = 1002;
                    break;
                case 1002:
                    i = 1003;
                    break;
                case a0.g /* 1004 */:
                    i = 1005;
                    break;
                default:
                    i = -1;
                    break;
            }
            if (i != -1) {
                this.p0.f2927b = i;
            }
        }
    }

    static String a(Reader reader) {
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

    private void a0() {
        int i = this.p0.f2927b;
        int i2 = 1002;
        switch (i) {
            case 1001:
            case 1003:
                break;
            case 1002:
                i2 = 1003;
                break;
            case a0.g /* 1004 */:
                i2 = 1005;
                break;
            case 1005:
                i2 = -1;
                break;
            default:
                throw new JSONException("illegal state : " + i);
        }
        if (i2 != -1) {
            this.p0.f2927b = i2;
        }
    }

    private void b0() {
        int i = this.p0.f2927b;
        switch (i) {
            case 1001:
            case a0.g /* 1004 */:
                return;
            case 1002:
                this.o0.h(17);
                return;
            case 1003:
            case 1005:
                this.o0.h(16);
                return;
            default:
                throw new JSONException("illegal state : " + i);
        }
    }

    private void c0() {
        switch (this.p0.f2927b) {
            case 1001:
            case a0.g /* 1004 */:
                return;
            case 1002:
                this.o0.h(17);
                return;
            case 1003:
            case 1005:
                this.o0.h(16);
                return;
            default:
                throw new JSONException("illegal state : " + this.p0.f2927b);
        }
    }

    public void Q() {
        this.o0.h(15);
        Z();
    }

    public void R() {
        this.o0.h(13);
        Z();
    }

    public boolean S() {
        if (this.p0 != null) {
            int u = this.o0.s0.u();
            int i = this.p0.f2927b;
            switch (i) {
                case 1001:
                case 1003:
                    return u != 13;
                case 1002:
                default:
                    throw new JSONException("illegal state : " + i);
                case a0.g /* 1004 */:
                case 1005:
                    return u != 15;
            }
        } else {
            throw new JSONException("context is null");
        }
    }

    public int T() {
        return this.o0.s0.u();
    }

    public Integer U() {
        Object obj;
        if (this.p0 == null) {
            obj = this.o0.V();
        } else {
            b0();
            obj = this.o0.V();
            a0();
        }
        return com.alibaba.fastjson.h.d.j(obj);
    }

    public Object V() {
        if (this.p0 == null) {
            return this.o0.V();
        }
        b0();
        Object V = this.o0.V();
        a0();
        return V;
    }

    public String W() {
        Object obj;
        if (this.p0 == null) {
            obj = this.o0.V();
        } else {
            b0();
            obj = this.o0.V();
            a0();
        }
        return com.alibaba.fastjson.h.d.m(obj);
    }

    public void X() {
        if (this.p0 == null) {
            this.p0 = new e(null, a0.g);
        } else {
            c0();
            this.p0 = new e(this.p0, a0.g);
        }
        this.o0.h(14);
    }

    public void Y() {
        if (this.p0 == null) {
            this.p0 = new e(null, 1001);
        } else {
            c0();
            this.p0 = new e(this.p0, 1001);
        }
        this.o0.h(12);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.o0.s0.b();
        Reader reader = this.q0;
        if (reader != null) {
            try {
                reader.close();
            } catch (IOException e) {
                throw new JSONException("closed reader error", e);
            }
        }
    }

    public Long readLong() {
        Object obj;
        if (this.p0 == null) {
            obj = this.o0.V();
        } else {
            b0();
            obj = this.o0.V();
            a0();
        }
        return com.alibaba.fastjson.h.d.k(obj);
    }

    public c(d dVar) {
        this(new b(dVar));
    }

    public c(b bVar) {
        this.o0 = bVar;
    }

    public void a(Feature feature, boolean z) {
        this.o0.a(feature, z);
    }

    public <T> T a(g<T> gVar) {
        return (T) a(gVar.f2929a);
    }

    public <T> T a(Type type) {
        if (this.p0 == null) {
            return (T) this.o0.b(type);
        }
        b0();
        T t = (T) this.o0.b(type);
        a0();
        return t;
    }

    public <T> T a(Class<T> cls) {
        if (this.p0 == null) {
            return (T) this.o0.b((Class<Object>) cls);
        }
        b0();
        T t = (T) this.o0.b((Class<Object>) cls);
        a0();
        return t;
    }

    public void a(Object obj) {
        if (this.p0 == null) {
            this.o0.c(obj);
            return;
        }
        b0();
        this.o0.c(obj);
        a0();
    }

    public Object a(Map map) {
        if (this.p0 == null) {
            return this.o0.a(map);
        }
        b0();
        Object a2 = this.o0.a(map);
        a0();
        return a2;
    }
}
