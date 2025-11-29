package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.C15970a;
import com.umeng.commonsdk.framework.C15972c;
import com.umeng.commonsdk.framework.C15973d;
import com.umeng.commonsdk.proguard.C16024ad;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.commonsdk.proguard.C16050au;
import com.umeng.commonsdk.statistics.p407a.C16115d;
import com.umeng.commonsdk.statistics.p407a.C16116e;
import com.umeng.commonsdk.statistics.p408b.C16141b;
import com.umeng.commonsdk.statistics.p408b.C16147g;
import com.umeng.commonsdk.statistics.p409c.AbstractC16176g;
import com.umeng.commonsdk.statistics.p409c.C16165a;
import com.umeng.commonsdk.statistics.p409c.C16166b;
import com.umeng.commonsdk.statistics.p409c.C16170d;
import com.umeng.commonsdk.statistics.p409c.C16174f;
import com.umeng.commonsdk.statistics.p410d.C16178a;
import com.umeng.commonsdk.statistics.p410d.C16179b;
import com.umeng.commonsdk.statistics.p410d.C16180c;
import com.umeng.commonsdk.statistics.proto.Response;
import java.io.File;

/* renamed from: com.umeng.commonsdk.statistics.f */
/* loaded from: classes3.dex */
public class C16182f {

    /* renamed from: b */
    private static final int f50365b = 1;

    /* renamed from: c */
    private static final int f50366c = 2;

    /* renamed from: d */
    private static final int f50367d = 3;

    /* renamed from: p */
    private static final String f50368p = "thtstart";

    /* renamed from: q */
    private static final String f50369q = "gkvc";

    /* renamed from: r */
    private static final String f50370r = "ekvc";

    /* renamed from: a */
    String f50371a;

    /* renamed from: f */
    private C16174f f50373f;

    /* renamed from: g */
    private C16141b f50374g;

    /* renamed from: h */
    private C16147g f50375h;

    /* renamed from: i */
    private C16141b.C16142a f50376i;

    /* renamed from: j */
    private C16178a f50377j;

    /* renamed from: k */
    private C16180c f50378k;

    /* renamed from: l */
    private C16179b f50379l;

    /* renamed from: m */
    private long f50380m;

    /* renamed from: n */
    private int f50381n;

    /* renamed from: o */
    private int f50382o;

    /* renamed from: s */
    private Context f50383s;

    /* renamed from: e */
    private final int f50372e = 1;

    /* renamed from: t */
    private C16116e.C16124h f50384t = null;

    public C16182f(Context context) {
        this.f50376i = null;
        this.f50377j = null;
        this.f50378k = null;
        this.f50379l = null;
        this.f50380m = 0L;
        this.f50381n = 0;
        this.f50382o = 0;
        this.f50371a = null;
        this.f50383s = context;
        this.f50376i = C16141b.m23858a(this.f50383s).m23851b();
        this.f50377j = C16178a.m23764a(this.f50383s);
        this.f50379l = C16179b.m23751a(this.f50383s);
        Context context2 = this.f50383s;
        this.f50378k = C16180c.m23746a(context2, C16166b.m23794a(context2));
        SharedPreferences a = C16165a.m23797a(this.f50383s);
        this.f50380m = a.getLong(f50368p, 0L);
        this.f50381n = a.getInt(f50369q, 0);
        this.f50382o = a.getInt(f50370r, 0);
        this.f50371a = C15970a.m24685a(this.f50383s, "track_list", (String) null);
        this.f50374g = C16141b.m23858a(this.f50383s);
        this.f50374g.m23857a(new AbstractC16176g() { // from class: com.umeng.commonsdk.statistics.f.1
            @Override // com.umeng.commonsdk.statistics.p409c.AbstractC16176g
            /* renamed from: a */
            public void mo23725a(C16141b.C16142a aVar) {
                Class<?> cls;
                C16182f.this.f50377j.mo23725a(aVar);
                C16182f.this.f50379l.mo23725a(aVar);
                C16182f.this.f50378k.mo23725a(aVar);
                C16182f fVar = C16182f.this;
                fVar.f50371a = C15970a.m24685a(fVar.f50383s, "track_list", (String) null);
                try {
                    String a2 = C15972c.m24678a(C16182f.this.f50383s, C16041ao.f49877e, (String) null);
                    if (!TextUtils.isEmpty(a2) && (cls = Class.forName("com.umeng.commonsdk.internal.utils.c")) != null) {
                        cls.getMethod("updateUMTT", Context.class, String.class).invoke(cls, C16182f.this.f50383s, a2);
                    }
                } catch (Throwable unused) {
                }
            }
        });
        this.f50375h = C16147g.m23825a(this.f50383s);
        this.f50373f = new C16174f(this.f50383s);
        this.f50373f.m23770a(C16166b.m23794a(this.f50383s));
    }

    /* renamed from: a */
    public boolean m23731a(File file) {
        if (file == null) {
            return false;
        }
        try {
            byte[] a = C15973d.m24669a(file.getPath());
            if (a == null) {
                return false;
            }
            C16170d.m23782a(this.f50383s).m23779b(file.getName());
            byte[] a2 = this.f50373f.m23768a(a, C16170d.m23782a(this.f50383s).m23781a(file.getName()));
            int a3 = a2 == null ? 1 : m23730a(a2);
            if (a3 != 1) {
                if (a3 == 2) {
                    this.f50375h.m23820d();
                    C16166b.m23794a(this.f50383s).m23788f();
                } else if (a3 == 3) {
                    C16166b.m23794a(this.f50383s).m23788f();
                }
            }
            return a3 == 2;
        } catch (Throwable th) {
            C16030ag.m24421a(this.f50383s, th);
            return false;
        }
    }

    /* renamed from: a */
    private int m23730a(byte[] bArr) {
        Response response = new Response();
        try {
            new C16050au(new C16024ad.C16025a()).m24357a(response, bArr);
            if (response.resp_code == 1) {
                this.f50374g.m23850b(response.getImprint());
                this.f50374g.m23848c();
            }
            C16115d.m23961c("send log:" + response.getMsg());
        } catch (Throwable th) {
            C16030ag.m24421a(this.f50383s, th);
        }
        return response.resp_code == 1 ? 2 : 3;
    }

    /* renamed from: a */
    public boolean m23733a() {
        if (!this.f50379l.m23748d()) {
            C16116e.C16124h hVar = this.f50384t;
            if (!((hVar instanceof C16116e.C16119c) && hVar.mo23938a()) && this.f50378k.m23747a()) {
                this.f50384t = new C16116e.C16119c((int) this.f50378k.m23743d());
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public int m23729b() {
        this.f50378k.m23743d();
        return (int) (System.currentTimeMillis() - C16166b.m23794a(this.f50383s).m23786h());
    }
}
