package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.fasterxml.jackson.core.util.g */
/* loaded from: classes4.dex */
public class C4836g extends C4835f {

    /* renamed from: c */
    protected final JsonParser[] f14472c;

    /* renamed from: d */
    protected final boolean f14473d;

    /* renamed from: e */
    protected int f14474e;

    /* renamed from: f */
    protected boolean f14475f;

    @Deprecated
    protected C4836g(JsonParser[] jsonParserArr) {
        this(false, jsonParserArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected C4836g(boolean z, JsonParser[] jsonParserArr) {
        super(jsonParserArr[0]);
        boolean z2 = false;
        this.f14473d = z;
        if (z && this.f14471m.mo53938y()) {
            z2 = true;
        }
        this.f14475f = z2;
        this.f14472c = jsonParserArr;
        this.f14474e = 1;
    }

    /* renamed from: a */
    public static C4836g m53934a(boolean z, JsonParser jsonParser, JsonParser jsonParser2) {
        boolean z2 = jsonParser instanceof C4836g;
        if (!z2 && !(jsonParser2 instanceof C4836g)) {
            return new C4836g(z, new JsonParser[]{jsonParser, jsonParser2});
        }
        ArrayList arrayList = new ArrayList();
        if (z2) {
            ((C4836g) jsonParser).m53935a((List<JsonParser>) arrayList);
        } else {
            arrayList.add(jsonParser);
        }
        if (jsonParser2 instanceof C4836g) {
            ((C4836g) jsonParser2).m53935a((List<JsonParser>) arrayList);
        } else {
            arrayList.add(jsonParser2);
        }
        return new C4836g(z, (JsonParser[]) arrayList.toArray(new JsonParser[arrayList.size()]));
    }

    @Deprecated
    /* renamed from: a */
    public static C4836g m53936a(JsonParser jsonParser, JsonParser jsonParser2) {
        return m53934a(false, jsonParser, jsonParser2);
    }

    /* renamed from: a */
    protected void m53935a(List<JsonParser> list) {
        int length = this.f14472c.length;
        for (int i = this.f14474e - 1; i < length; i++) {
            JsonParser jsonParser = this.f14472c[i];
            if (jsonParser instanceof C4836g) {
                ((C4836g) jsonParser).m53935a(list);
            } else {
                list.add(jsonParser);
            }
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        do {
            this.f14471m.close();
        } while (m53932al());
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: n */
    public JsonToken mo52548n() throws IOException {
        if (this.f14471m == null) {
            return null;
        }
        if (this.f14475f) {
            this.f14475f = false;
            return this.f14471m.mo53942u();
        }
        JsonToken n = this.f14471m.mo52548n();
        return n == null ? m53931am() : n;
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: s */
    public JsonParser mo53025s() throws IOException {
        if (this.f14471m.mo53942u() != JsonToken.START_OBJECT && this.f14471m.mo53942u() != JsonToken.START_ARRAY) {
            return this;
        }
        int i = 1;
        while (true) {
            JsonToken n = mo52548n();
            if (n == null) {
                return this;
            }
            if (n.isStructStart()) {
                i++;
            } else if (n.isStructEnd() && i - 1 == 0) {
                return this;
            }
        }
    }

    /* renamed from: ak */
    public int m53933ak() {
        return this.f14472c.length;
    }

    /* renamed from: al */
    protected boolean m53932al() {
        int i = this.f14474e;
        JsonParser[] jsonParserArr = this.f14472c;
        if (i >= jsonParserArr.length) {
            return false;
        }
        this.f14474e = i + 1;
        this.f14471m = jsonParserArr[i];
        return true;
    }

    /* renamed from: am */
    protected JsonToken m53931am() throws IOException {
        JsonToken n;
        do {
            int i = this.f14474e;
            JsonParser[] jsonParserArr = this.f14472c;
            if (i >= jsonParserArr.length) {
                return null;
            }
            this.f14474e = i + 1;
            this.f14471m = jsonParserArr[i];
            if (this.f14473d && this.f14471m.mo53938y()) {
                return this.f14471m.mo53940w();
            }
            n = this.f14471m.mo52548n();
        } while (n == null);
        return n;
    }
}
