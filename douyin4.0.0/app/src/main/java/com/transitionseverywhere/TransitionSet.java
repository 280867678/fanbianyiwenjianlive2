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

    /* renamed from: d */
    public static final int f34582d = 0;

    /* renamed from: e */
    public static final int f34583e = 1;

    /* renamed from: b */
    int f34586b;

    /* renamed from: a */
    ArrayList<Transition> f34585a = new ArrayList<>();

    /* renamed from: M */
    private boolean f34584M = true;

    /* renamed from: c */
    boolean f34587c = false;

    public TransitionSet() {
    }

    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6833R.styleable.TransitionSet);
        m4661a(obtainStyledAttributes.getInt(C6833R.styleable.TransitionSet_transitionOrdering, 0));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public TransitionSet m4661a(int i) {
        switch (i) {
            case 0:
                this.f34584M = true;
                break;
            case 1:
                this.f34584M = false;
                break;
            default:
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
        }
        return this;
    }

    /* renamed from: b */
    public int m4646b() {
        return !this.f34584M ? 1 : 0;
    }

    /* renamed from: b */
    public TransitionSet m4638b(Transition transition) {
        if (transition != null) {
            m4619d(transition);
            if (this.f34559l >= 0) {
                transition.mo4659a(this.f34559l);
            }
            if (this.f34560m != null) {
                transition.mo4658a(this.f34560m);
            }
        }
        return this;
    }

    /* renamed from: d */
    private void m4619d(Transition transition) {
        this.f34585a.add(transition);
        transition.f34572y = this;
    }

    /* renamed from: c */
    public int m4634c() {
        return this.f34585a.size();
    }

    /* renamed from: b */
    public Transition m4645b(int i) {
        if (i < 0 || i >= this.f34585a.size()) {
            return null;
        }
        return this.f34585a.get(i);
    }

    /* renamed from: c */
    public TransitionSet mo4659a(long j) {
        ArrayList<Transition> arrayList;
        super.mo4659a(j);
        if (this.f34559l >= 0 && (arrayList = this.f34585a) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f34585a.get(i).mo4659a(j);
            }
        }
        return this;
    }

    /* renamed from: d */
    public TransitionSet mo4644b(long j) {
        return (TransitionSet) super.mo4644b(j);
    }

    /* renamed from: b */
    public TransitionSet mo4658a(TimeInterpolator timeInterpolator) {
        ArrayList<Transition> arrayList;
        super.mo4658a(timeInterpolator);
        if (!(this.f34560m == null || (arrayList = this.f34585a) == null)) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f34585a.get(i).mo4658a(this.f34560m);
            }
        }
        return this;
    }

    /* renamed from: a */
    public TransitionSet mo4631c(View view) {
        for (int i = 0; i < this.f34585a.size(); i++) {
            this.f34585a.get(i).mo4631c(view);
        }
        return (TransitionSet) super.mo4631c(view);
    }

    /* renamed from: e */
    public TransitionSet mo4633c(int i) {
        for (int i2 = 0; i2 < this.f34585a.size(); i2++) {
            this.f34585a.get(i2).mo4633c(i);
        }
        return (TransitionSet) super.mo4633c(i);
    }

    /* renamed from: d */
    public TransitionSet mo4648a(String str) {
        for (int i = 0; i < this.f34585a.size(); i++) {
            this.f34585a.get(i).mo4648a(str);
        }
        return (TransitionSet) super.mo4648a(str);
    }

    /* renamed from: c */
    public TransitionSet mo4650a(Class cls) {
        for (int i = 0; i < this.f34585a.size(); i++) {
            this.f34585a.get(i).mo4650a(cls);
        }
        return (TransitionSet) super.mo4650a(cls);
    }

    /* renamed from: c */
    public TransitionSet mo4652a(Transition.AbstractC6851d dVar) {
        return (TransitionSet) super.mo4652a(dVar);
    }

    /* renamed from: f */
    public TransitionSet mo4623d(int i) {
        for (int i2 = 0; i2 < this.f34585a.size(); i2++) {
            this.f34585a.get(i2).mo4623d(i);
        }
        return (TransitionSet) super.mo4623d(i);
    }

    /* renamed from: g */
    public TransitionSet mo4621d(View view) {
        for (int i = 0; i < this.f34585a.size(); i++) {
            this.f34585a.get(i).mo4621d(view);
        }
        return (TransitionSet) super.mo4621d(view);
    }

    /* renamed from: d */
    public TransitionSet mo4636b(Class cls) {
        for (int i = 0; i < this.f34585a.size(); i++) {
            this.f34585a.get(i).mo4636b(cls);
        }
        return (TransitionSet) super.mo4636b(cls);
    }

    /* renamed from: e */
    public TransitionSet mo4635b(String str) {
        for (int i = 0; i < this.f34585a.size(); i++) {
            this.f34585a.get(i).mo4635b(str);
        }
        return (TransitionSet) super.mo4635b(str);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Transition mo4656a(View view, boolean z) {
        for (int i = 0; i < this.f34585a.size(); i++) {
            this.f34585a.get(i).mo4656a(view, z);
        }
        return super.mo4656a(view, z);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Transition mo4647a(String str, boolean z) {
        for (int i = 0; i < this.f34585a.size(); i++) {
            this.f34585a.get(i).mo4647a(str, z);
        }
        return super.mo4647a(str, z);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Transition mo4660a(int i, boolean z) {
        for (int i2 = 0; i2 < this.f34585a.size(); i2++) {
            this.f34585a.get(i2).mo4660a(i, z);
        }
        return super.mo4660a(i, z);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Transition mo4649a(Class cls, boolean z) {
        for (int i = 0; i < this.f34585a.size(); i++) {
            this.f34585a.get(i).mo4649a(cls, z);
        }
        return super.mo4649a(cls, z);
    }

    /* renamed from: d */
    public TransitionSet mo4639b(Transition.AbstractC6851d dVar) {
        return (TransitionSet) super.mo4639b(dVar);
    }

    /* renamed from: b */
    public TransitionSet mo4654a(PathMotion pathMotion) {
        super.mo4654a(pathMotion);
        for (int i = 0; i < this.f34585a.size(); i++) {
            this.f34585a.get(i).mo4654a(pathMotion);
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: c */
    public void mo4598c(int i, boolean z) {
        int size = this.f34585a.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f34585a.get(i2).mo4598c(i, z);
        }
    }

    /* renamed from: c */
    public TransitionSet m4628c(Transition transition) {
        this.f34585a.remove(transition);
        transition.f34572y = null;
        return this;
    }

    /* renamed from: y */
    private void m4606y() {
        C6854a aVar = new C6854a(this);
        Iterator<Transition> it = this.f34585a.iterator();
        while (it.hasNext()) {
            it.next().mo4652a(aVar);
        }
        this.f34586b = this.f34585a.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.transitionseverywhere.TransitionSet$a */
    /* loaded from: classes2.dex */
    public static class C6854a extends Transition.C6852e {

        /* renamed from: a */
        TransitionSet f34590a;

        C6854a(TransitionSet transitionSet) {
            this.f34590a = transitionSet;
        }

        @Override // com.transitionseverywhere.Transition.C6852e, com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: e */
        public void mo4496e(Transition transition) {
            if (!this.f34590a.f34587c) {
                this.f34590a.m4673n();
                this.f34590a.f34587c = true;
            }
        }

        @Override // com.transitionseverywhere.Transition.C6852e, com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: b */
        public void mo4499b(Transition transition) {
            TransitionSet transitionSet = this.f34590a;
            transitionSet.f34586b--;
            if (this.f34590a.f34586b == 0) {
                TransitionSet transitionSet2 = this.f34590a;
                transitionSet2.f34587c = false;
                transitionSet2.m4672o();
            }
            transition.mo4639b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4655a(ViewGroup viewGroup, C6884o oVar, C6884o oVar2, ArrayList<C6883n> arrayList, ArrayList<C6883n> arrayList2) {
        long f = m4680f();
        int size = this.f34585a.size();
        for (int i = 0; i < size; i++) {
            Transition transition = this.f34585a.get(i);
            if (f > 0 && (this.f34584M || i == 0)) {
                long f2 = transition.m4680f();
                if (f2 > 0) {
                    transition.mo4644b(f2 + f);
                } else {
                    transition.mo4644b(f);
                }
            }
            transition.mo4655a(viewGroup, oVar, oVar2, arrayList, arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: h */
    public void mo4609h() {
        if (this.f34585a.isEmpty()) {
            m4673n();
            m4672o();
            return;
        }
        m4606y();
        int size = this.f34585a.size();
        if (!this.f34584M) {
            for (int i = 1; i < size; i++) {
                final Transition transition = this.f34585a.get(i);
                this.f34585a.get(i - 1).mo4652a(new Transition.C6852e() { // from class: com.transitionseverywhere.TransitionSet.1
                    @Override // com.transitionseverywhere.Transition.C6852e, com.transitionseverywhere.Transition.AbstractC6851d
                    /* renamed from: b */
                    public void mo4499b(Transition transition2) {
                        transition.mo4609h();
                        transition2.mo4639b(this);
                    }
                });
            }
            Transition transition2 = this.f34585a.get(0);
            if (transition2 != null) {
                transition2.mo4609h();
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < size; i2++) {
            this.f34585a.get(i2).mo4609h();
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4554a(C6883n nVar) {
        if (m4690b(nVar.f34726a)) {
            Iterator<Transition> it = this.f34585a.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.m4690b(nVar.f34726a)) {
                    next.mo4554a(nVar);
                    nVar.f34728c.add(next);
                }
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4553b(C6883n nVar) {
        if (m4690b(nVar.f34726a)) {
            Iterator<Transition> it = this.f34585a.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.m4690b(nVar.f34726a)) {
                    next.mo4553b(nVar);
                    nVar.f34728c.add(next);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: c */
    public void mo4627c(C6883n nVar) {
        super.mo4627c(nVar);
        int size = this.f34585a.size();
        for (int i = 0; i < size; i++) {
            this.f34585a.get(i).mo4627c(nVar);
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: e */
    public void mo4614e(View view) {
        super.mo4614e(view);
        int size = this.f34585a.size();
        for (int i = 0; i < size; i++) {
            this.f34585a.get(i).mo4614e(view);
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: f */
    public void mo4611f(View view) {
        super.mo4611f(view);
        int size = this.f34585a.size();
        for (int i = 0; i < size; i++) {
            this.f34585a.get(i).mo4611f(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: p */
    public void mo4608p() {
        super.mo4608p();
        int size = this.f34585a.size();
        for (int i = 0; i < size; i++) {
            this.f34585a.get(i).mo4608p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public TransitionSet mo4642b(ViewGroup viewGroup) {
        super.mo4642b(viewGroup);
        int size = this.f34585a.size();
        for (int i = 0; i < size; i++) {
            this.f34585a.get(i).mo4642b(viewGroup);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: d */
    public void mo4616d(boolean z) {
        super.mo4616d(z);
        int size = this.f34585a.size();
        for (int i = 0; i < size; i++) {
            this.f34585a.get(i).mo4616d(z);
        }
    }

    /* renamed from: b */
    public TransitionSet mo4651a(AbstractC6881l lVar) {
        super.mo4651a(lVar);
        int size = this.f34585a.size();
        for (int i = 0; i < size; i++) {
            this.f34585a.get(i).mo4651a(lVar);
        }
        return this;
    }

    /* renamed from: b */
    public TransitionSet mo4653a(Transition.AbstractC6850c cVar) {
        super.mo4653a(cVar);
        int size = this.f34585a.size();
        for (int i = 0; i < size; i++) {
            this.f34585a.get(i).mo4653a(cVar);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: c */
    public String mo4625c(String str) {
        String c = super.mo4625c(str);
        for (int i = 0; i < this.f34585a.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(c);
            sb.append("\n");
            sb.append(this.f34585a.get(i).mo4625c(str + "  "));
            c = sb.toString();
        }
        return c;
    }

    /* renamed from: d */
    public TransitionSet mo4607w() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.f34585a = new ArrayList<>();
        int size = this.f34585a.size();
        for (int i = 0; i < size; i++) {
            transitionSet.m4619d(this.f34585a.get(i).clone());
        }
        return transitionSet;
    }
}
