package com.google.android.gms.measurement.internal;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.WorkerThread;
import androidx.core.content.ContextCompat;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzal extends zzgx {

    /* renamed from: c */
    public long f21093c;

    /* renamed from: d */
    public String f21094d;

    /* renamed from: e */
    public Boolean f21095e;

    /* renamed from: f */
    public AccountManager f21096f;

    /* renamed from: g */
    public Boolean f21097g;

    /* renamed from: h */
    public long f21098h;

    public zzal(zzgb zzgbVar) {
        super(zzgbVar);
    }

    /* renamed from: a */
    public final boolean m22748a(Context context) {
        if (this.f21095e == null) {
            this.f21095e = false;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    packageManager.getPackageInfo("com.google.android.gms", 128);
                    this.f21095e = true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return this.f21095e.booleanValue();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    /* renamed from: q */
    public final boolean mo21963q() {
        Calendar calendar = Calendar.getInstance();
        this.f21093c = TimeUnit.MINUTES.convert(calendar.get(15) + calendar.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String lowerCase = locale.getLanguage().toLowerCase(Locale.ENGLISH);
        String lowerCase2 = locale.getCountry().toLowerCase(Locale.ENGLISH);
        StringBuilder sb = new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length());
        sb.append(lowerCase);
        sb.append("-");
        sb.append(lowerCase2);
        this.f21094d = sb.toString();
        return false;
    }

    /* renamed from: s */
    public final long m22747s() {
        m22336n();
        return this.f21093c;
    }

    /* renamed from: t */
    public final String m22746t() {
        m22336n();
        return this.f21094d;
    }

    @WorkerThread
    /* renamed from: u */
    public final long m22745u() {
        mo22342c();
        return this.f21098h;
    }

    @WorkerThread
    /* renamed from: v */
    public final void m22744v() {
        mo22342c();
        this.f21097g = null;
        this.f21098h = 0L;
    }

    @WorkerThread
    /* renamed from: w */
    public final boolean m22743w() {
        Account[] result;
        mo22342c();
        long b = mo22132a().mo24756b();
        if (b - this.f21098h > 86400000) {
            this.f21097g = null;
        }
        Boolean bool = this.f21097g;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (ContextCompat.m40146a(mo22088f(), "android.permission.GET_ACCOUNTS") != 0) {
            mo22086h().m22572w().m22567a("Permission error checking for dasher/unicorn accounts");
            this.f21098h = b;
            this.f21097g = false;
            return false;
        }
        if (this.f21096f == null) {
            this.f21096f = AccountManager.get(mo22088f());
        }
        try {
            result = this.f21096f.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();
        } catch (AuthenticatorException | OperationCanceledException | IOException e) {
            mo22086h().m22575t().m22566a("Exception checking account types", e);
        }
        if (result == null || result.length <= 0) {
            Account[] result2 = this.f21096f.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();
            if (result2 != null && result2.length > 0) {
                this.f21097g = true;
                this.f21098h = b;
                return true;
            }
            this.f21098h = b;
            this.f21097g = false;
            return false;
        }
        this.f21097g = true;
        this.f21098h = b;
        return true;
    }
}
