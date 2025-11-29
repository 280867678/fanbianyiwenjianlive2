package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AndroidRuntimeException;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import defpackage.uh;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: ValueAnimator.java */
/* renamed from: ci  reason: default package */
/* loaded from: classes.dex */
public class ci extends uh {
    long b;
    private long h;
    ai[] r;
    HashMap<String, ai> s;
    private static ThreadLocal<f> t = new ThreadLocal<>();
    private static final ThreadLocal<ArrayList<ci>> u = new a();
    private static final ThreadLocal<ArrayList<ci>> v = new b();
    private static final ThreadLocal<ArrayList<ci>> w = new c();
    private static final ThreadLocal<ArrayList<ci>> x = new d();
    private static final ThreadLocal<ArrayList<ci>> y = new e();
    private static final Interpolator z = new AccelerateDecelerateInterpolator();
    private static long A = 10;
    long c = -1;
    private boolean d = false;
    private int e = 0;
    private float f = 0.0f;
    private boolean g = false;
    int i = 0;
    private boolean j = false;
    boolean k = false;
    private long l = 300;
    private long m = 0;
    private int n = 0;
    private int o = 1;
    private Interpolator p = z;

    /* renamed from: q  reason: collision with root package name */
    private ArrayList<g> f20q = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ValueAnimator.java */
    /* renamed from: ci$a */
    /* loaded from: classes.dex */
    public static class a extends ThreadLocal<ArrayList<ci>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public ArrayList<ci> initialValue() {
            return new ArrayList<>();
        }
    }

    /* compiled from: ValueAnimator.java */
    /* renamed from: ci$b */
    /* loaded from: classes.dex */
    static class b extends ThreadLocal<ArrayList<ci>> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public ArrayList<ci> initialValue() {
            return new ArrayList<>();
        }
    }

    /* compiled from: ValueAnimator.java */
    /* renamed from: ci$c */
    /* loaded from: classes.dex */
    static class c extends ThreadLocal<ArrayList<ci>> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public ArrayList<ci> initialValue() {
            return new ArrayList<>();
        }
    }

    /* compiled from: ValueAnimator.java */
    /* renamed from: ci$d */
    /* loaded from: classes.dex */
    static class d extends ThreadLocal<ArrayList<ci>> {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public ArrayList<ci> initialValue() {
            return new ArrayList<>();
        }
    }

    /* compiled from: ValueAnimator.java */
    /* renamed from: ci$e */
    /* loaded from: classes.dex */
    static class e extends ThreadLocal<ArrayList<ci>> {
        e() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public ArrayList<ci> initialValue() {
            return new ArrayList<>();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ValueAnimator.java */
    /* renamed from: ci$f */
    /* loaded from: classes.dex */
    public static class f extends Handler {
        private f() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean z;
            ArrayList arrayList = (ArrayList) ci.u.get();
            ArrayList arrayList2 = (ArrayList) ci.w.get();
            int i = message.what;
            if (i == 0) {
                ArrayList arrayList3 = (ArrayList) ci.v.get();
                z = arrayList.size() <= 0 && arrayList2.size() <= 0;
                while (arrayList3.size() > 0) {
                    ArrayList arrayList4 = (ArrayList) arrayList3.clone();
                    arrayList3.clear();
                    int size = arrayList4.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ci ciVar = (ci) arrayList4.get(i2);
                        if (ciVar.m == 0) {
                            ciVar.l();
                        } else {
                            arrayList2.add(ciVar);
                        }
                    }
                }
            } else if (i == 1) {
                z = true;
            } else {
                return;
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            ArrayList arrayList5 = (ArrayList) ci.y.get();
            ArrayList arrayList6 = (ArrayList) ci.x.get();
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ci ciVar2 = (ci) arrayList2.get(i3);
                if (ciVar2.e(currentAnimationTimeMillis)) {
                    arrayList5.add(ciVar2);
                }
            }
            int size3 = arrayList5.size();
            if (size3 > 0) {
                for (int i4 = 0; i4 < size3; i4++) {
                    ci ciVar3 = (ci) arrayList5.get(i4);
                    ciVar3.l();
                    ciVar3.j = true;
                    arrayList2.remove(ciVar3);
                }
                arrayList5.clear();
            }
            int size4 = arrayList.size();
            int i5 = 0;
            while (i5 < size4) {
                ci ciVar4 = (ci) arrayList.get(i5);
                if (ciVar4.a(currentAnimationTimeMillis)) {
                    arrayList6.add(ciVar4);
                }
                if (arrayList.size() == size4) {
                    i5++;
                } else {
                    size4--;
                    arrayList6.remove(ciVar4);
                }
            }
            if (arrayList6.size() > 0) {
                for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                    ((ci) arrayList6.get(i6)).k();
                }
                arrayList6.clear();
            }
            if (!z) {
                return;
            }
            if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
                sendEmptyMessageDelayed(1, Math.max(0L, ci.A - (AnimationUtils.currentAnimationTimeMillis() - currentAnimationTimeMillis)));
            }
        }

        /* synthetic */ f(a aVar) {
            this();
        }
    }

    /* compiled from: ValueAnimator.java */
    /* renamed from: ci$g */
    /* loaded from: classes.dex */
    public interface g {
        void a(ci ciVar);
    }

    static {
        new xh();
        new vh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        ArrayList<uh.a> arrayList;
        u.get().remove(this);
        v.get().remove(this);
        w.get().remove(this);
        this.i = 0;
        if (this.j && (arrayList = this.a) != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                ((uh.a) arrayList2.get(i)).d(this);
            }
        }
        this.j = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        ArrayList<uh.a> arrayList;
        c();
        u.get().add(this);
        if (this.m > 0 && (arrayList = this.a) != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                ((uh.a) arrayList2.get(i)).c(this);
            }
        }
    }

    @Override // defpackage.uh
    public void cancel() {
        ArrayList<uh.a> arrayList;
        if (this.i != 0 || v.get().contains(this) || w.get().contains(this)) {
            if (this.j && (arrayList = this.a) != null) {
                Iterator it2 = ((ArrayList) arrayList.clone()).iterator();
                while (it2.hasNext()) {
                    ((uh.a) it2.next()).a(this);
                }
            }
            k();
        }
    }

    public void d(long j) {
        this.m = j;
    }

    public String toString() {
        String str = "ValueAnimator@" + Integer.toHexString(hashCode());
        if (this.r != null) {
            for (int i = 0; i < this.r.length; i++) {
                str = str + "\n    " + this.r[i].toString();
            }
        }
        return str;
    }

    public static ci b(float... fArr) {
        ci ciVar = new ci();
        ciVar.a(fArr);
        return ciVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(long j) {
        if (!this.g) {
            this.g = true;
            this.h = j;
            return false;
        }
        long j2 = j - this.h;
        long j3 = this.m;
        if (j2 <= j3) {
            return false;
        }
        this.b = j - (j2 - j3);
        this.i = 1;
        return true;
    }

    void c() {
        if (!this.k) {
            int length = this.r.length;
            for (int i = 0; i < length; i++) {
                this.r[i].b();
            }
            this.k = true;
        }
    }

    public void d() {
        a(false);
    }

    @Override // defpackage.uh
    public ci clone() {
        ci ciVar = (ci) super.clone();
        ArrayList<g> arrayList = this.f20q;
        if (arrayList != null) {
            ciVar.f20q = new ArrayList<>();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ciVar.f20q.add(arrayList.get(i));
            }
        }
        ciVar.c = -1L;
        ciVar.d = false;
        ciVar.e = 0;
        ciVar.k = false;
        ciVar.i = 0;
        ciVar.g = false;
        ai[] aiVarArr = this.r;
        if (aiVarArr != null) {
            int length = aiVarArr.length;
            ciVar.r = new ai[length];
            ciVar.s = new HashMap<>(length);
            for (int i2 = 0; i2 < length; i2++) {
                ai clone = aiVarArr[i2].clone();
                ciVar.r[i2] = clone;
                ciVar.s.put(clone.a(), clone);
            }
        }
        return ciVar;
    }

    public void a(float... fArr) {
        if (fArr != null && fArr.length != 0) {
            ai[] aiVarArr = this.r;
            if (aiVarArr == null || aiVarArr.length == 0) {
                a(ai.a("", fArr));
            } else {
                aiVarArr[0].a(fArr);
            }
            this.k = false;
        }
    }

    public void b(long j) {
        c();
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (this.i != 1) {
            this.c = j;
            this.i = 2;
        }
        this.b = currentAnimationTimeMillis - j;
        a(currentAnimationTimeMillis);
    }

    public ci c(long j) {
        if (j >= 0) {
            this.l = j;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + j);
    }

    public void a(ai... aiVarArr) {
        int length = aiVarArr.length;
        this.r = aiVarArr;
        this.s = new HashMap<>(length);
        for (ai aiVar : aiVarArr) {
            this.s.put(aiVar.a(), aiVar);
        }
        this.k = false;
    }

    public long b() {
        if (!this.k || this.i == 0) {
            return 0L;
        }
        return AnimationUtils.currentAnimationTimeMillis() - this.b;
    }

    public void a(g gVar) {
        if (this.f20q == null) {
            this.f20q = new ArrayList<>();
        }
        this.f20q.add(gVar);
    }

    public void a(Interpolator interpolator) {
        if (interpolator != null) {
            this.p = interpolator;
        } else {
            this.p = new LinearInterpolator();
        }
    }

    private void a(boolean z2) {
        if (Looper.myLooper() != null) {
            this.d = z2;
            this.e = 0;
            this.i = 0;
            this.g = false;
            v.get().add(this);
            if (this.m == 0) {
                b(b());
                this.i = 0;
                this.j = true;
                ArrayList<uh.a> arrayList = this.a;
                if (arrayList != null) {
                    ArrayList arrayList2 = (ArrayList) arrayList.clone();
                    int size = arrayList2.size();
                    for (int i = 0; i < size; i++) {
                        ((uh.a) arrayList2.get(i)).c(this);
                    }
                }
            }
            f fVar = t.get();
            if (fVar == null) {
                fVar = new f(null);
                t.set(fVar);
            }
            fVar.sendEmptyMessage(0);
            return;
        }
        throw new AndroidRuntimeException("Animators may only be run on Looper threads");
    }

    boolean a(long j) {
        if (this.i == 0) {
            this.i = 1;
            long j2 = this.c;
            if (j2 < 0) {
                this.b = j;
            } else {
                this.b = j - j2;
                this.c = -1L;
            }
        }
        int i = this.i;
        boolean z2 = false;
        if (i == 1 || i == 2) {
            long j3 = this.l;
            float f2 = j3 > 0 ? ((float) (j - this.b)) / ((float) j3) : 1.0f;
            if (f2 >= 1.0f) {
                int i2 = this.e;
                int i3 = this.n;
                if (i2 < i3 || i3 == -1) {
                    ArrayList<uh.a> arrayList = this.a;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            this.a.get(i4).b(this);
                        }
                    }
                    if (this.o == 2) {
                        this.d = !this.d;
                    }
                    this.e += (int) f2;
                    f2 %= 1.0f;
                    this.b += this.l;
                } else {
                    f2 = Math.min(f2, 1.0f);
                    z2 = true;
                }
            }
            if (this.d) {
                f2 = 1.0f - f2;
            }
            a(f2);
        }
        return z2;
    }

    public float a() {
        return this.f;
    }

    void a(float f2) {
        float interpolation = this.p.getInterpolation(f2);
        this.f = interpolation;
        int length = this.r.length;
        for (int i = 0; i < length; i++) {
            this.r[i].a(interpolation);
        }
        ArrayList<g> arrayList = this.f20q;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.f20q.get(i2).a(this);
            }
        }
    }
}
