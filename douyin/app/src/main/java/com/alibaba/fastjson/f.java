package com.alibaba.fastjson;

import androidx.core.view.a0;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.serializer.m;
import com.alibaba.fastjson.serializer.z;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* compiled from: JSONWriter.java */
/* loaded from: classes.dex */
public class f implements Closeable, Flushable {
    private z o0;
    private m p0;
    private e q0;

    public f(Writer writer) {
        this.o0 = new z(writer);
        this.p0 = new m(this.o0);
    }

    private void U() {
        int i;
        e eVar = this.q0;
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
                case 1005:
                default:
                    i = -1;
                    break;
            }
            if (i != -1) {
                this.q0.f2927b = i;
            }
        }
    }

    private void V() {
        e eVar = this.q0;
        if (eVar != null) {
            switch (eVar.f2927b) {
                case 1001:
                case a0.g /* 1004 */:
                default:
                    return;
                case 1002:
                    this.o0.write(58);
                    return;
                case 1003:
                    this.o0.write(44);
                    return;
                case 1005:
                    this.o0.write(44);
                    return;
            }
        }
    }

    private void W() {
        int i = this.q0.f2927b;
        switch (i) {
            case 1001:
            case a0.g /* 1004 */:
                return;
            case 1002:
                this.o0.write(58);
                return;
            case 1003:
            default:
                throw new JSONException("illegal state : " + i);
            case 1005:
                this.o0.write(44);
                return;
        }
    }

    private void X() {
        int i;
        this.q0 = this.q0.f2926a;
        e eVar = this.q0;
        if (eVar != null) {
            switch (eVar.f2927b) {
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
                case a0.g /* 1004 */:
                    i = 1005;
                    break;
            }
            if (i != -1) {
                this.q0.f2927b = i;
            }
        }
    }

    public void Q() {
        this.o0.write(93);
        X();
    }

    public void R() {
        this.o0.write(125);
        X();
    }

    public void S() {
        if (this.q0 != null) {
            W();
        }
        this.q0 = new e(this.q0, a0.g);
        this.o0.write(91);
    }

    public void T() {
        if (this.q0 != null) {
            W();
        }
        this.q0 = new e(this.q0, 1001);
        this.o0.write(123);
    }

    public void a(SerializerFeature serializerFeature, boolean z) {
        this.o0.a(serializerFeature, z);
    }

    public void b(Object obj) {
        a(obj);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.o0.close();
    }

    public void e(String str) {
        f(str);
    }

    public void f(String str) {
        V();
        this.p0.b(str);
        U();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.o0.flush();
    }

    public void a(Object obj) {
        V();
        this.p0.a(obj);
        U();
    }
}
