package a.r.c;

import android.view.View;

/* loaded from: classes.dex */
public class a0 {

    /* renamed from: a  reason: collision with root package name */
    public final b f1257a;

    /* renamed from: b  reason: collision with root package name */
    public a f1258b = new a();

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f1259a = 0;

        /* renamed from: b  reason: collision with root package name */
        public int f1260b;

        /* renamed from: c  reason: collision with root package name */
        public int f1261c;

        /* renamed from: d  reason: collision with root package name */
        public int f1262d;

        /* renamed from: e  reason: collision with root package name */
        public int f1263e;

        public boolean a() {
            int i = this.f1259a;
            if ((i & 7) != 0 && (i & (b(this.f1262d, this.f1260b) << 0)) == 0) {
                return false;
            }
            int i2 = this.f1259a;
            if ((i2 & 112) != 0 && (i2 & (b(this.f1262d, this.f1261c) << 4)) == 0) {
                return false;
            }
            int i3 = this.f1259a;
            if ((i3 & 1792) != 0 && (i3 & (b(this.f1263e, this.f1260b) << 8)) == 0) {
                return false;
            }
            int i4 = this.f1259a;
            return (i4 & 28672) == 0 || (i4 & (b(this.f1263e, this.f1261c) << 12)) != 0;
        }

        public int b(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        View a(int i);

        int b();

        int c();

        int d(View view);

        int e(View view);
    }

    public a0(b bVar) {
        this.f1257a = bVar;
    }

    public View a(int i, int i2, int i3, int i4) {
        int c2 = this.f1257a.c();
        int b2 = this.f1257a.b();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View a2 = this.f1257a.a(i);
            int e2 = this.f1257a.e(a2);
            int d2 = this.f1257a.d(a2);
            a aVar = this.f1258b;
            aVar.f1260b = c2;
            aVar.f1261c = b2;
            aVar.f1262d = e2;
            aVar.f1263e = d2;
            if (i3 != 0) {
                aVar.f1259a = 0;
                aVar.f1259a = i3 | 0;
                if (aVar.a()) {
                    return a2;
                }
            }
            if (i4 != 0) {
                a aVar2 = this.f1258b;
                aVar2.f1259a = 0;
                aVar2.f1259a = i4 | 0;
                if (aVar2.a()) {
                    view = a2;
                }
            }
            i += i5;
        }
        return view;
    }

    public boolean b(View view, int i) {
        a aVar = this.f1258b;
        int c2 = this.f1257a.c();
        int b2 = this.f1257a.b();
        int e2 = this.f1257a.e(view);
        int d2 = this.f1257a.d(view);
        aVar.f1260b = c2;
        aVar.f1261c = b2;
        aVar.f1262d = e2;
        aVar.f1263e = d2;
        if (i == 0) {
            return false;
        }
        a aVar2 = this.f1258b;
        aVar2.f1259a = 0;
        aVar2.f1259a = 0 | i;
        return aVar2.a();
    }
}
