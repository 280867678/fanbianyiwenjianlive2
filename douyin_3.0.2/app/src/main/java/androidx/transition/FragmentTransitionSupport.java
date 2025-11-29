package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.FragmentTransitionImpl;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.transition.d */
/* loaded from: classes.dex */
public class FragmentTransitionSupport extends FragmentTransitionImpl {
    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public boolean mo31474a(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: b */
    public Object mo31466b(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: c */
    public Object mo31461c(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.m31596a((Transition) obj);
        return transitionSet;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo31471a(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> i = transitionSet.m31619i();
        i.clear();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            m33781a(i, arrayList.get(i2));
        }
        i.add(view);
        arrayList.add(view);
        mo31468a(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo31472a(Object obj, View view) {
        if (view != null) {
            final Rect rect = new Rect();
            m33788a(view, rect);
            ((Transition) obj).mo31598a(new Transition.AbstractC1002c() { // from class: androidx.transition.d.1
                @Override // androidx.transition.Transition.AbstractC1002c
                /* renamed from: a */
                public Rect mo31459a(@NonNull Transition transition) {
                    return rect;
                }
            });
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo31468a(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition != null) {
            int i = 0;
            if (transition instanceof TransitionSet) {
                TransitionSet transitionSet = (TransitionSet) transition;
                int c = transitionSet.m31581c();
                while (i < c) {
                    mo31468a(transitionSet.m31572d(i), arrayList);
                    i++;
                }
            } else if (!m31475a(transition) && m33782a((List) transition.m31619i())) {
                int size = arrayList.size();
                while (i < size) {
                    transition.mo31578c(arrayList.get(i));
                    i++;
                }
            }
        }
    }

    /* renamed from: a */
    private static boolean m31475a(Transition transition) {
        return !m33782a((List) transition.m31620h()) || !m33782a((List) transition.m31618j()) || !m33782a((List) transition.m31617k());
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public Object mo31470a(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.m31596a((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.m31596a((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.m31596a((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: b */
    public void mo31464b(Object obj, final View view, final ArrayList<View> arrayList) {
        ((Transition) obj).mo31597a(new Transition.AbstractC1003d() { // from class: androidx.transition.d.2
            @Override // androidx.transition.Transition.AbstractC1003d
            /* renamed from: a */
            public void mo31414a(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.AbstractC1003d
            /* renamed from: c */
            public void mo31413c(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.AbstractC1003d
            /* renamed from: d */
            public void mo31412d(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.AbstractC1003d
            /* renamed from: e */
            public void mo31411e(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.AbstractC1003d
            /* renamed from: b */
            public void mo10581b(@NonNull Transition transition) {
                transition.mo31585b(this);
                view.setVisibility(8);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((View) arrayList.get(i)).setVisibility(0);
                }
            }
        });
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: b */
    public Object mo31463b(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            transition = new TransitionSet().m31596a(transition).m31596a(transition2).m31606a(1);
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 == null) {
            return transition;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (transition != null) {
            transitionSet.m31596a(transition);
        }
        transitionSet.m31596a(transition3);
        return transitionSet;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo31476a(ViewGroup viewGroup, Object obj) {
        TransitionManager.m31408a(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo31469a(Object obj, final Object obj2, final ArrayList<View> arrayList, final Object obj3, final ArrayList<View> arrayList2, final Object obj4, final ArrayList<View> arrayList3) {
        ((Transition) obj).mo31597a(new Transition.AbstractC1003d() { // from class: androidx.transition.d.3
            @Override // androidx.transition.Transition.AbstractC1003d
            /* renamed from: a */
            public void mo31414a(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.AbstractC1003d
            /* renamed from: b */
            public void mo10581b(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.AbstractC1003d
            /* renamed from: c */
            public void mo31413c(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.AbstractC1003d
            /* renamed from: d */
            public void mo31412d(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.AbstractC1003d
            /* renamed from: e */
            public void mo31411e(@NonNull Transition transition) {
                Object obj5 = obj2;
                if (obj5 != null) {
                    FragmentTransitionSupport.this.mo31462b(obj5, arrayList, (ArrayList<View>) null);
                }
                Object obj6 = obj3;
                if (obj6 != null) {
                    FragmentTransitionSupport.this.mo31462b(obj6, arrayList2, (ArrayList<View>) null);
                }
                Object obj7 = obj4;
                if (obj7 != null) {
                    FragmentTransitionSupport.this.mo31462b(obj7, arrayList3, (ArrayList<View>) null);
                }
            }
        });
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo31467a(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.m31619i().clear();
            transitionSet.m31619i().addAll(arrayList2);
            mo31462b((Object) transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: b */
    public void mo31462b(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int c = transitionSet.m31581c();
            while (i < c) {
                mo31462b((Object) transitionSet.m31572d(i), arrayList, arrayList2);
                i++;
            }
        } else if (!m31475a(transition)) {
            List<View> i2 = transition.m31619i();
            if (i2.size() == arrayList.size() && i2.containsAll(arrayList)) {
                int size = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size) {
                    transition.mo31578c(arrayList2.get(i));
                    i++;
                }
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    transition.mo31570d(arrayList.get(size2));
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: b */
    public void mo31465b(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).mo31578c(view);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: c */
    public void mo31460c(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).mo31570d(view);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo31473a(Object obj, final Rect rect) {
        if (obj != null) {
            ((Transition) obj).mo31598a(new Transition.AbstractC1002c() { // from class: androidx.transition.d.4
                @Override // androidx.transition.Transition.AbstractC1002c
                /* renamed from: a */
                public Rect mo31459a(@NonNull Transition transition) {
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
