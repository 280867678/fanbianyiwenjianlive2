package com.p117c.p118a.p119a.p122c;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.C7315b;
import com.p117c.p118a.p119a.C3831ar;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.c.a.a.c.c */
/* loaded from: classes2.dex */
public class C3865c extends C7315b {

    /* renamed from: a */
    public static final String f11352a = "moof";

    public C3865c() {
        super(f11352a);
    }

    /* renamed from: a */
    public List<Long> m57605a(C3831ar arVar) {
        ArrayList arrayList = new ArrayList();
        long j = 1;
        for (C3831ar.C3832a aVar : arVar.m57735c()) {
            if (aVar.m57731b() == 2) {
                arrayList.add(Long.valueOf(j));
            }
            j++;
        }
        return arrayList;
    }

    /* renamed from: a */
    public int m57606a() {
        return mo45223a(C3873k.class, false).size();
    }

    /* renamed from: b */
    public long[] m57604b() {
        List a = mo45223a(C3873k.class, false);
        long[] jArr = new long[a.size()];
        for (int i = 0; i < a.size(); i++) {
            jArr[i] = ((C3873k) a.get(i)).m57562a().m57548m();
        }
        return jArr;
    }

    /* renamed from: d */
    public List<C3874l> m57603d() {
        return mo45223a(C3874l.class, true);
    }

    /* renamed from: i */
    public List<C3877n> m57602i() {
        return mo45223a(C3877n.class, true);
    }

    /* renamed from: j */
    public AbstractC7461e m57601j() {
        return this.f24785s;
    }
}
