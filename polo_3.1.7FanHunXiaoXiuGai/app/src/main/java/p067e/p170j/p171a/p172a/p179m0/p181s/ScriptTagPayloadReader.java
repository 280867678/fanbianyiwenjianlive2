package p067e.p170j.p171a.p172a.p179m0.p181s;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.luck.picture.lib.model.LocalMediaLoader;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.s.d */
/* loaded from: classes.dex */
public final class ScriptTagPayloadReader extends TagPayloadReader {

    /* renamed from: b */
    public long f13927b = -9223372036854775807L;

    public ScriptTagPayloadReader() {
        super(null);
    }

    /* renamed from: c */
    public static Date m8257c(ParsableByteArray vVar) {
        Date date = new Date((long) m8256d(vVar).doubleValue());
        vVar.m6113f(2);
        return date;
    }

    /* renamed from: d */
    public static Double m8256d(ParsableByteArray vVar) {
        return Double.valueOf(Double.longBitsToDouble(vVar.m6102q()));
    }

    /* renamed from: e */
    public static HashMap<String, Object> m8255e(ParsableByteArray vVar) {
        int y = vVar.m6094y();
        HashMap<String, Object> hashMap = new HashMap<>(y);
        for (int i = 0; i < y; i++) {
            hashMap.put(m8252h(vVar), m8259a(vVar, m8251i(vVar)));
        }
        return hashMap;
    }

    /* renamed from: f */
    public static HashMap<String, Object> m8254f(ParsableByteArray vVar) {
        HashMap<String, Object> hashMap = new HashMap<>();
        while (true) {
            String h = m8252h(vVar);
            int i = m8251i(vVar);
            if (i == 9) {
                return hashMap;
            }
            hashMap.put(h, m8259a(vVar, i));
        }
    }

    /* renamed from: g */
    public static ArrayList<Object> m8253g(ParsableByteArray vVar) {
        int y = vVar.m6094y();
        ArrayList<Object> arrayList = new ArrayList<>(y);
        for (int i = 0; i < y; i++) {
            arrayList.add(m8259a(vVar, m8251i(vVar)));
        }
        return arrayList;
    }

    /* renamed from: h */
    public static String m8252h(ParsableByteArray vVar) {
        int A = vVar.m6132A();
        int c = vVar.m6120c();
        vVar.m6113f(A);
        return new String(vVar.f16474a, c, A);
    }

    /* renamed from: i */
    public static int m8251i(ParsableByteArray vVar) {
        return vVar.m6098u();
    }

    /* renamed from: a */
    public long m8260a() {
        return this.f13927b;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    public boolean mo8250a(ParsableByteArray vVar) {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: b */
    public void mo8249b(ParsableByteArray vVar, long j) throws ParserException {
        if (m8251i(vVar) != 2) {
            throw new ParserException();
        } else if ("onMetaData".equals(m8252h(vVar)) && m8251i(vVar) == 8) {
            HashMap<String, Object> e = m8255e(vVar);
            if (e.containsKey(LocalMediaLoader.DURATION)) {
                double doubleValue = ((Double) e.get(LocalMediaLoader.DURATION)).doubleValue();
                if (doubleValue > 0.0d) {
                    this.f13927b = (long) (doubleValue * 1000000.0d);
                }
            }
        }
    }

    /* renamed from: a */
    public static Object m8259a(ParsableByteArray vVar, int i) {
        if (i == 0) {
            return m8256d(vVar);
        }
        if (i == 1) {
            return m8258b(vVar);
        }
        if (i == 2) {
            return m8252h(vVar);
        }
        if (i == 3) {
            return m8254f(vVar);
        }
        if (i == 8) {
            return m8255e(vVar);
        }
        if (i == 10) {
            return m8253g(vVar);
        }
        if (i != 11) {
            return null;
        }
        return m8257c(vVar);
    }

    /* renamed from: b */
    public static Boolean m8258b(ParsableByteArray vVar) {
        boolean z = true;
        if (vVar.m6098u() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
