package com.tencent.liteav.network;

import android.content.Context;
import com.tencent.liteav.basic.util.C12462b;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.regex.Pattern;

/* renamed from: com.tencent.liteav.network.n */
/* loaded from: classes5.dex */
public class C12889n {

    /* renamed from: a */
    private Context f44922a;

    /* renamed from: b */
    private String f44923b;

    /* renamed from: c */
    private String f44924c;

    /* renamed from: e */
    private String f44926e;

    /* renamed from: f */
    private long f44927f;

    /* renamed from: g */
    private long f44928g;

    /* renamed from: h */
    private String f44929h;

    /* renamed from: i */
    private long f44930i;

    /* renamed from: j */
    private long f44931j;

    /* renamed from: k */
    private long f44932k;

    /* renamed from: l */
    private long f44933l;

    /* renamed from: m */
    private long f44934m;

    /* renamed from: n */
    private long f44935n;

    /* renamed from: o */
    private long f44936o;

    /* renamed from: p */
    private long f44937p;

    /* renamed from: q */
    private long f44938q;

    /* renamed from: r */
    private long f44939r;

    /* renamed from: s */
    private long f44940s;

    /* renamed from: t */
    private long f44941t;

    /* renamed from: u */
    private long f44942u;

    /* renamed from: v */
    private long f44943v;

    /* renamed from: w */
    private boolean f44944w = true;

    /* renamed from: d */
    private String f44925d = "Android";

    public C12889n(Context context) {
        this.f44922a = context.getApplicationContext();
        this.f44923b = C12462b.m29892a(this.f44922a);
        C12887m.m28097a().m28096a(this.f44922a);
        m28086a();
    }

    /* renamed from: a */
    public void m28086a() {
        this.f44924c = "";
        this.f44927f = 0L;
        this.f44928g = -1L;
        this.f44929h = "";
        this.f44930i = -1L;
        this.f44931j = -1L;
        this.f44932k = -1L;
        this.f44933l = -1L;
        this.f44926e = "";
        this.f44934m = 0L;
        this.f44935n = 0L;
        this.f44936o = 0L;
        this.f44937p = 0L;
        this.f44938q = 0L;
        this.f44939r = 0L;
        this.f44940s = 0L;
        this.f44941t = 0L;
        this.f44942u = 0L;
        this.f44943v = 0L;
        this.f44944w = true;
    }

    /* renamed from: e */
    private void m28074e() {
        long j = this.f44937p;
        long j2 = this.f44938q;
        m28086a();
        this.f44935n = j;
        this.f44936o = j2;
    }

    /* renamed from: b */
    public void m28080b() {
        this.f44927f = System.currentTimeMillis();
        this.f44924c = C12887m.m28097a().m28091b();
    }

    /* renamed from: c */
    public void m28077c() {
        m28073f();
        m28074e();
    }

    /* renamed from: a */
    public void m28082a(boolean z) {
        this.f44933l = z ? 2L : 1L;
        if (z) {
            this.f44944w = false;
        }
    }

    /* renamed from: a */
    public void m28083a(String str) {
        this.f44926e = str;
    }

    /* renamed from: a */
    public void m28081a(boolean z, String str) {
        this.f44929h = str;
        if (z) {
            this.f44928g = 1L;
        } else if (str != null) {
            int indexOf = str.indexOf(C16737c.f52579I);
            if (indexOf != -1) {
                str = str.substring(0, indexOf);
            }
            if (str != null) {
                for (String str2 : str.split("[.]")) {
                    if (!m28076c(str2)) {
                        this.f44928g = 3L;
                        return;
                    }
                }
                this.f44928g = 2L;
            }
        }
    }

    /* renamed from: a */
    public void m28084a(long j, long j2, long j3) {
        this.f44930i = j;
        this.f44931j = j2;
        this.f44932k = j3;
    }

    /* renamed from: d */
    public void m28075d() {
        this.f44934m++;
    }

    /* renamed from: a */
    public void m28085a(long j, long j2) {
        this.f44937p = j;
        this.f44938q = j2;
    }

    /* renamed from: b */
    public void m28079b(long j, long j2) {
        this.f44943v++;
        this.f44939r += j;
        this.f44940s += j2;
        if (j > this.f44941t) {
            this.f44941t = j;
        }
        if (j2 > this.f44942u) {
            this.f44942u = j2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m28073f() {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.network.C12889n.m28073f():void");
    }

    /* renamed from: b */
    private boolean m28078b(String str) {
        return str == null || str.length() == 0;
    }

    /* renamed from: c */
    private boolean m28076c(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }
}
