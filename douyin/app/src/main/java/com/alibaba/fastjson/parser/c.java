package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.p.f;
import java.lang.reflect.Type;
import java.util.Arrays;

/* compiled from: EnumDeserializer.java */
/* loaded from: classes.dex */
public class c implements f {

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f2944a;

    /* renamed from: b  reason: collision with root package name */
    protected final Enum[] f2945b;

    /* renamed from: c  reason: collision with root package name */
    protected final Enum[] f2946c;

    /* renamed from: d  reason: collision with root package name */
    protected long[] f2947d;

    public c(Class<?> cls) {
        this.f2944a = cls;
        this.f2946c = (Enum[]) cls.getEnumConstants();
        Enum[] enumArr = this.f2946c;
        long[] jArr = new long[enumArr.length];
        this.f2947d = new long[enumArr.length];
        int i = 0;
        while (true) {
            Enum[] enumArr2 = this.f2946c;
            if (i >= enumArr2.length) {
                break;
            }
            String name = enumArr2[i].name();
            long j = -3750763034362895579L;
            for (int i2 = 0; i2 < name.length(); i2++) {
                j = (j ^ name.charAt(i2)) * 1099511628211L;
            }
            jArr[i] = j;
            this.f2947d[i] = j;
            i++;
        }
        Arrays.sort(this.f2947d);
        this.f2945b = new Enum[this.f2946c.length];
        for (int i3 = 0; i3 < this.f2947d.length; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= jArr.length) {
                    break;
                } else if (this.f2947d[i3] == jArr[i4]) {
                    this.f2945b[i3] = this.f2946c[i4];
                    break;
                } else {
                    i4++;
                }
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.p.f
    public <T> T a(b bVar, Type type, Object obj) {
        try {
            d dVar = bVar.s0;
            int i = dVar.f2948a;
            if (i == 2) {
                int e = dVar.e();
                dVar.b(16);
                if (e >= 0 && e <= this.f2946c.length) {
                    return (T) this.f2946c[e];
                }
                throw new JSONException("parse enum " + this.f2944a.getName() + " error, value : " + e);
            } else if (i == 4) {
                String t = dVar.t();
                dVar.b(16);
                if (t.length() == 0) {
                    return null;
                }
                long j = -3750763034362895579L;
                for (int i2 = 0; i2 < t.length(); i2++) {
                    j = (j ^ t.charAt(i2)) * 1099511628211L;
                }
                int binarySearch = Arrays.binarySearch(this.f2947d, j);
                if (binarySearch < 0) {
                    return null;
                }
                return (T) this.f2945b[binarySearch];
            } else if (i == 8) {
                dVar.b(16);
                return null;
            } else {
                Object V = bVar.V();
                throw new JSONException("parse enum " + this.f2944a.getName() + " error, value : " + V);
            }
        } catch (JSONException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new JSONException(e3.getMessage(), e3);
        }
    }
}
