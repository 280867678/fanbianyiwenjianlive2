package androidx.transition;

import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.TypedArrayUtils;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class TransitionSet extends Transition {

    /* renamed from: M */
    public int f6124M;

    /* renamed from: K */
    public ArrayList<Transition> f6122K = new ArrayList<>();

    /* renamed from: L */
    public boolean f6123L = true;

    /* renamed from: N */
    public boolean f6125N = false;

    /* renamed from: O */
    public int f6126O = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class TransitionSetListener extends TransitionListenerAdapter {

        /* renamed from: a */
        public TransitionSet f6128a;

        public TransitionSetListener(TransitionSet transitionSet) {
            this.f6128a = transitionSet;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* renamed from: b */
        public void mo19290b(@NonNull Transition transition) {
            TransitionSet transitionSet = this.f6128a;
            if (!transitionSet.f6125N) {
                transitionSet.m36495r();
                this.f6128a.f6125N = true;
            }
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* renamed from: d */
        public void mo7452d(@NonNull Transition transition) {
            TransitionSet transitionSet = this.f6128a;
            transitionSet.f6124M--;
            if (transitionSet.f6124M == 0) {
                transitionSet.f6125N = false;
                transitionSet.m36530a();
            }
            transition.mo36476b(this);
        }
    }

    public TransitionSet() {
    }

    @NonNull
    /* renamed from: c */
    public TransitionSet m36472c(int i) {
        if (i == 0) {
            this.f6123L = true;
        } else if (i == 1) {
            this.f6123L = false;
        } else {
            throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: e */
    public void mo36469e(View view) {
        super.mo36469e(view);
        int size = this.f6122K.size();
        for (int i = 0; i < size; i++) {
            this.f6122K.get(i).mo36469e(view);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: q */
    public void mo36468q() {
        if (this.f6122K.isEmpty()) {
            m36495r();
            m36530a();
            return;
        }
        m36466t();
        if (!this.f6123L) {
            for (int i = 1; i < this.f6122K.size(); i++) {
                final Transition transition = this.f6122K.get(i);
                this.f6122K.get(i - 1).mo36481a(new TransitionListenerAdapter() { // from class: androidx.transition.TransitionSet.1
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    /* renamed from: d */
                    public void mo7452d(@NonNull Transition transition2) {
                        transition.mo36468q();
                        transition2.mo36476b(this);
                    }
                });
            }
            Transition transition2 = this.f6122K.get(0);
            if (transition2 != null) {
                transition2.mo36468q();
                return;
            }
            return;
        }
        Iterator<Transition> it = this.f6122K.iterator();
        while (it.hasNext()) {
            it.next().mo36468q();
        }
    }

    /* renamed from: s */
    public int m36467s() {
        return this.f6122K.size();
    }

    /* renamed from: t */
    public final void m36466t() {
        TransitionSetListener transitionSetListener = new TransitionSetListener(this);
        Iterator<Transition> it = this.f6122K.iterator();
        while (it.hasNext()) {
            it.next().mo36481a(transitionSetListener);
        }
        this.f6124M = this.f6122K.size();
    }

    @Override // androidx.transition.Transition
    public Transition clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.f6122K = new ArrayList<>();
        int size = this.f6122K.size();
        for (int i = 0; i < size; i++) {
            transitionSet.m36475b(this.f6122K.get(i).clone());
        }
        return transitionSet;
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* renamed from: d */
    public TransitionSet mo36470d(@NonNull View view) {
        for (int i = 0; i < this.f6122K.size(); i++) {
            this.f6122K.get(i).mo36470d(view);
        }
        super.mo36470d(view);
        return this;
    }

    /* renamed from: b */
    public final void m36475b(@NonNull Transition transition) {
        this.f6122K.add(transition);
        transition.f6100u = this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: c */
    public void mo7449c(@NonNull TransitionValues transitionValues) {
        if (m36512b(transitionValues.f6136b)) {
            Iterator<Transition> it = this.f6122K.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.m36512b(transitionValues.f6136b)) {
                    next.mo7449c(transitionValues);
                    transitionValues.f6137c.add(next);
                }
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public TransitionSet m36480a(@NonNull Transition transition) {
        m36475b(transition);
        long j = this.f6085f;
        if (j >= 0) {
            transition.mo36486a(j);
        }
        if ((this.f6126O & 1) != 0) {
            transition.mo36485a(m36505f());
        }
        if ((this.f6126O & 2) != 0) {
            transition.mo36479a(m36502i());
        }
        if ((this.f6126O & 4) != 0) {
            transition.mo19338a(m36503h());
        }
        if ((this.f6126O & 8) != 0) {
            transition.mo36482a(m36506e());
        }
        return this;
    }

    @Nullable
    /* renamed from: b */
    public Transition m36478b(int i) {
        if (i < 0 || i >= this.f6122K.size()) {
            return null;
        }
        return this.f6122K.get(i);
    }

    @SuppressLint({"RestrictedApi"})
    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f6067i);
        m36472c(TypedArrayUtils.m40058b(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* renamed from: b */
    public TransitionSet mo36477b(long j) {
        super.mo36477b(j);
        return this;
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* renamed from: b */
    public TransitionSet mo36476b(@NonNull Transition.TransitionListener transitionListener) {
        super.mo36476b(transitionListener);
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public void mo36474b(TransitionValues transitionValues) {
        super.mo36474b(transitionValues);
        int size = this.f6122K.size();
        for (int i = 0; i < size; i++) {
            this.f6122K.get(i).mo36474b(transitionValues);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: c */
    public void mo36471c(View view) {
        super.mo36471c(view);
        int size = this.f6122K.size();
        for (int i = 0; i < size; i++) {
            this.f6122K.get(i).mo36471c(view);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public String mo36473b(String str) {
        String b = super.mo36473b(str);
        for (int i = 0; i < this.f6122K.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append("\n");
            sb.append(this.f6122K.get(i).mo36473b(str + "  "));
            b = sb.toString();
        }
        return b;
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* renamed from: a */
    public TransitionSet mo36486a(long j) {
        ArrayList<Transition> arrayList;
        super.mo36486a(j);
        if (this.f6085f >= 0 && (arrayList = this.f6122K) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f6122K.get(i).mo36486a(j);
            }
        }
        return this;
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* renamed from: a */
    public TransitionSet mo36485a(@Nullable TimeInterpolator timeInterpolator) {
        this.f6126O |= 1;
        ArrayList<Transition> arrayList = this.f6122K;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f6122K.get(i).mo36485a(timeInterpolator);
            }
        }
        super.mo36485a(timeInterpolator);
        return this;
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* renamed from: a */
    public TransitionSet mo36484a(@NonNull View view) {
        for (int i = 0; i < this.f6122K.size(); i++) {
            this.f6122K.get(i).mo36484a(view);
        }
        super.mo36484a(view);
        return this;
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* renamed from: a */
    public TransitionSet mo36481a(@NonNull Transition.TransitionListener transitionListener) {
        super.mo36481a(transitionListener);
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo19338a(PathMotion pathMotion) {
        super.mo19338a(pathMotion);
        this.f6126O |= 4;
        if (this.f6122K != null) {
            for (int i = 0; i < this.f6122K.size(); i++) {
                this.f6122K.get(i).mo19338a(pathMotion);
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo36483a(ViewGroup viewGroup, TransitionValuesMaps transitionValuesMaps, TransitionValuesMaps transitionValuesMaps2, ArrayList<TransitionValues> arrayList, ArrayList<TransitionValues> arrayList2) {
        long k = m36500k();
        int size = this.f6122K.size();
        for (int i = 0; i < size; i++) {
            Transition transition = this.f6122K.get(i);
            if (k > 0 && (this.f6123L || i == 0)) {
                long k2 = transition.m36500k();
                if (k2 > 0) {
                    transition.mo36477b(k2 + k);
                } else {
                    transition.mo36477b(k);
                }
            }
            transition.mo36483a(viewGroup, transitionValuesMaps, transitionValuesMaps2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo7450a(@NonNull TransitionValues transitionValues) {
        if (m36512b(transitionValues.f6136b)) {
            Iterator<Transition> it = this.f6122K.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.m36512b(transitionValues.f6136b)) {
                    next.mo7450a(transitionValues);
                    transitionValues.f6137c.add(next);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo36479a(TransitionPropagation transitionPropagation) {
        super.mo36479a(transitionPropagation);
        this.f6126O |= 2;
        int size = this.f6122K.size();
        for (int i = 0; i < size; i++) {
            this.f6122K.get(i).mo36479a(transitionPropagation);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo36482a(Transition.EpicenterCallback epicenterCallback) {
        super.mo36482a(epicenterCallback);
        this.f6126O |= 8;
        int size = this.f6122K.size();
        for (int i = 0; i < size; i++) {
            this.f6122K.get(i).mo36482a(epicenterCallback);
        }
    }
}
