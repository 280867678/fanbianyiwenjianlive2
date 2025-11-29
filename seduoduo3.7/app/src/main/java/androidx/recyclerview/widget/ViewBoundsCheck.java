package androidx.recyclerview.widget;

import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class ViewBoundsCheck {

    /* renamed from: a */
    public final Callback f5505a;

    /* renamed from: b */
    public BoundFlags f5506b = new BoundFlags();

    /* loaded from: classes.dex */
    interface Callback {
        /* renamed from: a */
        int mo36978a();

        /* renamed from: a */
        int mo36976a(View view);

        /* renamed from: a */
        View mo36977a(int i);

        /* renamed from: b */
        int mo36975b();

        /* renamed from: b */
        int mo36974b(View view);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ViewBounds {
    }

    public ViewBoundsCheck(Callback callback) {
        this.f5505a = callback;
    }

    /* renamed from: a */
    public View m36985a(int i, int i2, int i3, int i4) {
        int a = this.f5505a.mo36978a();
        int b = this.f5505a.mo36975b();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View a2 = this.f5505a.mo36977a(i);
            this.f5506b.m36980a(a, b, this.f5505a.mo36976a(a2), this.f5505a.mo36974b(a2));
            if (i3 != 0) {
                this.f5506b.m36979b();
                this.f5506b.m36982a(i3);
                if (this.f5506b.m36983a()) {
                    return a2;
                }
            }
            if (i4 != 0) {
                this.f5506b.m36979b();
                this.f5506b.m36982a(i4);
                if (this.f5506b.m36983a()) {
                    view = a2;
                }
            }
            i += i5;
        }
        return view;
    }

    /* loaded from: classes.dex */
    static class BoundFlags {

        /* renamed from: a */
        public int f5507a = 0;

        /* renamed from: b */
        public int f5508b;

        /* renamed from: c */
        public int f5509c;

        /* renamed from: d */
        public int f5510d;

        /* renamed from: e */
        public int f5511e;

        /* renamed from: a */
        public int m36981a(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        /* renamed from: a */
        public void m36980a(int i, int i2, int i3, int i4) {
            this.f5508b = i;
            this.f5509c = i2;
            this.f5510d = i3;
            this.f5511e = i4;
        }

        /* renamed from: b */
        public void m36979b() {
            this.f5507a = 0;
        }

        /* renamed from: a */
        public void m36982a(int i) {
            this.f5507a = i | this.f5507a;
        }

        /* renamed from: a */
        public boolean m36983a() {
            int i = this.f5507a;
            if ((i & 7) != 0 && (i & (m36981a(this.f5510d, this.f5508b) << 0)) == 0) {
                return false;
            }
            int i2 = this.f5507a;
            if ((i2 & 112) != 0 && (i2 & (m36981a(this.f5510d, this.f5509c) << 4)) == 0) {
                return false;
            }
            int i3 = this.f5507a;
            if ((i3 & 1792) != 0 && (i3 & (m36981a(this.f5511e, this.f5508b) << 8)) == 0) {
                return false;
            }
            int i4 = this.f5507a;
            return (i4 & 28672) == 0 || (i4 & (m36981a(this.f5511e, this.f5509c) << 12)) != 0;
        }
    }

    /* renamed from: a */
    public boolean m36984a(View view, int i) {
        this.f5506b.m36980a(this.f5505a.mo36978a(), this.f5505a.mo36975b(), this.f5505a.mo36976a(view), this.f5505a.mo36974b(view));
        if (i == 0) {
            return false;
        }
        this.f5506b.m36979b();
        this.f5506b.m36982a(i);
        return this.f5506b.m36983a();
    }
}
