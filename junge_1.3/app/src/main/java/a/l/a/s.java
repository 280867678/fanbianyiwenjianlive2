package a.l.a;

import a.n.d;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: b  reason: collision with root package name */
    public int f1077b;

    /* renamed from: c  reason: collision with root package name */
    public int f1078c;

    /* renamed from: d  reason: collision with root package name */
    public int f1079d;

    /* renamed from: e  reason: collision with root package name */
    public int f1080e;

    /* renamed from: f  reason: collision with root package name */
    public int f1081f;

    /* renamed from: g  reason: collision with root package name */
    public int f1082g;
    public boolean h;
    public String j;
    public int k;
    public CharSequence l;
    public int m;
    public CharSequence n;
    public ArrayList<String> o;
    public ArrayList<String> p;

    /* renamed from: a  reason: collision with root package name */
    public ArrayList<a> f1076a = new ArrayList<>();
    public boolean i = true;
    public boolean q = false;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f1083a;

        /* renamed from: b  reason: collision with root package name */
        public Fragment f1084b;

        /* renamed from: c  reason: collision with root package name */
        public int f1085c;

        /* renamed from: d  reason: collision with root package name */
        public int f1086d;

        /* renamed from: e  reason: collision with root package name */
        public int f1087e;

        /* renamed from: f  reason: collision with root package name */
        public int f1088f;

        /* renamed from: g  reason: collision with root package name */
        public d.b f1089g;
        public d.b h;

        public a() {
        }

        public a(int i, Fragment fragment) {
            this.f1083a = i;
            this.f1084b = fragment;
            d.b bVar = d.b.RESUMED;
            this.f1089g = bVar;
            this.h = bVar;
        }

        public a(int i, Fragment fragment, d.b bVar) {
            this.f1083a = i;
            this.f1084b = fragment;
            this.f1089g = fragment.P;
            this.h = bVar;
        }
    }

    public void b(a aVar) {
        this.f1076a.add(aVar);
        aVar.f1085c = this.f1077b;
        aVar.f1086d = this.f1078c;
        aVar.f1087e = this.f1079d;
        aVar.f1088f = this.f1080e;
    }

    public abstract int c();

    public abstract void d(int i, Fragment fragment, String str, int i2);

    public abstract s e(Fragment fragment, d.b bVar);
}
