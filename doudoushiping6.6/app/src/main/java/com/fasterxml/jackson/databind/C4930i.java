package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.AbstractC4775c;
import com.fasterxml.jackson.core.AbstractC4795e;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: com.fasterxml.jackson.databind.i */
/* loaded from: classes3.dex */
public class C4930i<T> implements Closeable, Iterator<T> {

    /* renamed from: a */
    protected static final C4930i<?> f14699a = new C4930i<>(null, null, null, null, false, null);

    /* renamed from: b */
    protected static final int f14700b = 0;

    /* renamed from: c */
    protected static final int f14701c = 1;

    /* renamed from: d */
    protected static final int f14702d = 2;

    /* renamed from: e */
    protected static final int f14703e = 3;

    /* renamed from: f */
    protected final JavaType f14704f;

    /* renamed from: g */
    protected final DeserializationContext f14705g;

    /* renamed from: h */
    protected final AbstractC4869d<T> f14706h;

    /* renamed from: i */
    protected final JsonParser f14707i;

    /* renamed from: j */
    protected final AbstractC4795e f14708j;

    /* renamed from: k */
    protected final T f14709k;

    /* renamed from: l */
    protected final boolean f14710l;

    /* renamed from: m */
    protected int f14711m;

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    public C4930i(JavaType javaType, JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC4869d<?> dVar, boolean z, Object obj) {
        this.f14704f = javaType;
        this.f14707i = jsonParser;
        this.f14705g = deserializationContext;
        this.f14706h = dVar;
        this.f14710l = z;
        if (obj == 0) {
            this.f14709k = null;
        } else {
            this.f14709k = obj;
        }
        if (jsonParser == null) {
            this.f14708j = null;
            this.f14711m = 0;
            return;
        }
        AbstractC4795e i = jsonParser.mo52551i();
        if (!z || !jsonParser.mo53937z()) {
            JsonToken w = jsonParser.mo53940w();
            if (w == JsonToken.START_OBJECT || w == JsonToken.START_ARRAY) {
                i = i.mo52526a();
            }
        } else {
            jsonParser.mo53976C();
        }
        this.f14708j = i;
        this.f14711m = 2;
    }

    /* renamed from: a */
    protected static <T> C4930i<T> m53561a() {
        return (C4930i<T>) f14699a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        try {
            return m53556b();
        } catch (JsonMappingException e) {
            return ((Boolean) m53560a(e)).booleanValue();
        } catch (IOException e2) {
            return ((Boolean) m53559a(e2)).booleanValue();
        }
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            return m53555c();
        } catch (JsonMappingException e) {
            throw new RuntimeJsonMappingException(e.getMessage(), e);
        } catch (IOException e2) {
            throw new RuntimeException(e2.getMessage(), e2);
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f14711m != 0) {
            this.f14711m = 0;
            JsonParser jsonParser = this.f14707i;
            if (jsonParser != null) {
                jsonParser.close();
            }
        }
    }

    /* renamed from: b */
    public boolean m53556b() throws IOException {
        JsonToken n;
        JsonParser jsonParser;
        int i = this.f14711m;
        if (i == 0) {
            return false;
        }
        if (i == 1) {
            m53550h();
        } else if (i != 2) {
            return true;
        }
        if (this.f14707i.mo53940w() == null && ((n = this.f14707i.mo52548n()) == null || n == JsonToken.END_ARRAY)) {
            this.f14711m = 0;
            if (this.f14710l && (jsonParser = this.f14707i) != null) {
                jsonParser.close();
            }
            return false;
        }
        this.f14711m = 3;
        return true;
    }

    /* renamed from: c */
    public T m53555c() throws IOException {
        T t;
        int i = this.f14711m;
        if (i == 0) {
            return (T) m53549i();
        }
        int i2 = 2;
        int i3 = 1;
        if ((i == i3 || i == i2) && !m53556b()) {
            return (T) m53549i();
        }
        try {
            if (this.f14709k == null) {
                t = this.f14706h.deserialize(this.f14707i, this.f14705g);
            } else {
                this.f14706h.deserialize(this.f14707i, this.f14705g, this.f14709k);
                t = this.f14709k;
            }
            return t;
        } finally {
            this.f14711m = i3;
            this.f14707i.mo53976C();
        }
    }

    /* renamed from: d */
    public List<T> m53554d() throws IOException {
        return m53557a((C4930i<T>) new ArrayList());
    }

    /* renamed from: a */
    public <L extends List<? super T>> L m53557a(L l) throws IOException {
        while (m53556b()) {
            l.add(m53555c());
        }
        return l;
    }

    /* renamed from: a */
    public <C extends Collection<? super T>> C m53558a(C c) throws IOException {
        while (m53556b()) {
            c.add(m53555c());
        }
        return c;
    }

    /* renamed from: e */
    public JsonParser m53553e() {
        return this.f14707i;
    }

    /* renamed from: f */
    public AbstractC4775c m53552f() {
        return this.f14707i.mo53949d();
    }

    /* renamed from: g */
    public JsonLocation m53551g() {
        return this.f14707i.mo52549k();
    }

    /* renamed from: h */
    protected void m53550h() throws IOException {
        JsonParser jsonParser = this.f14707i;
        if (jsonParser.mo52551i() != this.f14708j) {
            while (true) {
                JsonToken n = jsonParser.mo52548n();
                if (n == JsonToken.END_ARRAY || n == JsonToken.END_OBJECT) {
                    if (jsonParser.mo52551i() == this.f14708j) {
                        jsonParser.mo53976C();
                        return;
                    }
                } else if (n == JsonToken.START_ARRAY || n == JsonToken.START_OBJECT) {
                    jsonParser.mo53025s();
                } else if (n == null) {
                    return;
                }
            }
        }
    }

    /* renamed from: i */
    protected <R> R m53549i() {
        throw new NoSuchElementException();
    }

    /* renamed from: a */
    protected <R> R m53560a(JsonMappingException jsonMappingException) {
        throw new RuntimeJsonMappingException(jsonMappingException.getMessage(), jsonMappingException);
    }

    /* renamed from: a */
    protected <R> R m53559a(IOException iOException) {
        throw new RuntimeException(iOException.getMessage(), iOException);
    }
}
