package tencent.p558r7;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import tencent.p179f0.ContextCompat;
import tencent.p279i7.C2384c;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.p */
/* loaded from: classes.dex */
public final class C4944p extends AbstractC4807d6 {

    /* renamed from: c */
    public long f19281c;

    /* renamed from: d */
    public String f19282d;

    /* renamed from: e */
    public AccountManager f19283e;

    /* renamed from: f */
    public Boolean f19284f;

    /* renamed from: g */
    public long f19285g;

    public C4944p(C4866i5 i5Var) {
        super(i5Var);
    }

    @Override // tencent.p558r7.AbstractC4807d6
    /* renamed from: j */
    public final boolean mo3896j() {
        Calendar calendar = Calendar.getInstance();
        this.f19281c = TimeUnit.MINUTES.convert(calendar.get(16) + calendar.get(15), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        this.f19282d = outline.m3661E(language.toLowerCase(locale2), "-", locale.getCountry().toLowerCase(locale2));
        return false;
    }

    /* renamed from: o */
    public final long m3979o() {
        mo4266h();
        return this.f19285g;
    }

    /* renamed from: p */
    public final long m3978p() {
        m4276k();
        return this.f19281c;
    }

    /* renamed from: q */
    public final String m3977q() {
        m4276k();
        return this.f19282d;
    }

    /* renamed from: r */
    public final boolean m3976r() {
        Account[] result;
        mo4266h();
        Objects.requireNonNull((C2384c) this.f18755a.f18962n);
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f19285g > 86400000) {
            this.f19284f = null;
        }
        Boolean bool = this.f19284f;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (ContextCompat.m8849a(this.f18755a.f18949a, "android.permission.GET_ACCOUNTS") != 0) {
            this.f18755a.mo4174d().f19582j.m3909a("Permission error checking for dasher/unicorn accounts");
            this.f19285g = currentTimeMillis;
            this.f19284f = Boolean.FALSE;
            return false;
        }
        if (this.f19283e == null) {
            this.f19283e = AccountManager.get(this.f18755a.f18949a);
        }
        try {
            result = this.f19283e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();
        } catch (AuthenticatorException | OperationCanceledException | IOException e) {
            this.f18755a.mo4174d().f19579g.m3908b("Exception checking account types", e);
        }
        if (result == null || result.length <= 0) {
            Account[] result2 = this.f19283e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();
            if (result2 != null && result2.length > 0) {
                this.f19284f = Boolean.TRUE;
                this.f19285g = currentTimeMillis;
                return true;
            }
            this.f19285g = currentTimeMillis;
            this.f19284f = Boolean.FALSE;
            return false;
        }
        this.f19284f = Boolean.TRUE;
        this.f19285g = currentTimeMillis;
        return true;
    }
}
