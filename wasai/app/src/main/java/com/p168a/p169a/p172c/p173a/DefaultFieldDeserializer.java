package com.p168a.p169a.p172c.p173a;

import com.p168a.p169a.JSONException;
import com.p168a.p169a.p170a.JSONField;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.ParseContext;
import com.p168a.p169a.p172c.ParserConfig;
import com.p168a.p169a.p177f.FieldInfo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* renamed from: com.a.a.c.a.f */
/* loaded from: classes.dex */
public class DefaultFieldDeserializer extends FieldDeserializer {

    /* renamed from: a */
    protected ObjectDeserializer f7485a;

    public DefaultFieldDeserializer(ParserConfig iVar, Class<?> cls, FieldInfo cVar) {
        super(cls, cVar);
    }

    /* renamed from: a */
    public ObjectDeserializer m17273a(ParserConfig iVar) {
        if (this.f7485a == null) {
            JSONField d = this.f7490b.m16937d();
            if (d == null || d.m17422k() == Void.class) {
                this.f7485a = iVar.m17143a(this.f7490b.f7800d, this.f7490b.f7801e);
            } else {
                try {
                    this.f7485a = (ObjectDeserializer) d.m17422k().newInstance();
                } catch (Exception e) {
                    throw new JSONException("create deserializeUsing ObjectDeserializer error", e);
                }
            }
        }
        return this.f7485a;
    }

    @Override // com.p168a.p169a.p172c.p173a.FieldDeserializer
    /* renamed from: a */
    public void mo17237a(DefaultJSONParser aVar, Object obj, Type type, Map<String, Object> map) {
        Type type2;
        byte[] bArr;
        if (this.f7485a == null) {
            m17273a(aVar.m17319d());
        }
        ObjectDeserializer sVar = this.f7485a;
        Type type3 = this.f7490b.f7801e;
        if (type instanceof ParameterizedType) {
            ParseContext g = aVar.m17316g();
            if (g != null) {
                g.f7583d = type;
            }
            Type a = FieldInfo.m16944a(this.f7491c, type, type3);
            sVar = aVar.m17319d().m17138a(a);
            type2 = a;
        } else {
            type2 = type3;
        }
        if ((sVar instanceof JavaBeanDeserializer) && this.f7490b.f7805i != 0) {
            bArr = ((JavaBeanDeserializer) sVar).m17258a(aVar, type2, this.f7490b.f7797a, this.f7490b.f7805i);
        } else if (this.f7490b.f7813q == null || !(sVar instanceof ContextObjectDeserializer)) {
            bArr = sVar.mo16974a(aVar, type2, this.f7490b.f7797a);
        } else {
            bArr = ((ContextObjectDeserializer) sVar).mo17246a(aVar, type2, this.f7490b.f7797a, this.f7490b.f7813q, this.f7490b.f7805i);
        }
        if ((bArr instanceof byte[]) && ("gzip".equals(this.f7490b.f7813q) || "gzip,base64".equals(this.f7490b.f7813q))) {
            try {
                GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream((byte[]) bArr));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    byte[] bArr2 = new byte[1024];
                    int read = gZIPInputStream.read(bArr2);
                    if (read == -1) {
                        break;
                    } else if (read > 0) {
                        byteArrayOutputStream.write(bArr2, 0, read);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException e) {
                throw new JSONException("unzip bytes error.", e);
            }
        }
        if (aVar.m17318e() == 1) {
            DefaultJSONParser.C1720a h = aVar.m17315h();
            h.f7470c = this;
            h.f7471d = aVar.m17316g();
            aVar.m17347a(0);
        } else if (obj == null) {
            map.put(this.f7490b.f7797a, bArr);
        } else {
            mo17236a(obj, bArr);
        }
    }

    @Override // com.p168a.p169a.p172c.p173a.FieldDeserializer
    /* renamed from: a */
    public int mo17267a() {
        ObjectDeserializer sVar = this.f7485a;
        if (sVar != null) {
            return sVar.mo16970b_();
        }
        return 2;
    }
}
