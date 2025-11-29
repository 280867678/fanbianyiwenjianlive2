package com.crashlytics.android.answers;

import java.math.BigDecimal;
import java.util.Currency;

/* renamed from: com.crashlytics.android.answers.as */
/* loaded from: classes2.dex */
public class C4143as extends AbstractC4126ab<C4143as> {

    /* renamed from: a */
    static final String f12111a = "startCheckout";

    /* renamed from: b */
    static final BigDecimal f12112b = BigDecimal.valueOf(1000000L);

    /* renamed from: c */
    static final String f12113c = "totalPrice";

    /* renamed from: d */
    static final String f12114d = "currency";

    /* renamed from: e */
    static final String f12115e = "itemCount";

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.crashlytics.android.answers.AbstractC4126ab
    /* renamed from: a */
    public String mo56724a() {
        return f12111a;
    }

    /* renamed from: a */
    public C4143as m56822a(int i) {
        this.f12034l.m56799a(f12115e, (Number) Integer.valueOf(i));
        return this;
    }

    /* renamed from: a */
    public C4143as m56821a(BigDecimal bigDecimal) {
        if (!this.f12124j.m56793a(bigDecimal, f12113c)) {
            this.f12034l.m56799a(f12113c, (Number) Long.valueOf(m56819b(bigDecimal)));
        }
        return this;
    }

    /* renamed from: a */
    public C4143as m56820a(Currency currency) {
        if (!this.f12124j.m56793a(currency, f12114d)) {
            this.f12034l.m56797a(f12114d, currency.getCurrencyCode());
        }
        return this;
    }

    /* renamed from: b */
    long m56819b(BigDecimal bigDecimal) {
        return f12112b.multiply(bigDecimal).longValue();
    }
}
