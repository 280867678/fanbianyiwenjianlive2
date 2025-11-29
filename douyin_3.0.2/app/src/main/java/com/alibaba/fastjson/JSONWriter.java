package com.alibaba.fastjson;

import androidx.core.view.PointerIconCompat;
import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.SerializeWriter;
import com.alibaba.fastjson.serializer.SerializerFeature;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* renamed from: com.alibaba.fastjson.f */
/* loaded from: classes.dex */
public class JSONWriter implements Closeable, Flushable {

    /* renamed from: a */
    private SerializeWriter f9150a;

    /* renamed from: b */
    private JSONSerializer f9151b;

    /* renamed from: c */
    private JSONStreamContext f9152c;

    public JSONWriter(Writer writer) {
        this.f9150a = new SerializeWriter(writer);
        this.f9151b = new JSONSerializer(this.f9150a);
    }

    /* renamed from: a */
    public void m29548a(SerializerFeature serializerFeature, boolean z) {
        this.f9150a.m29325a(serializerFeature, z);
    }

    /* renamed from: a */
    public void m29549a() {
        if (this.f9152c != null) {
            m29540e();
        }
        this.f9152c = new JSONStreamContext(this.f9152c, 1001);
        this.f9150a.write(123);
    }

    /* renamed from: b */
    public void m29545b() {
        this.f9150a.write(125);
        m29539f();
    }

    /* renamed from: a */
    public void m29546a(String str) {
        m29543b(str);
    }

    /* renamed from: a */
    public void m29547a(Object obj) {
        m29544b(obj);
    }

    /* renamed from: b */
    public void m29543b(String str) {
        m29538g();
        this.f9151b.m29359b(str);
        m29537h();
    }

    /* renamed from: b */
    public void m29544b(Object obj) {
        m29538g();
        this.f9151b.m29362b(obj);
        m29537h();
    }

    /* renamed from: c */
    public void m29542c() {
        if (this.f9152c != null) {
            m29540e();
        }
        this.f9152c = new JSONStreamContext(this.f9152c, PointerIconCompat.f4178f);
        this.f9150a.write(91);
    }

    /* renamed from: e */
    private void m29540e() {
        int i = this.f9152c.f9149g;
        switch (this.f9152c.f9149g) {
            case 1001:
            case PointerIconCompat.f4178f /* 1004 */:
                return;
            case 1002:
                this.f9150a.write(58);
                return;
            case 1003:
            default:
                throw new JSONException("illegal state : " + i);
            case 1005:
                this.f9150a.write(44);
                return;
        }
    }

    /* renamed from: d */
    public void m29541d() {
        this.f9150a.write(93);
        m29539f();
    }

    /* renamed from: f */
    private void m29539f() {
        int i;
        this.f9152c = this.f9152c.f9148f;
        JSONStreamContext eVar = this.f9152c;
        if (eVar != null) {
            switch (eVar.f9149g) {
                case 1001:
                    i = 1002;
                    break;
                case 1002:
                    i = 1003;
                    break;
                case 1003:
                case 1005:
                default:
                    i = -1;
                    break;
                case PointerIconCompat.f4178f /* 1004 */:
                    i = 1005;
                    break;
            }
            if (i != -1) {
                this.f9152c.f9149g = i;
            }
        }
    }

    /* renamed from: g */
    private void m29538g() {
        JSONStreamContext eVar = this.f9152c;
        if (eVar != null) {
            switch (eVar.f9149g) {
                case 1001:
                case PointerIconCompat.f4178f /* 1004 */:
                default:
                    return;
                case 1002:
                    this.f9150a.write(58);
                    return;
                case 1003:
                    this.f9150a.write(44);
                    return;
                case 1005:
                    this.f9150a.write(44);
                    return;
            }
        }
    }

    /* renamed from: h */
    private void m29537h() {
        int i;
        JSONStreamContext eVar = this.f9152c;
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
                case 1005:
                default:
                    i = -1;
                    break;
            }
            if (i != -1) {
                this.f9152c.f9149g = i;
            }
        }
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.f9150a.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f9150a.close();
    }
}
