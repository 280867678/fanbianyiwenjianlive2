package com.transitionseverywhere;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.tomatolive.library.utils.ConstantUtils;
import com.transitionseverywhere.Transition;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class TransitionSet extends Transition {

    /* renamed from: d */
    public static final int f49253d = 0;

    /* renamed from: e */
    public static final int f49254e = 1;

    /* renamed from: b */
    int f49257b;

    /* renamed from: a */
    ArrayList<Transition> f49256a = new ArrayList<>();

    /* renamed from: M */
    private boolean f49255M = true;

    /* renamed from: c */
    boolean f49258c = false;

    public TransitionSet() {
    }

    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C15837R.styleable.TransitionSet);
        m25062a(obtainStyledAttributes.getInt(C15837R.styleable.TransitionSet_transitionOrdering, 0));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public TransitionSet m25062a(int i) {
        if (i == 0) {
            this.f49255M = true;
        } else if (i == 1) {
            this.f49255M = false;
        } else {
            throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
        }
        return this;
    }

    /* renamed from: b */
    public int m25047b() {
        return !this.f49255M ? 1 : 0;
    }

    /* renamed from: b */
    public TransitionSet m25039b(Transition transition) {
        if (transition != null) {
            m25020d(transition);
            if (this.f49230l >= 0) {
                transition.mo25060a(this.f49230l);
            }
            if (this.f49231m != null) {
                transition.mo25059a(this.f49231m);
            }
        }
        return this;
    }

    /* renamed from: d */
    private void m25020d(Transition transition) {
        this.f49256a.add(transition);
        transition.f49243y = this;
    }

    /* renamed from: c */
    public int m25035c() {
        return this.f49256a.size();
    }

    /* renamed from: b */
    public Transition m25046b(int i) {
        if (i < 0 || i >= this.f49256a.size()) {
            return null;
        }
        return this.f49256a.get(i);
    }

    /* renamed from: c */
    public TransitionSet mo25060a(long j) {
        ArrayList<Transition> arrayList;
        super.mo25060a(j);
        if (this.f49230l >= 0 && (arrayList = this.f49256a) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f49256a.get(i).mo25060a(j);
            }
        }
        return this;
    }

    /* renamed from: d */
    public TransitionSet mo25045b(long j) {
        return (TransitionSet) super.mo25045b(j);
    }

    /* renamed from: b */
    public TransitionSet mo25059a(TimeInterpolator timeInterpolator) {
        ArrayList<Transition> arrayList;
        super.mo25059a(timeInterpolator);
        if (!(this.f49231m == null || (arrayList = this.f49256a) == null)) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f49256a.get(i).mo25059a(this.f49231m);
            }
        }
        return this;
    }

    /* renamed from: a */
    public TransitionSet mo25032c(View view) {
        for (int i = 0; i < this.f49256a.size(); i++) {
            this.f49256a.get(i).mo25032c(view);
        }
        return (TransitionSet) super.mo25032c(view);
    }

    /* renamed from: e */
    public TransitionSet mo25034c(int i) {
        for (int i2 = 0; i2 < this.f49256a.size(); i2++) {
            this.f49256a.get(i2).mo25034c(i);
        }
        return (TransitionSet) super.mo25034c(i);
    }

    /* renamed from: d */
    public TransitionSet mo25049a(String str) {
        for (int i = 0; i < this.f49256a.size(); i++) {
            this.f49256a.get(i).mo25049a(str);
        }
        return (TransitionSet) super.mo25049a(str);
    }

    /* renamed from: c */
    public TransitionSet mo25051a(Class cls) {
        for (int i = 0; i < this.f49256a.size(); i++) {
            this.f49256a.get(i).mo25051a(cls);
        }
        return (TransitionSet) super.mo25051a(cls);
    }

    /* renamed from: c */
    public TransitionSet mo25053a(Transition.AbstractC15856d dVar) {
        return (TransitionSet) super.mo25053a(dVar);
    }

    /* renamed from: f */
    public TransitionSet mo25024d(int i) {
        for (int i2 = 0; i2 < this.f49256a.size(); i2++) {
            this.f49256a.get(i2).mo25024d(i);
        }
        return (TransitionSet) super.mo25024d(i);
    }

    /* renamed from: f */
    public TransitionSet mo25022d(View view) {
        for (int i = 0; i < this.f49256a.size(); i++) {
            this.f49256a.get(i).mo25022d(view);
        }
        return (TransitionSet) super.mo25022d(view);
    }

    /* renamed from: d */
    public TransitionSet mo25037b(Class cls) {
        for (int i = 0; i < this.f49256a.size(); i++) {
            this.f49256a.get(i).mo25037b(cls);
        }
        return (TransitionSet) super.mo25037b(cls);
    }

    /* renamed from: e */
    public TransitionSet mo25036b(String str) {
        for (int i = 0; i < this.f49256a.size(); i++) {
            this.f49256a.get(i).mo25036b(str);
        }
        return (TransitionSet) super.mo25036b(str);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Transition mo25057a(View view, boolean z) {
        for (int i = 0; i < this.f49256a.size(); i++) {
            this.f49256a.get(i).mo25057a(view, z);
        }
        return super.mo25057a(view, z);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Transition mo25048a(String str, boolean z) {
        for (int i = 0; i < this.f49256a.size(); i++) {
            this.f49256a.get(i).mo25048a(str, z);
        }
        return super.mo25048a(str, z);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Transition mo25061a(int i, boolean z) {
        for (int i2 = 0; i2 < this.f49256a.size(); i2++) {
            this.f49256a.get(i2).mo25061a(i, z);
        }
        return super.mo25061a(i, z);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Transition mo25050a(Class cls, boolean z) {
        for (int i = 0; i < this.f49256a.size(); i++) {
            this.f49256a.get(i).mo25050a(cls, z);
        }
        return super.mo25050a(cls, z);
    }

    /* renamed from: d */
    public TransitionSet mo25040b(Transition.AbstractC15856d dVar) {
        return (TransitionSet) super.mo25040b(dVar);
    }

    /* renamed from: b */
    public TransitionSet mo25055a(PathMotion pathMotion) {
        super.mo25055a(pathMotion);
        for (int i = 0; i < this.f49256a.size(); i++) {
            this.f49256a.get(i).mo25055a(pathMotion);
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: c */
    public void mo25000c(int i, boolean z) {
        int size = this.f49256a.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f49256a.get(i2).mo25000c(i, z);
        }
    }

    /* renamed from: c */
    public TransitionSet m25029c(Transition transition) {
        this.f49256a.remove(transition);
        transition.f49243y = null;
        return this;
    }

    /* renamed from: y */
    private void m25008y() {
        C15859a aVar = new C15859a(this);
        Iterator<Transition> it2 = this.f49256a.iterator();
        while (it2.hasNext()) {
            it2.next().mo25053a(aVar);
        }
        this.f49257b = this.f49256a.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.transitionseverywhere.TransitionSet$a */
    /* loaded from: classes5.dex */
    public static class C15859a extends Transition.C15857e {

        /* renamed from: a */
        TransitionSet f49261a;

        C15859a(TransitionSet transitionSet) {
            this.f49261a = transitionSet;
        }

        @Override // com.transitionseverywhere.Transition.C15857e, com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: e */
        public void mo24898e(Transition transition) {
            if (!this.f49261a.f49258c) {
                this.f49261a.m25074n();
                this.f49261a.f49258c = true;
            }
        }

        @Override // com.transitionseverywhere.Transition.C15857e, com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: b */
        public void mo24901b(Transition transition) {
            TransitionSet transitionSet = this.f49261a;
            transitionSet.f49257b--;
            if (this.f49261a.f49257b == 0) {
                TransitionSet transitionSet2 = this.f49261a;
                transitionSet2.f49258c = false;
                transitionSet2.m25073o();
            }
            transition.mo25040b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo25056a(ViewGroup viewGroup, C15892o oVar, C15892o oVar2, ArrayList<C15891n> arrayList, ArrayList<C15891n> arrayList2) {
        long f = m25081f();
        int size = this.f49256a.size();
        for (int i = 0; i < size; i++) {
            Transition transition = this.f49256a.get(i);
            if (f > 0 && (this.f49255M || i == 0)) {
                long f2 = transition.m25081f();
                if (f2 > 0) {
                    transition.mo25045b(f2 + f);
                } else {
                    transition.mo25045b(f);
                }
            }
            transition.mo25056a(viewGroup, oVar, oVar2, arrayList, arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: h */
    public void mo25011h() {
        if (this.f49256a.isEmpty()) {
            m25074n();
            m25073o();
            return;
        }
        m25008y();
        int size = this.f49256a.size();
        if (!this.f49255M) {
            for (int i = 1; i < size; i++) {
                final Transition transition = this.f49256a.get(i);
                this.f49256a.get(i - 1).mo25053a(new Transition.C15857e() { // from class: com.transitionseverywhere.TransitionSet.1
                    @Override // com.transitionseverywhere.Transition.C15857e, com.transitionseverywhere.Transition.AbstractC15856d
                    /* renamed from: b */
                    public void mo24901b(Transition transition2) {
                        transition.mo25011h();
                        transition2.mo25040b(this);
                    }
                });
            }
            Transition transition2 = this.f49256a.get(0);
            if (transition2 != null) {
                transition2.mo25011h();
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < size; i2++) {
            this.f49256a.get(i2).mo25011h();
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo24956a(C15891n nVar) {
        if (m25090b(nVar.f49397a)) {
            Iterator<Transition> it2 = this.f49256a.iterator();
            while (it2.hasNext()) {
                Transition next = it2.next();
                if (next.m25090b(nVar.f49397a)) {
                    next.mo24956a(nVar);
                    nVar.f49399c.add(next);
                }
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo24955b(C15891n nVar) {
        if (m25090b(nVar.f49397a)) {
            Iterator<Transition> it2 = this.f49256a.iterator();
            while (it2.hasNext()) {
                Transition next = it2.next();
                if (next.m25090b(nVar.f49397a)) {
                    next.mo24955b(nVar);
                    nVar.f49399c.add(next);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: c */
    public void mo25028c(C15891n nVar) {
        super.mo25028c(nVar);
        int size = this.f49256a.size();
        for (int i = 0; i < size; i++) {
            this.f49256a.get(i).mo25028c(nVar);
        }
    }

    @Override // com.transitionseverywhere.Transition
    public void pause(View view) {
        super.pause(view);
        int size = this.f49256a.size();
        for (int i = 0; i < size; i++) {
            this.f49256a.get(i).pause(view);
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: e */
    public void mo25015e(View view) {
        super.mo25015e(view);
        int size = this.f49256a.size();
        for (int i = 0; i < size; i++) {
            this.f49256a.get(i).mo25015e(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: p */
    public void mo25010p() {
        super.mo25010p();
        int size = this.f49256a.size();
        for (int i = 0; i < size; i++) {
            this.f49256a.get(i).mo25010p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public TransitionSet mo25043b(ViewGroup viewGroup) {
        super.mo25043b(viewGroup);
        int size = this.f49256a.size();
        for (int i = 0; i < size; i++) {
            this.f49256a.get(i).mo25043b(viewGroup);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: d */
    public void mo25017d(boolean z) {
        super.mo25017d(z);
        int size = this.f49256a.size();
        for (int i = 0; i < size; i++) {
            this.f49256a.get(i).mo25017d(z);
        }
    }

    /* renamed from: b */
    public TransitionSet mo25052a(AbstractC15889l lVar) {
        super.mo25052a(lVar);
        int size = this.f49256a.size();
        for (int i = 0; i < size; i++) {
            this.f49256a.get(i).mo25052a(lVar);
        }
        return this;
    }

    /* renamed from: b */
    public TransitionSet mo25054a(Transition.AbstractC15855c cVar) {
        super.mo25054a(cVar);
        int size = this.f49256a.size();
        for (int i = 0; i < size; i++) {
            this.f49256a.get(i).mo25054a(cVar);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: c */
    public String mo25026c(String str) {
        String c = super.mo25026c(str);
        for (int i = 0; i < this.f49256a.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(c);
            sb.append("\n");
            sb.append(this.f49256a.get(i).mo25026c(str + ConstantUtils.PLACEHOLDER_STR_TWO));
            c = sb.toString();
        }
        return c;
    }

    /* renamed from: d */
    public TransitionSet mo25009w() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.f49256a = new ArrayList<>();
        int size = this.f49256a.size();
        for (int i = 0; i < size; i++) {
            transitionSet.m25020d(this.f49256a.get(i).clone());
        }
        return transitionSet;
    }
}
