package com.tencent.liteav.p358b;

import android.content.Context;
import android.opengl.EGLContext;
import android.os.Handler;
import android.os.Looper;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.p358b.C12368a;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p376g.C12750t;
import com.tencent.liteav.p378i.C12757a;
import com.tencent.liteav.p378i.C12775c;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* renamed from: com.tencent.liteav.b.f */
/* loaded from: classes5.dex */
public class C12385f {

    /* renamed from: b */
    private Context f42240b;

    /* renamed from: c */
    private C12775c.AbstractC12776a f42241c;

    /* renamed from: d */
    private C12380d f42242d;

    /* renamed from: e */
    private C12373c f42243e;

    /* renamed from: f */
    private C12368a.AbstractC12371c f42244f;

    /* renamed from: g */
    private C12368a.AbstractC12370b f42245g;

    /* renamed from: h */
    private List<String> f42246h;

    /* renamed from: i */
    private Handler f42247i = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    private C12750t f42239a = C12750t.m28482a();

    static {
        C12462b.m29875e();
    }

    public C12385f(Context context) {
        this.f42240b = context;
        this.f42243e = new C12373c(this.f42240b);
        this.f42242d = new C12380d(this.f42240b);
        m30242c();
    }

    /* renamed from: c */
    private void m30242c() {
        this.f42244f = new C12368a.AbstractC12371c() { // from class: com.tencent.liteav.b.f.1
            @Override // com.tencent.liteav.p358b.C12368a.AbstractC12371c
            /* renamed from: a */
            public void mo30238a(EGLContext eGLContext) {
                C12385f.this.f42242d.m30278a(C12385f.this.f42243e.m30306b());
                C12385f.this.f42242d.m30266b(C12385f.this.f42243e.m30318a());
                C12385f.this.f42242d.m30274a(eGLContext);
            }

            @Override // com.tencent.liteav.p358b.C12368a.AbstractC12371c
            /* renamed from: a */
            public void mo30239a(int i, int i2, int i3, C12586e eVar) {
                C12385f.this.f42242d.m30276a(i, i2, i3, eVar);
            }

            @Override // com.tencent.liteav.p358b.C12368a.AbstractC12371c
            /* renamed from: a */
            public void mo30237a(C12586e eVar) {
                C12385f.this.f42242d.m30269a(eVar);
            }

            @Override // com.tencent.liteav.p358b.C12368a.AbstractC12371c
            /* renamed from: b */
            public void mo30236b(C12586e eVar) {
                C12385f.this.f42242d.m30263b(eVar);
            }

            @Override // com.tencent.liteav.p358b.C12368a.AbstractC12371c
            /* renamed from: c */
            public void mo30235c(C12586e eVar) {
                C12385f.this.f42242d.m30260c(eVar);
            }
        };
        this.f42245g = new C12368a.AbstractC12370b() { // from class: com.tencent.liteav.b.f.2
            @Override // com.tencent.liteav.p358b.C12368a.AbstractC12370b
            /* renamed from: a */
            public void mo30234a(final float f) {
                C12385f.this.f42247i.post(new Runnable() { // from class: com.tencent.liteav.b.f.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C12385f.this.f42241c != null) {
                            C12385f.this.f42241c.mo26401a(f);
                        }
                    }
                });
            }

            @Override // com.tencent.liteav.p358b.C12368a.AbstractC12370b
            /* renamed from: a */
            public void mo30233a(final int i, final String str) {
                TXCLog.m29916e("TXCombineVideo", "===onEncodedComplete===");
                C12385f.this.f42247i.post(new Runnable() { // from class: com.tencent.liteav.b.f.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C12385f.this.f42241c != null) {
                            C12757a.C12761d dVar = new C12757a.C12761d();
                            int i2 = i;
                            dVar.f44360a = i2;
                            dVar.f44361b = str;
                            if (i2 == 0) {
                                C12385f.this.f42241c.mo26401a(1.0f);
                            }
                            C12385f.this.f42241c.mo26400a(dVar);
                        }
                    }
                });
            }
        };
        this.f42243e.m30316a(this.f42244f);
        this.f42242d.m30273a(this.f42245g);
    }

    /* renamed from: a */
    public void m30248a(C12775c.AbstractC12776a aVar) {
        this.f42241c = aVar;
    }

    /* renamed from: a */
    public void m30246a(List<String> list) {
        this.f42246h = list;
    }

    /* renamed from: a */
    public void m30247a(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.f42242d.m30268a(str);
    }

    /* renamed from: a */
    public void m30250a() {
        this.f42243e.m30308a(this.f42246h);
        this.f42242d.m30275a(this.f42239a.m28468n());
        this.f42243e.m30303c();
    }

    /* renamed from: b */
    public void m30244b() {
        this.f42243e.m30301d();
        this.f42242d.m30279a();
    }

    /* renamed from: a */
    public void m30245a(List<C12757a.C12758a> list, int i, int i2) {
        int i3 = ((i + 15) / 16) * 16;
        int i4 = ((i2 + 15) / 16) * 16;
        this.f42242d.m30277a(i3, i4);
        this.f42243e.m30307a(list, i3, i4);
    }
}
