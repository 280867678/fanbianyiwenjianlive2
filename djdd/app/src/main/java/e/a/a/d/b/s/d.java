package e.a.a.d.b.s;

import android.graphics.Typeface;
import e.a.a.c.b;
import e.a.a.d.b.c;
import e.a.a.d.b.j;
import e.a.a.d.b.m;
import e.a.a.d.b.s.b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: DanmakuContext.java */
/* loaded from: classes.dex */
public class d implements Cloneable {
    private m.a C;
    public e.a.a.d.b.a m;
    private List<WeakReference<a>> q;
    private e.a.a.d.b.s.b u;
    private boolean v;
    private boolean w;

    /* renamed from: a  reason: collision with root package name */
    public Typeface f11278a = null;

    /* renamed from: b  reason: collision with root package name */
    public int f11279b = c.MAX;

    /* renamed from: c  reason: collision with root package name */
    public float f11280c = 1.0f;

    /* renamed from: d  reason: collision with root package name */
    public int f11281d = 0;

    /* renamed from: e  reason: collision with root package name */
    public boolean f11282e = true;

    /* renamed from: f  reason: collision with root package name */
    public boolean f11283f = true;

    /* renamed from: g  reason: collision with root package name */
    public boolean f11284g = true;

    /* renamed from: h  reason: collision with root package name */
    public boolean f11285h = true;

    /* renamed from: i  reason: collision with root package name */
    public boolean f11286i = true;

    /* renamed from: j  reason: collision with root package name */
    List<Integer> f11287j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    public int f11288k = -1;
    public float l = 1.0f;
    List<Integer> n = new ArrayList();
    List<Integer> o = new ArrayList();
    List<String> p = new ArrayList();
    private boolean r = false;
    private boolean s = false;
    private boolean t = false;
    public e.a.a.d.b.b x = new e.a.a.d.b.s.a();
    public j y = new j();
    public e.a.a.c.b z = new e.a.a.c.b();
    public e A = e.c();
    public c B = c.POLICY_DEFAULT;
    public byte D = 0;

    /* compiled from: DanmakuContext.java */
    /* loaded from: classes.dex */
    public interface a {
        boolean a(d dVar, b bVar, Object... objArr);
    }

    /* compiled from: DanmakuContext.java */
    /* loaded from: classes.dex */
    public enum b {
        FT_DANMAKU_VISIBILITY,
        FB_DANMAKU_VISIBILITY,
        L2R_DANMAKU_VISIBILITY,
        R2L_DANMAKU_VISIBILIY,
        SPECIAL_DANMAKU_VISIBILITY,
        TYPEFACE,
        TRANSPARENCY,
        SCALE_TEXTSIZE,
        MAXIMUM_NUMS_IN_SCREEN,
        DANMAKU_STYLE,
        DANMAKU_BOLD,
        COLOR_VALUE_WHITE_LIST,
        USER_ID_BLACK_LIST,
        USER_HASH_BLACK_LIST,
        SCROLL_SPEED_FACTOR,
        BLOCK_GUEST_DANMAKU,
        DUPLICATE_MERGING_ENABLED,
        MAXIMUN_LINES,
        OVERLAPPING_ENABLE,
        ALIGN_BOTTOM,
        DANMAKU_MARGIN,
        DANMAKU_SYNC;

        public boolean a() {
            return equals(FT_DANMAKU_VISIBILITY) || equals(FB_DANMAKU_VISIBILITY) || equals(L2R_DANMAKU_VISIBILITY) || equals(R2L_DANMAKU_VISIBILIY) || equals(SPECIAL_DANMAKU_VISIBILITY) || equals(COLOR_VALUE_WHITE_LIST) || equals(USER_ID_BLACK_LIST);
        }
    }

    public static d q() {
        return new d();
    }

    public m.a a() {
        return this.C;
    }

    public d b(float f2) {
        if (this.f11280c != f2) {
            this.f11280c = f2;
            this.x.j();
            this.x.b(f2);
            this.y.e();
            this.y.h();
            a(b.SCALE_TEXTSIZE, Float.valueOf(f2));
        }
        return this;
    }

    public e.a.a.d.b.b c() {
        return this.x;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean d() {
        return this.f11283f;
    }

    public boolean e() {
        return this.f11282e;
    }

    public d f(boolean z) {
        a(z, 5);
        a(e.a.a.c.b.TAG_TYPE_DANMAKU_FILTER, (String) this.f11287j);
        this.y.c();
        if (this.f11282e != z) {
            this.f11282e = z;
            a(b.FT_DANMAKU_VISIBILITY, Boolean.valueOf(z));
        }
        return this;
    }

    public d g(boolean z) {
        a(z, 6);
        a(e.a.a.c.b.TAG_TYPE_DANMAKU_FILTER, (String) this.f11287j);
        this.y.c();
        if (this.f11284g != z) {
            this.f11284g = z;
            a(b.L2R_DANMAKU_VISIBILITY, Boolean.valueOf(z));
        }
        return this;
    }

    public d h(boolean z) {
        a(z, 1);
        a(e.a.a.c.b.TAG_TYPE_DANMAKU_FILTER, (String) this.f11287j);
        this.y.c();
        if (this.f11285h != z) {
            this.f11285h = z;
            a(b.R2L_DANMAKU_VISIBILIY, Boolean.valueOf(z));
        }
        return this;
    }

    public d i(boolean z) {
        a(z, 7);
        a(e.a.a.c.b.TAG_TYPE_DANMAKU_FILTER, (String) this.f11287j);
        this.y.c();
        if (this.f11286i != z) {
            this.f11286i = z;
            a(b.SPECIAL_DANMAKU_VISIBILITY, Boolean.valueOf(z));
        }
        return this;
    }

    public List<Integer> j() {
        return this.o;
    }

    public boolean k() {
        return this.t;
    }

    public boolean l() {
        return this.s;
    }

    public boolean m() {
        return this.v;
    }

    public boolean n() {
        return this.w;
    }

    public d o() {
        this.x = new e.a.a.d.b.s.a();
        this.y = new j();
        this.z.a();
        this.A = e.c();
        return this;
    }

    public void p() {
        List<WeakReference<a>> list = this.q;
        if (list != null) {
            list.clear();
            this.q = null;
        }
    }

    public void a(m.a aVar) {
        this.C = aVar;
    }

    public d c(int i2) {
        this.f11288k = i2;
        if (i2 == 0) {
            this.z.c(e.a.a.c.b.TAG_QUANTITY_DANMAKU_FILTER);
            this.z.c(e.a.a.c.b.TAG_ELAPSED_TIME_FILTER);
            a(b.MAXIMUM_NUMS_IN_SCREEN, Integer.valueOf(i2));
            return this;
        } else if (i2 == -1) {
            this.z.c(e.a.a.c.b.TAG_QUANTITY_DANMAKU_FILTER);
            this.z.b(e.a.a.c.b.TAG_ELAPSED_TIME_FILTER);
            a(b.MAXIMUM_NUMS_IN_SCREEN, Integer.valueOf(i2));
            return this;
        } else {
            a(e.a.a.c.b.TAG_QUANTITY_DANMAKU_FILTER, (String) Integer.valueOf(i2));
            this.y.c();
            a(b.MAXIMUM_NUMS_IN_SCREEN, Integer.valueOf(i2));
            return this;
        }
    }

    public d d(Integer... numArr) {
        this.o.clear();
        if (numArr == null || numArr.length == 0) {
            this.z.c(e.a.a.c.b.TAG_USER_ID_FILTER);
        } else {
            Collections.addAll(this.o, numArr);
            a(e.a.a.c.b.TAG_USER_ID_FILTER, (String) this.o);
        }
        this.y.c();
        a(b.USER_ID_BLACK_LIST, this.o);
        return this;
    }

    public d e(boolean z) {
        a(z, 4);
        a(e.a.a.c.b.TAG_TYPE_DANMAKU_FILTER, (String) this.f11287j);
        this.y.c();
        if (this.f11283f != z) {
            this.f11283f = z;
            a(b.FB_DANMAKU_VISIBILITY, Boolean.valueOf(z));
        }
        return this;
    }

    public d a(Typeface typeface) {
        if (this.f11278a != typeface) {
            this.f11278a = typeface;
            this.x.j();
            this.x.b((e.a.a.d.b.b) typeface);
            a(b.TYPEFACE, new Object[0]);
        }
        return this;
    }

    public boolean f() {
        return this.f11284g;
    }

    public boolean g() {
        return this.f11285h;
    }

    public boolean h() {
        return this.f11286i;
    }

    public List<String> i() {
        return this.p;
    }

    public d a(float f2) {
        int i2 = (int) (c.MAX * f2);
        if (i2 != this.f11279b) {
            this.f11279b = i2;
            this.x.c(i2);
            a(b.TRANSPARENCY, Float.valueOf(f2));
        }
        return this;
    }

    public d b(int i2) {
        this.x.b(i2);
        return this;
    }

    public List<Integer> b() {
        return this.n;
    }

    public d d(boolean z) {
        if (this.s != z) {
            this.s = z;
            this.y.c();
            a(b.DUPLICATE_MERGING_ENABLED, Boolean.valueOf(z));
        }
        return this;
    }

    public d b(String... strArr) {
        if (!(strArr == null || strArr.length == 0)) {
            for (String str : strArr) {
                this.p.remove(str);
            }
            a(e.a.a.c.b.TAG_USER_HASH_FILTER, (String) this.p);
            this.y.c();
            a(b.USER_HASH_BLACK_LIST, this.p);
        }
        return this;
    }

    public d c(boolean z) {
        this.x.b(z);
        a(b.DANMAKU_BOLD, Boolean.valueOf(z));
        return this;
    }

    public d a(int i2) {
        if (this.f11281d != i2) {
            this.f11281d = i2;
            this.x.a(i2);
            this.y.c();
            this.y.h();
            a(b.DANMAKU_MARGIN, Integer.valueOf(i2));
        }
        return this;
    }

    public d c(Integer... numArr) {
        this.n.clear();
        if (numArr == null || numArr.length == 0) {
            this.z.c(e.a.a.c.b.TAG_TEXT_COLOR_DANMAKU_FILTER);
        } else {
            Collections.addAll(this.n, numArr);
            a(e.a.a.c.b.TAG_TEXT_COLOR_DANMAKU_FILTER, (String) this.n);
        }
        this.y.c();
        a(b.COLOR_VALUE_WHITE_LIST, this.n);
        return this;
    }

    public d b(Integer... numArr) {
        if (!(numArr == null || numArr.length == 0)) {
            for (Integer num : numArr) {
                this.o.remove(num);
            }
            a(e.a.a.c.b.TAG_USER_ID_FILTER, (String) this.o);
            this.y.c();
            a(b.USER_ID_BLACK_LIST, this.o);
        }
        return this;
    }

    private <T> void a(String str, T t) {
        a(str, t, true);
    }

    private <T> void a(String str, T t, boolean z) {
        this.z.a(str, z).a(t);
    }

    public d c(String... strArr) {
        this.p.clear();
        if (strArr == null || strArr.length == 0) {
            this.z.c(e.a.a.c.b.TAG_USER_HASH_FILTER);
        } else {
            Collections.addAll(this.p, strArr);
            a(e.a.a.c.b.TAG_USER_HASH_FILTER, (String) this.p);
        }
        this.y.c();
        a(b.USER_HASH_BLACK_LIST, this.p);
        return this;
    }

    private void a(boolean z, int i2) {
        if (z) {
            this.f11287j.remove(Integer.valueOf(i2));
        } else if (!this.f11287j.contains(Integer.valueOf(i2))) {
            this.f11287j.add(Integer.valueOf(i2));
        }
    }

    public d b(boolean z) {
        if (this.r != z) {
            this.r = z;
            if (z) {
                a(e.a.a.c.b.TAG_GUEST_FILTER, (String) Boolean.valueOf(z));
            } else {
                this.z.c(e.a.a.c.b.TAG_GUEST_FILTER);
            }
            this.y.c();
            a(b.BLOCK_GUEST_DANMAKU, Boolean.valueOf(z));
        }
        return this;
    }

    public d a(int i2, float... fArr) {
        this.x.a(i2, fArr);
        a(b.DANMAKU_STYLE, Integer.valueOf(i2), fArr);
        return this;
    }

    public d a(String... strArr) {
        if (!(strArr == null || strArr.length == 0)) {
            Collections.addAll(this.p, strArr);
            a(e.a.a.c.b.TAG_USER_HASH_FILTER, (String) this.p);
            this.y.c();
            a(b.USER_HASH_BLACK_LIST, this.p);
        }
        return this;
    }

    public d b(Map<Integer, Integer> map) {
        this.v = map != null;
        if (map == null) {
            this.z.c(e.a.a.c.b.TAG_MAXIMUN_LINES_FILTER, false);
        } else {
            a(e.a.a.c.b.TAG_MAXIMUN_LINES_FILTER, map, false);
        }
        this.y.c();
        a(b.MAXIMUN_LINES, map);
        return this;
    }

    public d c(float f2) {
        if (this.l != f2) {
            this.l = f2;
            this.A.a(f2);
            this.y.e();
            this.y.h();
            a(b.SCROLL_SPEED_FACTOR, Float.valueOf(f2));
        }
        return this;
    }

    public d a(Integer... numArr) {
        if (!(numArr == null || numArr.length == 0)) {
            Collections.addAll(this.o, numArr);
            a(e.a.a.c.b.TAG_USER_ID_FILTER, (String) this.o);
            this.y.c();
            a(b.USER_ID_BLACK_LIST, this.o);
        }
        return this;
    }

    public void b(a aVar) {
        List<WeakReference<a>> list;
        if (!(aVar == null || (list = this.q) == null)) {
            for (WeakReference<a> weakReference : list) {
                if (aVar.equals(weakReference.get())) {
                    this.q.remove(aVar);
                    return;
                }
            }
        }
    }

    @Deprecated
    public d c(Map<Integer, Boolean> map) {
        return a(map);
    }

    public d a(boolean z) {
        if (this.t != z) {
            this.t = z;
            a(b.ALIGN_BOTTOM, Boolean.valueOf(z));
            this.y.h();
        }
        return this;
    }

    public d b(b.a aVar) {
        this.z.b(aVar);
        this.y.c();
        return this;
    }

    public d a(Map<Integer, Boolean> map) {
        this.w = map != null;
        if (map == null) {
            this.z.c(e.a.a.c.b.TAG_OVERLAPPING_FILTER, false);
        } else {
            a(e.a.a.c.b.TAG_OVERLAPPING_FILTER, map, false);
        }
        this.y.c();
        a(b.OVERLAPPING_ENABLE, map);
        return this;
    }

    public d a(e.a.a.d.b.s.b bVar, b.a aVar) {
        this.u = bVar;
        e.a.a.d.b.s.b bVar2 = this.u;
        if (bVar2 != null) {
            bVar2.a(aVar);
            this.x.a(this.u);
        }
        return this;
    }

    public d a(e.a.a.d.b.a aVar) {
        this.m = aVar;
        return this;
    }

    public d a(c cVar) {
        this.B = cVar;
        return this;
    }

    public void a(a aVar) {
        if (aVar == null || this.q == null) {
            this.q = Collections.synchronizedList(new ArrayList());
        }
        for (WeakReference<a> weakReference : this.q) {
            if (aVar.equals(weakReference.get())) {
                return;
            }
        }
        this.q.add(new WeakReference<>(aVar));
    }

    private void a(b bVar, Object... objArr) {
        List<WeakReference<a>> list = this.q;
        if (list != null) {
            for (WeakReference<a> weakReference : list) {
                a aVar = weakReference.get();
                if (aVar != null) {
                    aVar.a(this, bVar, objArr);
                }
            }
        }
    }

    public d a(b.a aVar) {
        this.z.a(aVar);
        this.y.c();
        return this;
    }
}
