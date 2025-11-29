package com.tencent.bugly.crashreport.biz;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.google.android.exoplayer2.C6240h;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.common.strategy.C12216a;
import com.tencent.bugly.proguard.AbstractC12282o;
import com.tencent.bugly.proguard.C12283p;
import com.tencent.bugly.proguard.C12294w;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12300z;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.bugly.crashreport.biz.a */
/* loaded from: classes5.dex */
public final class C12203a {

    /* renamed from: a */
    private Context f41348a;

    /* renamed from: b */
    private long f41349b;

    /* renamed from: c */
    private int f41350c;

    /* renamed from: d */
    private boolean f41351d;

    /* renamed from: a */
    static /* synthetic */ void m31055a(C12203a aVar, UserInfoBean userInfoBean, boolean z) {
        List<UserInfoBean> a;
        if (userInfoBean == null) {
            return;
        }
        if (z || userInfoBean.f41330b == 1 || (a = aVar.m31054a(C12213a.m30993a(aVar.f41348a).f41437d)) == null || a.size() < 20) {
            long a2 = C12283p.m30661a().m30643a("t_ui", m31057a(userInfoBean), (AbstractC12282o) null, true);
            if (a2 >= 0) {
                C12296x.m30571c("[Database] insert %s success with ID: %d", "t_ui", Long.valueOf(a2));
                userInfoBean.f41329a = a2;
                return;
            }
            return;
        }
        C12296x.m30576a("[UserInfo] There are too many user info in local: %d", Integer.valueOf(a.size()));
    }

    public C12203a(Context context, boolean z) {
        this.f41351d = true;
        this.f41348a = context;
        this.f41351d = z;
    }

    /* renamed from: a */
    public final void m31059a(int i, boolean z, long j) {
        C12216a a = C12216a.m30917a();
        int i2 = 0;
        if (a == null || a.m30907c().f41472h || i == 1 || i == 3) {
            if (i == 1 || i == 3) {
                this.f41350c++;
            }
            C12213a a2 = C12213a.m30993a(this.f41348a);
            UserInfoBean userInfoBean = new UserInfoBean();
            userInfoBean.f41330b = i;
            userInfoBean.f41331c = a2.f41437d;
            userInfoBean.f41332d = a2.m30975g();
            userInfoBean.f41333e = System.currentTimeMillis();
            userInfoBean.f41334f = -1L;
            userInfoBean.f41342n = a2.f41444k;
            if (i == 1) {
                i2 = 1;
            }
            userInfoBean.f41343o = i2;
            userInfoBean.f41340l = a2.m30995a();
            userInfoBean.f41341m = a2.f41450q;
            userInfoBean.f41335g = a2.f41451r;
            userInfoBean.f41336h = a2.f41452s;
            userInfoBean.f41337i = a2.f41453t;
            userInfoBean.f41339k = a2.f41454u;
            userInfoBean.f41346r = a2.m31014B();
            userInfoBean.f41347s = a2.m31009G();
            userInfoBean.f41344p = a2.m31008H();
            userInfoBean.f41345q = a2.m31007I();
            C12294w.m30584a().m30582a(new RunnableC12206a(userInfoBean, z), 0L);
            return;
        }
        C12296x.m30569e("UserInfo is disable", new Object[0]);
    }

    /* renamed from: a */
    public final void m31060a() {
        this.f41349b = C12300z.m30521b() + 86400000;
        C12294w.m30584a().m30582a(new RunnableC12207b(), (this.f41349b - System.currentTimeMillis()) + C6240h.f19327a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.bugly.crashreport.biz.a$a */
    /* loaded from: classes5.dex */
    public class RunnableC12206a implements Runnable {

        /* renamed from: a */
        private boolean f41355a;

        /* renamed from: b */
        private UserInfoBean f41356b;

        public RunnableC12206a(UserInfoBean userInfoBean, boolean z) {
            this.f41356b = userInfoBean;
            this.f41355a = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C12213a b;
            try {
                if (this.f41356b != null) {
                    UserInfoBean userInfoBean = this.f41356b;
                    if (!(userInfoBean == null || (b = C12213a.m30989b()) == null)) {
                        userInfoBean.f41338j = b.m30979e();
                    }
                    C12296x.m30571c("[UserInfo] Record user info.", new Object[0]);
                    C12203a.m31055a(C12203a.this, this.f41356b, false);
                }
                if (this.f41355a) {
                    C12203a aVar = C12203a.this;
                    C12294w a = C12294w.m30584a();
                    if (a != null) {
                        a.m30583a(new RunnableC122052());
                    }
                }
            } catch (Throwable th) {
                if (!C12296x.m30575a(th)) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f2 A[Catch: all -> 0x018b, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:11:0x000f, B:15:0x0017, B:17:0x001d, B:21:0x0027, B:23:0x003c, B:26:0x0045, B:28:0x004c, B:29:0x004f, B:31:0x0055, B:33:0x0069, B:34:0x0079, B:38:0x0081, B:39:0x008b, B:40:0x0090, B:42:0x0096, B:44:0x00a4, B:46:0x00b1, B:47:0x00b4, B:49:0x00c2, B:51:0x00c6, B:53:0x00cb, B:55:0x00d0, B:58:0x00d7, B:59:0x00e6, B:61:0x00ec, B:63:0x00f2, B:65:0x00f7, B:68:0x00ff, B:72:0x0117, B:74:0x011d, B:77:0x0126, B:79:0x012c, B:82:0x0135, B:86:0x013e, B:88:0x0146, B:91:0x014f, B:93:0x0160, B:94:0x0163, B:95:0x0165, B:97:0x016a, B:98:0x016d, B:99:0x016f, B:103:0x017d, B:106:0x0182), top: B:111:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011d A[Catch: all -> 0x018b, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:11:0x000f, B:15:0x0017, B:17:0x001d, B:21:0x0027, B:23:0x003c, B:26:0x0045, B:28:0x004c, B:29:0x004f, B:31:0x0055, B:33:0x0069, B:34:0x0079, B:38:0x0081, B:39:0x008b, B:40:0x0090, B:42:0x0096, B:44:0x00a4, B:46:0x00b1, B:47:0x00b4, B:49:0x00c2, B:51:0x00c6, B:53:0x00cb, B:55:0x00d0, B:58:0x00d7, B:59:0x00e6, B:61:0x00ec, B:63:0x00f2, B:65:0x00f7, B:68:0x00ff, B:72:0x0117, B:74:0x011d, B:77:0x0126, B:79:0x012c, B:82:0x0135, B:86:0x013e, B:88:0x0146, B:91:0x014f, B:93:0x0160, B:94:0x0163, B:95:0x0165, B:97:0x016a, B:98:0x016d, B:99:0x016f, B:103:0x017d, B:106:0x0182), top: B:111:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0126 A[Catch: all -> 0x018b, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:11:0x000f, B:15:0x0017, B:17:0x001d, B:21:0x0027, B:23:0x003c, B:26:0x0045, B:28:0x004c, B:29:0x004f, B:31:0x0055, B:33:0x0069, B:34:0x0079, B:38:0x0081, B:39:0x008b, B:40:0x0090, B:42:0x0096, B:44:0x00a4, B:46:0x00b1, B:47:0x00b4, B:49:0x00c2, B:51:0x00c6, B:53:0x00cb, B:55:0x00d0, B:58:0x00d7, B:59:0x00e6, B:61:0x00ec, B:63:0x00f2, B:65:0x00f7, B:68:0x00ff, B:72:0x0117, B:74:0x011d, B:77:0x0126, B:79:0x012c, B:82:0x0135, B:86:0x013e, B:88:0x0146, B:91:0x014f, B:93:0x0160, B:94:0x0163, B:95:0x0165, B:97:0x016a, B:98:0x016d, B:99:0x016f, B:103:0x017d, B:106:0x0182), top: B:111:0x0001 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m31050c() {
        /*
            Method dump skipped, instructions count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.biz.C12203a.m31050c():void");
    }

    /* renamed from: b */
    public final void m31052b() {
        C12294w a = C12294w.m30584a();
        if (a != null) {
            a.m30583a(new RunnableC122052());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.bugly.crashreport.biz.a$2 */
    /* loaded from: classes5.dex */
    public final class RunnableC122052 implements Runnable {
        /* JADX INFO: Access modifiers changed from: package-private */
        public RunnableC122052() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                C12203a.this.m31050c();
            } catch (Throwable th) {
                C12296x.m30575a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.bugly.crashreport.biz.a$b */
    /* loaded from: classes5.dex */
    public class RunnableC12207b implements Runnable {
        RunnableC12207b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis < C12203a.this.f41349b) {
                C12294w.m30584a().m30582a(new RunnableC12207b(), (C12203a.this.f41349b - currentTimeMillis) + C6240h.f19327a);
                return;
            }
            C12203a.this.m31059a(3, false, 0L);
            C12203a.this.m31060a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.bugly.crashreport.biz.a$c */
    /* loaded from: classes5.dex */
    public class RunnableC12208c implements Runnable {

        /* renamed from: a */
        private long f41359a;

        public RunnableC12208c(long j) {
            this.f41359a = 21600000L;
            this.f41359a = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C12203a aVar = C12203a.this;
            C12294w a = C12294w.m30584a();
            if (a != null) {
                a.m30583a(new RunnableC122052());
            }
            C12203a aVar2 = C12203a.this;
            long j = this.f41359a;
            C12294w.m30584a().m30582a(new RunnableC12208c(j), j);
        }
    }

    /* renamed from: a */
    public final List<UserInfoBean> m31054a(String str) {
        Cursor cursor;
        Throwable th;
        String str2;
        try {
            if (C12300z.m30532a(str)) {
                str2 = null;
            } else {
                str2 = "_pc = '" + str + "'";
            }
            cursor = C12283p.m30661a().m30640a("t_ui", null, str2, null, null, true);
            if (cursor == null) {
                return null;
            }
            try {
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = new ArrayList();
                while (cursor.moveToNext()) {
                    UserInfoBean a = m31058a(cursor);
                    if (a != null) {
                        arrayList.add(a);
                    } else {
                        long j = cursor.getLong(cursor.getColumnIndex(TransferTable.f7658b));
                        sb.append(" or _id");
                        sb.append(" = ");
                        sb.append(j);
                    }
                }
                String sb2 = sb.toString();
                if (sb2.length() > 0) {
                    C12296x.m30570d("[Database] deleted %s error data %d", "t_ui", Integer.valueOf(C12283p.m30661a().m30641a("t_ui", sb2.substring(4), (String[]) null, (AbstractC12282o) null, true)));
                }
                if (cursor != null) {
                    cursor.close();
                }
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                try {
                    if (!C12296x.m30575a(th)) {
                        th.printStackTrace();
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } finally {
                    if (cursor != null) {
                        cursor.close();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    /* renamed from: a */
    private static void m31053a(List<UserInfoBean> list) {
        if (list != null && list.size() != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < list.size() && i < 50; i++) {
                sb.append(" or _id");
                sb.append(" = ");
                sb.append(list.get(i).f41329a);
            }
            String sb2 = sb.toString();
            if (sb2.length() > 0) {
                sb2 = sb2.substring(4);
            }
            String str = sb2;
            sb.setLength(0);
            try {
                C12296x.m30571c("[Database] deleted %s data %d", "t_ui", Integer.valueOf(C12283p.m30661a().m30641a("t_ui", str, (String[]) null, (AbstractC12282o) null, true)));
            } catch (Throwable th) {
                if (!C12296x.m30575a(th)) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    private static ContentValues m31057a(UserInfoBean userInfoBean) {
        if (userInfoBean == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            if (userInfoBean.f41329a > 0) {
                contentValues.put(TransferTable.f7658b, Long.valueOf(userInfoBean.f41329a));
            }
            contentValues.put("_tm", Long.valueOf(userInfoBean.f41333e));
            contentValues.put("_ut", Long.valueOf(userInfoBean.f41334f));
            contentValues.put("_tp", Integer.valueOf(userInfoBean.f41330b));
            contentValues.put("_pc", userInfoBean.f41331c);
            contentValues.put("_dt", C12300z.m30540a(userInfoBean));
            return contentValues;
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: a */
    private static UserInfoBean m31058a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            byte[] blob = cursor.getBlob(cursor.getColumnIndex("_dt"));
            if (blob == null) {
                return null;
            }
            long j = cursor.getLong(cursor.getColumnIndex(TransferTable.f7658b));
            UserInfoBean userInfoBean = (UserInfoBean) C12300z.m30522a(blob, UserInfoBean.CREATOR);
            if (userInfoBean != null) {
                userInfoBean.f41329a = j;
            }
            return userInfoBean;
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }
}
