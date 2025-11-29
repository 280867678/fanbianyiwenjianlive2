package androidx.transition;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.g;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class TransitionSet extends Transition {
    private static final int p1 = 1;
    private static final int q1 = 2;
    private static final int r1 = 4;
    private static final int s1 = 8;
    public static final int t1 = 0;
    public static final int u1 = 1;
    int m1;
    private ArrayList<Transition> k1 = new ArrayList<>();
    private boolean l1 = true;
    boolean n1 = false;
    private int o1 = 0;

    /* loaded from: classes.dex */
    class a extends s {
        final /* synthetic */ Transition o0;

        a(Transition transition) {
            this.o0 = transition;
        }

        @Override // androidx.transition.s, androidx.transition.Transition.g
        public void c(@NonNull Transition transition) {
            this.o0.q();
            transition.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b extends s {
        TransitionSet o0;

        b(TransitionSet transitionSet) {
            this.o0 = transitionSet;
        }

        @Override // androidx.transition.s, androidx.transition.Transition.g
        public void a(@NonNull Transition transition) {
            TransitionSet transitionSet = this.o0;
            if (!transitionSet.n1) {
                transitionSet.r();
                this.o0.n1 = true;
            }
        }

        @Override // androidx.transition.s, androidx.transition.Transition.g
        public void c(@NonNull Transition transition) {
            TransitionSet transitionSet = this.o0;
            transitionSet.m1--;
            if (transitionSet.m1 == 0) {
                transitionSet.n1 = false;
                transitionSet.c();
            }
            transition.b(this);
        }
    }

    public TransitionSet() {
    }

    private void z() {
        b bVar = new b(this);
        Iterator<Transition> it = this.k1.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.m1 = this.k1.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void cancel() {
        super.cancel();
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).cancel();
        }
    }

    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void e(View view) {
        super.e(view);
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).e(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void q() {
        if (this.k1.isEmpty()) {
            r();
            c();
            return;
        }
        z();
        if (!this.l1) {
            for (int i = 1; i < this.k1.size(); i++) {
                this.k1.get(i - 1).a(new a(this.k1.get(i)));
            }
            Transition transition = this.k1.get(0);
            if (transition != null) {
                transition.q();
                return;
            }
            return;
        }
        Iterator<Transition> it = this.k1.iterator();
        while (it.hasNext()) {
            it.next().q();
        }
    }

    public int s() {
        return !this.l1 ? 1 : 0;
    }

    public int y() {
        return this.k1.size();
    }

    public Transition c(int i) {
        if (i < 0 || i >= this.k1.size()) {
            return null;
        }
        return this.k1.get(i);
    }

    @Override // androidx.transition.Transition
    public Transition clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.k1 = new ArrayList<>();
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            transitionSet.a(this.k1.get(i).clone());
        }
        return transitionSet;
    }

    @NonNull
    public TransitionSet d(int i) {
        if (i == 0) {
            this.l1 = true;
        } else if (i == 1) {
            this.l1 = false;
        } else {
            throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
        }
        return this;
    }

    @Override // androidx.transition.Transition
    public void c(@NonNull w wVar) {
        if (b(wVar.f2070b)) {
            Iterator<Transition> it = this.k1.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.b(wVar.f2070b)) {
                    next.c(wVar);
                    wVar.f2071c.add(next);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    @NonNull
    public TransitionSet d(@NonNull View view) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).d(view);
        }
        return (TransitionSet) super.d(view);
    }

    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.i);
        d(g.b(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.transition.Transition
    @NonNull
    public TransitionSet b(long j) {
        return (TransitionSet) super.b(j);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public TransitionSet b(@IdRes int i) {
        for (int i2 = 0; i2 < this.k1.size(); i2++) {
            this.k1.get(i2).b(i);
        }
        return (TransitionSet) super.b(i);
    }

    @NonNull
    public TransitionSet a(@NonNull Transition transition) {
        this.k1.add(transition);
        transition.F0 = this;
        long j = this.q0;
        if (j >= 0) {
            transition.a(j);
        }
        if ((this.o1 & 1) != 0) {
            transition.a(g());
        }
        if ((this.o1 & 2) != 0) {
            transition.a(j());
        }
        if ((this.o1 & 4) != 0) {
            transition.a(i());
        }
        if ((this.o1 & 8) != 0) {
            transition.a(f());
        }
        return this;
    }

    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void c(View view) {
        super.c(view);
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).c(view);
        }
    }

    @Override // androidx.transition.Transition
    @NonNull
    public TransitionSet b(@NonNull Class cls) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).b(cls);
        }
        return (TransitionSet) super.b(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    public TransitionSet c(ViewGroup viewGroup) {
        super.c(viewGroup);
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).c(viewGroup);
        }
        return this;
    }

    @Override // androidx.transition.Transition
    @NonNull
    public TransitionSet b(@NonNull String str) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).b(str);
        }
        return (TransitionSet) super.b(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    public String c(String str) {
        String c2 = super.c(str);
        for (int i = 0; i < this.k1.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(c2);
            sb.append("\n");
            sb.append(this.k1.get(i).c(str + "  "));
            c2 = sb.toString();
        }
        return c2;
    }

    @Override // androidx.transition.Transition
    @NonNull
    public Transition b(@NonNull View view, boolean z) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).b(view, z);
        }
        return super.b(view, z);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public Transition b(int i, boolean z) {
        for (int i2 = 0; i2 < this.k1.size(); i2++) {
            this.k1.get(i2).b(i, z);
        }
        return super.b(i, z);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public TransitionSet a(long j) {
        super.a(j);
        if (this.q0 >= 0) {
            int size = this.k1.size();
            for (int i = 0; i < size; i++) {
                this.k1.get(i).a(j);
            }
        }
        return this;
    }

    @Override // androidx.transition.Transition
    @NonNull
    public Transition b(@NonNull Class cls, boolean z) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).b(cls, z);
        }
        return super.b(cls, z);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public TransitionSet a(@Nullable TimeInterpolator timeInterpolator) {
        this.o1 |= 1;
        ArrayList<Transition> arrayList = this.k1;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.k1.get(i).a(timeInterpolator);
            }
        }
        return (TransitionSet) super.a(timeInterpolator);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public TransitionSet b(@NonNull Transition.g gVar) {
        return (TransitionSet) super.b(gVar);
    }

    @NonNull
    public TransitionSet b(@NonNull Transition transition) {
        this.k1.remove(transition);
        transition.F0 = null;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    public void b(w wVar) {
        super.b(wVar);
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).b(wVar);
        }
    }

    @Override // androidx.transition.Transition
    @NonNull
    public TransitionSet a(@NonNull View view) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).a(view);
        }
        return (TransitionSet) super.a(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    public void b(boolean z) {
        super.b(z);
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).b(z);
        }
    }

    @Override // androidx.transition.Transition
    @NonNull
    public TransitionSet a(@IdRes int i) {
        for (int i2 = 0; i2 < this.k1.size(); i2++) {
            this.k1.get(i2).a(i);
        }
        return (TransitionSet) super.a(i);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public TransitionSet a(@NonNull String str) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).a(str);
        }
        return (TransitionSet) super.a(str);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public TransitionSet a(@NonNull Class cls) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).a(cls);
        }
        return (TransitionSet) super.a(cls);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public TransitionSet a(@NonNull Transition.g gVar) {
        return (TransitionSet) super.a(gVar);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public Transition a(@NonNull String str, boolean z) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).a(str, z);
        }
        return super.a(str, z);
    }

    @Override // androidx.transition.Transition
    public void a(PathMotion pathMotion) {
        super.a(pathMotion);
        this.o1 |= 4;
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).a(pathMotion);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void a(ViewGroup viewGroup, x xVar, x xVar2, ArrayList<w> arrayList, ArrayList<w> arrayList2) {
        long k = k();
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            Transition transition = this.k1.get(i);
            if (k > 0 && (this.l1 || i == 0)) {
                long k2 = transition.k();
                if (k2 > 0) {
                    transition.b(k2 + k);
                } else {
                    transition.b(k);
                }
            }
            transition.a(viewGroup, xVar, xVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.Transition
    public void a(@NonNull w wVar) {
        if (b(wVar.f2070b)) {
            Iterator<Transition> it = this.k1.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.b(wVar.f2070b)) {
                    next.a(wVar);
                    wVar.f2071c.add(next);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void a(ViewGroup viewGroup) {
        super.a(viewGroup);
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).a(viewGroup);
        }
    }

    @Override // androidx.transition.Transition
    public void a(u uVar) {
        super.a(uVar);
        this.o1 |= 2;
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).a(uVar);
        }
    }

    @Override // androidx.transition.Transition
    public void a(Transition.f fVar) {
        super.a(fVar);
        this.o1 |= 8;
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).a(fVar);
        }
    }
}
