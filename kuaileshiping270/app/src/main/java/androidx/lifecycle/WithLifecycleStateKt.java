package androidx.lifecycle;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.google.android.exoplayer2.util.AbstractC1230az;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1875sz;
import com.google.android.exoplayer2.util.C1267bz;
import com.google.android.exoplayer2.util.C1617lu;
import com.google.android.exoplayer2.util.C1689nu;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1831rs;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1872sw;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2014wu;
import com.google.android.exoplayer2.util.l00;
import com.google.android.exoplayer2.util.m10;

/* loaded from: classes3.dex */
public final class WithLifecycleStateKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$$inlined$suspendCancellableCoroutine$lambda$1, androidx.lifecycle.LifecycleObserver] */
    public static final <R> Object suspendWithStateAtLeastUnchecked(final Lifecycle lifecycle, final Lifecycle.State state, final boolean z, final AbstractC1875sz szVar, final AbstractC1618lv<? extends R> lvVar, AbstractC1476hu<? super R> huVar) {
        final C1267bz bzVar = new C1267bz(C1689nu.OooO0O0(huVar), 1);
        bzVar.OooOo0o();
        final ?? withLifecycleStateKt$suspendWithStateAtLeastUnchecked$$inlined$suspendCancellableCoroutine$lambda$1 = new LifecycleEventObserver() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$$inlined$suspendCancellableCoroutine$lambda$1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                Object obj;
                C1907tw.OooO0o0(lifecycleOwner, GlideExecutor.DEFAULT_SOURCE_EXECUTOR_NAME);
                C1907tw.OooO0o0(event, NotificationCompat.CATEGORY_EVENT);
                if (event == Lifecycle.Event.upTo(state)) {
                    lifecycle.removeObserver(this);
                    AbstractC1230az azVar = AbstractC1230az.this;
                    AbstractC1618lv lvVar2 = lvVar;
                    try {
                        C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
                        obj = lvVar2.invoke();
                        C1831rs.OooO00o(obj);
                    } catch (Throwable th) {
                        C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
                        obj = C1868ss.OooO00o(th);
                        C1831rs.OooO00o(obj);
                    }
                    azVar.resumeWith(obj);
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycle.removeObserver(this);
                    AbstractC1230az azVar2 = AbstractC1230az.this;
                    LifecycleDestroyedException lifecycleDestroyedException = new LifecycleDestroyedException();
                    C1831rs.OooO00o oooO00o3 = C1831rs.OooO0Oo;
                    Object OooO00o = C1868ss.OooO00o(lifecycleDestroyedException);
                    C1831rs.OooO00o(OooO00o);
                    azVar2.resumeWith(OooO00o);
                }
            }
        };
        if (z) {
            szVar.dispatch(C1617lu.OooO0Oo, new Runnable() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$$inlined$suspendCancellableCoroutine$lambda$2
                @Override // java.lang.Runnable
                public final void run() {
                    lifecycle.addObserver(C0428x3029b39e.this);
                }
            });
        } else {
            lifecycle.addObserver(withLifecycleStateKt$suspendWithStateAtLeastUnchecked$$inlined$suspendCancellableCoroutine$lambda$1);
        }
        bzVar.OooO0O0(new C0430x3029b3a0(withLifecycleStateKt$suspendWithStateAtLeastUnchecked$$inlined$suspendCancellableCoroutine$lambda$1, lifecycle, state, lvVar, z, szVar));
        Object OooOo0 = bzVar.OooOo0();
        if (OooOo0 == C1726ou.OooO0OO()) {
            C2014wu.OooO0OO(huVar);
        }
        return OooOo0;
    }

    public static final <R> Object withCreated(Lifecycle lifecycle, AbstractC1618lv<? extends R> lvVar, AbstractC1476hu<? super R> huVar) {
        Lifecycle.State state = Lifecycle.State.CREATED;
        m10 OooOOOo = l00.OooO0O0().OooOOOo();
        boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return lvVar.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar), huVar);
    }

    public static final Object withCreated$$forInline(Lifecycle lifecycle, AbstractC1618lv lvVar, AbstractC1476hu huVar) {
        Lifecycle.State state = Lifecycle.State.CREATED;
        m10 OooOOOo = l00.OooO0O0().OooOOOo();
        C1872sw.OooO0OO(3);
        AbstractC1476hu huVar2 = null;
        boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar2.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return lvVar.invoke();
            }
        }
        WithLifecycleStateKt$withStateAtLeastUnchecked$2 withLifecycleStateKt$withStateAtLeastUnchecked$2 = new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar);
        C1872sw.OooO0OO(0);
        Object suspendWithStateAtLeastUnchecked = suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, withLifecycleStateKt$withStateAtLeastUnchecked$2, huVar);
        C1872sw.OooO0OO(1);
        return suspendWithStateAtLeastUnchecked;
    }

    public static final <R> Object withResumed(Lifecycle lifecycle, AbstractC1618lv<? extends R> lvVar, AbstractC1476hu<? super R> huVar) {
        Lifecycle.State state = Lifecycle.State.RESUMED;
        m10 OooOOOo = l00.OooO0O0().OooOOOo();
        boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return lvVar.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar), huVar);
    }

    public static final Object withResumed$$forInline(Lifecycle lifecycle, AbstractC1618lv lvVar, AbstractC1476hu huVar) {
        Lifecycle.State state = Lifecycle.State.RESUMED;
        m10 OooOOOo = l00.OooO0O0().OooOOOo();
        C1872sw.OooO0OO(3);
        AbstractC1476hu huVar2 = null;
        boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar2.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return lvVar.invoke();
            }
        }
        WithLifecycleStateKt$withStateAtLeastUnchecked$2 withLifecycleStateKt$withStateAtLeastUnchecked$2 = new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar);
        C1872sw.OooO0OO(0);
        Object suspendWithStateAtLeastUnchecked = suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, withLifecycleStateKt$withStateAtLeastUnchecked$2, huVar);
        C1872sw.OooO0OO(1);
        return suspendWithStateAtLeastUnchecked;
    }

    public static final <R> Object withStarted(Lifecycle lifecycle, AbstractC1618lv<? extends R> lvVar, AbstractC1476hu<? super R> huVar) {
        Lifecycle.State state = Lifecycle.State.STARTED;
        m10 OooOOOo = l00.OooO0O0().OooOOOo();
        boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return lvVar.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar), huVar);
    }

    public static final Object withStarted$$forInline(Lifecycle lifecycle, AbstractC1618lv lvVar, AbstractC1476hu huVar) {
        Lifecycle.State state = Lifecycle.State.STARTED;
        m10 OooOOOo = l00.OooO0O0().OooOOOo();
        C1872sw.OooO0OO(3);
        AbstractC1476hu huVar2 = null;
        boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar2.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return lvVar.invoke();
            }
        }
        WithLifecycleStateKt$withStateAtLeastUnchecked$2 withLifecycleStateKt$withStateAtLeastUnchecked$2 = new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar);
        C1872sw.OooO0OO(0);
        Object suspendWithStateAtLeastUnchecked = suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, withLifecycleStateKt$withStateAtLeastUnchecked$2, huVar);
        C1872sw.OooO0OO(1);
        return suspendWithStateAtLeastUnchecked;
    }

    public static final <R> Object withStateAtLeast(Lifecycle lifecycle, Lifecycle.State state, AbstractC1618lv<? extends R> lvVar, AbstractC1476hu<? super R> huVar) {
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            m10 OooOOOo = l00.OooO0O0().OooOOOo();
            boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar.getContext());
            if (!isDispatchNeeded) {
                if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                    throw new LifecycleDestroyedException();
                } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    return lvVar.invoke();
                }
            }
            return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar), huVar);
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }

    public static final Object withStateAtLeast$$forInline(Lifecycle lifecycle, Lifecycle.State state, AbstractC1618lv lvVar, AbstractC1476hu huVar) {
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            m10 OooOOOo = l00.OooO0O0().OooOOOo();
            C1872sw.OooO0OO(3);
            AbstractC1476hu huVar2 = null;
            boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar2.getContext());
            if (!isDispatchNeeded) {
                if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                    throw new LifecycleDestroyedException();
                } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    return lvVar.invoke();
                }
            }
            WithLifecycleStateKt$withStateAtLeastUnchecked$2 withLifecycleStateKt$withStateAtLeastUnchecked$2 = new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar);
            C1872sw.OooO0OO(0);
            Object suspendWithStateAtLeastUnchecked = suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, withLifecycleStateKt$withStateAtLeastUnchecked$2, huVar);
            C1872sw.OooO0OO(1);
            return suspendWithStateAtLeastUnchecked;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }

    public static final <R> Object withStateAtLeastUnchecked(Lifecycle lifecycle, Lifecycle.State state, AbstractC1618lv<? extends R> lvVar, AbstractC1476hu<? super R> huVar) {
        m10 OooOOOo = l00.OooO0O0().OooOOOo();
        boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return lvVar.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar), huVar);
    }

    public static final Object withStateAtLeastUnchecked$$forInline(Lifecycle lifecycle, Lifecycle.State state, AbstractC1618lv lvVar, AbstractC1476hu huVar) {
        m10 OooOOOo = l00.OooO0O0().OooOOOo();
        C1872sw.OooO0OO(3);
        AbstractC1476hu huVar2 = null;
        boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar2.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return lvVar.invoke();
            }
        }
        WithLifecycleStateKt$withStateAtLeastUnchecked$2 withLifecycleStateKt$withStateAtLeastUnchecked$2 = new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar);
        C1872sw.OooO0OO(0);
        Object suspendWithStateAtLeastUnchecked = suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, withLifecycleStateKt$withStateAtLeastUnchecked$2, huVar);
        C1872sw.OooO0OO(1);
        return suspendWithStateAtLeastUnchecked;
    }

    public static final <R> Object withCreated(LifecycleOwner lifecycleOwner, AbstractC1618lv<? extends R> lvVar, AbstractC1476hu<? super R> huVar) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        C1907tw.OooO0Oo(lifecycle, "lifecycle");
        Lifecycle.State state = Lifecycle.State.CREATED;
        m10 OooOOOo = l00.OooO0O0().OooOOOo();
        boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return lvVar.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar), huVar);
    }

    public static final Object withCreated$$forInline(LifecycleOwner lifecycleOwner, AbstractC1618lv lvVar, AbstractC1476hu huVar) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        C1907tw.OooO0Oo(lifecycle, "lifecycle");
        Lifecycle.State state = Lifecycle.State.CREATED;
        m10 OooOOOo = l00.OooO0O0().OooOOOo();
        C1872sw.OooO0OO(3);
        AbstractC1476hu huVar2 = null;
        boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar2.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return lvVar.invoke();
            }
        }
        WithLifecycleStateKt$withStateAtLeastUnchecked$2 withLifecycleStateKt$withStateAtLeastUnchecked$2 = new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar);
        C1872sw.OooO0OO(0);
        Object suspendWithStateAtLeastUnchecked = suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, withLifecycleStateKt$withStateAtLeastUnchecked$2, huVar);
        C1872sw.OooO0OO(1);
        return suspendWithStateAtLeastUnchecked;
    }

    public static final <R> Object withResumed(LifecycleOwner lifecycleOwner, AbstractC1618lv<? extends R> lvVar, AbstractC1476hu<? super R> huVar) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        C1907tw.OooO0Oo(lifecycle, "lifecycle");
        Lifecycle.State state = Lifecycle.State.RESUMED;
        m10 OooOOOo = l00.OooO0O0().OooOOOo();
        boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return lvVar.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar), huVar);
    }

    public static final Object withResumed$$forInline(LifecycleOwner lifecycleOwner, AbstractC1618lv lvVar, AbstractC1476hu huVar) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        C1907tw.OooO0Oo(lifecycle, "lifecycle");
        Lifecycle.State state = Lifecycle.State.RESUMED;
        m10 OooOOOo = l00.OooO0O0().OooOOOo();
        C1872sw.OooO0OO(3);
        AbstractC1476hu huVar2 = null;
        boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar2.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return lvVar.invoke();
            }
        }
        WithLifecycleStateKt$withStateAtLeastUnchecked$2 withLifecycleStateKt$withStateAtLeastUnchecked$2 = new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar);
        C1872sw.OooO0OO(0);
        Object suspendWithStateAtLeastUnchecked = suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, withLifecycleStateKt$withStateAtLeastUnchecked$2, huVar);
        C1872sw.OooO0OO(1);
        return suspendWithStateAtLeastUnchecked;
    }

    public static final <R> Object withStarted(LifecycleOwner lifecycleOwner, AbstractC1618lv<? extends R> lvVar, AbstractC1476hu<? super R> huVar) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        C1907tw.OooO0Oo(lifecycle, "lifecycle");
        Lifecycle.State state = Lifecycle.State.STARTED;
        m10 OooOOOo = l00.OooO0O0().OooOOOo();
        boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return lvVar.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar), huVar);
    }

    public static final Object withStarted$$forInline(LifecycleOwner lifecycleOwner, AbstractC1618lv lvVar, AbstractC1476hu huVar) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        C1907tw.OooO0Oo(lifecycle, "lifecycle");
        Lifecycle.State state = Lifecycle.State.STARTED;
        m10 OooOOOo = l00.OooO0O0().OooOOOo();
        C1872sw.OooO0OO(3);
        AbstractC1476hu huVar2 = null;
        boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar2.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return lvVar.invoke();
            }
        }
        WithLifecycleStateKt$withStateAtLeastUnchecked$2 withLifecycleStateKt$withStateAtLeastUnchecked$2 = new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar);
        C1872sw.OooO0OO(0);
        Object suspendWithStateAtLeastUnchecked = suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, withLifecycleStateKt$withStateAtLeastUnchecked$2, huVar);
        C1872sw.OooO0OO(1);
        return suspendWithStateAtLeastUnchecked;
    }

    public static final <R> Object withStateAtLeast(LifecycleOwner lifecycleOwner, Lifecycle.State state, AbstractC1618lv<? extends R> lvVar, AbstractC1476hu<? super R> huVar) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        C1907tw.OooO0Oo(lifecycle, "lifecycle");
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            m10 OooOOOo = l00.OooO0O0().OooOOOo();
            boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar.getContext());
            if (!isDispatchNeeded) {
                if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                    throw new LifecycleDestroyedException();
                } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    return lvVar.invoke();
                }
            }
            return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar), huVar);
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }

    public static final Object withStateAtLeast$$forInline(LifecycleOwner lifecycleOwner, Lifecycle.State state, AbstractC1618lv lvVar, AbstractC1476hu huVar) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        C1907tw.OooO0Oo(lifecycle, "lifecycle");
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            m10 OooOOOo = l00.OooO0O0().OooOOOo();
            C1872sw.OooO0OO(3);
            AbstractC1476hu huVar2 = null;
            boolean isDispatchNeeded = OooOOOo.isDispatchNeeded(huVar2.getContext());
            if (!isDispatchNeeded) {
                if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                    throw new LifecycleDestroyedException();
                } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    return lvVar.invoke();
                }
            }
            WithLifecycleStateKt$withStateAtLeastUnchecked$2 withLifecycleStateKt$withStateAtLeastUnchecked$2 = new WithLifecycleStateKt$withStateAtLeastUnchecked$2(lvVar);
            C1872sw.OooO0OO(0);
            Object suspendWithStateAtLeastUnchecked = suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooOOOo, withLifecycleStateKt$withStateAtLeastUnchecked$2, huVar);
            C1872sw.OooO0OO(1);
            return suspendWithStateAtLeastUnchecked;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }
}
