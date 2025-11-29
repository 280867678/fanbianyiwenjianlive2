package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.C6836r;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* renamed from: com.google.android.exoplayer2.extractor.flv.c */
/* loaded from: classes4.dex */
final class C6185c extends TagPayloadReader {

    /* renamed from: b */
    private static final String f18899b = "onMetaData";

    /* renamed from: c */
    private static final String f18900c = "duration";

    /* renamed from: d */
    private static final int f18901d = 0;

    /* renamed from: e */
    private static final int f18902e = 1;

    /* renamed from: f */
    private static final int f18903f = 2;

    /* renamed from: g */
    private static final int f18904g = 3;

    /* renamed from: h */
    private static final int f18905h = 8;

    /* renamed from: i */
    private static final int f18906i = 9;

    /* renamed from: j */
    private static final int f18907j = 10;

    /* renamed from: k */
    private static final int f18908k = 11;

    /* renamed from: l */
    private long f18909l = C6011c.f17743b;

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    public void mo50305a() {
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected boolean mo50304a(C6836r rVar) {
        return true;
    }

    public C6185c() {
        super(null);
    }

    /* renamed from: b */
    public long m50314b() {
        return this.f18909l;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected void mo50303a(C6836r rVar, long j) throws ParserException {
        if (m50313b(rVar) != 2) {
            throw new ParserException();
        } else if (f18899b.equals(m50310e(rVar)) && m50313b(rVar) == 8) {
            HashMap<String, Object> h = m50307h(rVar);
            if (h.containsKey("duration")) {
                double doubleValue = ((Double) h.get("duration")).doubleValue();
                if (doubleValue > 0.0d) {
                    this.f18909l = (long) (doubleValue * 1000000.0d);
                }
            }
        }
    }

    /* renamed from: b */
    private static int m50313b(C6836r rVar) {
        return rVar.m47588h();
    }

    /* renamed from: c */
    private static Boolean m50312c(C6836r rVar) {
        boolean z = true;
        if (rVar.m47588h() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* renamed from: d */
    private static Double m50311d(C6836r rVar) {
        return Double.valueOf(Double.longBitsToDouble(rVar.m47575u()));
    }

    /* renamed from: e */
    private static String m50310e(C6836r rVar) {
        int i = rVar.m47587i();
        int d = rVar.m47595d();
        rVar.m47594d(i);
        return new String(rVar.f22633a, d, i);
    }

    /* renamed from: f */
    private static ArrayList<Object> m50309f(C6836r rVar) {
        int y = rVar.m47571y();
        ArrayList<Object> arrayList = new ArrayList<>(y);
        for (int i = 0; i < y; i++) {
            arrayList.add(m50315a(rVar, m50313b(rVar)));
        }
        return arrayList;
    }

    /* renamed from: g */
    private static HashMap<String, Object> m50308g(C6836r rVar) {
        HashMap<String, Object> hashMap = new HashMap<>();
        while (true) {
            String e = m50310e(rVar);
            int b = m50313b(rVar);
            if (b == 9) {
                return hashMap;
            }
            hashMap.put(e, m50315a(rVar, b));
        }
    }

    /* renamed from: h */
    private static HashMap<String, Object> m50307h(C6836r rVar) {
        int y = rVar.m47571y();
        HashMap<String, Object> hashMap = new HashMap<>(y);
        for (int i = 0; i < y; i++) {
            hashMap.put(m50310e(rVar), m50315a(rVar, m50313b(rVar)));
        }
        return hashMap;
    }

    /* renamed from: i */
    private static Date m50306i(C6836r rVar) {
        Date date = new Date((long) m50311d(rVar).doubleValue());
        rVar.m47594d(2);
        return date;
    }

    /* renamed from: a */
    private static Object m50315a(C6836r rVar, int i) {
        if (i == 0) {
            return m50311d(rVar);
        }
        if (i == 1) {
            return m50312c(rVar);
        }
        if (i == 2) {
            return m50310e(rVar);
        }
        if (i == 3) {
            return m50308g(rVar);
        }
        if (i == 8) {
            return m50307h(rVar);
        }
        if (i == 10) {
            return m50309f(rVar);
        }
        if (i != 11) {
            return null;
        }
        return m50306i(rVar);
    }
}
