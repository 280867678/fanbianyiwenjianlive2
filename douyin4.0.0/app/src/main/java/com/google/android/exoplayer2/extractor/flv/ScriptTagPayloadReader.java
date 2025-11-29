package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* renamed from: com.google.android.exoplayer2.extractor.flv.c */
/* loaded from: classes.dex */
final class ScriptTagPayloadReader extends TagPayloadReader {

    /* renamed from: b */
    private static final String f16084b = "onMetaData";

    /* renamed from: c */
    private static final String f16085c = "duration";

    /* renamed from: d */
    private static final int f16086d = 0;

    /* renamed from: e */
    private static final int f16087e = 1;

    /* renamed from: f */
    private static final int f16088f = 2;

    /* renamed from: g */
    private static final int f16089g = 3;

    /* renamed from: h */
    private static final int f16090h = 8;

    /* renamed from: i */
    private static final int f16091i = 9;

    /* renamed from: j */
    private static final int f16092j = 10;

    /* renamed from: k */
    private static final int f16093k = 11;

    /* renamed from: l */
    private long f16094l = C2423C.f15137b;

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    public void mo25692a() {
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected boolean mo25691a(ParsableByteArray qVar) {
        return true;
    }

    public ScriptTagPayloadReader() {
        super(null);
    }

    /* renamed from: b */
    public long m25701b() {
        return this.f16094l;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected void mo25690a(ParsableByteArray qVar, long j) throws ParserException {
        if (m25700b(qVar) != 2) {
            throw new ParserException();
        } else if (f16084b.equals(m25697e(qVar)) && m25700b(qVar) == 8) {
            HashMap<String, Object> h = m25694h(qVar);
            if (h.containsKey(f16085c)) {
                double doubleValue = ((Double) h.get(f16085c)).doubleValue();
                if (doubleValue > 0.0d) {
                    this.f16094l = (long) (doubleValue * 1000000.0d);
                }
            }
        }
    }

    /* renamed from: b */
    private static int m25700b(ParsableByteArray qVar) {
        return qVar.m22767h();
    }

    /* renamed from: c */
    private static Boolean m25699c(ParsableByteArray qVar) {
        boolean z = true;
        if (qVar.m22767h() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* renamed from: d */
    private static Double m25698d(ParsableByteArray qVar) {
        return Double.valueOf(Double.longBitsToDouble(qVar.m22754u()));
    }

    /* renamed from: e */
    private static String m25697e(ParsableByteArray qVar) {
        int i = qVar.m22766i();
        int d = qVar.m22774d();
        qVar.m22773d(i);
        return new String(qVar.f20508a, d, i);
    }

    /* renamed from: f */
    private static ArrayList<Object> m25696f(ParsableByteArray qVar) {
        int y = qVar.m22750y();
        ArrayList<Object> arrayList = new ArrayList<>(y);
        for (int i = 0; i < y; i++) {
            arrayList.add(m25702a(qVar, m25700b(qVar)));
        }
        return arrayList;
    }

    /* renamed from: g */
    private static HashMap<String, Object> m25695g(ParsableByteArray qVar) {
        HashMap<String, Object> hashMap = new HashMap<>();
        while (true) {
            String e = m25697e(qVar);
            int b = m25700b(qVar);
            if (b == 9) {
                return hashMap;
            }
            hashMap.put(e, m25702a(qVar, b));
        }
    }

    /* renamed from: h */
    private static HashMap<String, Object> m25694h(ParsableByteArray qVar) {
        int y = qVar.m22750y();
        HashMap<String, Object> hashMap = new HashMap<>(y);
        for (int i = 0; i < y; i++) {
            hashMap.put(m25697e(qVar), m25702a(qVar, m25700b(qVar)));
        }
        return hashMap;
    }

    /* renamed from: i */
    private static Date m25693i(ParsableByteArray qVar) {
        Date date = new Date((long) m25698d(qVar).doubleValue());
        qVar.m22773d(2);
        return date;
    }

    /* renamed from: a */
    private static Object m25702a(ParsableByteArray qVar, int i) {
        if (i == 8) {
            return m25694h(qVar);
        }
        switch (i) {
            case 0:
                return m25698d(qVar);
            case 1:
                return m25699c(qVar);
            case 2:
                return m25697e(qVar);
            case 3:
                return m25695g(qVar);
            default:
                switch (i) {
                    case 10:
                        return m25696f(qVar);
                    case 11:
                        return m25693i(qVar);
                    default:
                        return null;
                }
        }
    }
}
