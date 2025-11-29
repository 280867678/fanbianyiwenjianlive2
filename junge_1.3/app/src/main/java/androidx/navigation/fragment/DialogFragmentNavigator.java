package androidx.navigation.fragment;

import a.l.a.j;
import a.l.a.k;
import a.n.e;
import a.n.h;
import a.p.b;
import a.p.i;
import a.p.n;
import a.p.p;
import a.p.t.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import androidx.fragment.app.Fragment;

@p.b("dialog")
/* loaded from: classes.dex */
public final class DialogFragmentNavigator extends p<a> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1786a;

    /* renamed from: b  reason: collision with root package name */
    public final j f1787b;

    /* renamed from: c  reason: collision with root package name */
    public int f1788c = 0;

    /* renamed from: d  reason: collision with root package name */
    public e f1789d = new e(this) { // from class: androidx.navigation.fragment.DialogFragmentNavigator.1
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x006a A[SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r2v7, types: [a.p.f] */
        @Override // a.n.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void d(a.n.g r5, a.n.d.a r6) {
            /*
                r4 = this;
                a.n.d$a r0 = a.n.d.a.ON_STOP
                if (r6 != r0) goto L_0x00d0
                a.l.a.c r5 = (a.l.a.c) r5
                android.app.Dialog r6 = r5.c0
                if (r6 == 0) goto L_0x00b4
                boolean r6 = r6.isShowing()
                if (r6 != 0) goto L_0x00d0
                int r6 = a.p.t.b.Z
                r6 = r5
            L_0x0013:
                if (r6 == 0) goto L_0x0044
                boolean r0 = r6 instanceof a.p.t.b
                java.lang.String r1 = "NavController is not available before onCreate()"
                if (r0 == 0) goto L_0x0028
                a.p.t.b r6 = (a.p.t.b) r6
                a.p.l r5 = r6.V
                if (r5 == 0) goto L_0x0022
                goto L_0x007c
            L_0x0022:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                r5.<init>(r1)
                throw r5
            L_0x0028:
                a.l.a.j r0 = r6.R()
                a.l.a.k r0 = (a.l.a.k) r0
                androidx.fragment.app.Fragment r0 = r0.t
                boolean r2 = r0 instanceof a.p.t.b
                if (r2 == 0) goto L_0x0041
                a.p.t.b r0 = (a.p.t.b) r0
                a.p.l r5 = r0.V
                if (r5 == 0) goto L_0x003b
                goto L_0x007c
            L_0x003b:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                r5.<init>(r1)
                throw r5
            L_0x0041:
                androidx.fragment.app.Fragment r6 = r6.v
                goto L_0x0013
            L_0x0044:
                android.view.View r6 = r5.F
                java.lang.String r0 = " does not have a NavController set"
                if (r6 == 0) goto L_0x009a
                r5 = r6
            L_0x004b:
                r1 = 0
                if (r5 == 0) goto L_0x0079
                r2 = 2131296467(0x7f0900d3, float:1.8210852E38)
                java.lang.Object r2 = r5.getTag(r2)
                boolean r3 = r2 instanceof java.lang.ref.WeakReference
                if (r3 == 0) goto L_0x0060
                java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
                java.lang.Object r2 = r2.get()
                goto L_0x0064
            L_0x0060:
                boolean r3 = r2 instanceof a.p.f
                if (r3 == 0) goto L_0x0067
            L_0x0064:
                a.p.f r2 = (a.p.f) r2
                goto L_0x0068
            L_0x0067:
                r2 = r1
            L_0x0068:
                if (r2 == 0) goto L_0x006c
                r5 = r2
                goto L_0x007a
            L_0x006c:
                android.view.ViewParent r5 = r5.getParent()
                boolean r2 = r5 instanceof android.view.View
                if (r2 == 0) goto L_0x0077
                android.view.View r5 = (android.view.View) r5
                goto L_0x004b
            L_0x0077:
                r5 = r1
                goto L_0x004b
            L_0x0079:
                r5 = r1
            L_0x007a:
                if (r5 == 0) goto L_0x0080
            L_0x007c:
                r5.d()
                goto L_0x00d0
            L_0x0080:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "View "
                r1.append(r2)
                r1.append(r6)
                r1.append(r0)
                java.lang.String r6 = r1.toString()
                r5.<init>(r6)
                throw r5
            L_0x009a:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "Fragment "
                r1.append(r2)
                r1.append(r5)
                r1.append(r0)
                java.lang.String r5 = r1.toString()
                r6.<init>(r5)
                throw r6
            L_0x00b4:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "DialogFragment "
                r0.append(r1)
                r0.append(r5)
                java.lang.String r5 = " does not have a Dialog."
                r0.append(r5)
                java.lang.String r5 = r0.toString()
                r6.<init>(r5)
                throw r6
            L_0x00d0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.fragment.DialogFragmentNavigator.AnonymousClass1.d(a.n.g, a.n.d$a):void");
        }
    };

    /* loaded from: classes.dex */
    public static class a extends i implements b {
        public String i;

        public a(p<? extends a> pVar) {
            super(pVar);
        }

        @Override // a.p.i
        public void d(Context context, AttributeSet attributeSet) {
            super.d(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, c.f1236a);
            String string = obtainAttributes.getString(0);
            if (string != null) {
                this.i = string;
            }
            obtainAttributes.recycle();
        }
    }

    public DialogFragmentNavigator(Context context, j jVar) {
        this.f1786a = context;
        this.f1787b = jVar;
    }

    @Override // a.p.p
    public a a() {
        return new a(this);
    }

    @Override // a.p.p
    public i b(a aVar, Bundle bundle, n nVar, p.a aVar2) {
        a aVar3 = aVar;
        if (this.f1787b.c()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return null;
        }
        String str = aVar3.i;
        if (str != null) {
            if (str.charAt(0) == '.') {
                str = this.f1786a.getPackageName() + str;
            }
            Fragment a2 = this.f1787b.b().a(this.f1786a.getClassLoader(), str);
            if (!a.l.a.c.class.isAssignableFrom(a2.getClass())) {
                StringBuilder i = b.a.a.a.a.i("Dialog destination ");
                String str2 = aVar3.i;
                if (str2 != null) {
                    throw new IllegalArgumentException(b.a.a.a.a.g(i, str2, " is not an instance of DialogFragment"));
                }
                throw new IllegalStateException("DialogFragment class was not set");
            }
            a.l.a.c cVar = (a.l.a.c) a2;
            cVar.V(bundle);
            cVar.Q.a(this.f1789d);
            j jVar = this.f1787b;
            StringBuilder i2 = b.a.a.a.a.i("androidx-nav-fragment:navigator:dialog:");
            int i3 = this.f1788c;
            this.f1788c = i3 + 1;
            i2.append(i3);
            String sb = i2.toString();
            cVar.e0 = false;
            cVar.f0 = true;
            k kVar = (k) jVar;
            kVar.getClass();
            a.l.a.a aVar4 = new a.l.a.a(kVar);
            aVar4.d(0, cVar, sb, 1);
            aVar4.c();
            return aVar3;
        }
        throw new IllegalStateException("DialogFragment class was not set");
    }

    @Override // a.p.p
    public void c(Bundle bundle) {
        this.f1788c = bundle.getInt("androidx-nav-dialogfragment:navigator:count", 0);
        for (int i = 0; i < this.f1788c; i++) {
            j jVar = this.f1787b;
            a.l.a.c cVar = (a.l.a.c) jVar.a("androidx-nav-fragment:navigator:dialog:" + i);
            if (cVar != null) {
                cVar.Q.a(this.f1789d);
            } else {
                throw new IllegalStateException("DialogFragment " + i + " doesn't exist in the FragmentManager");
            }
        }
    }

    @Override // a.p.p
    public Bundle d() {
        if (this.f1788c == 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("androidx-nav-dialogfragment:navigator:count", this.f1788c);
        return bundle;
    }

    @Override // a.p.p
    public boolean e() {
        if (this.f1788c == 0) {
            return false;
        }
        if (this.f1787b.c()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return false;
        }
        j jVar = this.f1787b;
        StringBuilder i = b.a.a.a.a.i("androidx-nav-fragment:navigator:dialog:");
        int i2 = this.f1788c - 1;
        this.f1788c = i2;
        i.append(i2);
        Fragment a2 = jVar.a(i.toString());
        if (a2 != null) {
            h hVar = a2.Q;
            hVar.f1152a.d(this.f1789d);
            ((a.l.a.c) a2).c0(false, false);
        }
        return true;
    }
}
