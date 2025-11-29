package com.transitionseverywhere;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.qcloud.core.util.IOUtils;
import com.transitionseverywhere.Transition;
import e.v.e;
import e.v.f;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class TransitionSet extends Transition {
    public int K;
    public ArrayList<Transition> I = new ArrayList<>();
    public boolean J = true;
    public boolean L = false;

    /* loaded from: classes2.dex */
    public class a extends Transition.e {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Transition f7443b;

        public a(TransitionSet transitionSet, Transition transition) {
            this.f7443b = transition;
        }

        @Override // com.transitionseverywhere.Transition.d
        public void a(Transition transition) {
            this.f7443b.h();
            transition.b(this);
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends Transition.e {

        /* renamed from: b  reason: collision with root package name */
        public TransitionSet f7444b;

        public b(TransitionSet transitionSet) {
            this.f7444b = transitionSet;
        }

        @Override // com.transitionseverywhere.Transition.d
        public void a(Transition transition) {
            TransitionSet transitionSet = this.f7444b;
            transitionSet.K--;
            if (transitionSet.K == 0) {
                transitionSet.L = false;
                transitionSet.a();
            }
            transition.b(this);
        }

        @Override // com.transitionseverywhere.Transition.e, com.transitionseverywhere.Transition.d
        public void c(Transition transition) {
            TransitionSet transitionSet = this.f7444b;
            if (!transitionSet.L) {
                transitionSet.i();
                this.f7444b.L = true;
            }
        }
    }

    public final void c(Transition transition) {
        this.I.add(transition);
        transition.s = this;
    }

    @Override // com.transitionseverywhere.Transition
    public void h() {
        if (this.I.isEmpty()) {
            i();
            a();
            return;
        }
        k();
        int size = this.I.size();
        if (!this.J) {
            for (int i2 = 1; i2 < size; i2++) {
                this.I.get(i2 - 1).a(new a(this, this.I.get(i2)));
            }
            Transition transition = this.I.get(0);
            if (transition != null) {
                transition.h();
                return;
            }
            return;
        }
        for (int i3 = 0; i3 < size; i3++) {
            this.I.get(i3).h();
        }
    }

    public final void k() {
        b bVar = new b(this);
        Iterator<Transition> it = this.I.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.K = this.I.size();
    }

    public TransitionSet b(Transition transition) {
        if (transition != null) {
            c(transition);
            long j = this.f7429d;
            if (j >= 0) {
                transition.a(j);
            }
            TimeInterpolator timeInterpolator = this.f7430e;
            if (timeInterpolator != null) {
                transition.a(timeInterpolator);
            }
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    public void c(e eVar) {
        if (a(eVar.f14165a)) {
            Iterator<Transition> it = this.I.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.a(eVar.f14165a)) {
                    next.c(eVar);
                    eVar.f14167c.add(next);
                }
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.I = new ArrayList<>();
        int size = this.I.size();
        for (int i2 = 0; i2 < size; i2++) {
            transitionSet.c(this.I.get(i2).clone());
        }
        return transitionSet;
    }

    public TransitionSet a(int i2) {
        if (i2 == 0) {
            this.J = true;
        } else if (i2 == 1) {
            this.J = false;
        } else {
            throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i2);
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet a(long j) {
        ArrayList<Transition> arrayList;
        super.a(j);
        if (this.f7429d >= 0 && (arrayList = this.I) != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.I.get(i2).a(j);
            }
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet b(long j) {
        super.b(j);
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    public void c(View view) {
        super.c(view);
        int size = this.I.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.I.get(i2).c(view);
        }
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet b(Transition.d dVar) {
        super.b(dVar);
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    public void b(e eVar) {
        super.b(eVar);
        int size = this.I.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.I.get(i2).b(eVar);
        }
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet a(TimeInterpolator timeInterpolator) {
        ArrayList<Transition> arrayList;
        super.a(timeInterpolator);
        if (!(this.f7430e == null || (arrayList = this.I) == null)) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.I.get(i2).a(this.f7430e);
            }
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    public void b(View view) {
        super.b(view);
        int size = this.I.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.I.get(i2).b(view);
        }
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet a(Transition.d dVar) {
        super.a(dVar);
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    public void a(ViewGroup viewGroup, f fVar, f fVar2, ArrayList<e> arrayList, ArrayList<e> arrayList2) {
        long f2 = f();
        int size = this.I.size();
        for (int i2 = 0; i2 < size; i2++) {
            Transition transition = this.I.get(i2);
            if (f2 > 0 && (this.J || i2 == 0)) {
                long f3 = transition.f();
                if (f3 > 0) {
                    transition.b(f3 + f2);
                } else {
                    transition.b(f2);
                }
            }
            transition.a(viewGroup, fVar, fVar2, arrayList, arrayList2);
        }
    }

    @Override // com.transitionseverywhere.Transition
    public void a(e eVar) {
        if (a(eVar.f14165a)) {
            Iterator<Transition> it = this.I.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.a(eVar.f14165a)) {
                    next.a(eVar);
                    eVar.f14167c.add(next);
                }
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    public String a(String str) {
        String a2 = super.a(str);
        for (int i2 = 0; i2 < this.I.size(); i2++) {
            StringBuilder sb = new StringBuilder();
            sb.append(a2);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            sb.append(this.I.get(i2).a(str + "  "));
            a2 = sb.toString();
        }
        return a2;
    }
}
