package android.support.transition;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0248v;
import android.support.annotation.RestrictTo;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.support.transition.Transition;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class TransitionSet extends Transition {

    /* renamed from: a */
    public static final int f2550a = 0;

    /* renamed from: b */
    public static final int f2551b = 1;

    /* renamed from: p */
    private int f2554p;

    /* renamed from: n */
    private ArrayList<Transition> f2552n = new ArrayList<>();

    /* renamed from: o */
    private boolean f2553o = true;

    /* renamed from: q */
    private boolean f2555q = false;

    /* renamed from: b */
    static /* synthetic */ int m70726b(TransitionSet transitionSet) {
        int i = transitionSet.f2554p - 1;
        transitionSet.f2554p = i;
        return i;
    }

    public TransitionSet() {
    }

    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0598ab.f2598i);
        m70749a(TypedArrayUtils.getNamedInt(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        obtainStyledAttributes.recycle();
    }

    @AbstractC0208af
    /* renamed from: a */
    public TransitionSet m70749a(int i) {
        if (i == 0) {
            this.f2553o = true;
        } else if (i == 1) {
            this.f2553o = false;
        } else {
            throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
        }
        return this;
    }

    /* renamed from: b */
    public int m70732b() {
        return !this.f2553o ? 1 : 0;
    }

    @AbstractC0208af
    /* renamed from: b */
    public TransitionSet m70727b(@AbstractC0208af Transition transition) {
        this.f2552n.add(transition);
        transition.f2533k = this;
        if (this.f2530h >= 0) {
            transition.mo70747a(this.f2530h);
        }
        return this;
    }

    /* renamed from: c */
    public int m70722c() {
        return this.f2552n.size();
    }

    /* renamed from: d */
    public Transition m70711d(int i) {
        if (i < 0 || i >= this.f2552n.size()) {
            return null;
        }
        return this.f2552n.get(i);
    }

    @AbstractC0208af
    /* renamed from: c */
    public TransitionSet mo70747a(long j) {
        super.mo70747a(j);
        if (this.f2530h >= 0) {
            int size = this.f2552n.size();
            for (int i = 0; i < size; i++) {
                this.f2552n.get(i).mo70747a(j);
            }
        }
        return this;
    }

    @AbstractC0208af
    /* renamed from: d */
    public TransitionSet mo70730b(long j) {
        return (TransitionSet) super.mo70730b(j);
    }

    @AbstractC0208af
    /* renamed from: b */
    public TransitionSet mo70746a(@AbstractC0209ag TimeInterpolator timeInterpolator) {
        return (TransitionSet) super.mo70746a(timeInterpolator);
    }

    @AbstractC0208af
    /* renamed from: a */
    public TransitionSet mo70715c(@AbstractC0208af View view) {
        for (int i = 0; i < this.f2552n.size(); i++) {
            this.f2552n.get(i).mo70715c(view);
        }
        return (TransitionSet) super.mo70715c(view);
    }

    @AbstractC0208af
    /* renamed from: e */
    public TransitionSet mo70731b(@AbstractC0248v int i) {
        for (int i2 = 0; i2 < this.f2552n.size(); i2++) {
            this.f2552n.get(i2).mo70731b(i);
        }
        return (TransitionSet) super.mo70731b(i);
    }

    @AbstractC0208af
    /* renamed from: d */
    public TransitionSet mo70734a(@AbstractC0208af String str) {
        for (int i = 0; i < this.f2552n.size(); i++) {
            this.f2552n.get(i).mo70734a(str);
        }
        return (TransitionSet) super.mo70734a(str);
    }

    @AbstractC0208af
    /* renamed from: c */
    public TransitionSet mo70736a(@AbstractC0208af Class cls) {
        for (int i = 0; i < this.f2552n.size(); i++) {
            this.f2552n.get(i).mo70736a(cls);
        }
        return (TransitionSet) super.mo70736a(cls);
    }

    @AbstractC0208af
    /* renamed from: c */
    public TransitionSet mo70743a(@AbstractC0208af Transition.AbstractC0589e eVar) {
        return (TransitionSet) super.mo70743a(eVar);
    }

    @AbstractC0208af
    /* renamed from: f */
    public TransitionSet mo70721c(@AbstractC0248v int i) {
        for (int i2 = 0; i2 < this.f2552n.size(); i2++) {
            this.f2552n.get(i2).mo70721c(i);
        }
        return (TransitionSet) super.mo70721c(i);
    }

    @AbstractC0208af
    /* renamed from: f */
    public TransitionSet mo70708d(@AbstractC0208af View view) {
        for (int i = 0; i < this.f2552n.size(); i++) {
            this.f2552n.get(i).mo70708d(view);
        }
        return (TransitionSet) super.mo70708d(view);
    }

    @AbstractC0208af
    /* renamed from: d */
    public TransitionSet mo70724b(@AbstractC0208af Class cls) {
        for (int i = 0; i < this.f2552n.size(); i++) {
            this.f2552n.get(i).mo70724b(cls);
        }
        return (TransitionSet) super.mo70724b(cls);
    }

    @AbstractC0208af
    /* renamed from: e */
    public TransitionSet mo70723b(@AbstractC0208af String str) {
        for (int i = 0; i < this.f2552n.size(); i++) {
            this.f2552n.get(i).mo70723b(str);
        }
        return (TransitionSet) super.mo70723b(str);
    }

    @Override // android.support.transition.Transition
    @AbstractC0208af
    /* renamed from: a */
    public Transition mo70738a(@AbstractC0208af View view, boolean z) {
        for (int i = 0; i < this.f2552n.size(); i++) {
            this.f2552n.get(i).mo70738a(view, z);
        }
        return super.mo70738a(view, z);
    }

    @Override // android.support.transition.Transition
    @AbstractC0208af
    /* renamed from: a */
    public Transition mo70733a(@AbstractC0208af String str, boolean z) {
        for (int i = 0; i < this.f2552n.size(); i++) {
            this.f2552n.get(i).mo70733a(str, z);
        }
        return super.mo70733a(str, z);
    }

    @Override // android.support.transition.Transition
    @AbstractC0208af
    /* renamed from: a */
    public Transition mo70748a(int i, boolean z) {
        for (int i2 = 0; i2 < this.f2552n.size(); i2++) {
            this.f2552n.get(i2).mo70748a(i, z);
        }
        return super.mo70748a(i, z);
    }

    @Override // android.support.transition.Transition
    @AbstractC0208af
    /* renamed from: a */
    public Transition mo70735a(@AbstractC0208af Class cls, boolean z) {
        for (int i = 0; i < this.f2552n.size(); i++) {
            this.f2552n.get(i).mo70735a(cls, z);
        }
        return super.mo70735a(cls, z);
    }

    @AbstractC0208af
    /* renamed from: d */
    public TransitionSet mo70728b(@AbstractC0208af Transition.AbstractC0589e eVar) {
        return (TransitionSet) super.mo70728b(eVar);
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public void mo70745a(PathMotion pathMotion) {
        super.mo70745a(pathMotion);
        for (int i = 0; i < this.f2552n.size(); i++) {
            this.f2552n.get(i).mo70745a(pathMotion);
        }
    }

    @AbstractC0208af
    /* renamed from: c */
    public TransitionSet m70718c(@AbstractC0208af Transition transition) {
        this.f2552n.remove(transition);
        transition.f2533k = null;
        return this;
    }

    /* renamed from: u */
    private void m70695u() {
        C0591a aVar = new C0591a(this);
        Iterator<Transition> it2 = this.f2552n.iterator();
        while (it2.hasNext()) {
            it2.next().mo70743a(aVar);
        }
        this.f2554p = this.f2552n.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.transition.TransitionSet$a */
    /* loaded from: classes2.dex */
    public static class C0591a extends C0611ad {

        /* renamed from: a */
        TransitionSet f2558a;

        C0591a(TransitionSet transitionSet) {
            this.f2558a = transitionSet;
        }

        @Override // android.support.transition.C0611ad, android.support.transition.Transition.AbstractC0589e
        /* renamed from: e */
        public void mo70647e(@AbstractC0208af Transition transition) {
            if (!this.f2558a.f2555q) {
                this.f2558a.m70760l();
                this.f2558a.f2555q = true;
            }
        }

        @Override // android.support.transition.C0611ad, android.support.transition.Transition.AbstractC0589e
        /* renamed from: b */
        public void mo70631b(@AbstractC0208af Transition transition) {
            TransitionSet.m70726b(this.f2558a);
            if (this.f2558a.f2554p == 0) {
                this.f2558a.f2555q = false;
                this.f2558a.m70759m();
            }
            transition.mo70728b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.transition.Transition
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void mo70737a(ViewGroup viewGroup, C0619ai aiVar, C0619ai aiVar2, ArrayList<C0618ah> arrayList, ArrayList<C0618ah> arrayList2) {
        long e = m70767e();
        int size = this.f2552n.size();
        for (int i = 0; i < size; i++) {
            Transition transition = this.f2552n.get(i);
            if (e > 0 && (this.f2553o || i == 0)) {
                long e2 = transition.m70767e();
                if (e2 > 0) {
                    transition.mo70730b(e2 + e);
                } else {
                    transition.mo70730b(e);
                }
            }
            transition.mo70737a(viewGroup, aiVar, aiVar2, arrayList, arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.transition.Transition
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: g */
    public void mo70698g() {
        if (this.f2552n.isEmpty()) {
            m70760l();
            m70759m();
            return;
        }
        m70695u();
        if (!this.f2553o) {
            for (int i = 1; i < this.f2552n.size(); i++) {
                final Transition transition = this.f2552n.get(i);
                this.f2552n.get(i - 1).mo70743a(new C0611ad() { // from class: android.support.transition.TransitionSet.1
                    @Override // android.support.transition.C0611ad, android.support.transition.Transition.AbstractC0589e
                    /* renamed from: b */
                    public void mo70631b(@AbstractC0208af Transition transition2) {
                        transition.mo70698g();
                        transition2.mo70728b(this);
                    }
                });
            }
            Transition transition2 = this.f2552n.get(0);
            if (transition2 != null) {
                transition2.mo70698g();
                return;
            }
            return;
        }
        Iterator<Transition> it2 = this.f2552n.iterator();
        while (it2.hasNext()) {
            it2.next().mo70698g();
        }
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public void mo70680a(@AbstractC0208af C0618ah ahVar) {
        if (m70775b(ahVar.f2643b)) {
            Iterator<Transition> it2 = this.f2552n.iterator();
            while (it2.hasNext()) {
                Transition next = it2.next();
                if (next.m70775b(ahVar.f2643b)) {
                    next.mo70680a(ahVar);
                    ahVar.f2644c.add(next);
                }
            }
        }
    }

    @Override // android.support.transition.Transition
    /* renamed from: b */
    public void mo70675b(@AbstractC0208af C0618ah ahVar) {
        if (m70775b(ahVar.f2643b)) {
            Iterator<Transition> it2 = this.f2552n.iterator();
            while (it2.hasNext()) {
                Transition next = it2.next();
                if (next.m70775b(ahVar.f2643b)) {
                    next.mo70675b(ahVar);
                    ahVar.f2644c.add(next);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.transition.Transition
    /* renamed from: c */
    public void mo70716c(C0618ah ahVar) {
        super.mo70716c(ahVar);
        int size = this.f2552n.size();
        for (int i = 0; i < size; i++) {
            this.f2552n.get(i).mo70716c(ahVar);
        }
    }

    @Override // android.support.transition.Transition
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    public void pause(View view) {
        super.pause(view);
        int size = this.f2552n.size();
        for (int i = 0; i < size; i++) {
            this.f2552n.get(i).pause(view);
        }
    }

    @Override // android.support.transition.Transition
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: e */
    public void mo70702e(View view) {
        super.mo70702e(view);
        int size = this.f2552n.size();
        for (int i = 0; i < size; i++) {
            this.f2552n.get(i).mo70702e(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.transition.Transition
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: n */
    public void mo70697n() {
        super.mo70697n();
        int size = this.f2552n.size();
        for (int i = 0; i < size; i++) {
            this.f2552n.get(i).mo70697n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.transition.Transition
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public void mo70725b(ViewGroup viewGroup) {
        super.mo70725b(viewGroup);
        int size = this.f2552n.size();
        for (int i = 0; i < size; i++) {
            this.f2552n.get(i).mo70725b(viewGroup);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public TransitionSet mo70714c(ViewGroup viewGroup) {
        super.mo70714c(viewGroup);
        int size = this.f2552n.size();
        for (int i = 0; i < size; i++) {
            this.f2552n.get(i).mo70714c(viewGroup);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.transition.Transition
    /* renamed from: d */
    public void mo70704d(boolean z) {
        super.mo70704d(z);
        int size = this.f2552n.size();
        for (int i = 0; i < size; i++) {
            this.f2552n.get(i).mo70704d(z);
        }
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public void mo70740a(AbstractC0615af afVar) {
        super.mo70740a(afVar);
        int size = this.f2552n.size();
        for (int i = 0; i < size; i++) {
            this.f2552n.get(i).mo70740a(afVar);
        }
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public void mo70744a(Transition.AbstractC0587c cVar) {
        super.mo70744a(cVar);
        int size = this.f2552n.size();
        for (int i = 0; i < size; i++) {
            this.f2552n.get(i).mo70744a(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.transition.Transition
    /* renamed from: c */
    public String mo70712c(String str) {
        String c = super.mo70712c(str);
        for (int i = 0; i < this.f2552n.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(c);
            sb.append("\n");
            sb.append(this.f2552n.get(i).mo70712c(str + ConstantUtils.PLACEHOLDER_STR_TWO));
            c = sb.toString();
        }
        return c;
    }

    @Override // android.support.transition.Transition
    /* renamed from: s */
    public Transition clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.f2552n = new ArrayList<>();
        int size = this.f2552n.size();
        for (int i = 0; i < size; i++) {
            transitionSet.m70727b(this.f2552n.get(i).clone());
        }
        return transitionSet;
    }
}
