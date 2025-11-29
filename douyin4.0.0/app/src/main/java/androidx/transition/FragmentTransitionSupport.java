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
    public boolean mo35460a(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: b */
    public Object mo35452b(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: c */
    public Object mo35447c(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.m35582a((Transition) obj);
        return transitionSet;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo35457a(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> i = transitionSet.m35605i();
        i.clear();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            m37459a(i, arrayList.get(i2));
        }
        i.add(view);
        arrayList.add(view);
        mo35454a(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo35458a(Object obj, View view) {
        if (view != null) {
            final Rect rect = new Rect();
            m37466a(view, rect);
            ((Transition) obj).mo35584a(new Transition.AbstractC1163c() { // from class: androidx.transition.d.1
                @Override // androidx.transition.Transition.AbstractC1163c
                /* renamed from: a */
                public Rect mo35445a(@NonNull Transition transition) {
                    return rect;
                }
            });
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo35454a(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition != null) {
            int i = 0;
            if (transition instanceof TransitionSet) {
                TransitionSet transitionSet = (TransitionSet) transition;
                int c = transitionSet.m35567c();
                while (i < c) {
                    mo35454a(transitionSet.m35558d(i), arrayList);
                    i++;
                }
            } else if (!m35461a(transition) && m37460a((List) transition.m35605i())) {
                int size = arrayList.size();
                while (i < size) {
                    transition.mo35564c(arrayList.get(i));
                    i++;
                }
            }
        }
    }

    /* renamed from: a */
    private static boolean m35461a(Transition transition) {
        return !m37460a((List) transition.m35606h()) || !m37460a((List) transition.m35604j()) || !m37460a((List) transition.m35603k());
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public Object mo35456a(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.m35582a((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.m35582a((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.m35582a((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: b */
    public void mo35450b(Object obj, final View view, final ArrayList<View> arrayList) {
        ((Transition) obj).mo35583a(new Transition.AbstractC1164d() { // from class: androidx.transition.d.2
            @Override // androidx.transition.Transition.AbstractC1164d
            /* renamed from: a */
            public void mo35400a(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.AbstractC1164d
            /* renamed from: c */
            public void mo35399c(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.AbstractC1164d
            /* renamed from: d */
            public void mo35398d(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.AbstractC1164d
            /* renamed from: e */
            public void mo35397e(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.AbstractC1164d
            /* renamed from: b */
            public void mo6274b(@NonNull Transition transition) {
                transition.mo35571b(this);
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
    public Object mo35449b(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            transition = new TransitionSet().m35582a(transition).m35582a(transition2).m35592a(1);
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 == null) {
            return transition;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (transition != null) {
            transitionSet.m35582a(transition);
        }
        transitionSet.m35582a(transition3);
        return transitionSet;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo35462a(ViewGroup viewGroup, Object obj) {
        TransitionManager.m35394a(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo35455a(Object obj, final Object obj2, final ArrayList<View> arrayList, final Object obj3, final ArrayList<View> arrayList2, final Object obj4, final ArrayList<View> arrayList3) {
        ((Transition) obj).mo35583a(new Transition.AbstractC1164d() { // from class: androidx.transition.d.3
            @Override // androidx.transition.Transition.AbstractC1164d
            /* renamed from: a */
            public void mo35400a(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.AbstractC1164d
            /* renamed from: b */
            public void mo6274b(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.AbstractC1164d
            /* renamed from: c */
            public void mo35399c(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.AbstractC1164d
            /* renamed from: d */
            public void mo35398d(@NonNull Transition transition) {
            }

            @Override // androidx.transition.Transition.AbstractC1164d
            /* renamed from: e */
            public void mo35397e(@NonNull Transition transition) {
                Object obj5 = obj2;
                if (obj5 != null) {
                    FragmentTransitionSupport.this.mo35448b(obj5, arrayList, (ArrayList<View>) null);
                }
                Object obj6 = obj3;
                if (obj6 != null) {
                    FragmentTransitionSupport.this.mo35448b(obj6, arrayList2, (ArrayList<View>) null);
                }
                Object obj7 = obj4;
                if (obj7 != null) {
                    FragmentTransitionSupport.this.mo35448b(obj7, arrayList3, (ArrayList<View>) null);
                }
            }
        });
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo35453a(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.m35605i().clear();
            transitionSet.m35605i().addAll(arrayList2);
            mo35448b((Object) transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: b */
    public void mo35448b(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int c = transitionSet.m35567c();
            while (i < c) {
                mo35448b((Object) transitionSet.m35558d(i), arrayList, arrayList2);
                i++;
            }
        } else if (!m35461a(transition)) {
            List<View> i2 = transition.m35605i();
            if (i2.size() == arrayList.size() && i2.containsAll(arrayList)) {
                int size = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size) {
                    transition.mo35564c(arrayList2.get(i));
                    i++;
                }
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    transition.mo35556d(arrayList.get(size2));
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: b */
    public void mo35451b(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).mo35564c(view);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: c */
    public void mo35446c(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).mo35556d(view);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* renamed from: a */
    public void mo35459a(Object obj, final Rect rect) {
        if (obj != null) {
            ((Transition) obj).mo35584a(new Transition.AbstractC1163c() { // from class: androidx.transition.d.4
                @Override // androidx.transition.Transition.AbstractC1163c
                /* renamed from: a */
                public Rect mo35445a(@NonNull Transition transition) {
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
