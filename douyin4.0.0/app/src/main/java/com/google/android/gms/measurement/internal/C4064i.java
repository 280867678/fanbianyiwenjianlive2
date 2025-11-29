package com.google.android.gms.measurement.internal;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.WorkerThread;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.C3185b;
import com.google.android.gms.common.util.AbstractC3319f;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.i */
/* loaded from: classes.dex */
public final class C4064i extends AbstractC4006fw {

    /* renamed from: a */
    private long f23215a;

    /* renamed from: b */
    private String f23216b;

    /* renamed from: c */
    private Boolean f23217c;

    /* renamed from: d */
    private AccountManager f23218d;

    /* renamed from: e */
    private Boolean f23219e;

    /* renamed from: f */
    private long f23220f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4064i(C3985fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4006fw
    /* renamed from: a */
    protected final boolean mo18510a() {
        Calendar instance = Calendar.getInstance();
        this.f23215a = TimeUnit.MINUTES.convert(instance.get(15) + instance.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String lowerCase = locale.getLanguage().toLowerCase(Locale.ENGLISH);
        String lowerCase2 = locale.getCountry().toLowerCase(Locale.ENGLISH);
        StringBuilder sb = new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length());
        sb.append(lowerCase);
        sb.append("-");
        sb.append(lowerCase2);
        this.f23216b = sb.toString();
        return false;
    }

    /* renamed from: H_ */
    public final long m18666H_() {
        m18804A();
        return this.f23215a;
    }

    /* renamed from: c */
    public final String m18664c() {
        m18804A();
        return this.f23216b;
    }

    /* renamed from: a */
    public final boolean m18665a(Context context) {
        if (this.f23217c == null) {
            mo18247z_();
            this.f23217c = false;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    packageManager.getPackageInfo("com.google.android.gms", 128);
                    this.f23217c = true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return this.f23217c.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: d */
    public final long m18663d() {
        mo18251j();
        return this.f23220f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: e */
    public final void m18662e() {
        mo18251j();
        this.f23219e = null;
        this.f23220f = 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: f */
    public final boolean m18661f() {
        Account[] result;
        mo18251j();
        long a = mo18249l().mo21031a();
        if (a - this.f23220f > 86400000) {
            this.f23219e = null;
        }
        Boolean bool = this.f23219e;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (ContextCompat.m39726b(mo18272G_(), "android.permission.GET_ACCOUNTS") != 0) {
            mo18276C_().m19020f().m19014a("Permission error checking for dasher/unicorn accounts");
            this.f23220f = a;
            this.f23219e = false;
            return false;
        }
        if (this.f23218d == null) {
            this.f23218d = AccountManager.get(mo18272G_());
        }
        try {
            result = this.f23218d.getAccountsByTypeAndFeatures(C3185b.f21487a, new String[]{"service_HOSTED"}, null, null).getResult();
        } catch (AuthenticatorException | OperationCanceledException | IOException e) {
            mo18276C_().m19023c().m19013a("Exception checking account types", e);
        }
        if (result == null || result.length <= 0) {
            Account[] result2 = this.f23218d.getAccountsByTypeAndFeatures(C3185b.f21487a, new String[]{"service_uca"}, null, null).getResult();
            if (result2 != null && result2.length > 0) {
                this.f23219e = true;
                this.f23220f = a;
                return true;
            }
            this.f23220f = a;
            this.f23219e = false;
            return false;
        }
        this.f23219e = true;
        this.f23220f = a;
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo18254g() {
        super.mo18254g();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo18253h() {
        super.mo18253h();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo18252i() {
        super.mo18252i();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo18251j() {
        super.mo18251j();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C4064i mo18250k() {
        return super.mo18250k();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC3319f mo18249l() {
        return super.mo18249l();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ Context mo18272G_() {
        return super.mo18272G_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3950du mo18273F_() {
        return super.mo18273F_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C4111js mo18274E_() {
        return super.mo18274E_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3981ey mo18275D_() {
        return super.mo18275D_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3952dw mo18276C_() {
        return super.mo18276C_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3967ek mo18277B_() {
        return super.mo18277B_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C4126kg mo18278A_() {
        return super.mo18278A_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: z_ */
    public final /* bridge */ /* synthetic */ C4125kf mo18247z_() {
        return super.mo18247z_();
    }
}
