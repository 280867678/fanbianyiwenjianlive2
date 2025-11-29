package android.support.p014d;

import android.animation.TimeInterpolator;
import android.support.p014d.Transition;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: android.support.d.q */
/* loaded from: classes.dex */
public class TransitionSet extends Transition {

    /* renamed from: h */
    int f795h;

    /* renamed from: j */
    private ArrayList<Transition> f797j = new ArrayList<>();

    /* renamed from: k */
    private boolean f798k = true;

    /* renamed from: i */
    boolean f796i = false;

    /* renamed from: l */
    private int f799l = 0;

    /* renamed from: a */
    public TransitionSet m25699a(int i) {
        switch (i) {
            case 0:
                this.f798k = true;
                break;
            case 1:
                this.f798k = false;
                break;
            default:
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
        }
        return this;
    }

    /* renamed from: a */
    public TransitionSet m25693a(Transition mVar) {
        this.f797j.add(mVar);
        mVar.f759d = this;
        if (this.f756a >= 0) {
            mVar.mo25698a(this.f756a);
        }
        if ((this.f799l & 1) != 0) {
            mVar.mo25697a(m25722d());
        }
        if ((this.f799l & 2) != 0) {
            mVar.mo25692a(m25713n());
        }
        if ((this.f799l & 4) != 0) {
            mVar.mo25696a(m25715l());
        }
        if ((this.f799l & 8) != 0) {
            mVar.mo25695a(m25714m());
        }
        return this;
    }

    /* renamed from: q */
    public int m25670q() {
        return this.f797j.size();
    }

    /* renamed from: b */
    public Transition m25688b(int i) {
        if (i < 0 || i >= this.f797j.size()) {
            return null;
        }
        return this.f797j.get(i);
    }

    /* renamed from: c */
    public TransitionSet mo25698a(long j) {
        super.mo25698a(j);
        if (this.f756a >= 0) {
            int size = this.f797j.size();
            for (int i = 0; i < size; i++) {
                this.f797j.get(i).mo25698a(j);
            }
        }
        return this;
    }

    /* renamed from: d */
    public TransitionSet mo25687b(long j) {
        return (TransitionSet) super.mo25687b(j);
    }

    /* renamed from: b */
    public TransitionSet mo25697a(TimeInterpolator timeInterpolator) {
        this.f799l |= 1;
        ArrayList<Transition> arrayList = this.f797j;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f797j.get(i).mo25697a(timeInterpolator);
            }
        }
        return (TransitionSet) super.mo25697a(timeInterpolator);
    }

    /* renamed from: f */
    public TransitionSet mo25683b(View view) {
        for (int i = 0; i < this.f797j.size(); i++) {
            this.f797j.get(i).mo25683b(view);
        }
        return (TransitionSet) super.mo25683b(view);
    }

    /* renamed from: c */
    public TransitionSet mo25694a(Transition.AbstractC0095c cVar) {
        return (TransitionSet) super.mo25694a(cVar);
    }

    /* renamed from: g */
    public TransitionSet mo25679c(View view) {
        for (int i = 0; i < this.f797j.size(); i++) {
            this.f797j.get(i).mo25679c(view);
        }
        return (TransitionSet) super.mo25679c(view);
    }

    /* renamed from: d */
    public TransitionSet mo25685b(Transition.AbstractC0095c cVar) {
        return (TransitionSet) super.mo25685b(cVar);
    }

    @Override // android.support.p014d.Transition
    /* renamed from: a */
    public void mo25696a(PathMotion gVar) {
        super.mo25696a(gVar);
        this.f799l |= 4;
        for (int i = 0; i < this.f797j.size(); i++) {
            this.f797j.get(i).mo25696a(gVar);
        }
    }

    /* renamed from: r */
    private void m25669r() {
        C0099a aVar = new C0099a(this);
        Iterator<Transition> it2 = this.f797j.iterator();
        while (it2.hasNext()) {
            it2.next().mo25694a(aVar);
        }
        this.f795h = this.f797j.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TransitionSet.java */
    /* renamed from: android.support.d.q$a */
    /* loaded from: classes.dex */
    public static class C0099a extends TransitionListenerAdapter {

        /* renamed from: a */
        TransitionSet f802a;

        C0099a(TransitionSet qVar) {
            this.f802a = qVar;
        }

        @Override // android.support.p014d.TransitionListenerAdapter, android.support.p014d.Transition.AbstractC0095c
        /* renamed from: d */
        public void mo25667d(Transition mVar) {
            if (!this.f802a.f796i) {
                this.f802a.m25717j();
                this.f802a.f796i = true;
            }
        }

        @Override // android.support.p014d.TransitionListenerAdapter, android.support.p014d.Transition.AbstractC0095c
        /* renamed from: a */
        public void mo25668a(Transition mVar) {
            TransitionSet qVar = this.f802a;
            qVar.f795h--;
            if (this.f802a.f795h == 0) {
                TransitionSet qVar2 = this.f802a;
                qVar2.f796i = false;
                qVar2.m25716k();
            }
            mVar.mo25685b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p014d.Transition
    /* renamed from: a */
    public void mo25690a(ViewGroup viewGroup, TransitionValuesMaps tVar, TransitionValuesMaps tVar2, ArrayList<TransitionValues> arrayList, ArrayList<TransitionValues> arrayList2) {
        long c = m25724c();
        int size = this.f797j.size();
        for (int i = 0; i < size; i++) {
            Transition mVar = this.f797j.get(i);
            if (c > 0 && (this.f798k || i == 0)) {
                long c2 = mVar.m25724c();
                if (c2 > 0) {
                    mVar.mo25687b(c2 + c);
                } else {
                    mVar.mo25687b(c);
                }
            }
            mVar.mo25690a(viewGroup, tVar, tVar2, arrayList, arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p014d.Transition
    /* renamed from: e */
    public void mo25675e() {
        if (this.f797j.isEmpty()) {
            m25717j();
            m25716k();
            return;
        }
        m25669r();
        if (!this.f798k) {
            for (int i = 1; i < this.f797j.size(); i++) {
                final Transition mVar = this.f797j.get(i);
                this.f797j.get(i - 1).mo25694a(new TransitionListenerAdapter() { // from class: android.support.d.q.1
                    @Override // android.support.p014d.TransitionListenerAdapter, android.support.p014d.Transition.AbstractC0095c
                    /* renamed from: a */
                    public void mo25668a(Transition mVar2) {
                        mVar.mo25675e();
                        mVar2.mo25685b(this);
                    }
                });
            }
            Transition mVar2 = this.f797j.get(0);
            if (mVar2 != null) {
                mVar2.mo25675e();
                return;
            }
            return;
        }
        Iterator<Transition> it2 = this.f797j.iterator();
        while (it2.hasNext()) {
            it2.next().mo25675e();
        }
    }

    @Override // android.support.p014d.Transition
    /* renamed from: a */
    public void mo25691a(TransitionValues sVar) {
        if (m25733a(sVar.f807b)) {
            Iterator<Transition> it2 = this.f797j.iterator();
            while (it2.hasNext()) {
                Transition next = it2.next();
                if (next.m25733a(sVar.f807b)) {
                    next.mo25691a(sVar);
                    sVar.f808c.add(next);
                }
            }
        }
    }

    @Override // android.support.p014d.Transition
    /* renamed from: b */
    public void mo25684b(TransitionValues sVar) {
        if (m25733a(sVar.f807b)) {
            Iterator<Transition> it2 = this.f797j.iterator();
            while (it2.hasNext()) {
                Transition next = it2.next();
                if (next.m25733a(sVar.f807b)) {
                    next.mo25684b(sVar);
                    sVar.f808c.add(next);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.p014d.Transition
    /* renamed from: c */
    public void mo25680c(TransitionValues sVar) {
        super.mo25680c(sVar);
        int size = this.f797j.size();
        for (int i = 0; i < size; i++) {
            this.f797j.get(i).mo25680c(sVar);
        }
    }

    @Override // android.support.p014d.Transition
    /* renamed from: d */
    public void mo25676d(View view) {
        super.mo25676d(view);
        int size = this.f797j.size();
        for (int i = 0; i < size; i++) {
            this.f797j.get(i).mo25676d(view);
        }
    }

    @Override // android.support.p014d.Transition
    /* renamed from: e */
    public void mo25674e(View view) {
        super.mo25674e(view);
        int size = this.f797j.size();
        for (int i = 0; i < size; i++) {
            this.f797j.get(i).mo25674e(view);
        }
    }

    @Override // android.support.p014d.Transition
    /* renamed from: a */
    public void mo25692a(TransitionPropagation pVar) {
        super.mo25692a(pVar);
        this.f799l |= 2;
        int size = this.f797j.size();
        for (int i = 0; i < size; i++) {
            this.f797j.get(i).mo25692a(pVar);
        }
    }

    @Override // android.support.p014d.Transition
    /* renamed from: a */
    public void mo25695a(Transition.AbstractC0094b bVar) {
        super.mo25695a(bVar);
        this.f799l |= 8;
        int size = this.f797j.size();
        for (int i = 0; i < size; i++) {
            this.f797j.get(i).mo25695a(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.p014d.Transition
    /* renamed from: a */
    public String mo25689a(String str) {
        String a = super.mo25689a(str);
        for (int i = 0; i < this.f797j.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(a);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            sb.append(this.f797j.get(i).mo25689a(str + "  "));
            a = sb.toString();
        }
        return a;
    }

    @Override // android.support.p014d.Transition
    /* renamed from: o */
    public Transition clone() {
        TransitionSet qVar = (TransitionSet) super.clone();
        qVar.f797j = new ArrayList<>();
        int size = this.f797j.size();
        for (int i = 0; i < size; i++) {
            qVar.m25693a(this.f797j.get(i).clone());
        }
        return qVar;
    }
}
