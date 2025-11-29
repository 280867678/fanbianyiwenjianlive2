package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* renamed from: com.google.android.exoplayer2.extractor.flv.c */
/* loaded from: classes.dex */
final class ScriptTagPayloadReader extends TagPayloadReader {

    /* renamed from: b */
    private static final String f14058b = "onMetaData";

    /* renamed from: c */
    private static final String f14059c = "duration";

    /* renamed from: d */
    private static final int f14060d = 0;

    /* renamed from: e */
    private static final int f14061e = 1;

    /* renamed from: f */
    private static final int f14062f = 2;

    /* renamed from: g */
    private static final int f14063g = 3;

    /* renamed from: h */
    private static final int f14064h = 8;

    /* renamed from: i */
    private static final int f14065i = 9;

    /* renamed from: j */
    private static final int f14066j = 10;

    /* renamed from: k */
    private static final int f14067k = 11;

    /* renamed from: l */
    private long f14068l = C2061C.f13111b;

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    public void mo23107a() {
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected boolean mo23106a(ParsableByteArray qVar) {
        return true;
    }

    public ScriptTagPayloadReader() {
        super(null);
    }

    /* renamed from: b */
    public long m23116b() {
        return this.f14068l;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected void mo23105a(ParsableByteArray qVar, long j) throws ParserException {
        if (m23115b(qVar) != 2) {
            throw new ParserException();
        } else if (f14058b.equals(m23112e(qVar)) && m23115b(qVar) == 8) {
            HashMap<String, Object> h = m23109h(qVar);
            if (h.containsKey(f14059c)) {
                double doubleValue = ((Double) h.get(f14059c)).doubleValue();
                if (doubleValue > 0.0d) {
                    this.f14068l = (long) (doubleValue * 1000000.0d);
                }
            }
        }
    }

    /* renamed from: b */
    private static int m23115b(ParsableByteArray qVar) {
        return qVar.m20182h();
    }

    /* renamed from: c */
    private static Boolean m23114c(ParsableByteArray qVar) {
        boolean z = true;
        if (qVar.m20182h() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* renamed from: d */
    private static Double m23113d(ParsableByteArray qVar) {
        return Double.valueOf(Double.longBitsToDouble(qVar.m20169u()));
    }

    /* renamed from: e */
    private static String m23112e(ParsableByteArray qVar) {
        int i = qVar.m20181i();
        int d = qVar.m20189d();
        qVar.m20188d(i);
        return new String(qVar.f18482a, d, i);
    }

    /* renamed from: f */
    private static ArrayList<Object> m23111f(ParsableByteArray qVar) {
        int y = qVar.m20165y();
        ArrayList<Object> arrayList = new ArrayList<>(y);
        for (int i = 0; i < y; i++) {
            arrayList.add(m23117a(qVar, m23115b(qVar)));
        }
        return arrayList;
    }

    /* renamed from: g */
    private static HashMap<String, Object> m23110g(ParsableByteArray qVar) {
        HashMap<String, Object> hashMap = new HashMap<>();
        while (true) {
            String e = m23112e(qVar);
            int b = m23115b(qVar);
            if (b == 9) {
                return hashMap;
            }
            hashMap.put(e, m23117a(qVar, b));
        }
    }

    /* renamed from: h */
    private static HashMap<String, Object> m23109h(ParsableByteArray qVar) {
        int y = qVar.m20165y();
        HashMap<String, Object> hashMap = new HashMap<>(y);
        for (int i = 0; i < y; i++) {
            hashMap.put(m23112e(qVar), m23117a(qVar, m23115b(qVar)));
        }
        return hashMap;
    }

    /* renamed from: i */
    private static Date m23108i(ParsableByteArray qVar) {
        Date date = new Date((long) m23113d(qVar).doubleValue());
        qVar.m20188d(2);
        return date;
    }

    /* renamed from: a */
    private static Object m23117a(ParsableByteArray qVar, int i) {
        if (i == 8) {
            return m23109h(qVar);
        }
        switch (i) {
            case 0:
                return m23113d(qVar);
            case 1:
                return m23114c(qVar);
            case 2:
                return m23112e(qVar);
            case 3:
                return m23110g(qVar);
            default:
                switch (i) {
                    case 10:
                        return m23111f(qVar);
                    case 11:
                        return m23108i(qVar);
                    default:
                        return null;
                }
        }
    }
}
