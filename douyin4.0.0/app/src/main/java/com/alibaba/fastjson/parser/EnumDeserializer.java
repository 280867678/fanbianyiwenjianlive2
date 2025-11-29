package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.p090a.ObjectDeserializer;
import java.lang.reflect.Type;
import java.util.Arrays;

/* renamed from: com.alibaba.fastjson.parser.c */
/* loaded from: classes.dex */
public class EnumDeserializer implements ObjectDeserializer {

    /* renamed from: a */
    protected final Enum[] f10711a;

    /* renamed from: b */
    protected final Enum[] f10712b;

    /* renamed from: c */
    protected long[] f10713c;

    /* renamed from: d */
    private final Class<?> f10714d;

    public EnumDeserializer(Class<?> cls) {
        this.f10714d = cls;
        this.f10712b = (Enum[]) cls.getEnumConstants();
        Enum[] enumArr = this.f10712b;
        long[] jArr = new long[enumArr.length];
        this.f10713c = new long[enumArr.length];
        int i = 0;
        while (true) {
            Enum[] enumArr2 = this.f10712b;
            if (i >= enumArr2.length) {
                break;
            }
            String name = enumArr2[i].name();
            long j = -3750763034362895579L;
            for (int i2 = 0; i2 < name.length(); i2++) {
                j = (j ^ name.charAt(i2)) * 1099511628211L;
            }
            jArr[i] = j;
            this.f10713c[i] = j;
            i++;
        }
        Arrays.sort(this.f10713c);
        this.f10711a = new Enum[this.f10712b.length];
        for (int i3 = 0; i3 < this.f10713c.length; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= jArr.length) {
                    break;
                } else if (this.f10713c[i3] == jArr[i4]) {
                    this.f10711a[i3] = this.f10712b[i4];
                    break;
                } else {
                    i4++;
                }
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.p090a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo33186a(DefaultJSONParser bVar, Type type, Object obj) {
        try {
            JSONLexer dVar = bVar.f10696c;
            int i = dVar.f10729g;
            if (i == 2) {
                int k = dVar.m33291k();
                dVar.m33312b(16);
                if (k >= 0 && k <= this.f10712b.length) {
                    return (T) this.f10712b[k];
                }
                throw new JSONException("parse enum " + this.f10714d.getName() + " error, value : " + k);
            } else if (i == 4) {
                String m = dVar.m33287m();
                dVar.m33312b(16);
                if (m.length() == 0) {
                    return null;
                }
                long j = -3750763034362895579L;
                for (int i2 = 0; i2 < m.length(); i2++) {
                    j = (j ^ m.charAt(i2)) * 1099511628211L;
                }
                int binarySearch = Arrays.binarySearch(this.f10713c, j);
                if (binarySearch < 0) {
                    return null;
                }
                return (T) this.f10711a[binarySearch];
            } else if (i == 8) {
                dVar.m33312b(16);
                return null;
            } else {
                Object h = bVar.m33336h();
                throw new JSONException("parse enum " + this.f10714d.getName() + " error, value : " + h);
            }
        } catch (JSONException e) {
            throw e;
        } catch (Exception e2) {
            throw new JSONException(e2.getMessage(), e2);
        }
    }
}
