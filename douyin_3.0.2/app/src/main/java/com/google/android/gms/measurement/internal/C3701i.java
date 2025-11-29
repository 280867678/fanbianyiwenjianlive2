package com.google.android.gms.measurement.internal;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.WorkerThread;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.C2822b;
import com.google.android.gms.common.util.AbstractC2956f;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.i */
/* loaded from: classes.dex */
public final class C3701i extends AbstractC3643fw {

    /* renamed from: a */
    private long f21189a;

    /* renamed from: b */
    private String f21190b;

    /* renamed from: c */
    private Boolean f21191c;

    /* renamed from: d */
    private AccountManager f21192d;

    /* renamed from: e */
    private Boolean f21193e;

    /* renamed from: f */
    private long f21194f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3701i(C3622fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3643fw
    /* renamed from: a */
    protected final boolean mo15925a() {
        Calendar instance = Calendar.getInstance();
        this.f21189a = TimeUnit.MINUTES.convert(instance.get(15) + instance.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String lowerCase = locale.getLanguage().toLowerCase(Locale.ENGLISH);
        String lowerCase2 = locale.getCountry().toLowerCase(Locale.ENGLISH);
        StringBuilder sb = new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length());
        sb.append(lowerCase);
        sb.append("-");
        sb.append(lowerCase2);
        this.f21190b = sb.toString();
        return false;
    }

    /* renamed from: I_ */
    public final long m16081I_() {
        m16219A();
        return this.f21189a;
    }

    /* renamed from: c */
    public final String m16079c() {
        m16219A();
        return this.f21190b;
    }

    /* renamed from: a */
    public final boolean m16080a(Context context) {
        if (this.f21191c == null) {
            mo15693A_();
            this.f21191c = false;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    packageManager.getPackageInfo("com.google.android.gms", 128);
                    this.f21191c = true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return this.f21191c.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: d */
    public final long m16078d() {
        mo15665j();
        return this.f21194f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: e */
    public final void m16077e() {
        mo15665j();
        this.f21193e = null;
        this.f21194f = 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: f */
    public final boolean m16076f() {
        Account[] result;
        mo15665j();
        long a = mo15663l().mo18446a();
        if (a - this.f21194f > 86400000) {
            this.f21193e = null;
        }
        Boolean bool = this.f21193e;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (ContextCompat.m35930b(mo15686H_(), "android.permission.GET_ACCOUNTS") != 0) {
            mo15690D_().m16435f().m16429a("Permission error checking for dasher/unicorn accounts");
            this.f21194f = a;
            this.f21193e = false;
            return false;
        }
        if (this.f21192d == null) {
            this.f21192d = AccountManager.get(mo15686H_());
        }
        try {
            result = this.f21192d.getAccountsByTypeAndFeatures(C2822b.f19461a, new String[]{"service_HOSTED"}, null, null).getResult();
        } catch (AuthenticatorException | OperationCanceledException | IOException e) {
            mo15690D_().m16438c().m16428a("Exception checking account types", e);
        }
        if (result == null || result.length <= 0) {
            Account[] result2 = this.f21192d.getAccountsByTypeAndFeatures(C2822b.f19461a, new String[]{"service_uca"}, null, null).getResult();
            if (result2 != null && result2.length > 0) {
                this.f21193e = true;
                this.f21194f = a;
                return true;
            }
            this.f21194f = a;
            this.f21193e = false;
            return false;
        }
        this.f21193e = true;
        this.f21194f = a;
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo15668g() {
        super.mo15668g();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo15667h() {
        super.mo15667h();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo15666i() {
        super.mo15666i();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo15665j() {
        super.mo15665j();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C3701i mo15664k() {
        return super.mo15664k();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC2956f mo15663l() {
        return super.mo15663l();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: H_ */
    public final /* bridge */ /* synthetic */ Context mo15686H_() {
        return super.mo15686H_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ C3587du mo15687G_() {
        return super.mo15687G_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3748js mo15688F_() {
        return super.mo15688F_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C3618ey mo15689E_() {
        return super.mo15689E_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3589dw mo15690D_() {
        return super.mo15690D_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3604ek mo15691C_() {
        return super.mo15691C_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3763kg mo15692B_() {
        return super.mo15692B_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C3762kf mo15693A_() {
        return super.mo15693A_();
    }
}
