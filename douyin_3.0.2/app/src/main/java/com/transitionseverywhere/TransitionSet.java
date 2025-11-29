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
    public static final int f30949d = 0;

    /* renamed from: e */
    public static final int f30950e = 1;

    /* renamed from: b */
    int f30953b;

    /* renamed from: a */
    ArrayList<Transition> f30952a = new ArrayList<>();

    /* renamed from: M */
    private boolean f30951M = true;

    /* renamed from: c */
    boolean f30954c = false;

    public TransitionSet() {
    }

    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5761R.styleable.TransitionSet);
        m4745a(obtainStyledAttributes.getInt(C5761R.styleable.TransitionSet_transitionOrdering, 0));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public TransitionSet m4745a(int i) {
        switch (i) {
            case 0:
                this.f30951M = true;
                break;
            case 1:
                this.f30951M = false;
                break;
            default:
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
        }
        return this;
    }

    /* renamed from: b */
    public int m4730b() {
        return !this.f30951M ? 1 : 0;
    }

    /* renamed from: b */
    public TransitionSet m4722b(Transition transition) {
        if (transition != null) {
            m4703d(transition);
            if (this.f30926l >= 0) {
                transition.mo4743a(this.f30926l);
            }
            if (this.f30927m != null) {
                transition.mo4742a(this.f30927m);
            }
        }
        return this;
    }

    /* renamed from: d */
    private void m4703d(Transition transition) {
        this.f30952a.add(transition);
        transition.f30939y = this;
    }

    /* renamed from: c */
    public int m4718c() {
        return this.f30952a.size();
    }

    /* renamed from: b */
    public Transition m4729b(int i) {
        if (i < 0 || i >= this.f30952a.size()) {
            return null;
        }
        return this.f30952a.get(i);
    }

    /* renamed from: c */
    public TransitionSet mo4743a(long j) {
        ArrayList<Transition> arrayList;
        super.mo4743a(j);
        if (this.f30926l >= 0 && (arrayList = this.f30952a) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f30952a.get(i).mo4743a(j);
            }
        }
        return this;
    }

    /* renamed from: d */
    public TransitionSet mo4728b(long j) {
        return (TransitionSet) super.mo4728b(j);
    }

    /* renamed from: b */
    public TransitionSet mo4742a(TimeInterpolator timeInterpolator) {
        ArrayList<Transition> arrayList;
        super.mo4742a(timeInterpolator);
        if (!(this.f30927m == null || (arrayList = this.f30952a) == null)) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f30952a.get(i).mo4742a(this.f30927m);
            }
        }
        return this;
    }

    /* renamed from: a */
    public TransitionSet mo4715c(View view) {
        for (int i = 0; i < this.f30952a.size(); i++) {
            this.f30952a.get(i).mo4715c(view);
        }
        return (TransitionSet) super.mo4715c(view);
    }

    /* renamed from: e */
    public TransitionSet mo4717c(int i) {
        for (int i2 = 0; i2 < this.f30952a.size(); i2++) {
            this.f30952a.get(i2).mo4717c(i);
        }
        return (TransitionSet) super.mo4717c(i);
    }

    /* renamed from: d */
    public TransitionSet mo4732a(String str) {
        for (int i = 0; i < this.f30952a.size(); i++) {
            this.f30952a.get(i).mo4732a(str);
        }
        return (TransitionSet) super.mo4732a(str);
    }

    /* renamed from: c */
    public TransitionSet mo4734a(Class cls) {
        for (int i = 0; i < this.f30952a.size(); i++) {
            this.f30952a.get(i).mo4734a(cls);
        }
        return (TransitionSet) super.mo4734a(cls);
    }

    /* renamed from: c */
    public TransitionSet mo4736a(Transition.AbstractC5779d dVar) {
        return (TransitionSet) super.mo4736a(dVar);
    }

    /* renamed from: f */
    public TransitionSet mo4707d(int i) {
        for (int i2 = 0; i2 < this.f30952a.size(); i2++) {
            this.f30952a.get(i2).mo4707d(i);
        }
        return (TransitionSet) super.mo4707d(i);
    }

    /* renamed from: g */
    public TransitionSet mo4705d(View view) {
        for (int i = 0; i < this.f30952a.size(); i++) {
            this.f30952a.get(i).mo4705d(view);
        }
        return (TransitionSet) super.mo4705d(view);
    }

    /* renamed from: d */
    public TransitionSet mo4720b(Class cls) {
        for (int i = 0; i < this.f30952a.size(); i++) {
            this.f30952a.get(i).mo4720b(cls);
        }
        return (TransitionSet) super.mo4720b(cls);
    }

    /* renamed from: e */
    public TransitionSet mo4719b(String str) {
        for (int i = 0; i < this.f30952a.size(); i++) {
            this.f30952a.get(i).mo4719b(str);
        }
        return (TransitionSet) super.mo4719b(str);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Transition mo4740a(View view, boolean z) {
        for (int i = 0; i < this.f30952a.size(); i++) {
            this.f30952a.get(i).mo4740a(view, z);
        }
        return super.mo4740a(view, z);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Transition mo4731a(String str, boolean z) {
        for (int i = 0; i < this.f30952a.size(); i++) {
            this.f30952a.get(i).mo4731a(str, z);
        }
        return super.mo4731a(str, z);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Transition mo4744a(int i, boolean z) {
        for (int i2 = 0; i2 < this.f30952a.size(); i2++) {
            this.f30952a.get(i2).mo4744a(i, z);
        }
        return super.mo4744a(i, z);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Transition mo4733a(Class cls, boolean z) {
        for (int i = 0; i < this.f30952a.size(); i++) {
            this.f30952a.get(i).mo4733a(cls, z);
        }
        return super.mo4733a(cls, z);
    }

    /* renamed from: d */
    public TransitionSet mo4723b(Transition.AbstractC5779d dVar) {
        return (TransitionSet) super.mo4723b(dVar);
    }

    /* renamed from: b */
    public TransitionSet mo4738a(PathMotion pathMotion) {
        super.mo4738a(pathMotion);
        for (int i = 0; i < this.f30952a.size(); i++) {
            this.f30952a.get(i).mo4738a(pathMotion);
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: c */
    public void mo4682c(int i, boolean z) {
        int size = this.f30952a.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f30952a.get(i2).mo4682c(i, z);
        }
    }

    /* renamed from: c */
    public TransitionSet m4712c(Transition transition) {
        this.f30952a.remove(transition);
        transition.f30939y = null;
        return this;
    }

    /* renamed from: y */
    private void m4690y() {
        C5782a aVar = new C5782a(this);
        Iterator<Transition> it = this.f30952a.iterator();
        while (it.hasNext()) {
            it.next().mo4736a(aVar);
        }
        this.f30953b = this.f30952a.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.transitionseverywhere.TransitionSet$a */
    /* loaded from: classes2.dex */
    public static class C5782a extends Transition.C5780e {

        /* renamed from: a */
        TransitionSet f30957a;

        C5782a(TransitionSet transitionSet) {
            this.f30957a = transitionSet;
        }

        @Override // com.transitionseverywhere.Transition.C5780e, com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: e */
        public void mo4580e(Transition transition) {
            if (!this.f30957a.f30954c) {
                this.f30957a.m4757n();
                this.f30957a.f30954c = true;
            }
        }

        @Override // com.transitionseverywhere.Transition.C5780e, com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: b */
        public void mo4583b(Transition transition) {
            TransitionSet transitionSet = this.f30957a;
            transitionSet.f30953b--;
            if (this.f30957a.f30953b == 0) {
                TransitionSet transitionSet2 = this.f30957a;
                transitionSet2.f30954c = false;
                transitionSet2.m4756o();
            }
            transition.mo4723b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4739a(ViewGroup viewGroup, C5812o oVar, C5812o oVar2, ArrayList<C5811n> arrayList, ArrayList<C5811n> arrayList2) {
        long f = m4764f();
        int size = this.f30952a.size();
        for (int i = 0; i < size; i++) {
            Transition transition = this.f30952a.get(i);
            if (f > 0 && (this.f30951M || i == 0)) {
                long f2 = transition.m4764f();
                if (f2 > 0) {
                    transition.mo4728b(f2 + f);
                } else {
                    transition.mo4728b(f);
                }
            }
            transition.mo4739a(viewGroup, oVar, oVar2, arrayList, arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: h */
    public void mo4693h() {
        if (this.f30952a.isEmpty()) {
            m4757n();
            m4756o();
            return;
        }
        m4690y();
        int size = this.f30952a.size();
        if (!this.f30951M) {
            for (int i = 1; i < size; i++) {
                final Transition transition = this.f30952a.get(i);
                this.f30952a.get(i - 1).mo4736a(new Transition.C5780e() { // from class: com.transitionseverywhere.TransitionSet.1
                    @Override // com.transitionseverywhere.Transition.C5780e, com.transitionseverywhere.Transition.AbstractC5779d
                    /* renamed from: b */
                    public void mo4583b(Transition transition2) {
                        transition.mo4693h();
                        transition2.mo4723b(this);
                    }
                });
            }
            Transition transition2 = this.f30952a.get(0);
            if (transition2 != null) {
                transition2.mo4693h();
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < size; i2++) {
            this.f30952a.get(i2).mo4693h();
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4638a(C5811n nVar) {
        if (m4774b(nVar.f31093a)) {
            Iterator<Transition> it = this.f30952a.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.m4774b(nVar.f31093a)) {
                    next.mo4638a(nVar);
                    nVar.f31095c.add(next);
                }
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4637b(C5811n nVar) {
        if (m4774b(nVar.f31093a)) {
            Iterator<Transition> it = this.f30952a.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.m4774b(nVar.f31093a)) {
                    next.mo4637b(nVar);
                    nVar.f31095c.add(next);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: c */
    public void mo4711c(C5811n nVar) {
        super.mo4711c(nVar);
        int size = this.f30952a.size();
        for (int i = 0; i < size; i++) {
            this.f30952a.get(i).mo4711c(nVar);
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: e */
    public void mo4698e(View view) {
        super.mo4698e(view);
        int size = this.f30952a.size();
        for (int i = 0; i < size; i++) {
            this.f30952a.get(i).mo4698e(view);
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: f */
    public void mo4695f(View view) {
        super.mo4695f(view);
        int size = this.f30952a.size();
        for (int i = 0; i < size; i++) {
            this.f30952a.get(i).mo4695f(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: p */
    public void mo4692p() {
        super.mo4692p();
        int size = this.f30952a.size();
        for (int i = 0; i < size; i++) {
            this.f30952a.get(i).mo4692p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public TransitionSet mo4726b(ViewGroup viewGroup) {
        super.mo4726b(viewGroup);
        int size = this.f30952a.size();
        for (int i = 0; i < size; i++) {
            this.f30952a.get(i).mo4726b(viewGroup);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: d */
    public void mo4700d(boolean z) {
        super.mo4700d(z);
        int size = this.f30952a.size();
        for (int i = 0; i < size; i++) {
            this.f30952a.get(i).mo4700d(z);
        }
    }

    /* renamed from: b */
    public TransitionSet mo4735a(AbstractC5809l lVar) {
        super.mo4735a(lVar);
        int size = this.f30952a.size();
        for (int i = 0; i < size; i++) {
            this.f30952a.get(i).mo4735a(lVar);
        }
        return this;
    }

    /* renamed from: b */
    public TransitionSet mo4737a(Transition.AbstractC5778c cVar) {
        super.mo4737a(cVar);
        int size = this.f30952a.size();
        for (int i = 0; i < size; i++) {
            this.f30952a.get(i).mo4737a(cVar);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: c */
    public String mo4709c(String str) {
        String c = super.mo4709c(str);
        for (int i = 0; i < this.f30952a.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(c);
            sb.append("\n");
            sb.append(this.f30952a.get(i).mo4709c(str + "  "));
            c = sb.toString();
        }
        return c;
    }

    /* renamed from: d */
    public TransitionSet mo4691w() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.f30952a = new ArrayList<>();
        int size = this.f30952a.size();
        for (int i = 0; i < size; i++) {
            transitionSet.m4703d(this.f30952a.get(i).clone());
        }
        return transitionSet;
    }
}
