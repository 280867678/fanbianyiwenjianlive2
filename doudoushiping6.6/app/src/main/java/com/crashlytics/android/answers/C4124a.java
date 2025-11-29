package com.crashlytics.android.answers;

import java.math.BigDecimal;
import java.util.Currency;

/* renamed from: com.crashlytics.android.answers.a */
/* loaded from: classes2.dex */
public class C4124a extends AbstractC4126ab<C4124a> {

    /* renamed from: a */
    static final String f12024a = "addToCart";

    /* renamed from: b */
    static final BigDecimal f12025b = BigDecimal.valueOf(1000000L);

    /* renamed from: c */
    static final String f12026c = "itemId";

    /* renamed from: d */
    static final String f12027d = "itemName";

    /* renamed from: e */
    static final String f12028e = "itemType";

    /* renamed from: f */
    static final String f12029f = "itemPrice";

    /* renamed from: g */
    static final String f12030g = "currency";

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.crashlytics.android.answers.AbstractC4126ab
    /* renamed from: a */
    public String mo56724a() {
        return f12024a;
    }

    /* renamed from: a */
    public C4124a m56868a(String str) {
        this.f12034l.m56797a(f12026c, str);
        return this;
    }

    /* renamed from: b */
    public C4124a m56865b(String str) {
        this.f12034l.m56797a(f12027d, str);
        return this;
    }

    /* renamed from: c */
    public C4124a m56863c(String str) {
        this.f12034l.m56797a(f12028e, str);
        return this;
    }

    /* renamed from: a */
    public C4124a m56867a(BigDecimal bigDecimal) {
        if (!this.f12124j.m56793a(bigDecimal, f12029f)) {
            this.f12034l.m56799a(f12029f, (Number) Long.valueOf(m56864b(bigDecimal)));
        }
        return this;
    }

    /* renamed from: a */
    public C4124a m56866a(Currency currency) {
        if (!this.f12124j.m56793a(currency, f12030g)) {
            this.f12034l.m56797a(f12030g, currency.getCurrencyCode());
        }
        return this;
    }

    /* renamed from: b */
    long m56864b(BigDecimal bigDecimal) {
        return f12025b.multiply(bigDecimal).longValue();
    }
}
