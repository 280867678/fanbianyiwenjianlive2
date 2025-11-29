package com.flurry.sdk;

import com.flurry.sdk.fm;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class fp extends fr {

    /* renamed from: b  reason: collision with root package name */
    public fx f2043b = new fx() { // from class: com.flurry.sdk.fp.2
        @Override // com.flurry.sdk.fx
        public final void a(jq jqVar) {
            fp.this.c(jqVar);
        }

        @Override // com.flurry.sdk.fx
        public final void b(jq jqVar) {
            fp.this.d(jqVar);
        }

        @Override // com.flurry.sdk.fx
        public final void a(Runnable runnable) {
            fp.this.runAsync(runnable);
        }
    };

    /* renamed from: a  reason: collision with root package name */
    public List<fy> f2042a = new ArrayList();

    public fp(fm fmVar) {
        super("PolicyModule", fmVar);
        this.f2042a.add(new fz(this.f2043b));
    }

    @Override // com.flurry.sdk.fr, com.flurry.sdk.fm
    public final fm.a b(final jq jqVar) {
        runAsync(new eb() { // from class: com.flurry.sdk.fp.3
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                fp.a(fp.this, jqVar);
            }
        });
        return super.b(jqVar);
    }

    @Override // com.flurry.sdk.fr
    public final void c() {
        for (fy fyVar : this.f2042a) {
            fyVar.a();
        }
    }

    @Override // com.flurry.sdk.fr
    public final void a(final jq jqVar) {
        runAsync(new eb() { // from class: com.flurry.sdk.fp.1
            @Override // com.flurry.sdk.eb
            public final void a() {
                fp.a(fp.this, jqVar);
                fp.this.d(jqVar);
            }
        });
    }

    public static /* synthetic */ void a(fp fpVar, jq jqVar) {
        for (fy fyVar : fpVar.f2042a) {
            fyVar.a(jqVar);
        }
    }
}
