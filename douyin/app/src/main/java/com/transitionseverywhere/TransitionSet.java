package com.transitionseverywhere;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class TransitionSet extends Transition {
    public static final int o1 = 0;
    public static final int p1 = 1;
    int m1;
    ArrayList<Transition> k1 = new ArrayList<>();
    private boolean l1 = true;
    boolean n1 = false;

    /* loaded from: classes2.dex */
    class a extends Transition.g {
        final /* synthetic */ Transition o0;

        a(Transition transition) {
            this.o0 = transition;
        }

        @Override // com.transitionseverywhere.Transition.g, com.transitionseverywhere.Transition.f
        public void b(Transition transition) {
            this.o0.y();
            transition.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class b extends Transition.g {
        TransitionSet o0;

        b(TransitionSet transitionSet) {
            this.o0 = transitionSet;
        }

        @Override // com.transitionseverywhere.Transition.g, com.transitionseverywhere.Transition.f
        public void b(Transition transition) {
            TransitionSet transitionSet = this.o0;
            transitionSet.m1--;
            if (transitionSet.m1 == 0) {
                transitionSet.n1 = false;
                transitionSet.d();
            }
            transition.b(this);
        }

        @Override // com.transitionseverywhere.Transition.g, com.transitionseverywhere.Transition.f
        public void d(Transition transition) {
            TransitionSet transitionSet = this.o0;
            if (!transitionSet.n1) {
                transitionSet.z();
                this.o0.n1 = true;
            }
        }
    }

    public TransitionSet() {
    }

    private void C() {
        b bVar = new b(this);
        Iterator<Transition> it = this.k1.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.m1 = this.k1.size();
    }

    public int A() {
        return !this.l1 ? 1 : 0;
    }

    public int B() {
        return this.k1.size();
    }

    public Transition c(int i) {
        if (i < 0 || i >= this.k1.size()) {
            return null;
        }
        return this.k1.get(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.transitionseverywhere.Transition
    public void cancel() {
        super.cancel();
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).cancel();
        }
    }

    @Override // com.transitionseverywhere.Transition
    public void e(View view) {
        super.e(view);
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).e(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.transitionseverywhere.Transition
    public void y() {
        if (this.k1.isEmpty()) {
            z();
            d();
            return;
        }
        C();
        int size = this.k1.size();
        if (!this.l1) {
            for (int i = 1; i < size; i++) {
                this.k1.get(i - 1).a(new a(this.k1.get(i)));
            }
            Transition transition = this.k1.get(0);
            if (transition != null) {
                transition.y();
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < size; i2++) {
            this.k1.get(i2).y();
        }
    }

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

    @Override // com.transitionseverywhere.Transition
    public void c(int i, boolean z) {
        int size = this.k1.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.k1.get(i2).c(i, z);
        }
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.k1 = new ArrayList<>();
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            transitionSet.d(this.k1.get(i).clone());
        }
        return transitionSet;
    }

    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.TransitionSet);
        d(obtainStyledAttributes.getInt(R.styleable.TransitionSet_transitionOrdering, 0));
        obtainStyledAttributes.recycle();
    }

    private void d(Transition transition) {
        this.k1.add(transition);
        transition.F0 = this;
    }

    public TransitionSet c(Transition transition) {
        this.k1.remove(transition);
        transition.F0 = null;
        return this;
    }

    public TransitionSet b(Transition transition) {
        if (transition != null) {
            d(transition);
            long j = this.q0;
            if (j >= 0) {
                transition.a(j);
            }
            TimeInterpolator timeInterpolator = this.r0;
            if (timeInterpolator != null) {
                transition.a(timeInterpolator);
            }
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    public void c(n nVar) {
        if (b(nVar.f9679a)) {
            Iterator<Transition> it = this.k1.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.b(nVar.f9679a)) {
                    next.c(nVar);
                    nVar.f9681c.add(next);
                }
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet d(View view) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).d(view);
        }
        return (TransitionSet) super.d(view);
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet a(long j) {
        ArrayList<Transition> arrayList;
        super.a(j);
        if (this.q0 >= 0 && (arrayList = this.k1) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.k1.get(i).a(j);
            }
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet b(long j) {
        return (TransitionSet) super.b(j);
    }

    @Override // com.transitionseverywhere.Transition
    public void c(View view) {
        super.c(view);
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).c(view);
        }
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet b(int i) {
        for (int i2 = 0; i2 < this.k1.size(); i2++) {
            this.k1.get(i2).b(i);
        }
        return (TransitionSet) super.b(i);
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet a(TimeInterpolator timeInterpolator) {
        ArrayList<Transition> arrayList;
        super.a(timeInterpolator);
        if (!(this.r0 == null || (arrayList = this.k1) == null)) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.k1.get(i).a(this.r0);
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.transitionseverywhere.Transition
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

    @Override // com.transitionseverywhere.Transition
    public TransitionSet b(Class cls) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).b(cls);
        }
        return (TransitionSet) super.b(cls);
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet a(View view) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).a(view);
        }
        return (TransitionSet) super.a(view);
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet b(String str) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).b(str);
        }
        return (TransitionSet) super.b(str);
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet a(int i) {
        for (int i2 = 0; i2 < this.k1.size(); i2++) {
            this.k1.get(i2).a(i);
        }
        return (TransitionSet) super.a(i);
    }

    @Override // com.transitionseverywhere.Transition
    public Transition b(View view, boolean z) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).b(view, z);
        }
        return super.b(view, z);
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet a(String str) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).a(str);
        }
        return (TransitionSet) super.a(str);
    }

    @Override // com.transitionseverywhere.Transition
    public Transition b(int i, boolean z) {
        for (int i2 = 0; i2 < this.k1.size(); i2++) {
            this.k1.get(i2).b(i, z);
        }
        return super.b(i, z);
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet a(Class cls) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).a(cls);
        }
        return (TransitionSet) super.a(cls);
    }

    @Override // com.transitionseverywhere.Transition
    public Transition b(Class cls, boolean z) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).b(cls, z);
        }
        return super.b(cls, z);
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet a(Transition.f fVar) {
        return (TransitionSet) super.a(fVar);
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet b(Transition.f fVar) {
        return (TransitionSet) super.b(fVar);
    }

    @Override // com.transitionseverywhere.Transition
    public Transition a(String str, boolean z) {
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).a(str, z);
        }
        return super.a(str, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.transitionseverywhere.Transition
    public void b(n nVar) {
        super.b(nVar);
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).b(nVar);
        }
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet a(PathMotion pathMotion) {
        super.a(pathMotion);
        for (int i = 0; i < this.k1.size(); i++) {
            this.k1.get(i).a(pathMotion);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.transitionseverywhere.Transition
    public TransitionSet b(ViewGroup viewGroup) {
        super.b(viewGroup);
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).b(viewGroup);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.transitionseverywhere.Transition
    public void a(ViewGroup viewGroup, o oVar, o oVar2, ArrayList<n> arrayList, ArrayList<n> arrayList2) {
        long m = m();
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            Transition transition = this.k1.get(i);
            if (m > 0 && (this.l1 || i == 0)) {
                long m2 = transition.m();
                if (m2 > 0) {
                    transition.b(m2 + m);
                } else {
                    transition.b(m);
                }
            }
            transition.a(viewGroup, oVar, oVar2, arrayList, arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.transitionseverywhere.Transition
    public void b(boolean z) {
        super.b(z);
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).b(z);
        }
    }

    @Override // com.transitionseverywhere.Transition
    public void a(n nVar) {
        if (b(nVar.f9679a)) {
            Iterator<Transition> it = this.k1.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.b(nVar.f9679a)) {
                    next.a(nVar);
                    nVar.f9681c.add(next);
                }
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet a(l lVar) {
        super.a(lVar);
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).a(lVar);
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet a(Transition.e eVar) {
        super.a(eVar);
        int size = this.k1.size();
        for (int i = 0; i < size; i++) {
            this.k1.get(i).a(eVar);
        }
        return this;
    }
}
