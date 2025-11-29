package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentTransitionImpl;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.List;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public class FragmentTransitionSupport extends FragmentTransitionImpl {
    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public boolean mo36587a(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: b */
    public Object mo36579b(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: c */
    public Object mo36574c(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.m36480a((Transition) obj);
        return transitionSet;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo36581a(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition != null) {
            int i = 0;
            if (transition instanceof TransitionSet) {
                TransitionSet transitionSet = (TransitionSet) transition;
                int s = transitionSet.m36467s();
                while (i < s) {
                    mo36581a(transitionSet.m36478b(i), arrayList);
                    i++;
                }
            } else if (!m36588a(transition) && FragmentTransitionImpl.m38326a((List) transition.m36496o())) {
                int size = arrayList.size();
                while (i < size) {
                    transition.mo36484a(arrayList.get(i));
                    i++;
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: b */
    public void mo36577b(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> o = transitionSet.m36496o();
        o.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            FragmentTransitionImpl.m38325a(o, arrayList.get(i));
        }
        o.add(view);
        arrayList.add(view);
        mo36581a(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: c */
    public void mo36573c(Object obj, View view) {
        if (view != null) {
            final Rect rect = new Rect();
            m38333a(view, rect);
            ((Transition) obj).mo36482a(new Transition.EpicenterCallback() { // from class: androidx.transition.FragmentTransitionSupport.1
                @Override // androidx.transition.Transition.EpicenterCallback
                /* renamed from: a */
                public Rect mo36494a(@NonNull Transition transition) {
                    return rect;
                }
            });
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: b */
    public Object mo36576b(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.m36480a((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.m36480a((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.m36480a((Transition) obj3);
        }
        return transitionSet;
    }

    /* renamed from: a */
    public static boolean m36588a(Transition transition) {
        return !FragmentTransitionImpl.m38326a((List) transition.m36499l()) || !FragmentTransitionImpl.m38326a((List) transition.m36498m()) || !FragmentTransitionImpl.m38326a((List) transition.m36497n());
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: b */
    public void mo36575b(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.m36496o().clear();
            transitionSet.m36496o().addAll(arrayList2);
            mo36580a((Object) transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo36584a(Object obj, final View view, final ArrayList<View> arrayList) {
        ((Transition) obj).mo36481a(new Transition.TransitionListener() { // from class: androidx.transition.FragmentTransitionSupport.2
            @Override // androidx.transition.Transition.TransitionListener
            /* renamed from: a */
            public void mo7465a(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            /* renamed from: b */
            public void mo19290b(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            /* renamed from: c */
            public void mo7464c(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            /* renamed from: d */
            public void mo7452d(@NonNull Transition transition) {
                transition.mo36476b(this);
                view.setVisibility(8);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((View) arrayList.get(i)).setVisibility(0);
                }
            }

            @Override // androidx.transition.Transition.TransitionListener
            /* renamed from: e */
            public void mo19289e(@NonNull Transition transition) {
            }
        });
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public Object mo36583a(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            transition = new TransitionSet().m36480a(transition).m36480a(transition2).m36472c(1);
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 == null) {
            return transition;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (transition != null) {
            transitionSet.m36480a(transition);
        }
        transitionSet.m36480a(transition3);
        return transitionSet;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: b */
    public void mo36578b(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).mo36470d(view);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo36589a(ViewGroup viewGroup, Object obj) {
        TransitionManager.m36491a(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo36582a(Object obj, final Object obj2, final ArrayList<View> arrayList, final Object obj3, final ArrayList<View> arrayList2, final Object obj4, final ArrayList<View> arrayList3) {
        ((Transition) obj).mo36481a(new TransitionListenerAdapter() { // from class: androidx.transition.FragmentTransitionSupport.3
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            /* renamed from: b */
            public void mo19290b(@NonNull Transition transition) {
                Object obj5 = obj2;
                if (obj5 != null) {
                    FragmentTransitionSupport.this.mo36580a(obj5, arrayList, (ArrayList<View>) null);
                }
                Object obj6 = obj3;
                if (obj6 != null) {
                    FragmentTransitionSupport.this.mo36580a(obj6, arrayList2, (ArrayList<View>) null);
                }
                Object obj7 = obj4;
                if (obj7 != null) {
                    FragmentTransitionSupport.this.mo36580a(obj7, arrayList3, (ArrayList<View>) null);
                }
            }

            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            /* renamed from: d */
            public void mo7452d(@NonNull Transition transition) {
                transition.mo36476b(this);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo36580a(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int s = transitionSet.m36467s();
            while (i < s) {
                mo36580a((Object) transitionSet.m36478b(i), arrayList, arrayList2);
                i++;
            }
        } else if (!m36588a(transition)) {
            List<View> o = transition.m36496o();
            if (o.size() == arrayList.size() && o.containsAll(arrayList)) {
                int size = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size) {
                    transition.mo36484a(arrayList2.get(i));
                    i++;
                }
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    transition.mo36470d(arrayList.get(size2));
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo36585a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).mo36484a(view);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo36586a(Object obj, final Rect rect) {
        if (obj != null) {
            ((Transition) obj).mo36482a(new Transition.EpicenterCallback() { // from class: androidx.transition.FragmentTransitionSupport.4
                @Override // androidx.transition.Transition.EpicenterCallback
                /* renamed from: a */
                public Rect mo36494a(@NonNull Transition transition) {
                    Rect rect2 = rect;
                    if (rect2 == null || rect2.isEmpty()) {
                        return null;
                    }
                    return rect;
                }
            });
        }
    }
}
