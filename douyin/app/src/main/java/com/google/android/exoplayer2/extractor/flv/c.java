package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* compiled from: ScriptTagPayloadReader.java */
/* loaded from: classes.dex */
final class c extends TagPayloadReader {

    /* renamed from: c  reason: collision with root package name */
    private static final String f4709c = "onMetaData";

    /* renamed from: d  reason: collision with root package name */
    private static final String f4710d = "duration";
    private static final int e = 0;
    private static final int f = 1;
    private static final int g = 2;
    private static final int h = 3;
    private static final int i = 8;
    private static final int j = 9;
    private static final int k = 10;
    private static final int l = 11;

    /* renamed from: b  reason: collision with root package name */
    private long f4711b = C.f4435b;

    public c() {
        super(null);
    }

    private static Object a(q qVar, int i2) {
        if (i2 == 0) {
            return d(qVar);
        }
        if (i2 == 1) {
            return b(qVar);
        }
        if (i2 == 2) {
            return h(qVar);
        }
        if (i2 == 3) {
            return f(qVar);
        }
        if (i2 == 8) {
            return e(qVar);
        }
        if (i2 == 10) {
            return g(qVar);
        }
        if (i2 != 11) {
            return null;
        }
        return c(qVar);
    }

    private static Date c(q qVar) {
        Date date = new Date((long) d(qVar).doubleValue());
        qVar.f(2);
        return date;
    }

    private static Double d(q qVar) {
        return Double.valueOf(Double.longBitsToDouble(qVar.t()));
    }

    private static HashMap<String, Object> e(q qVar) {
        int B = qVar.B();
        HashMap<String, Object> hashMap = new HashMap<>(B);
        for (int i2 = 0; i2 < B; i2++) {
            hashMap.put(h(qVar), a(qVar, i(qVar)));
        }
        return hashMap;
    }

    private static HashMap<String, Object> f(q qVar) {
        HashMap<String, Object> hashMap = new HashMap<>();
        while (true) {
            String h2 = h(qVar);
            int i2 = i(qVar);
            if (i2 == 9) {
                return hashMap;
            }
            hashMap.put(h2, a(qVar, i2));
        }
    }

    private static ArrayList<Object> g(q qVar) {
        int B = qVar.B();
        ArrayList<Object> arrayList = new ArrayList<>(B);
        for (int i2 = 0; i2 < B; i2++) {
            arrayList.add(a(qVar, i(qVar)));
        }
        return arrayList;
    }

    private static String h(q qVar) {
        int D = qVar.D();
        int c2 = qVar.c();
        qVar.f(D);
        return new String(qVar.f5683a, c2, D);
    }

    private static int i(q qVar) {
        return qVar.x();
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public void a() {
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean a(q qVar) {
        return true;
    }

    public long b() {
        return this.f4711b;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected void b(q qVar, long j2) throws ParserException {
        if (i(qVar) != 2) {
            throw new ParserException();
        } else if (f4709c.equals(h(qVar)) && i(qVar) == 8) {
            HashMap<String, Object> e2 = e(qVar);
            if (e2.containsKey(f4710d)) {
                double doubleValue = ((Double) e2.get(f4710d)).doubleValue();
                if (doubleValue > 0.0d) {
                    this.f4711b = (long) (doubleValue * 1000000.0d);
                }
            }
        }
    }

    private static Boolean b(q qVar) {
        boolean z = true;
        if (qVar.x() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
