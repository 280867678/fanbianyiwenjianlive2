package com.hex.wanshiwu.v2.repository;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.fanchen.imovie.AbstractMovieApplication;
import com.google.gson.Gson;
import com.hex.entity.Report;
import com.hex.entity.UserLogin;
import com.hex.specific.config.SpecificConfig;
import com.hex.wanshiwu.v2.model.account.Account;
import com.hex.wanshiwu.v2.util.PMUtil;
import com.hex.wanshiwu.util.RouterUtil;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import okio.BufferedSink;
import okio.Okio;
import okio.Sink;

/* renamed from: com.hex.wanshiwu.v2.repository.AccountRepo */
/* loaded from: classes2.dex */
public class AccountRepo {

    /* renamed from: a */
    public static AccountRepo f32263a;

    /* renamed from: c */
    public Context f32265c;

    /* renamed from: b */
    public Gson f32264b = new Gson();
    @SuppressLint({"SimpleDateFormat"})

    /* renamed from: d */
    public SimpleDateFormat f32266d = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public AccountRepo(Context context) {
        this.f32265c = context;
    }

    /* renamed from: b */
    public static AccountRepo m9074b() {
        if (f32263a == null) {
            f32263a = new AccountRepo(AbstractMovieApplication.getContext());
        }
        return f32263a;
    }

    /* renamed from: a */
    public final void m9076a(Account account, File file) {
        try {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Sink b = Okio.m2497b(file);
            BufferedSink a = Okio.m2499a(b);
            a.mo2482b(this.f32264b.m15437a(account));
            if (a != null) {
                a.close();
            }
            if (b != null) {
                b.close();
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: c */
    public synchronized Account m9072c() {
        return m9070d();
    }

    /* renamed from: d */
    public final synchronized Account m9070d() {
        Account a = m9075a(SpecificConfig.m14985a());
        if (a != null) {
            m9077a(a);
            return a;
        }
        Account a2 = m9075a(SpecificConfig.m14981e());
        if (a2 != null) {
            m9077a(a2);
            return a2;
        }
        Account a3 = m9075a(SpecificConfig.m14983c());
        if (a3 != null) {
            m9077a(a3);
            return a3;
        }
        List<String> a4 = PMUtil.m8923a();
        int size = a4.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            a3 = m9075a(String.format(SpecificConfig.f28513f, a4.get(size)));
            if (a3 != null) {
                m9073b(a3);
                break;
            }
            size--;
        }
        return a3;
    }

    /* renamed from: e */
    public final String m9069e() {
        Report report = RouterUtil.f28739c;
        if (report == null || report.expired.isEmpty()) {
            return null;
        }
        return RouterUtil.f28739c.expired;
    }

    /* renamed from: f */
    public final String m9068f() {
        UserLogin userLogin = RouterUtil.f28741e;
        if (userLogin == null || userLogin.expired.isEmpty()) {
            return null;
        }
        return RouterUtil.f28741e.expired;
    }

    /* renamed from: c */
    public static boolean m9071c(Account account) {
        return account != null && !TextUtils.isEmpty(account.accountName) && !TextUtils.isEmpty(account.password) && !TextUtils.isEmpty(account.userName);
    }

    /* renamed from: b */
    public void m9073b(Account account) {
        File file = new File(SpecificConfig.m14985a());
        File file2 = new File(SpecificConfig.m14981e());
        File file3 = new File(SpecificConfig.m14983c());
        m9076a(account, file);
        m9076a(account, file2);
        m9076a(account, file3);
    }

    /* renamed from: a */
    public final void m9077a(Account account) {
        String a = SpecificConfig.m14985a();
        String e = SpecificConfig.m14981e();
        String c = SpecificConfig.m14983c();
        if (m9075a(a) == null) {
            m9076a(account, new File(a));
        }
        if (m9075a(e) == null) {
            m9076a(account, new File(e));
        }
        if (m9075a(c) == null) {
            m9076a(account, new File(c));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x004d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized com.hex.wanshiwu.v2.model.account.Account m9075a(java.lang.String r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L31
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L31
            okhttp3.internal.io.FileSystem r6 = okhttp3.internal.p392io.FileSystem.f42064a     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L31
            okio.Source r6 = r6.mo2649e(r1)     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L31
            okio.BufferedSource r6 = okio.Okio.m2498a(r6)     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L31
            com.google.gson.Gson r1 = r5.f32264b     // Catch: java.io.IOException -> L2a java.lang.Throwable -> L4a
            java.lang.String r2 = r6.mo2458v()     // Catch: java.io.IOException -> L2a java.lang.Throwable -> L4a
            java.lang.Class<com.hex.wanshiwu.v2.model.account.Account> r3 = com.hex.wanshiwu.p345v2.model.account.Account.class
            java.lang.Object r1 = r1.m15432a(r2, r3)     // Catch: java.io.IOException -> L2a java.lang.Throwable -> L4a
            com.hex.wanshiwu.v2.model.account.Account r1 = (com.hex.wanshiwu.p345v2.model.account.Account) r1     // Catch: java.io.IOException -> L2a java.lang.Throwable -> L4a
            if (r6 == 0) goto L41
            r6.close()     // Catch: java.io.IOException -> L25 java.lang.Throwable -> L56
            goto L41
        L25:
            r6 = move-exception
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L56
            goto L41
        L2a:
            r1 = move-exception
            goto L33
        L2c:
            r6 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
            goto L4b
        L31:
            r1 = move-exception
            r6 = r0
        L33:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L4a
            if (r6 == 0) goto L40
            r6.close()     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L56
            goto L40
        L3c:
            r6 = move-exception
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L56
        L40:
            r1 = r0
        L41:
            boolean r6 = m9071c(r1)     // Catch: java.lang.Throwable -> L56
            if (r6 == 0) goto L48
            r0 = r1
        L48:
            monitor-exit(r5)
            return r0
        L4a:
            r0 = move-exception
        L4b:
            if (r6 == 0) goto L55
            r6.close()     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L56
            goto L55
        L51:
            r6 = move-exception
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L56
        L55:
            throw r0     // Catch: java.lang.Throwable -> L56
        L56:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.repository.AccountRepo.m9075a(java.lang.String):com.hex.wanshiwu.v2.model.account.Account");
    }

    /* renamed from: a */
    public Pair<Boolean, String> m9078a() {
        String f = m9068f();
        if (f == null) {
            f = m9069e();
        }
        if (f == null) {
            return null;
        }
        try {
            return new Pair<>(Boolean.valueOf(this.f32266d.parse(f).getTime() >= System.currentTimeMillis()), f);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }
}
