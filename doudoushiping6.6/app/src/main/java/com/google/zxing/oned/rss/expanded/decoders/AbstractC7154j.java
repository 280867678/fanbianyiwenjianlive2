package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7057a;
import com.one.cucumber.constants.AbstractC8888a;
import com.one.cucumber.constants.C8915i;
import com.tomatolive.library.utils.ConstantUtils;

/* renamed from: com.google.zxing.oned.rss.expanded.decoders.j */
/* loaded from: classes4.dex */
public abstract class AbstractC7154j {

    /* renamed from: a */
    private final C7057a f23563a;

    /* renamed from: b */
    private final C7162r f23564b;

    /* renamed from: a */
    public abstract String mo46416a() throws NotFoundException, FormatException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC7154j(C7057a aVar) {
        this.f23563a = aVar;
        this.f23564b = new C7162r(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final C7057a m46418b() {
        return this.f23563a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final C7162r m46417c() {
        return this.f23564b;
    }

    /* renamed from: a */
    public static AbstractC7154j m46419a(C7057a aVar) {
        if (aVar.m46825a(1)) {
            return new C7151g(aVar);
        }
        if (!aVar.m46825a(2)) {
            return new C7155k(aVar);
        }
        int a = C7162r.m46395a(aVar, 1, 4);
        if (a == 4) {
            return new C7145a(aVar);
        }
        if (a == 5) {
            return new C7146b(aVar);
        }
        int a2 = C7162r.m46395a(aVar, 1, 5);
        if (a2 == 12) {
            return new C7147c(aVar);
        }
        if (a2 == 13) {
            return new C7148d(aVar);
        }
        switch (C7162r.m46395a(aVar, 1, 7)) {
            case 56:
                return new C7149e(aVar, "310", AbstractC8888a.f28881k);
            case 57:
                return new C7149e(aVar, "320", AbstractC8888a.f28881k);
            case 58:
                return new C7149e(aVar, "310", "13");
            case 59:
                return new C7149e(aVar, "320", "13");
            case 60:
                return new C7149e(aVar, "310", ConstantUtils.DEFAULT_CHARACTER_LIMIT);
            case 61:
                return new C7149e(aVar, "320", ConstantUtils.DEFAULT_CHARACTER_LIMIT);
            case 62:
                return new C7149e(aVar, "310", C8915i.f29290d);
            case 63:
                return new C7149e(aVar, "320", C8915i.f29290d);
            default:
                throw new IllegalStateException("unknown decoder: ".concat(String.valueOf(aVar)));
        }
    }
}
