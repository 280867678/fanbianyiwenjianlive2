package com.transitionseverywhere;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.qcloud.core.util.IOUtils;
import com.transitionseverywhere.Transition;
import java.util.ArrayList;
import java.util.Iterator;
import p067e.p471v.TransitionValues;
import p067e.p471v.TransitionValuesMaps;

/* loaded from: classes2.dex */
public class TransitionSet extends Transition {

    /* renamed from: K */
    public int f11624K;

    /* renamed from: I */
    public ArrayList<Transition> f11622I = new ArrayList<>();

    /* renamed from: J */
    public boolean f11623J = true;

    /* renamed from: L */
    public boolean f11625L = false;

    /* renamed from: com.transitionseverywhere.TransitionSet$a */
    /* loaded from: classes2.dex */
    public class C3864a extends Transition.C3863e {

        /* renamed from: b */
        public final /* synthetic */ Transition f11626b;

        public C3864a(TransitionSet transitionSet, Transition transition) {
            this.f11626b = transition;
        }

        @Override // com.transitionseverywhere.Transition.AbstractC3862d
        /* renamed from: a */
        public void mo916a(Transition transition) {
            this.f11626b.mo11121h();
            transition.mo11126b(this);
        }
    }

    /* renamed from: com.transitionseverywhere.TransitionSet$b */
    /* loaded from: classes2.dex */
    public static class C3865b extends Transition.C3863e {

        /* renamed from: b */
        public TransitionSet f11627b;

        public C3865b(TransitionSet transitionSet) {
            this.f11627b = transitionSet;
        }

        @Override // com.transitionseverywhere.Transition.AbstractC3862d
        /* renamed from: a */
        public void mo916a(Transition transition) {
            TransitionSet transitionSet = this.f11627b;
            transitionSet.f11624K--;
            if (transitionSet.f11624K == 0) {
                transitionSet.f11625L = false;
                transitionSet.m11160a();
            }
            transition.mo11126b(this);
        }

        @Override // com.transitionseverywhere.Transition.C3863e, com.transitionseverywhere.Transition.AbstractC3862d
        /* renamed from: c */
        public void mo11104c(Transition transition) {
            TransitionSet transitionSet = this.f11627b;
            if (!transitionSet.f11625L) {
                transitionSet.m11136i();
                this.f11627b.f11625L = true;
            }
        }
    }

    /* renamed from: c */
    public final void m11122c(Transition transition) {
        this.f11622I.add(transition);
        transition.f11606s = this;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: h */
    public void mo11121h() {
        if (this.f11622I.isEmpty()) {
            m11136i();
            m11160a();
            return;
        }
        m11120k();
        int size = this.f11622I.size();
        if (!this.f11623J) {
            for (int i = 1; i < size; i++) {
                this.f11622I.get(i - 1).mo11130a(new C3864a(this, this.f11622I.get(i)));
            }
            Transition transition = this.f11622I.get(0);
            if (transition != null) {
                transition.mo11121h();
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < size; i2++) {
            this.f11622I.get(i2).mo11121h();
        }
    }

    /* renamed from: k */
    public final void m11120k() {
        C3865b bVar = new C3865b(this);
        Iterator<Transition> it = this.f11622I.iterator();
        while (it.hasNext()) {
            it.next().mo11130a(bVar);
        }
        this.f11624K = this.f11622I.size();
    }

    /* renamed from: b */
    public TransitionSet m11125b(Transition transition) {
        if (transition != null) {
            m11122c(transition);
            long j = this.f11591d;
            if (j >= 0) {
                transition.mo11133a(j);
            }
            TimeInterpolator timeInterpolator = this.f11592e;
            if (timeInterpolator != null) {
                transition.mo11132a(timeInterpolator);
            }
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: c */
    public void mo11109c(TransitionValues eVar) {
        if (m11153a(eVar.f20428a)) {
            Iterator<Transition> it = this.f11622I.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.m11153a(eVar.f20428a)) {
                    next.mo11109c(eVar);
                    eVar.f20430c.add(next);
                }
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    public TransitionSet clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.f11622I = new ArrayList<>();
        int size = this.f11622I.size();
        for (int i = 0; i < size; i++) {
            transitionSet.m11122c(this.f11622I.get(i).clone());
        }
        return transitionSet;
    }

    /* renamed from: a */
    public TransitionSet m11134a(int i) {
        if (i == 0) {
            this.f11623J = true;
        } else if (i == 1) {
            this.f11623J = false;
        } else {
            throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public TransitionSet mo11133a(long j) {
        ArrayList<Transition> arrayList;
        super.mo11133a(j);
        if (this.f11591d >= 0 && (arrayList = this.f11622I) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f11622I.get(i).mo11133a(j);
            }
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public TransitionSet mo11128b(long j) {
        super.mo11128b(j);
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: c */
    public void mo11123c(View view) {
        super.mo11123c(view);
        int size = this.f11622I.size();
        for (int i = 0; i < size; i++) {
            this.f11622I.get(i).mo11123c(view);
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public TransitionSet mo11126b(Transition.AbstractC3862d dVar) {
        super.mo11126b(dVar);
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo11124b(TransitionValues eVar) {
        super.mo11124b(eVar);
        int size = this.f11622I.size();
        for (int i = 0; i < size; i++) {
            this.f11622I.get(i).mo11124b(eVar);
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public TransitionSet mo11132a(TimeInterpolator timeInterpolator) {
        ArrayList<Transition> arrayList;
        super.mo11132a(timeInterpolator);
        if (!(this.f11592e == null || (arrayList = this.f11622I) == null)) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f11622I.get(i).mo11132a(this.f11592e);
            }
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo11127b(View view) {
        super.mo11127b(view);
        int size = this.f11622I.size();
        for (int i = 0; i < size; i++) {
            this.f11622I.get(i).mo11127b(view);
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public TransitionSet mo11130a(Transition.AbstractC3862d dVar) {
        super.mo11130a(dVar);
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo11131a(ViewGroup viewGroup, TransitionValuesMaps fVar, TransitionValuesMaps fVar2, ArrayList<TransitionValues> arrayList, ArrayList<TransitionValues> arrayList2) {
        long f = m11137f();
        int size = this.f11622I.size();
        for (int i = 0; i < size; i++) {
            Transition transition = this.f11622I.get(i);
            if (f > 0 && (this.f11623J || i == 0)) {
                long f2 = transition.m11137f();
                if (f2 > 0) {
                    transition.mo11128b(f2 + f);
                } else {
                    transition.mo11128b(f);
                }
            }
            transition.mo11131a(viewGroup, fVar, fVar2, arrayList, arrayList2);
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo11115a(TransitionValues eVar) {
        if (m11153a(eVar.f20428a)) {
            Iterator<Transition> it = this.f11622I.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.m11153a(eVar.f20428a)) {
                    next.mo11115a(eVar);
                    eVar.f20430c.add(next);
                }
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String mo11129a(String str) {
        String a = super.mo11129a(str);
        for (int i = 0; i < this.f11622I.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(a);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            sb.append(this.f11622I.get(i).mo11129a(str + "  "));
            a = sb.toString();
        }
        return a;
    }
}
