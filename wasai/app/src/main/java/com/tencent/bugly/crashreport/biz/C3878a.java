package com.tencent.bugly.crashreport.biz;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import cn.jiguang.internal.JConstants;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.common.strategy.C3891a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.AbstractC3951k;
import com.tencent.bugly.proguard.AbstractC3957o;
import com.tencent.bugly.proguard.AbstractC3964t;
import com.tencent.bugly.proguard.C3922a;
import com.tencent.bugly.proguard.C3935am;
import com.tencent.bugly.proguard.C3940ar;
import com.tencent.bugly.proguard.C3958p;
import com.tencent.bugly.proguard.C3965u;
import com.tencent.bugly.proguard.C3969w;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3975z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.crashreport.biz.a */
/* loaded from: classes.dex */
public final class C3878a {

    /* renamed from: a */
    private Context f18026a;

    /* renamed from: b */
    private long f18027b;

    /* renamed from: c */
    private int f18028c;

    /* renamed from: d */
    private boolean f18029d;

    /* renamed from: a */
    static /* synthetic */ void m6305a(C3878a aVar, UserInfoBean userInfoBean, boolean z) {
        List<UserInfoBean> a;
        if (userInfoBean == null) {
            return;
        }
        if (z || userInfoBean.f18008b == 1 || (a = aVar.m6304a(C3888a.m6262a(aVar.f18026a).f18102d)) == null || a.size() < 20) {
            long a2 = C3958p.m5937a().m5920a("t_ui", m6307a(userInfoBean), (AbstractC3957o) null, true);
            if (a2 >= 0) {
                C3971x.m5866c("[Database] insert %s success with ID: %d", "t_ui", Long.valueOf(a2));
                userInfoBean.f18007a = a2;
                return;
            }
            return;
        }
        C3971x.m5871a("[UserInfo] There are too many user info in local: %d", Integer.valueOf(a.size()));
    }

    public C3878a(Context context, boolean z) {
        this.f18029d = true;
        this.f18026a = context;
        this.f18029d = z;
    }

    /* renamed from: a */
    public final void m6309a(int i, boolean z, long j) {
        C3891a a = C3891a.m6196a();
        int i2 = 0;
        if (a == null || a.m6186c().f18133f || i == 1 || i == 3) {
            if (i == 1 || i == 3) {
                this.f18028c++;
            }
            C3888a a2 = C3888a.m6262a(this.f18026a);
            UserInfoBean userInfoBean = new UserInfoBean();
            userInfoBean.f18008b = i;
            userInfoBean.f18009c = a2.f18102d;
            userInfoBean.f18010d = a2.m6244g();
            userInfoBean.f18011e = System.currentTimeMillis();
            userInfoBean.f18012f = -1L;
            userInfoBean.f18020n = a2.f18108j;
            if (i == 1) {
                i2 = 1;
            }
            userInfoBean.f18021o = i2;
            userInfoBean.f18018l = a2.m6264a();
            userInfoBean.f18019m = a2.f18114p;
            userInfoBean.f18013g = a2.f18115q;
            userInfoBean.f18014h = a2.f18116r;
            userInfoBean.f18015i = a2.f18117s;
            userInfoBean.f18017k = a2.f18118t;
            userInfoBean.f18024r = a2.m6228u();
            userInfoBean.f18025s = a2.m6223z();
            userInfoBean.f18022p = a2.m6270A();
            userInfoBean.f18023q = a2.m6269B();
            C3969w.m5879a().m5877a(new RunnableC3881a(userInfoBean, z), 0L);
            return;
        }
        C3971x.m5864e("UserInfo is disable", new Object[0]);
    }

    /* renamed from: a */
    public final void m6310a() {
        this.f18027b = C3975z.m5819b() + JConstants.DAY;
        C3969w.m5879a().m5877a(new RunnableC3882b(), (this.f18027b - System.currentTimeMillis()) + 5000);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BUGLY */
    /* renamed from: com.tencent.bugly.crashreport.biz.a$a */
    /* loaded from: classes.dex */
    public class RunnableC3881a implements Runnable {

        /* renamed from: a */
        private boolean f18033a;

        /* renamed from: b */
        private UserInfoBean f18034b;

        public RunnableC3881a(UserInfoBean userInfoBean, boolean z) {
            this.f18034b = userInfoBean;
            this.f18033a = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C3888a b;
            try {
                if (this.f18034b != null) {
                    UserInfoBean userInfoBean = this.f18034b;
                    if (!(userInfoBean == null || (b = C3888a.m6258b()) == null)) {
                        userInfoBean.f18016j = b.m6248e();
                    }
                    C3971x.m5866c("[UserInfo] Record user info.", new Object[0]);
                    C3878a.m6305a(C3878a.this, this.f18034b, false);
                }
                if (this.f18033a) {
                    C3878a aVar = C3878a.this;
                    C3969w a = C3969w.m5879a();
                    if (a != null) {
                        a.m5878a(new RunnableC38802());
                    }
                }
            } catch (Throwable th) {
                if (!C3971x.m5870a(th)) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public synchronized void m6300c() {
        boolean z;
        if (this.f18029d) {
            C3965u a = C3965u.m5898a();
            if (a != null) {
                C3891a a2 = C3891a.m6196a();
                if (a2 != null) {
                    if (!a2.m6188b() || a.m5887b(1001)) {
                        String str = C3888a.m6262a(this.f18026a).f18102d;
                        ArrayList arrayList = new ArrayList();
                        final List<UserInfoBean> a3 = m6304a(str);
                        if (a3 != null) {
                            int size = a3.size() - 20;
                            if (size > 0) {
                                int i = 0;
                                while (i < a3.size() - 1) {
                                    int i2 = i + 1;
                                    for (int i3 = i2; i3 < a3.size(); i3++) {
                                        if (a3.get(i).f18011e > a3.get(i3).f18011e) {
                                            a3.set(i, a3.get(i3));
                                            a3.set(i3, a3.get(i));
                                        }
                                    }
                                    i = i2;
                                }
                                for (int i4 = 0; i4 < size; i4++) {
                                    arrayList.add(a3.get(i4));
                                }
                            }
                            Iterator<UserInfoBean> it2 = a3.iterator();
                            int i5 = 0;
                            while (it2.hasNext()) {
                                UserInfoBean next = it2.next();
                                if (next.f18012f != -1) {
                                    it2.remove();
                                    if (next.f18011e < C3975z.m5819b()) {
                                        arrayList.add(next);
                                    }
                                }
                                if (next.f18011e > System.currentTimeMillis() - 600000 && (next.f18008b == 1 || next.f18008b == 4 || next.f18008b == 3)) {
                                    i5++;
                                }
                            }
                            if (i5 > 15) {
                                C3971x.m5865d("[UserInfo] Upload user info too many times in 10 min: %d", Integer.valueOf(i5));
                                z = false;
                            } else {
                                z = true;
                            }
                        } else {
                            a3 = new ArrayList<>();
                            z = true;
                        }
                        if (arrayList.size() > 0) {
                            m6303a(arrayList);
                        }
                        if (z && a3.size() != 0) {
                            C3971x.m5866c("[UserInfo] Upload user info(size: %d)", Integer.valueOf(a3.size()));
                            C3940ar a4 = C3922a.m6049a(a3, this.f18028c == 1 ? 1 : 2);
                            if (a4 == null) {
                                C3971x.m5865d("[UserInfo] Failed to create UserInfoPackage.", new Object[0]);
                                return;
                            }
                            byte[] a5 = C3922a.m6055a((AbstractC3951k) a4);
                            if (a5 == null) {
                                C3971x.m5865d("[UserInfo] Failed to encode data.", new Object[0]);
                                return;
                            }
                            C3935am a6 = C3922a.m6057a(this.f18026a, 840, a5);
                            if (a6 == null) {
                                C3971x.m5865d("[UserInfo] Request package is null.", new Object[0]);
                                return;
                            }
                            C3965u.m5898a().m5894a(1001, a6, C3891a.m6196a().m6186c().f18143p, StrategyBean.f18128a, new AbstractC3964t() { // from class: com.tencent.bugly.crashreport.biz.a.1
                                @Override // com.tencent.bugly.proguard.AbstractC3964t
                                /* renamed from: a */
                                public final void mo5899a(boolean z2) {
                                    if (z2) {
                                        C3971x.m5866c("[UserInfo] Successfully uploaded user info.", new Object[0]);
                                        long currentTimeMillis = System.currentTimeMillis();
                                        for (UserInfoBean userInfoBean : a3) {
                                            userInfoBean.f18012f = currentTimeMillis;
                                            C3878a.m6305a(C3878a.this, userInfoBean, true);
                                        }
                                    }
                                }
                            }, this.f18028c == 1);
                            return;
                        }
                        C3971x.m5866c("[UserInfo] There is no user info in local database.", new Object[0]);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final void m6302b() {
        C3969w a = C3969w.m5879a();
        if (a != null) {
            a.m5878a(new RunnableC38802());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BUGLY */
    /* renamed from: com.tencent.bugly.crashreport.biz.a$2 */
    /* loaded from: classes.dex */
    public final class RunnableC38802 implements Runnable {
        /* JADX INFO: Access modifiers changed from: package-private */
        public RunnableC38802() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                C3878a.this.m6300c();
            } catch (Throwable th) {
                C3971x.m5870a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BUGLY */
    /* renamed from: com.tencent.bugly.crashreport.biz.a$b */
    /* loaded from: classes.dex */
    public class RunnableC3882b implements Runnable {
        RunnableC3882b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis < C3878a.this.f18027b) {
                C3969w.m5879a().m5877a(new RunnableC3882b(), (C3878a.this.f18027b - currentTimeMillis) + 5000);
                return;
            }
            C3878a.this.m6309a(3, false, 0L);
            C3878a.this.m6310a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BUGLY */
    /* renamed from: com.tencent.bugly.crashreport.biz.a$c */
    /* loaded from: classes.dex */
    public class RunnableC3883c implements Runnable {

        /* renamed from: a */
        private long f18037a;

        public RunnableC3883c(long j) {
            this.f18037a = 21600000L;
            this.f18037a = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C3878a aVar = C3878a.this;
            C3969w a = C3969w.m5879a();
            if (a != null) {
                a.m5878a(new RunnableC38802());
            }
            C3878a aVar2 = C3878a.this;
            long j = this.f18037a;
            C3969w.m5879a().m5877a(new RunnableC3883c(j), j);
        }
    }

    /* renamed from: a */
    public final List<UserInfoBean> m6304a(String str) {
        Cursor cursor;
        Throwable th;
        String str2;
        try {
            if (C3975z.m5828a(str)) {
                str2 = null;
            } else {
                str2 = "_pc = '" + str + "'";
            }
            cursor = C3958p.m5937a().m5917a("t_ui", null, str2, null, null, true);
            if (cursor == null) {
                return null;
            }
            try {
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = new ArrayList();
                while (cursor.moveToNext()) {
                    UserInfoBean a = m6308a(cursor);
                    if (a != null) {
                        arrayList.add(a);
                    } else {
                        long j = cursor.getLong(cursor.getColumnIndex("_id"));
                        sb.append(" or _id");
                        sb.append(" = ");
                        sb.append(j);
                    }
                }
                String sb2 = sb.toString();
                if (sb2.length() > 0) {
                    C3971x.m5865d("[Database] deleted %s error data %d", "t_ui", Integer.valueOf(C3958p.m5937a().m5918a("t_ui", sb2.substring(4), (String[]) null, (AbstractC3957o) null, true)));
                }
                if (cursor != null) {
                    cursor.close();
                }
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                try {
                    if (!C3971x.m5870a(th)) {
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
    private static void m6303a(List<UserInfoBean> list) {
        if (list != null && list.size() != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < list.size() && i < 50; i++) {
                sb.append(" or _id");
                sb.append(" = ");
                sb.append(list.get(i).f18007a);
            }
            String sb2 = sb.toString();
            String substring = sb2.length() > 0 ? sb2.substring(4) : sb2;
            sb.setLength(0);
            try {
                C3971x.m5866c("[Database] deleted %s data %d", "t_ui", Integer.valueOf(C3958p.m5937a().m5918a("t_ui", substring, (String[]) null, (AbstractC3957o) null, true)));
            } catch (Throwable th) {
                if (!C3971x.m5870a(th)) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    private static ContentValues m6307a(UserInfoBean userInfoBean) {
        if (userInfoBean == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            if (userInfoBean.f18007a > 0) {
                contentValues.put("_id", Long.valueOf(userInfoBean.f18007a));
            }
            contentValues.put("_tm", Long.valueOf(userInfoBean.f18011e));
            contentValues.put("_ut", Long.valueOf(userInfoBean.f18012f));
            contentValues.put("_tp", Integer.valueOf(userInfoBean.f18008b));
            contentValues.put("_pc", userInfoBean.f18009c);
            contentValues.put("_dt", C3975z.m5836a(userInfoBean));
            return contentValues;
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: a */
    private static UserInfoBean m6308a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            byte[] blob = cursor.getBlob(cursor.getColumnIndex("_dt"));
            if (blob == null) {
                return null;
            }
            long j = cursor.getLong(cursor.getColumnIndex("_id"));
            UserInfoBean userInfoBean = (UserInfoBean) C3975z.m5820a(blob, UserInfoBean.CREATOR);
            if (userInfoBean != null) {
                userInfoBean.f18007a = j;
            }
            return userInfoBean;
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }
}
