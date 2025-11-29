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
import androidx.core.content.res.TypedArrayUtils;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class TransitionSet extends Transition {

    /* renamed from: o */
    public static final int f7308o = 0;

    /* renamed from: p */
    public static final int f7309p = 1;

    /* renamed from: q */
    private static final int f7310q = 1;

    /* renamed from: r */
    private static final int f7311r = 2;

    /* renamed from: s */
    private static final int f7312s = 4;

    /* renamed from: t */
    private static final int f7313t = 8;

    /* renamed from: a */
    int f7314a;

    /* renamed from: u */
    private ArrayList<Transition> f7316u = new ArrayList<>();

    /* renamed from: v */
    private boolean f7317v = true;

    /* renamed from: b */
    boolean f7315b = false;

    /* renamed from: w */
    private int f7318w = 0;

    public TransitionSet() {
    }

    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f7452i);
        m31606a(TypedArrayUtils.m35794a(obtainStyledAttributes, (XmlPullParser) ((XmlResourceParser) attributeSet), "transitionOrdering", 0, 0));
        obtainStyledAttributes.recycle();
    }

    @NonNull
    /* renamed from: a */
    public TransitionSet m31606a(int i) {
        switch (i) {
            case 0:
                this.f7317v = true;
                break;
            case 1:
                this.f7317v = false;
                break;
            default:
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
        }
        return this;
    }

    /* renamed from: b */
    public int m31590b() {
        return !this.f7317v ? 1 : 0;
    }

    @NonNull
    /* renamed from: a */
    public TransitionSet m31596a(@NonNull Transition transition) {
        this.f7316u.add(transition);
        transition.f7291k = this;
        if (this.f7288h >= 0) {
            transition.mo31604a(this.f7288h);
        }
        if ((this.f7318w & 1) != 0) {
            transition.mo31603a(m31621f());
        }
        if ((this.f7318w & 2) != 0) {
            transition.mo31595a(m31611r());
        }
        if ((this.f7318w & 4) != 0) {
            transition.mo31599a(m31614o());
        }
        if ((this.f7318w & 8) != 0) {
            transition.mo31598a(m31613p());
        }
        return this;
    }

    /* renamed from: c */
    public int m31581c() {
        return this.f7316u.size();
    }

    /* renamed from: d */
    public Transition m31572d(int i) {
        if (i < 0 || i >= this.f7316u.size()) {
            return null;
        }
        return this.f7316u.get(i);
    }

    @NonNull
    /* renamed from: c */
    public TransitionSet mo31604a(long j) {
        super.mo31604a(j);
        if (this.f7288h >= 0) {
            int size = this.f7316u.size();
            for (int i = 0; i < size; i++) {
                this.f7316u.get(i).mo31604a(j);
            }
        }
        return this;
    }

    @NonNull
    /* renamed from: d */
    public TransitionSet mo31588b(long j) {
        return (TransitionSet) super.mo31588b(j);
    }

    @NonNull
    /* renamed from: b */
    public TransitionSet mo31603a(@Nullable TimeInterpolator timeInterpolator) {
        this.f7318w |= 1;
        ArrayList<Transition> arrayList = this.f7316u;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f7316u.get(i).mo31603a(timeInterpolator);
            }
        }
        return (TransitionSet) super.mo31603a(timeInterpolator);
    }

    @NonNull
    /* renamed from: a */
    public TransitionSet mo31578c(@NonNull View view) {
        for (int i = 0; i < this.f7316u.size(); i++) {
            this.f7316u.get(i).mo31578c(view);
        }
        return (TransitionSet) super.mo31578c(view);
    }

    @NonNull
    /* renamed from: e */
    public TransitionSet mo31589b(@IdRes int i) {
        for (int i2 = 0; i2 < this.f7316u.size(); i2++) {
            this.f7316u.get(i2).mo31589b(i);
        }
        return (TransitionSet) super.mo31589b(i);
    }

    @NonNull
    /* renamed from: d */
    public TransitionSet mo31592a(@NonNull String str) {
        for (int i = 0; i < this.f7316u.size(); i++) {
            this.f7316u.get(i).mo31592a(str);
        }
        return (TransitionSet) super.mo31592a(str);
    }

    @NonNull
    /* renamed from: c */
    public TransitionSet mo31594a(@NonNull Class cls) {
        for (int i = 0; i < this.f7316u.size(); i++) {
            this.f7316u.get(i).mo31594a(cls);
        }
        return (TransitionSet) super.mo31594a(cls);
    }

    @NonNull
    /* renamed from: c */
    public TransitionSet mo31597a(@NonNull Transition.AbstractC1003d dVar) {
        return (TransitionSet) super.mo31597a(dVar);
    }

    @NonNull
    /* renamed from: f */
    public TransitionSet mo31580c(@IdRes int i) {
        for (int i2 = 0; i2 < this.f7316u.size(); i2++) {
            this.f7316u.get(i2).mo31580c(i);
        }
        return (TransitionSet) super.mo31580c(i);
    }

    @NonNull
    /* renamed from: g */
    public TransitionSet mo31570d(@NonNull View view) {
        for (int i = 0; i < this.f7316u.size(); i++) {
            this.f7316u.get(i).mo31570d(view);
        }
        return (TransitionSet) super.mo31570d(view);
    }

    @NonNull
    /* renamed from: d */
    public TransitionSet mo31583b(@NonNull Class cls) {
        for (int i = 0; i < this.f7316u.size(); i++) {
            this.f7316u.get(i).mo31583b(cls);
        }
        return (TransitionSet) super.mo31583b(cls);
    }

    @NonNull
    /* renamed from: e */
    public TransitionSet mo31582b(@NonNull String str) {
        for (int i = 0; i < this.f7316u.size(); i++) {
            this.f7316u.get(i).mo31582b(str);
        }
        return (TransitionSet) super.mo31582b(str);
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* renamed from: a */
    public Transition mo31601a(@NonNull View view, boolean z) {
        for (int i = 0; i < this.f7316u.size(); i++) {
            this.f7316u.get(i).mo31601a(view, z);
        }
        return super.mo31601a(view, z);
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* renamed from: a */
    public Transition mo31591a(@NonNull String str, boolean z) {
        for (int i = 0; i < this.f7316u.size(); i++) {
            this.f7316u.get(i).mo31591a(str, z);
        }
        return super.mo31591a(str, z);
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* renamed from: a */
    public Transition mo31605a(int i, boolean z) {
        for (int i2 = 0; i2 < this.f7316u.size(); i2++) {
            this.f7316u.get(i2).mo31605a(i, z);
        }
        return super.mo31605a(i, z);
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* renamed from: a */
    public Transition mo31593a(@NonNull Class cls, boolean z) {
        for (int i = 0; i < this.f7316u.size(); i++) {
            this.f7316u.get(i).mo31593a(cls, z);
        }
        return super.mo31593a(cls, z);
    }

    @NonNull
    /* renamed from: d */
    public TransitionSet mo31585b(@NonNull Transition.AbstractC1003d dVar) {
        return (TransitionSet) super.mo31585b(dVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo31599a(PathMotion pathMotion) {
        super.mo31599a(pathMotion);
        this.f7318w |= 4;
        for (int i = 0; i < this.f7316u.size(); i++) {
            this.f7316u.get(i).mo31599a(pathMotion);
        }
    }

    @NonNull
    /* renamed from: b */
    public TransitionSet m31584b(@NonNull Transition transition) {
        this.f7316u.remove(transition);
        transition.f7291k = null;
        return this;
    }

    /* renamed from: u */
    private void m31555u() {
        C1005a aVar = new C1005a(this);
        Iterator<Transition> it = this.f7316u.iterator();
        while (it.hasNext()) {
            it.next().mo31597a(aVar);
        }
        this.f7314a = this.f7316u.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.transition.TransitionSet$a */
    /* loaded from: classes.dex */
    public static class C1005a extends TransitionListenerAdapter {

        /* renamed from: a */
        TransitionSet f7321a;

        C1005a(TransitionSet transitionSet) {
            this.f7321a = transitionSet;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1003d
        /* renamed from: e */
        public void mo31411e(@NonNull Transition transition) {
            if (!this.f7321a.f7315b) {
                this.f7321a.m31616l();
                this.f7321a.f7315b = true;
            }
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1003d
        /* renamed from: b */
        public void mo10581b(@NonNull Transition transition) {
            TransitionSet transitionSet = this.f7321a;
            transitionSet.f7314a--;
            if (this.f7321a.f7314a == 0) {
                TransitionSet transitionSet2 = this.f7321a;
                transitionSet2.f7315b = false;
                transitionSet2.m31615m();
            }
            transition.mo31585b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void mo31600a(ViewGroup viewGroup, TransitionValuesMaps yVar, TransitionValuesMaps yVar2, ArrayList<TransitionValues> arrayList, ArrayList<TransitionValues> arrayList2) {
        long e = m31623e();
        int size = this.f7316u.size();
        for (int i = 0; i < size; i++) {
            Transition transition = this.f7316u.get(i);
            if (e > 0 && (this.f7317v || i == 0)) {
                long e2 = transition.m31623e();
                if (e2 > 0) {
                    transition.mo31588b(e2 + e);
                } else {
                    transition.mo31588b(e);
                }
            }
            transition.mo31600a(viewGroup, yVar, yVar2, arrayList, arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: g */
    public void mo31559g() {
        if (this.f7316u.isEmpty()) {
            m31616l();
            m31615m();
            return;
        }
        m31555u();
        if (!this.f7317v) {
            for (int i = 1; i < this.f7316u.size(); i++) {
                final Transition transition = this.f7316u.get(i);
                this.f7316u.get(i - 1).mo31597a(new TransitionListenerAdapter() { // from class: androidx.transition.TransitionSet.1
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1003d
                    /* renamed from: b */
                    public void mo10581b(@NonNull Transition transition2) {
                        transition.mo31559g();
                        transition2.mo31585b(this);
                    }
                });
            }
            Transition transition2 = this.f7316u.get(0);
            if (transition2 != null) {
                transition2.mo31559g();
                return;
            }
            return;
        }
        Iterator<Transition> it = this.f7316u.iterator();
        while (it.hasNext()) {
            it.next().mo31559g();
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo14640a(@NonNull TransitionValues xVar) {
        if (m31632b(xVar.f7500b)) {
            Iterator<Transition> it = this.f7316u.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.m31632b(xVar.f7500b)) {
                    next.mo14640a(xVar);
                    xVar.f7501c.add(next);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public void mo14639b(@NonNull TransitionValues xVar) {
        if (m31632b(xVar.f7500b)) {
            Iterator<Transition> it = this.f7316u.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.m31632b(xVar.f7500b)) {
                    next.mo14639b(xVar);
                    xVar.f7501c.add(next);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    /* renamed from: c */
    public void mo31575c(TransitionValues xVar) {
        super.mo31575c(xVar);
        int size = this.f7316u.size();
        for (int i = 0; i < size; i++) {
            this.f7316u.get(i).mo31575c(xVar);
        }
    }

    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: e */
    public void mo31563e(View view) {
        super.mo31563e(view);
        int size = this.f7316u.size();
        for (int i = 0; i < size; i++) {
            this.f7316u.get(i).mo31563e(view);
        }
    }

    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: f */
    public void mo31560f(View view) {
        super.mo31560f(view);
        int size = this.f7316u.size();
        for (int i = 0; i < size; i++) {
            this.f7316u.get(i).mo31560f(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: n */
    public void mo31557n() {
        super.mo31557n();
        int size = this.f7316u.size();
        for (int i = 0; i < size; i++) {
            this.f7316u.get(i).mo31557n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public void mo31586b(ViewGroup viewGroup) {
        super.mo31586b(viewGroup);
        int size = this.f7316u.size();
        for (int i = 0; i < size; i++) {
            this.f7316u.get(i).mo31586b(viewGroup);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public TransitionSet mo31577c(ViewGroup viewGroup) {
        super.mo31577c(viewGroup);
        int size = this.f7316u.size();
        for (int i = 0; i < size; i++) {
            this.f7316u.get(i).mo31577c(viewGroup);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    /* renamed from: d */
    public void mo31565d(boolean z) {
        super.mo31565d(z);
        int size = this.f7316u.size();
        for (int i = 0; i < size; i++) {
            this.f7316u.get(i).mo31565d(z);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo31595a(TransitionPropagation vVar) {
        super.mo31595a(vVar);
        this.f7318w |= 2;
        int size = this.f7316u.size();
        for (int i = 0; i < size; i++) {
            this.f7316u.get(i).mo31595a(vVar);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo31598a(Transition.AbstractC1002c cVar) {
        super.mo31598a(cVar);
        this.f7318w |= 8;
        int size = this.f7316u.size();
        for (int i = 0; i < size; i++) {
            this.f7316u.get(i).mo31598a(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    /* renamed from: c */
    public String mo31573c(String str) {
        String c = super.mo31573c(str);
        for (int i = 0; i < this.f7316u.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(c);
            sb.append("\n");
            sb.append(this.f7316u.get(i).mo31573c(str + "  "));
            c = sb.toString();
        }
        return c;
    }

    @Override // androidx.transition.Transition
    /* renamed from: s */
    public Transition clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.f7316u = new ArrayList<>();
        int size = this.f7316u.size();
        for (int i = 0; i < size; i++) {
            transitionSet.m31596a(this.f7316u.get(i).clone());
        }
        return transitionSet;
    }
}
