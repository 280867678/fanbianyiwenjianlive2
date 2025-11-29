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
    public static final int f8694o = 0;

    /* renamed from: p */
    public static final int f8695p = 1;

    /* renamed from: q */
    private static final int f8696q = 1;

    /* renamed from: r */
    private static final int f8697r = 2;

    /* renamed from: s */
    private static final int f8698s = 4;

    /* renamed from: t */
    private static final int f8699t = 8;

    /* renamed from: a */
    int f8700a;

    /* renamed from: u */
    private ArrayList<Transition> f8702u = new ArrayList<>();

    /* renamed from: v */
    private boolean f8703v = true;

    /* renamed from: b */
    boolean f8701b = false;

    /* renamed from: w */
    private int f8704w = 0;

    public TransitionSet() {
    }

    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f8838i);
        m35592a(TypedArrayUtils.m39584a(obtainStyledAttributes, (XmlPullParser) ((XmlResourceParser) attributeSet), "transitionOrdering", 0, 0));
        obtainStyledAttributes.recycle();
    }

    @NonNull
    /* renamed from: a */
    public TransitionSet m35592a(int i) {
        switch (i) {
            case 0:
                this.f8703v = true;
                break;
            case 1:
                this.f8703v = false;
                break;
            default:
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
        }
        return this;
    }

    /* renamed from: b */
    public int m35576b() {
        return !this.f8703v ? 1 : 0;
    }

    @NonNull
    /* renamed from: a */
    public TransitionSet m35582a(@NonNull Transition transition) {
        this.f8702u.add(transition);
        transition.f8677k = this;
        if (this.f8674h >= 0) {
            transition.mo35590a(this.f8674h);
        }
        if ((this.f8704w & 1) != 0) {
            transition.mo35589a(m35607f());
        }
        if ((this.f8704w & 2) != 0) {
            transition.mo35581a(m35597r());
        }
        if ((this.f8704w & 4) != 0) {
            transition.mo35585a(m35600o());
        }
        if ((this.f8704w & 8) != 0) {
            transition.mo35584a(m35599p());
        }
        return this;
    }

    /* renamed from: c */
    public int m35567c() {
        return this.f8702u.size();
    }

    /* renamed from: d */
    public Transition m35558d(int i) {
        if (i < 0 || i >= this.f8702u.size()) {
            return null;
        }
        return this.f8702u.get(i);
    }

    @NonNull
    /* renamed from: c */
    public TransitionSet mo35590a(long j) {
        super.mo35590a(j);
        if (this.f8674h >= 0) {
            int size = this.f8702u.size();
            for (int i = 0; i < size; i++) {
                this.f8702u.get(i).mo35590a(j);
            }
        }
        return this;
    }

    @NonNull
    /* renamed from: d */
    public TransitionSet mo35574b(long j) {
        return (TransitionSet) super.mo35574b(j);
    }

    @NonNull
    /* renamed from: b */
    public TransitionSet mo35589a(@Nullable TimeInterpolator timeInterpolator) {
        this.f8704w |= 1;
        ArrayList<Transition> arrayList = this.f8702u;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f8702u.get(i).mo35589a(timeInterpolator);
            }
        }
        return (TransitionSet) super.mo35589a(timeInterpolator);
    }

    @NonNull
    /* renamed from: a */
    public TransitionSet mo35564c(@NonNull View view) {
        for (int i = 0; i < this.f8702u.size(); i++) {
            this.f8702u.get(i).mo35564c(view);
        }
        return (TransitionSet) super.mo35564c(view);
    }

    @NonNull
    /* renamed from: e */
    public TransitionSet mo35575b(@IdRes int i) {
        for (int i2 = 0; i2 < this.f8702u.size(); i2++) {
            this.f8702u.get(i2).mo35575b(i);
        }
        return (TransitionSet) super.mo35575b(i);
    }

    @NonNull
    /* renamed from: d */
    public TransitionSet mo35578a(@NonNull String str) {
        for (int i = 0; i < this.f8702u.size(); i++) {
            this.f8702u.get(i).mo35578a(str);
        }
        return (TransitionSet) super.mo35578a(str);
    }

    @NonNull
    /* renamed from: c */
    public TransitionSet mo35580a(@NonNull Class cls) {
        for (int i = 0; i < this.f8702u.size(); i++) {
            this.f8702u.get(i).mo35580a(cls);
        }
        return (TransitionSet) super.mo35580a(cls);
    }

    @NonNull
    /* renamed from: c */
    public TransitionSet mo35583a(@NonNull Transition.AbstractC1164d dVar) {
        return (TransitionSet) super.mo35583a(dVar);
    }

    @NonNull
    /* renamed from: f */
    public TransitionSet mo35566c(@IdRes int i) {
        for (int i2 = 0; i2 < this.f8702u.size(); i2++) {
            this.f8702u.get(i2).mo35566c(i);
        }
        return (TransitionSet) super.mo35566c(i);
    }

    @NonNull
    /* renamed from: g */
    public TransitionSet mo35556d(@NonNull View view) {
        for (int i = 0; i < this.f8702u.size(); i++) {
            this.f8702u.get(i).mo35556d(view);
        }
        return (TransitionSet) super.mo35556d(view);
    }

    @NonNull
    /* renamed from: d */
    public TransitionSet mo35569b(@NonNull Class cls) {
        for (int i = 0; i < this.f8702u.size(); i++) {
            this.f8702u.get(i).mo35569b(cls);
        }
        return (TransitionSet) super.mo35569b(cls);
    }

    @NonNull
    /* renamed from: e */
    public TransitionSet mo35568b(@NonNull String str) {
        for (int i = 0; i < this.f8702u.size(); i++) {
            this.f8702u.get(i).mo35568b(str);
        }
        return (TransitionSet) super.mo35568b(str);
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* renamed from: a */
    public Transition mo35587a(@NonNull View view, boolean z) {
        for (int i = 0; i < this.f8702u.size(); i++) {
            this.f8702u.get(i).mo35587a(view, z);
        }
        return super.mo35587a(view, z);
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* renamed from: a */
    public Transition mo35577a(@NonNull String str, boolean z) {
        for (int i = 0; i < this.f8702u.size(); i++) {
            this.f8702u.get(i).mo35577a(str, z);
        }
        return super.mo35577a(str, z);
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* renamed from: a */
    public Transition mo35591a(int i, boolean z) {
        for (int i2 = 0; i2 < this.f8702u.size(); i2++) {
            this.f8702u.get(i2).mo35591a(i, z);
        }
        return super.mo35591a(i, z);
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* renamed from: a */
    public Transition mo35579a(@NonNull Class cls, boolean z) {
        for (int i = 0; i < this.f8702u.size(); i++) {
            this.f8702u.get(i).mo35579a(cls, z);
        }
        return super.mo35579a(cls, z);
    }

    @NonNull
    /* renamed from: d */
    public TransitionSet mo35571b(@NonNull Transition.AbstractC1164d dVar) {
        return (TransitionSet) super.mo35571b(dVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo35585a(PathMotion pathMotion) {
        super.mo35585a(pathMotion);
        this.f8704w |= 4;
        for (int i = 0; i < this.f8702u.size(); i++) {
            this.f8702u.get(i).mo35585a(pathMotion);
        }
    }

    @NonNull
    /* renamed from: b */
    public TransitionSet m35570b(@NonNull Transition transition) {
        this.f8702u.remove(transition);
        transition.f8677k = null;
        return this;
    }

    /* renamed from: u */
    private void m35541u() {
        C1166a aVar = new C1166a(this);
        Iterator<Transition> it = this.f8702u.iterator();
        while (it.hasNext()) {
            it.next().mo35583a(aVar);
        }
        this.f8700a = this.f8702u.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.transition.TransitionSet$a */
    /* loaded from: classes.dex */
    public static class C1166a extends TransitionListenerAdapter {

        /* renamed from: a */
        TransitionSet f8707a;

        C1166a(TransitionSet transitionSet) {
            this.f8707a = transitionSet;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
        /* renamed from: e */
        public void mo35397e(@NonNull Transition transition) {
            if (!this.f8707a.f8701b) {
                this.f8707a.m35602l();
                this.f8707a.f8701b = true;
            }
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
        /* renamed from: b */
        public void mo6274b(@NonNull Transition transition) {
            TransitionSet transitionSet = this.f8707a;
            transitionSet.f8700a--;
            if (this.f8707a.f8700a == 0) {
                TransitionSet transitionSet2 = this.f8707a;
                transitionSet2.f8701b = false;
                transitionSet2.m35601m();
            }
            transition.mo35571b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void mo35586a(ViewGroup viewGroup, TransitionValuesMaps yVar, TransitionValuesMaps yVar2, ArrayList<TransitionValues> arrayList, ArrayList<TransitionValues> arrayList2) {
        long e = m35609e();
        int size = this.f8702u.size();
        for (int i = 0; i < size; i++) {
            Transition transition = this.f8702u.get(i);
            if (e > 0 && (this.f8703v || i == 0)) {
                long e2 = transition.m35609e();
                if (e2 > 0) {
                    transition.mo35574b(e2 + e);
                } else {
                    transition.mo35574b(e);
                }
            }
            transition.mo35586a(viewGroup, yVar, yVar2, arrayList, arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: g */
    public void mo35545g() {
        if (this.f8702u.isEmpty()) {
            m35602l();
            m35601m();
            return;
        }
        m35541u();
        if (!this.f8703v) {
            for (int i = 1; i < this.f8702u.size(); i++) {
                final Transition transition = this.f8702u.get(i);
                this.f8702u.get(i - 1).mo35583a(new TransitionListenerAdapter() { // from class: androidx.transition.TransitionSet.1
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
                    /* renamed from: b */
                    public void mo6274b(@NonNull Transition transition2) {
                        transition.mo35545g();
                        transition2.mo35571b(this);
                    }
                });
            }
            Transition transition2 = this.f8702u.get(0);
            if (transition2 != null) {
                transition2.mo35545g();
                return;
            }
            return;
        }
        Iterator<Transition> it = this.f8702u.iterator();
        while (it.hasNext()) {
            it.next().mo35545g();
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo17225a(@NonNull TransitionValues xVar) {
        if (m35618b(xVar.f8886b)) {
            Iterator<Transition> it = this.f8702u.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.m35618b(xVar.f8886b)) {
                    next.mo17225a(xVar);
                    xVar.f8887c.add(next);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public void mo17224b(@NonNull TransitionValues xVar) {
        if (m35618b(xVar.f8886b)) {
            Iterator<Transition> it = this.f8702u.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.m35618b(xVar.f8886b)) {
                    next.mo17224b(xVar);
                    xVar.f8887c.add(next);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    /* renamed from: c */
    public void mo35561c(TransitionValues xVar) {
        super.mo35561c(xVar);
        int size = this.f8702u.size();
        for (int i = 0; i < size; i++) {
            this.f8702u.get(i).mo35561c(xVar);
        }
    }

    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: e */
    public void mo35549e(View view) {
        super.mo35549e(view);
        int size = this.f8702u.size();
        for (int i = 0; i < size; i++) {
            this.f8702u.get(i).mo35549e(view);
        }
    }

    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: f */
    public void mo35546f(View view) {
        super.mo35546f(view);
        int size = this.f8702u.size();
        for (int i = 0; i < size; i++) {
            this.f8702u.get(i).mo35546f(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: n */
    public void mo35543n() {
        super.mo35543n();
        int size = this.f8702u.size();
        for (int i = 0; i < size; i++) {
            this.f8702u.get(i).mo35543n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public void mo35572b(ViewGroup viewGroup) {
        super.mo35572b(viewGroup);
        int size = this.f8702u.size();
        for (int i = 0; i < size; i++) {
            this.f8702u.get(i).mo35572b(viewGroup);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public TransitionSet mo35563c(ViewGroup viewGroup) {
        super.mo35563c(viewGroup);
        int size = this.f8702u.size();
        for (int i = 0; i < size; i++) {
            this.f8702u.get(i).mo35563c(viewGroup);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    /* renamed from: d */
    public void mo35551d(boolean z) {
        super.mo35551d(z);
        int size = this.f8702u.size();
        for (int i = 0; i < size; i++) {
            this.f8702u.get(i).mo35551d(z);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo35581a(TransitionPropagation vVar) {
        super.mo35581a(vVar);
        this.f8704w |= 2;
        int size = this.f8702u.size();
        for (int i = 0; i < size; i++) {
            this.f8702u.get(i).mo35581a(vVar);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo35584a(Transition.AbstractC1163c cVar) {
        super.mo35584a(cVar);
        this.f8704w |= 8;
        int size = this.f8702u.size();
        for (int i = 0; i < size; i++) {
            this.f8702u.get(i).mo35584a(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.Transition
    /* renamed from: c */
    public String mo35559c(String str) {
        String c = super.mo35559c(str);
        for (int i = 0; i < this.f8702u.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(c);
            sb.append("\n");
            sb.append(this.f8702u.get(i).mo35559c(str + "  "));
            c = sb.toString();
        }
        return c;
    }

    @Override // androidx.transition.Transition
    /* renamed from: s */
    public Transition clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.f8702u = new ArrayList<>();
        int size = this.f8702u.size();
        for (int i = 0; i < size; i++) {
            transitionSet.m35582a(this.f8702u.get(i).clone());
        }
        return transitionSet;
    }
}
