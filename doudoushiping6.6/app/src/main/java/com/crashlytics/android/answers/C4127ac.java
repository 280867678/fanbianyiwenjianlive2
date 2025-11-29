package com.crashlytics.android.answers;

import java.math.BigDecimal;
import java.util.Currency;

/* renamed from: com.crashlytics.android.answers.ac */
/* loaded from: classes2.dex */
public class C4127ac extends AbstractC4126ab<C4127ac> {

    /* renamed from: a */
    static final String f12035a = "purchase";

    /* renamed from: b */
    static final BigDecimal f12036b = BigDecimal.valueOf(1000000L);

    /* renamed from: c */
    static final String f12037c = "itemId";

    /* renamed from: d */
    static final String f12038d = "itemName";

    /* renamed from: e */
    static final String f12039e = "itemType";

    /* renamed from: f */
    static final String f12040f = "itemPrice";

    /* renamed from: g */
    static final String f12041g = "currency";

    /* renamed from: m */
    static final String f12042m = "success";

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.crashlytics.android.answers.AbstractC4126ab
    /* renamed from: a */
    public String mo56724a() {
        return f12035a;
    }

    /* renamed from: a */
    public C4127ac m56859a(String str) {
        this.f12034l.m56797a(f12037c, str);
        return this;
    }

    /* renamed from: b */
    public C4127ac m56855b(String str) {
        this.f12034l.m56797a(f12038d, str);
        return this;
    }

    /* renamed from: c */
    public C4127ac m56853c(String str) {
        this.f12034l.m56797a(f12039e, str);
        return this;
    }

    /* renamed from: a */
    public C4127ac m56858a(BigDecimal bigDecimal) {
        if (!this.f12124j.m56793a(bigDecimal, f12040f)) {
            this.f12034l.m56799a(f12040f, (Number) Long.valueOf(m56854b(bigDecimal)));
        }
        return this;
    }

    /* renamed from: a */
    public C4127ac m56857a(Currency currency) {
        if (!this.f12124j.m56793a(currency, f12041g)) {
            this.f12034l.m56797a(f12041g, currency.getCurrencyCode());
        }
        return this;
    }

    /* renamed from: a */
    public C4127ac m56856a(boolean z) {
        this.f12034l.m56797a("success", Boolean.toString(z));
        return this;
    }

    /* renamed from: b */
    long m56854b(BigDecimal bigDecimal) {
        return f12036b.multiply(bigDecimal).longValue();
    }
}
