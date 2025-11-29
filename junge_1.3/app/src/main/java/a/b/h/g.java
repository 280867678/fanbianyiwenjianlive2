package a.b.h;

import a.h.j.r;
import a.h.j.s;
import a.h.j.t;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class g {

    /* renamed from: c  reason: collision with root package name */
    public Interpolator f190c;

    /* renamed from: d  reason: collision with root package name */
    public s f191d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f192e;

    /* renamed from: b  reason: collision with root package name */
    public long f189b = -1;

    /* renamed from: f  reason: collision with root package name */
    public final t f193f = new a();

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<r> f188a = new ArrayList<>();

    /* loaded from: classes.dex */
    public class a extends t {

        /* renamed from: a  reason: collision with root package name */
        public boolean f194a = false;

        /* renamed from: b  reason: collision with root package name */
        public int f195b = 0;

        public a() {
        }

        @Override // a.h.j.s
        public void a(View view) {
            int i = this.f195b + 1;
            this.f195b = i;
            if (i == g.this.f188a.size()) {
                s sVar = g.this.f191d;
                if (sVar != null) {
                    sVar.a(null);
                }
                this.f195b = 0;
                this.f194a = false;
                g.this.f192e = false;
            }
        }

        @Override // a.h.j.t, a.h.j.s
        public void b(View view) {
            if (!this.f194a) {
                this.f194a = true;
                s sVar = g.this.f191d;
                if (sVar != null) {
                    sVar.b(null);
                }
            }
        }
    }

    public void a() {
        if (this.f192e) {
            Iterator<r> it = this.f188a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f192e = false;
        }
    }

    public void b() {
        View view;
        if (!this.f192e) {
            Iterator<r> it = this.f188a.iterator();
            while (it.hasNext()) {
                r next = it.next();
                long j = this.f189b;
                if (j >= 0) {
                    next.c(j);
                }
                Interpolator interpolator = this.f190c;
                if (!(interpolator == null || (view = next.f924a.get()) == null)) {
                    view.animate().setInterpolator(interpolator);
                }
                if (this.f191d != null) {
                    next.d(this.f193f);
                }
                View view2 = next.f924a.get();
                if (view2 != null) {
                    view2.animate().start();
                }
            }
            this.f192e = true;
        }
    }
}
