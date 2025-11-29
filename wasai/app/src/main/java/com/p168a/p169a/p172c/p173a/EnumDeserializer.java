package com.p168a.p169a.p172c.p173a;

import com.p168a.p169a.JSONException;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.JSONLexer;
import java.lang.reflect.Type;
import java.util.Arrays;

/* renamed from: com.a.a.c.a.g */
/* loaded from: classes.dex */
public class EnumDeserializer implements ObjectDeserializer {

    /* renamed from: a */
    protected final Enum[] f7486a;

    /* renamed from: b */
    protected final Enum[] f7487b;

    /* renamed from: c */
    protected long[] f7488c;

    /* renamed from: d */
    private final Class<?> f7489d;

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 2;
    }

    public EnumDeserializer(Class<?> cls) {
        this.f7489d = cls;
        this.f7487b = (Enum[]) cls.getEnumConstants();
        Enum[] enumArr = this.f7487b;
        long[] jArr = new long[enumArr.length];
        this.f7488c = new long[enumArr.length];
        int i = 0;
        while (true) {
            Enum[] enumArr2 = this.f7487b;
            if (i >= enumArr2.length) {
                break;
            }
            String name = enumArr2[i].name();
            long j = -2128831035;
            for (int i2 = 0; i2 < name.length(); i2++) {
                j = (j ^ name.charAt(i2)) * 16777619;
            }
            jArr[i] = j;
            this.f7488c[i] = j;
            i++;
        }
        Arrays.sort(this.f7488c);
        this.f7486a = new Enum[this.f7487b.length];
        for (int i3 = 0; i3 < this.f7488c.length; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= jArr.length) {
                    break;
                } else if (this.f7488c[i3] == jArr[i4]) {
                    this.f7486a[i3] = this.f7487b[i4];
                    break;
                } else {
                    i4++;
                }
            }
        }
    }

    /* renamed from: a */
    public Enum m17271a(long j) {
        int binarySearch;
        if (this.f7486a != null && (binarySearch = Arrays.binarySearch(this.f7488c, j)) >= 0) {
            return this.f7486a[binarySearch];
        }
        return null;
    }

    /* renamed from: a */
    public Enum<?> m17272a(int i) {
        return this.f7487b[i];
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        try {
            JSONLexer cVar = aVar.f7456d;
            int a = cVar.mo17222a();
            if (a == 2) {
                int n = cVar.mo17187n();
                cVar.mo17221a(16);
                if (n >= 0 && n <= this.f7487b.length) {
                    return (T) this.f7487b[n];
                }
                throw new JSONException("parse enum " + this.f7489d.getName() + " error, value : " + n);
            } else if (a == 4) {
                String l = cVar.mo17152l();
                cVar.mo17221a(16);
                if (l.length() == 0) {
                    return null;
                }
                return (T) Enum.valueOf(this.f7489d, l);
            } else if (a == 8) {
                cVar.mo17221a(16);
                return null;
            } else {
                Object m = aVar.m17310m();
                throw new JSONException("parse enum " + this.f7489d.getName() + " error, value : " + m);
            }
        } catch (JSONException e) {
            throw e;
        } catch (Exception e2) {
            throw new JSONException(e2.getMessage(), e2);
        }
    }
}
