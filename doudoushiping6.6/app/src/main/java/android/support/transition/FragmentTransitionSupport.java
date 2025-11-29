package android.support.transition;

import android.graphics.Rect;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.RestrictTo;
import android.support.p019v4.app.FragmentTransitionImpl;
import android.support.transition.Transition;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes3.dex */
public class FragmentTransitionSupport extends FragmentTransitionImpl {
    @Override // android.support.p019v4.app.FragmentTransitionImpl
    public boolean canHandle(Object obj) {
        return obj instanceof Transition;
    }

    @Override // android.support.p019v4.app.FragmentTransitionImpl
    public Object cloneTransition(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // android.support.p019v4.app.FragmentTransitionImpl
    public Object wrapTransitionInSet(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.m70727b((Transition) obj);
        return transitionSet;
    }

    @Override // android.support.p019v4.app.FragmentTransitionImpl
    public void setSharedElementTargets(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> i = transitionSet.m70763i();
        i.clear();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            bfsAddViewChildren(i, arrayList.get(i2));
        }
        i.add(view);
        arrayList.add(view);
        addTargets(transitionSet, arrayList);
    }

    @Override // android.support.p019v4.app.FragmentTransitionImpl
    public void setEpicenter(Object obj, View view) {
        if (view != null) {
            final Rect rect = new Rect();
            getBoundsOnScreen(view, rect);
            ((Transition) obj).mo70744a(new Transition.AbstractC0587c() { // from class: android.support.transition.FragmentTransitionSupport.1
                @Override // android.support.transition.Transition.AbstractC0587c
                /* renamed from: a */
                public Rect mo70750a(@AbstractC0208af Transition transition) {
                    return rect;
                }
            });
        }
    }

    @Override // android.support.p019v4.app.FragmentTransitionImpl
    public void addTargets(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition != null) {
            int i = 0;
            if (transition instanceof TransitionSet) {
                TransitionSet transitionSet = (TransitionSet) transition;
                int c = transitionSet.m70722c();
                while (i < c) {
                    addTargets(transitionSet.m70711d(i), arrayList);
                    i++;
                }
            } else if (!m70809a(transition) && isNullOrEmpty(transition.m70763i())) {
                int size = arrayList.size();
                while (i < size) {
                    transition.mo70715c(arrayList.get(i));
                    i++;
                }
            }
        }
    }

    /* renamed from: a */
    private static boolean m70809a(Transition transition) {
        return !isNullOrEmpty(transition.m70764h()) || !isNullOrEmpty(transition.m70762j()) || !isNullOrEmpty(transition.m70761k());
    }

    @Override // android.support.p019v4.app.FragmentTransitionImpl
    public Object mergeTransitionsTogether(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.m70727b((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.m70727b((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.m70727b((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // android.support.p019v4.app.FragmentTransitionImpl
    public void scheduleHideFragmentView(Object obj, final View view, final ArrayList<View> arrayList) {
        ((Transition) obj).mo70743a(new Transition.AbstractC0589e() { // from class: android.support.transition.FragmentTransitionSupport.2
            @Override // android.support.transition.Transition.AbstractC0589e
            /* renamed from: a */
            public void mo70650a(@AbstractC0208af Transition transition) {
            }

            @Override // android.support.transition.Transition.AbstractC0589e
            /* renamed from: c */
            public void mo70649c(@AbstractC0208af Transition transition) {
            }

            @Override // android.support.transition.Transition.AbstractC0589e
            /* renamed from: d */
            public void mo70648d(@AbstractC0208af Transition transition) {
            }

            @Override // android.support.transition.Transition.AbstractC0589e
            /* renamed from: e */
            public void mo70647e(@AbstractC0208af Transition transition) {
            }

            @Override // android.support.transition.Transition.AbstractC0589e
            /* renamed from: b */
            public void mo70631b(@AbstractC0208af Transition transition) {
                transition.mo70728b(this);
                view.setVisibility(8);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((View) arrayList.get(i)).setVisibility(0);
                }
            }
        });
    }

    @Override // android.support.p019v4.app.FragmentTransitionImpl
    public Object mergeTransitionsInSequence(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            transition = new TransitionSet().m70727b(transition).m70727b(transition2).m70749a(1);
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 == null) {
            return transition;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (transition != null) {
            transitionSet.m70727b(transition);
        }
        transitionSet.m70727b(transition3);
        return transitionSet;
    }

    @Override // android.support.p019v4.app.FragmentTransitionImpl
    public void beginDelayedTransition(ViewGroup viewGroup, Object obj) {
        C0612ae.m70641a(viewGroup, (Transition) obj);
    }

    @Override // android.support.p019v4.app.FragmentTransitionImpl
    public void scheduleRemoveTargets(Object obj, final Object obj2, final ArrayList<View> arrayList, final Object obj3, final ArrayList<View> arrayList2, final Object obj4, final ArrayList<View> arrayList3) {
        ((Transition) obj).mo70743a(new Transition.AbstractC0589e() { // from class: android.support.transition.FragmentTransitionSupport.3
            @Override // android.support.transition.Transition.AbstractC0589e
            /* renamed from: a */
            public void mo70650a(@AbstractC0208af Transition transition) {
            }

            @Override // android.support.transition.Transition.AbstractC0589e
            /* renamed from: b */
            public void mo70631b(@AbstractC0208af Transition transition) {
            }

            @Override // android.support.transition.Transition.AbstractC0589e
            /* renamed from: c */
            public void mo70649c(@AbstractC0208af Transition transition) {
            }

            @Override // android.support.transition.Transition.AbstractC0589e
            /* renamed from: d */
            public void mo70648d(@AbstractC0208af Transition transition) {
            }

            @Override // android.support.transition.Transition.AbstractC0589e
            /* renamed from: e */
            public void mo70647e(@AbstractC0208af Transition transition) {
                Object obj5 = obj2;
                if (obj5 != null) {
                    FragmentTransitionSupport.this.replaceTargets(obj5, arrayList, null);
                }
                Object obj6 = obj3;
                if (obj6 != null) {
                    FragmentTransitionSupport.this.replaceTargets(obj6, arrayList2, null);
                }
                Object obj7 = obj4;
                if (obj7 != null) {
                    FragmentTransitionSupport.this.replaceTargets(obj7, arrayList3, null);
                }
            }
        });
    }

    @Override // android.support.p019v4.app.FragmentTransitionImpl
    public void swapSharedElementTargets(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.m70763i().clear();
            transitionSet.m70763i().addAll(arrayList2);
            replaceTargets(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // android.support.p019v4.app.FragmentTransitionImpl
    public void replaceTargets(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int c = transitionSet.m70722c();
            while (i < c) {
                replaceTargets(transitionSet.m70711d(i), arrayList, arrayList2);
                i++;
            }
        } else if (!m70809a(transition)) {
            List<View> i2 = transition.m70763i();
            if (i2.size() == arrayList.size() && i2.containsAll(arrayList)) {
                int size = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size) {
                    transition.mo70715c(arrayList2.get(i));
                    i++;
                }
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    transition.mo70708d(arrayList.get(size2));
                }
            }
        }
    }

    @Override // android.support.p019v4.app.FragmentTransitionImpl
    public void addTarget(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).mo70715c(view);
        }
    }

    @Override // android.support.p019v4.app.FragmentTransitionImpl
    public void removeTarget(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).mo70708d(view);
        }
    }

    @Override // android.support.p019v4.app.FragmentTransitionImpl
    public void setEpicenter(Object obj, final Rect rect) {
        if (obj != null) {
            ((Transition) obj).mo70744a(new Transition.AbstractC0587c() { // from class: android.support.transition.FragmentTransitionSupport.4
                @Override // android.support.transition.Transition.AbstractC0587c
                /* renamed from: a */
                public Rect mo70750a(@AbstractC0208af Transition transition) {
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
