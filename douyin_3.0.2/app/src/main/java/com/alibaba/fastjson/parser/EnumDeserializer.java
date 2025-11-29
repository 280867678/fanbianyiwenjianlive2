package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.p083a.ObjectDeserializer;
import java.lang.reflect.Type;
import java.util.Arrays;

/* renamed from: com.alibaba.fastjson.parser.c */
/* loaded from: classes.dex */
public class EnumDeserializer implements ObjectDeserializer {

    /* renamed from: a */
    protected final Enum[] f9181a;

    /* renamed from: b */
    protected final Enum[] f9182b;

    /* renamed from: c */
    protected long[] f9183c;

    /* renamed from: d */
    private final Class<?> f9184d;

    public EnumDeserializer(Class<?> cls) {
        this.f9184d = cls;
        this.f9182b = (Enum[]) cls.getEnumConstants();
        Enum[] enumArr = this.f9182b;
        long[] jArr = new long[enumArr.length];
        this.f9183c = new long[enumArr.length];
        int i = 0;
        while (true) {
            Enum[] enumArr2 = this.f9182b;
            if (i >= enumArr2.length) {
                break;
            }
            String name = enumArr2[i].name();
            long j = -3750763034362895579L;
            for (int i2 = 0; i2 < name.length(); i2++) {
                j = (j ^ name.charAt(i2)) * 1099511628211L;
            }
            jArr[i] = j;
            this.f9183c[i] = j;
            i++;
        }
        Arrays.sort(this.f9183c);
        this.f9181a = new Enum[this.f9182b.length];
        for (int i3 = 0; i3 < this.f9183c.length; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= jArr.length) {
                    break;
                } else if (this.f9183c[i3] == jArr[i4]) {
                    this.f9181a[i3] = this.f9182b[i4];
                    break;
                } else {
                    i4++;
                }
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.p083a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo29342a(DefaultJSONParser bVar, Type type, Object obj) {
        try {
            JSONLexer dVar = bVar.f9166c;
            int i = dVar.f9199g;
            if (i == 2) {
                int k = dVar.m29447k();
                dVar.m29468b(16);
                if (k >= 0 && k <= this.f9182b.length) {
                    return (T) this.f9182b[k];
                }
                throw new JSONException("parse enum " + this.f9184d.getName() + " error, value : " + k);
            } else if (i == 4) {
                String m = dVar.m29443m();
                dVar.m29468b(16);
                if (m.length() == 0) {
                    return null;
                }
                long j = -3750763034362895579L;
                for (int i2 = 0; i2 < m.length(); i2++) {
                    j = (j ^ m.charAt(i2)) * 1099511628211L;
                }
                int binarySearch = Arrays.binarySearch(this.f9183c, j);
                if (binarySearch < 0) {
                    return null;
                }
                return (T) this.f9181a[binarySearch];
            } else if (i == 8) {
                dVar.m29468b(16);
                return null;
            } else {
                Object h = bVar.m29492h();
                throw new JSONException("parse enum " + this.f9184d.getName() + " error, value : " + h);
            }
        } catch (JSONException e) {
            throw e;
        } catch (Exception e2) {
            throw new JSONException(e2.getMessage(), e2);
        }
    }
}
