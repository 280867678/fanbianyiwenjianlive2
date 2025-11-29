package d.l.c;

import android.content.Context;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.c0;
import d.l.a.a.a.c;
import d.l.c.s8;
import d.l.c.v;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class f6 {

    /* renamed from: a  reason: collision with root package name */
    private String f10207a;

    /* renamed from: c  reason: collision with root package name */
    private int f10209c;

    /* renamed from: d  reason: collision with root package name */
    private long f10210d;

    /* renamed from: e  reason: collision with root package name */
    private e6 f10211e;

    /* renamed from: b  reason: collision with root package name */
    private boolean f10208b = false;

    /* renamed from: f  reason: collision with root package name */
    private v f10212f = v.a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        static final f6 f10213a = new f6();
    }

    public static e6 a() {
        e6 e6Var;
        synchronized (a.f10213a) {
            e6Var = a.f10213a.f10211e;
        }
        return e6Var;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static f6 m5691a() {
        return a.f10213a;
    }

    private i4 a(v.a aVar) {
        if (aVar.f10930a == 0) {
            Object obj = aVar.f10932c;
            if (obj instanceof i4) {
                return (i4) obj;
            }
            return null;
        }
        i4 a2 = m5693a();
        a2.a(h4.CHANNEL_STATS_COUNTER.a());
        a2.c(aVar.f10930a);
        a2.c(aVar.f10931b);
        return a2;
    }

    private j4 a(int i2) {
        ArrayList arrayList = new ArrayList();
        j4 j4Var = new j4(this.f10207a, arrayList);
        if (!t.d(this.f10211e.f10171a)) {
            j4Var.a(i7.m(this.f10211e.f10171a));
        }
        u8 u8Var = new u8(i2);
        m8 a2 = new s8.a().a(u8Var);
        try {
            j4Var.a(a2);
        } catch (f8 unused) {
        }
        LinkedList<v.a> a3 = this.f10212f.m5954a();
        while (a3.size() > 0) {
            try {
                i4 a4 = a(a3.getLast());
                if (a4 != null) {
                    a4.a(a2);
                }
                if (u8Var.c() > i2) {
                    break;
                }
                if (a4 != null) {
                    arrayList.add(a4);
                }
                a3.removeLast();
            } catch (f8 | NoSuchElementException unused2) {
            }
        }
        return j4Var;
    }

    /* renamed from: a  reason: collision with other method in class */
    private void m5692a() {
        if (this.f10208b && System.currentTimeMillis() - this.f10210d > this.f10209c) {
            this.f10208b = false;
            this.f10210d = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public synchronized i4 m5693a() {
        i4 i4Var;
        i4Var = new i4();
        i4Var.a(t.m5930a((Context) this.f10211e.f10171a));
        i4Var.f10343a = (byte) 0;
        i4Var.f10345c = 1;
        i4Var.d((int) (System.currentTimeMillis() / 1000));
        return i4Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public synchronized j4 m5694a() {
        j4 j4Var;
        j4Var = null;
        if (b()) {
            int i2 = 750;
            if (!t.d(this.f10211e.f10171a)) {
                i2 = 375;
            }
            j4Var = a(i2);
        }
        return j4Var;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5695a(int i2) {
        if (i2 > 0) {
            int i3 = i2 * 1000;
            if (i3 > 604800000) {
                i3 = 604800000;
            }
            if (this.f10209c != i3 || !this.f10208b) {
                this.f10208b = true;
                this.f10210d = System.currentTimeMillis();
                this.f10209c = i3;
                c.c("enable dot duration = " + i3 + " start = " + this.f10210d);
            }
        }
    }

    public synchronized void a(XMPushService xMPushService) {
        this.f10211e = new e6(xMPushService);
        this.f10207a = "";
        c0.a().a(new g6(this));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(i4 i4Var) {
        this.f10212f.a(i4Var);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5696a() {
        return this.f10208b;
    }

    boolean b() {
        m5692a();
        return this.f10208b && this.f10212f.m5953a() > 0;
    }
}
