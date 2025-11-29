package a.b.c;

import a.b.e.a.d;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

/* loaded from: classes.dex */
public class c implements DrawerLayout.c {

    /* renamed from: a  reason: collision with root package name */
    public final a f18a;

    /* renamed from: b  reason: collision with root package name */
    public final DrawerLayout f19b;

    /* renamed from: c  reason: collision with root package name */
    public d f20c;

    /* renamed from: d  reason: collision with root package name */
    public final int f21d;

    /* renamed from: e  reason: collision with root package name */
    public final int f22e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f23f = false;

    /* loaded from: classes.dex */
    public interface a {
        void a(int i);

        void b(Drawable drawable, int i);

        Context c();

        boolean d();

        Drawable e();
    }

    /* loaded from: classes.dex */
    public interface b {
        a g();
    }

    /* renamed from: a.b.c.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0001c implements a {

        /* renamed from: a  reason: collision with root package name */
        public final Toolbar f24a;

        /* renamed from: b  reason: collision with root package name */
        public final Drawable f25b;

        /* renamed from: c  reason: collision with root package name */
        public final CharSequence f26c;

        public C0001c(Toolbar toolbar) {
            this.f24a = toolbar;
            this.f25b = toolbar.getNavigationIcon();
            this.f26c = toolbar.getNavigationContentDescription();
        }

        @Override // a.b.c.c.a
        public void a(int i) {
            if (i == 0) {
                this.f24a.setNavigationContentDescription(this.f26c);
            } else {
                this.f24a.setNavigationContentDescription(i);
            }
        }

        @Override // a.b.c.c.a
        public void b(Drawable drawable, int i) {
            this.f24a.setNavigationIcon(drawable);
            Toolbar toolbar = this.f24a;
            if (i == 0) {
                toolbar.setNavigationContentDescription(this.f26c);
            } else {
                toolbar.setNavigationContentDescription(i);
            }
        }

        @Override // a.b.c.c.a
        public Context c() {
            return this.f24a.getContext();
        }

        @Override // a.b.c.c.a
        public boolean d() {
            return true;
        }

        @Override // a.b.c.c.a
        public Drawable e() {
            return this.f25b;
        }
    }

    public c(Activity activity, DrawerLayout drawerLayout, Toolbar toolbar, int i, int i2) {
        if (toolbar != null) {
            this.f18a = new C0001c(toolbar);
            toolbar.setNavigationOnClickListener(new a.b.c.b(this));
        } else {
            this.f18a = ((b) activity).g();
        }
        this.f19b = drawerLayout;
        this.f21d = i;
        this.f22e = i2;
        this.f20c = new d(this.f18a.c());
        this.f18a.e();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.c
    public void a(int i) {
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.c
    public void b(View view) {
        e(1.0f);
        this.f18a.a(this.f22e);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.c
    public void c(View view, float f2) {
        e(Math.min(1.0f, Math.max(0.0f, f2)));
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.c
    public void d(View view) {
        e(0.0f);
        this.f18a.a(this.f21d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
        r0.i = r1;
        r0.invalidateSelf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
        if (r0.i != true) goto L_0x001a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
        if (r0.i != false) goto L_0x001a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(float r4) {
        /*
            r3 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x000e
            a.b.e.a.d r0 = r3.f20c
            r1 = 1
            boolean r2 = r0.i
            if (r2 == r1) goto L_0x001f
            goto L_0x001a
        L_0x000e:
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x001f
            a.b.e.a.d r0 = r3.f20c
            r1 = 0
            boolean r2 = r0.i
            if (r2 == 0) goto L_0x001f
        L_0x001a:
            r0.i = r1
            r0.invalidateSelf()
        L_0x001f:
            a.b.e.a.d r0 = r3.f20c
            float r1 = r0.j
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L_0x002c
            r0.j = r4
            r0.invalidateSelf()
        L_0x002c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.c.c.e(float):void");
    }
}
