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
    private SerializeWriter f10680a;

    /* renamed from: b */
    private JSONSerializer f10681b;

    /* renamed from: c */
    private JSONStreamContext f10682c;

    public JSONWriter(Writer writer) {
        this.f10680a = new SerializeWriter(writer);
        this.f10681b = new JSONSerializer(this.f10680a);
    }

    /* renamed from: a */
    public void m33392a(SerializerFeature serializerFeature, boolean z) {
        this.f10680a.m33169a(serializerFeature, z);
    }

    /* renamed from: a */
    public void m33393a() {
        if (this.f10682c != null) {
            m33384e();
        }
        this.f10682c = new JSONStreamContext(this.f10682c, 1001);
        this.f10680a.write(123);
    }

    /* renamed from: b */
    public void m33389b() {
        this.f10680a.write(125);
        m33383f();
    }

    /* renamed from: a */
    public void m33390a(String str) {
        m33387b(str);
    }

    /* renamed from: a */
    public void m33391a(Object obj) {
        m33388b(obj);
    }

    /* renamed from: b */
    public void m33387b(String str) {
        m33382g();
        this.f10681b.m33203b(str);
        m33381h();
    }

    /* renamed from: b */
    public void m33388b(Object obj) {
        m33382g();
        this.f10681b.m33206b(obj);
        m33381h();
    }

    /* renamed from: c */
    public void m33386c() {
        if (this.f10682c != null) {
            m33384e();
        }
        this.f10682c = new JSONStreamContext(this.f10682c, PointerIconCompat.f5357f);
        this.f10680a.write(91);
    }

    /* renamed from: e */
    private void m33384e() {
        int i = this.f10682c.f10679g;
        switch (this.f10682c.f10679g) {
            case 1001:
            case PointerIconCompat.f5357f /* 1004 */:
                return;
            case 1002:
                this.f10680a.write(58);
                return;
            case 1003:
            default:
                throw new JSONException("illegal state : " + i);
            case 1005:
                this.f10680a.write(44);
                return;
        }
    }

    /* renamed from: d */
    public void m33385d() {
        this.f10680a.write(93);
        m33383f();
    }

    /* renamed from: f */
    private void m33383f() {
        int i;
        this.f10682c = this.f10682c.f10678f;
        JSONStreamContext eVar = this.f10682c;
        if (eVar != null) {
            switch (eVar.f10679g) {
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
                case PointerIconCompat.f5357f /* 1004 */:
                    i = 1005;
                    break;
            }
            if (i != -1) {
                this.f10682c.f10679g = i;
            }
        }
    }

    /* renamed from: g */
    private void m33382g() {
        JSONStreamContext eVar = this.f10682c;
        if (eVar != null) {
            switch (eVar.f10679g) {
                case 1001:
                case PointerIconCompat.f5357f /* 1004 */:
                default:
                    return;
                case 1002:
                    this.f10680a.write(58);
                    return;
                case 1003:
                    this.f10680a.write(44);
                    return;
                case 1005:
                    this.f10680a.write(44);
                    return;
            }
        }
    }

    /* renamed from: h */
    private void m33381h() {
        int i;
        JSONStreamContext eVar = this.f10682c;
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
                case 1005:
                default:
                    i = -1;
                    break;
            }
            if (i != -1) {
                this.f10682c.f10679g = i;
            }
        }
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.f10680a.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f10680a.close();
    }
}
