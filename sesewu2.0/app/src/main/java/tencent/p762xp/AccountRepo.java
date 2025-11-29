package tencent.p762xp;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.qq.ssw.v2.api.model.AccountV2Response;
import com.qq.ssw.v2.model.account.Account;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Objects;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p128dd.LoginSuccessEvent;
import tencent.p283ib.SpecificConfig;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p468oa.C4098j;
import tencent.p704vt.Okio;
import tencent.p704vt.RealBufferedSink;
import tencent.p704vt.Sink;
import tencent.p735wt.C6308c;

/* renamed from: tencent.xp.b */
/* loaded from: classes.dex */
public class AccountRepo {

    /* renamed from: f */
    public static final String f25576f = "b";

    /* renamed from: g */
    public static AccountRepo f25577g;

    /* renamed from: a */
    public int f25578a = -1;

    /* renamed from: b */
    public String f25579b = "";

    /* renamed from: c */
    public int f25580c = -1;

    /* renamed from: d */
    public int f25581d = -1;

    /* renamed from: e */
    public C4098j f25582e = new C4098j();

    public AccountRepo(Context context) {
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    }

    /* renamed from: d */
    public static AccountRepo m1210d() {
        if (f25577g == null) {
            f25577g = new AccountRepo(AbstractApplicationC3661k.f15444c);
        }
        return f25577g;
    }

    /* renamed from: f */
    public static boolean m1208f(Account account) {
        return account != null && !TextUtils.isEmpty(account.accountName) && !TextUtils.isEmpty(account.password) && !TextUtils.isEmpty(account.userName);
    }

    /* renamed from: h */
    public static boolean m1206h() {
        return m1208f(m1210d().m1204j()) && m1210d().f25578a != -1 && !m1210d().f25579b.isEmpty();
    }

    /* renamed from: a */
    public final void m1213a(Account account) {
        String a = SpecificConfig.m8126a();
        String e = SpecificConfig.m8122e();
        String c = SpecificConfig.m8124c();
        if (m1202l(a) == null) {
            m1209e(account, new File(a));
        }
        if (m1202l(e) == null) {
            m1209e(account, new File(e));
        }
        if (m1202l(c) == null) {
            m1209e(account, new File(c));
        }
    }

    /* renamed from: b */
    public int m1212b() {
        int i = this.f25581d;
        if (i != -1) {
            return i;
        }
        int i2 = this.f25580c;
        if (i2 != -1) {
            return i2;
        }
        Objects.requireNonNull(SPRepo.m1193e());
        return Integer.valueOf(SPRepo.f25592c.f6189a.getInt("sp_key_expired_time_v2", -1)).intValue();
    }

    /* renamed from: c */
    public void m1211c(Account account) {
        File file = new File(SpecificConfig.m8126a());
        File file2 = new File(SpecificConfig.m8122e());
        File file3 = new File(SpecificConfig.m8124c());
        m1209e(account, file);
        m1209e(account, file2);
        m1209e(account, file3);
    }

    /* renamed from: e */
    public final void m1209e(Account account, File file) {
        try {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Sink c = Okio.m2099c(file);
            RealBufferedSink sVar = new RealBufferedSink(c);
            sVar.mo2088b0(this.f25582e.m5363h(account));
            sVar.close();
            ((Okio.C5971a) c).f22810b.close();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: g */
    public boolean m1207g() {
        int b = m1212b();
        Objects.requireNonNull(SPRepo.m1193e());
        return ((long) b) - (System.currentTimeMillis() / 1000) <= ((long) SPRepo.f25592c.f6189a.getInt("sp_key_reward_time", 1800));
    }

    /* renamed from: i */
    public boolean m1205i() {
        return ((long) m1212b()) > System.currentTimeMillis() / 1000;
    }

    /* renamed from: j */
    public synchronized Account m1204j() {
        return m1203k();
    }

    /* renamed from: k */
    public final synchronized Account m1203k() {
        Account l = m1202l(SpecificConfig.m8126a());
        if (l != null) {
            m1213a(l);
            return l;
        }
        Account l2 = m1202l(SpecificConfig.m8122e());
        if (l2 != null) {
            m1213a(l2);
            return l2;
        }
        Account l3 = m1202l(SpecificConfig.m8124c());
        if (l3 != null) {
            m1213a(l3);
            return l3;
        }
        Objects.requireNonNull(SPRepo.m1193e());
        if (!SPRepo.f25592c.m9644a("sp_need_read_account_from_old_platform", Boolean.TRUE).booleanValue()) {
            return null;
        }
        Account n = m1200n();
        if (n != null) {
            m1213a(n);
            return n;
        }
        Account m = m1201m();
        if (m == null) {
            return null;
        }
        m1213a(m);
        return m;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized com.qq.ssw.v2.model.account.Account m1202l(java.lang.String r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            tencent.qt.a r2 = tencent.p549qt.FileSystem.f18432a     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            tencent.qt.a$a r2 = (tencent.p549qt.FileSystem.C4717a) r2     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            tencent.vt.y r1 = r2.m4468d(r1)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            tencent.vt.t r2 = new tencent.vt.t     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            tencent.oa.j r1 = r5.f25582e     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L65
            tencent.vt.f r3 = r2.f22820a     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L65
            tencent.vt.y r4 = r2.f22821b     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L65
            r3.mo2086k(r4)     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L65
            tencent.vt.f r3 = r2.f22820a     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L65
            java.lang.String r3 = r3.m2121q0()     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L65
            java.lang.Class<com.qq.ssw.v2.model.account.Account> r4 = com.p003qq.ssw.p004v2.model.account.Account.class
            java.lang.Object r1 = r1.m5369b(r3, r4)     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L65
            com.qq.ssw.v2.model.account.Account r1 = (com.p003qq.ssw.p004v2.model.account.Account) r1     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L65
            r2.close()     // Catch: java.io.IOException -> L3e java.lang.Throwable -> L6d
            goto L3e
        L2f:
            r1 = move-exception
            goto L35
        L31:
            r6 = move-exception
            goto L67
        L33:
            r1 = move-exception
            r2 = r0
        L35:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L65
            if (r2 == 0) goto L3d
            r2.close()     // Catch: java.io.IOException -> L3d java.lang.Throwable -> L6d
        L3d:
            r1 = r0
        L3e:
            java.lang.String r2 = tencent.p762xp.AccountRepo.f25576f     // Catch: java.lang.Throwable -> L6d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6d
            r3.<init>()     // Catch: java.lang.Throwable -> L6d
            java.lang.String r4 = "read account from "
            r3.append(r4)     // Catch: java.lang.Throwable -> L6d
            r3.append(r6)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r6 = " result "
            r3.append(r6)     // Catch: java.lang.Throwable -> L6d
            r3.append(r1)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> L6d
            android.util.Log.d(r2, r6)     // Catch: java.lang.Throwable -> L6d
            boolean r6 = m1208f(r1)     // Catch: java.lang.Throwable -> L6d
            if (r6 == 0) goto L63
            r0 = r1
        L63:
            monitor-exit(r5)
            return r0
        L65:
            r6 = move-exception
            r0 = r2
        L67:
            if (r0 == 0) goto L6c
            r0.close()     // Catch: java.io.IOException -> L6c java.lang.Throwable -> L6d
        L6c:
            throw r6     // Catch: java.lang.Throwable -> L6d
        L6d:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p762xp.AccountRepo.m1202l(java.lang.String):com.qq.ssw.v2.model.account.Account");
    }

    /* renamed from: m */
    public final Account m1201m() {
        Account l = m1202l(Environment.getExternalStorageDirectory() + "/hex/jzi.zia");
        if (l == null) {
            l = m1202l(AbstractC6839c.f25584b + "/jzi.zia");
        }
        if (l == null) {
            return l;
        }
        String str = l.accountName;
        return new Account(str, l.password, str);
    }

    /* renamed from: n */
    public final Account m1200n() {
        Account l = m1202l(AbstractC6839c.f25583a + "/sdd.zia");
        if (l != null) {
            return l;
        }
        Account l2 = m1202l(AbstractC6839c.f25584b + "/sdd.zia");
        if (l2 != null) {
            return l2;
        }
        return null;
    }

    /* renamed from: o */
    public void m1199o(AccountV2Response accountV2Response) {
        m1198p(accountV2Response.getExpired());
        this.f25578a = accountV2Response.getUserId();
        this.f25579b = accountV2Response.getToken();
        C6308c.m1725b().m1721f(new LoginSuccessEvent());
    }

    /* renamed from: p */
    public void m1198p(int i) {
        this.f25581d = i;
        SPRepo e = SPRepo.m1193e();
        Integer valueOf = Integer.valueOf(this.f25580c);
        Objects.requireNonNull(e);
        SharedPreferencesUtil dVar = SPRepo.f25592c;
        dVar.f6190b.putInt("sp_key_expired_time_v2", valueOf.intValue());
        dVar.f6190b.commit();
    }
}
