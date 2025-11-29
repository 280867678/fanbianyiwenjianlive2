package a.p.t;

import a.l.a.j;
import a.l.a.k;
import a.p.i;
import a.p.p;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Iterator;

@p.b("fragment")
/* loaded from: classes.dex */
public class a extends p<C0026a> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1232a;

    /* renamed from: b  reason: collision with root package name */
    public final j f1233b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1234c;

    /* renamed from: d  reason: collision with root package name */
    public ArrayDeque<Integer> f1235d = new ArrayDeque<>();

    /* renamed from: a.p.t.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0026a extends i {
        public String i;

        public C0026a(p<? extends C0026a> pVar) {
            super(pVar);
        }

        @Override // a.p.i
        public void d(Context context, AttributeSet attributeSet) {
            super.d(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, c.f1237b);
            String string = obtainAttributes.getString(0);
            if (string != null) {
                this.i = string;
            }
            obtainAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements p.a {
    }

    public a(Context context, j jVar, int i) {
        this.f1232a = context;
        this.f1233b = jVar;
        this.f1234c = i;
    }

    @Override // a.p.p
    public C0026a a() {
        return new C0026a(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b3  */
    @Override // a.p.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a.p.i b(a.p.t.a.C0026a r9, android.os.Bundle r10, a.p.n r11, a.p.p.a r12) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.p.t.a.b(a.p.i, android.os.Bundle, a.p.n, a.p.p$a):a.p.i");
    }

    @Override // a.p.p
    public void c(Bundle bundle) {
        int[] intArray = bundle.getIntArray("androidx-nav-fragment:navigator:backStackIds");
        if (intArray != null) {
            this.f1235d.clear();
            for (int i : intArray) {
                this.f1235d.add(Integer.valueOf(i));
            }
        }
    }

    @Override // a.p.p
    public Bundle d() {
        Bundle bundle = new Bundle();
        int[] iArr = new int[this.f1235d.size()];
        Iterator<Integer> it = this.f1235d.iterator();
        int i = 0;
        while (it.hasNext()) {
            i++;
            iArr[i] = it.next().intValue();
        }
        bundle.putIntArray("androidx-nav-fragment:navigator:backStackIds", iArr);
        return bundle;
    }

    @Override // a.p.p
    public boolean e() {
        if (this.f1235d.isEmpty()) {
            return false;
        }
        if (this.f1233b.c()) {
            Log.i("FragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return false;
        }
        k kVar = (k) this.f1233b;
        kVar.Q(new k.i(f(this.f1235d.size(), this.f1235d.peekLast().intValue()), -1, 1), false);
        this.f1235d.removeLast();
        return true;
    }

    public final String f(int i, int i2) {
        return i + "-" + i2;
    }
}
