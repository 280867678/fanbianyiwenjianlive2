package android.support.p014d;

import android.graphics.Rect;
import android.support.p014d.Transition;
import android.support.p025v4.app.FragmentTransitionImpl;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* renamed from: android.support.d.e */
/* loaded from: classes.dex */
public class FragmentTransitionSupport extends FragmentTransitionImpl {
    @Override // android.support.p025v4.app.FragmentTransitionImpl
    /* renamed from: a */
    public boolean mo24558a(Object obj) {
        return obj instanceof Transition;
    }

    @Override // android.support.p025v4.app.FragmentTransitionImpl
    /* renamed from: b */
    public Object mo24543b(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // android.support.p025v4.app.FragmentTransitionImpl
    /* renamed from: c */
    public Object mo24538c(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet qVar = new TransitionSet();
        qVar.m25693a((Transition) obj);
        return qVar;
    }

    @Override // android.support.p025v4.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo24555a(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet qVar = (TransitionSet) obj;
        List<View> g = qVar.m25720g();
        g.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            m24547a(g, arrayList.get(i));
        }
        g.add(view);
        arrayList.add(view);
        mo24552a(qVar, arrayList);
    }

    @Override // android.support.p025v4.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo24556a(Object obj, View view) {
        if (view != null) {
            final Rect rect = new Rect();
            m24563a(view, rect);
            ((Transition) obj).mo25695a(new Transition.AbstractC0094b() { // from class: android.support.d.e.1
            });
        }
    }

    @Override // android.support.p025v4.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo24552a(Object obj, ArrayList<View> arrayList) {
        Transition mVar = (Transition) obj;
        if (mVar != null) {
            int i = 0;
            if (mVar instanceof TransitionSet) {
                TransitionSet qVar = (TransitionSet) mVar;
                int q = qVar.m25670q();
                while (i < q) {
                    mo24552a(qVar.m25688b(i), arrayList);
                    i++;
                }
            } else if (!m25753a(mVar) && m24548a((List) mVar.m25720g())) {
                int size = arrayList.size();
                while (i < size) {
                    mVar.mo25683b(arrayList.get(i));
                    i++;
                }
            }
        }
    }

    /* renamed from: a */
    private static boolean m25753a(Transition mVar) {
        return !m24548a((List) mVar.m25721f()) || !m24548a((List) mVar.m25719h()) || !m24548a((List) mVar.m25718i());
    }

    @Override // android.support.p025v4.app.FragmentTransitionImpl
    /* renamed from: a */
    public Object mo24554a(Object obj, Object obj2, Object obj3) {
        TransitionSet qVar = new TransitionSet();
        if (obj != null) {
            qVar.m25693a((Transition) obj);
        }
        if (obj2 != null) {
            qVar.m25693a((Transition) obj2);
        }
        if (obj3 != null) {
            qVar.m25693a((Transition) obj3);
        }
        return qVar;
    }

    @Override // android.support.p025v4.app.FragmentTransitionImpl
    /* renamed from: b */
    public void mo24541b(Object obj, final View view, final ArrayList<View> arrayList) {
        ((Transition) obj).mo25694a(new Transition.AbstractC0095c() { // from class: android.support.d.e.2
            @Override // android.support.p014d.Transition.AbstractC0095c
            /* renamed from: b */
            public void mo25709b(Transition mVar) {
            }

            @Override // android.support.p014d.Transition.AbstractC0095c
            /* renamed from: c */
            public void mo25708c(Transition mVar) {
            }

            @Override // android.support.p014d.Transition.AbstractC0095c
            /* renamed from: d */
            public void mo25667d(Transition mVar) {
            }

            @Override // android.support.p014d.Transition.AbstractC0095c
            /* renamed from: a */
            public void mo25668a(Transition mVar) {
                mVar.mo25685b(this);
                view.setVisibility(8);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((View) arrayList.get(i)).setVisibility(0);
                }
            }
        });
    }

    @Override // android.support.p025v4.app.FragmentTransitionImpl
    /* renamed from: b */
    public Object mo24540b(Object obj, Object obj2, Object obj3) {
        Transition mVar = (Transition) obj;
        Transition mVar2 = (Transition) obj2;
        Transition mVar3 = (Transition) obj3;
        if (mVar != null && mVar2 != null) {
            mVar = new TransitionSet().m25693a(mVar).m25693a(mVar2).m25699a(1);
        } else if (mVar == null) {
            mVar = mVar2 != null ? mVar2 : null;
        }
        if (mVar3 == null) {
            return mVar;
        }
        TransitionSet qVar = new TransitionSet();
        if (mVar != null) {
            qVar.m25693a(mVar);
        }
        qVar.m25693a(mVar3);
        return qVar;
    }

    @Override // android.support.p025v4.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo24560a(ViewGroup viewGroup, Object obj) {
        TransitionManager.m25706a(viewGroup, (Transition) obj);
    }

    @Override // android.support.p025v4.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo24553a(Object obj, final Object obj2, final ArrayList<View> arrayList, final Object obj3, final ArrayList<View> arrayList2, final Object obj4, final ArrayList<View> arrayList3) {
        ((Transition) obj).mo25694a(new Transition.AbstractC0095c() { // from class: android.support.d.e.3
            @Override // android.support.p014d.Transition.AbstractC0095c
            /* renamed from: a */
            public void mo25668a(Transition mVar) {
            }

            @Override // android.support.p014d.Transition.AbstractC0095c
            /* renamed from: b */
            public void mo25709b(Transition mVar) {
            }

            @Override // android.support.p014d.Transition.AbstractC0095c
            /* renamed from: c */
            public void mo25708c(Transition mVar) {
            }

            @Override // android.support.p014d.Transition.AbstractC0095c
            /* renamed from: d */
            public void mo25667d(Transition mVar) {
                Object obj5 = obj2;
                if (obj5 != null) {
                    FragmentTransitionSupport.this.mo24539b(obj5, arrayList, (ArrayList<View>) null);
                }
                Object obj6 = obj3;
                if (obj6 != null) {
                    FragmentTransitionSupport.this.mo24539b(obj6, arrayList2, (ArrayList<View>) null);
                }
                Object obj7 = obj4;
                if (obj7 != null) {
                    FragmentTransitionSupport.this.mo24539b(obj7, arrayList3, (ArrayList<View>) null);
                }
            }
        });
    }

    @Override // android.support.p025v4.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo24551a(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet qVar = (TransitionSet) obj;
        if (qVar != null) {
            qVar.m25720g().clear();
            qVar.m25720g().addAll(arrayList2);
            mo24539b((Object) qVar, arrayList, arrayList2);
        }
    }

    @Override // android.support.p025v4.app.FragmentTransitionImpl
    /* renamed from: b */
    public void mo24539b(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        Transition mVar = (Transition) obj;
        int i = 0;
        if (mVar instanceof TransitionSet) {
            TransitionSet qVar = (TransitionSet) mVar;
            int q = qVar.m25670q();
            while (i < q) {
                mo24539b((Object) qVar.m25688b(i), arrayList, arrayList2);
                i++;
            }
        } else if (!m25753a(mVar)) {
            List<View> g = mVar.m25720g();
            if (g.size() == arrayList.size() && g.containsAll(arrayList)) {
                int size = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size) {
                    mVar.mo25683b(arrayList2.get(i));
                    i++;
                }
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    mVar.mo25679c(arrayList.get(size2));
                }
            }
        }
    }

    @Override // android.support.p025v4.app.FragmentTransitionImpl
    /* renamed from: b */
    public void mo24542b(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).mo25683b(view);
        }
    }

    @Override // android.support.p025v4.app.FragmentTransitionImpl
    /* renamed from: c */
    public void mo24537c(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).mo25679c(view);
        }
    }

    @Override // android.support.p025v4.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo24557a(Object obj, final Rect rect) {
        if (obj != null) {
            ((Transition) obj).mo25695a(new Transition.AbstractC0094b() { // from class: android.support.d.e.4
            });
        }
    }
}
