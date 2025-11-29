package com.didi.drouter.remote;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.exoplayer2.util.AbstractC1386f7;
import com.google.android.exoplayer2.util.AbstractC1883t6;
import com.google.android.exoplayer2.util.AbstractC1918u6;
import com.google.android.exoplayer2.util.C1313d7;
import com.google.android.exoplayer2.util.C1349e7;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1456h7;
import com.google.android.exoplayer2.util.C1457h8;
import com.google.android.exoplayer2.util.C1810r6;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class RemoteBridge {
    public String OooO00o;
    public int OooO0O0;
    public boolean OooO0OO;
    public WeakReference<LifecycleOwner> OooO0Oo;
    public static final Map<String, Set<RemoteCommand>> OooO0o0 = new ConcurrentHashMap();
    public static final Map<String, String> OooO0o = new ConcurrentHashMap();

    /* loaded from: classes6.dex */
    public class OooO00o extends AbstractC1883t6.OooO00o {
        public final /* synthetic */ RemoteCommand OooO0Oo;
        public final /* synthetic */ C1313d7 OooO0o;
        public final /* synthetic */ C1349e7 OooO0o0;

        public OooO00o(RemoteBridge remoteBridge, RemoteCommand remoteCommand, C1349e7 e7Var, C1313d7 d7Var) {
            this.OooO0Oo = remoteCommand;
            this.OooO0o0 = e7Var;
            this.OooO0o = d7Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1883t6
        public RemoteResult OooO0oO(RemoteCommand remoteCommand) {
            C1387f8.OooO0o0().OooO0oO("[Client] \"%s\" callback success", this.OooO0Oo);
            C1349e7 e7Var = this.OooO0o0;
            e7Var.OooO0O0 = remoteCommand.OooOO0o;
            e7Var.OooO0OO = remoteCommand.OooOOO0;
            C1456h7.OooO00o(this.OooO0o);
            return null;
        }
    }

    /* loaded from: classes6.dex */
    public class OooO0O0 extends BroadcastReceiver {
        public OooO0O0(RemoteBridge remoteBridge) {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String stringExtra = intent.getStringExtra("field_remote_launch_action");
            C1387f8.OooO0o0().OooO0oO("receive broadcast remote app launcher process: \"%s\"", stringExtra);
            RemoteBridge.OooOO0(stringExtra);
        }
    }

    /* loaded from: classes6.dex */
    public class OooO0OO implements InvocationHandler {
        public final Class<?> OooO00o;
        public final String OooO0O0;
        public final Object OooO0OO;
        public final Object[] OooO0Oo;

        public OooO0OO(Class<?> cls, String str, Object obj, @Nullable Object... objArr) {
            this.OooO00o = cls;
            this.OooO0O0 = str;
            this.OooO0OO = obj;
            this.OooO0Oo = objArr;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, @Nullable Object[] objArr) {
            RemoteCommand remoteCommand = new RemoteCommand(2);
            RemoteBridge remoteBridge = RemoteBridge.this;
            remoteCommand.OooO0o = remoteBridge;
            remoteCommand.OooO0oO = remoteBridge.OooO0Oo;
            remoteCommand.OooO0o0 = RemoteBridge.this.OooO0O0;
            remoteCommand.OooOOO = this.OooO00o;
            remoteCommand.OooOOOO = this.OooO0O0;
            remoteCommand.OooOOOo = this.OooO0OO;
            remoteCommand.OooOOo = this.OooO0Oo;
            remoteCommand.OooOOo0 = method.getName();
            remoteCommand.OooOOoo = objArr;
            RemoteResult OooO0o = RemoteBridge.this.OooO0o(remoteCommand);
            if (OooO0o != null && "success".equals(OooO0o.OooO0Oo)) {
                return OooO0o.OooO0o0;
            }
            Class<?> returnType = method.getReturnType();
            if (!returnType.isPrimitive()) {
                return null;
            }
            if (returnType == Boolean.TYPE) {
                return Boolean.FALSE;
            }
            if (returnType == Character.TYPE) {
                return '0';
            }
            return 0;
        }
    }

    @NonNull
    public static RemoteBridge OooO0oo(String str, int i, WeakReference<LifecycleOwner> weakReference) {
        RemoteBridge remoteBridge = new RemoteBridge();
        remoteBridge.OooO00o = str;
        remoteBridge.OooO0O0 = i;
        remoteBridge.OooO0Oo = weakReference;
        return remoteBridge;
    }

    public static void OooOO0(String str) {
        Set<RemoteCommand> set = OooO0o0.get(str);
        if (set != null) {
            for (RemoteCommand remoteCommand : set) {
                C1387f8.OooO0o0().OooO0oO("execute resend command: \"%s\"", remoteCommand);
                remoteCommand.OooO0o.OooO0o(remoteCommand);
            }
        }
    }

    public final void OooO(String str) {
        OooO0O0 oooO0O0 = new OooO0O0(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("drouter.process.action." + str);
        C1810r6.OooO0OO().registerReceiver(oooO0O0, intentFilter);
    }

    @Nullable
    public final RemoteResult OooO0o(RemoteCommand remoteCommand) {
        C1387f8.OooO0o0().OooO0O0("[Client] start ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~", new Object[0]);
        C1387f8.OooO0o0().OooO0O0("[Client] \"%s\" start, authority \"%s\"", remoteCommand, this.OooO00o);
        AbstractC1918u6 OooO0O02 = RemoteProvider.OooO0O0(this.OooO00o);
        RemoteResult remoteResult = null;
        if (OooO0O02 != null) {
            try {
                OooOO0O(OooO0O02, remoteCommand);
                remoteResult = OooO0O02.OooOOO(remoteCommand);
                if (remoteResult == null) {
                    C1387f8.OooO0o0().OooO0OO("[Client] \"%s\" finish, remote inner error with early termination", remoteCommand);
                } else if ("success".equals(remoteResult.OooO0Oo)) {
                    C1387f8.OooO0o0().OooO0O0("[Client] \"%s\" finish, and state success", remoteCommand);
                } else {
                    C1387f8.OooO0o0().OooO0OO("[Client] \"%s\" finish, and state fail", remoteCommand);
                }
            } catch (RemoteException e) {
                C1387f8.OooO0o0().OooO0OO("[Client] \"%s\" finish, RemoteException: %s", remoteCommand, e);
                if (!this.OooO0OO) {
                    this.OooO0OO = true;
                    RemoteProvider.OooO0OO(this.OooO00o);
                    C1387f8.OooO0o0().OooO0oO("[Client] retry execute: %s", remoteCommand);
                    return OooO0o(remoteCommand);
                }
            } catch (RuntimeException e2) {
                C1387f8.OooO0o0().OooO0OO("[Client] \"%s\" finish, RuntimeException: %s", remoteCommand, e2);
            }
        } else {
            C1387f8.OooO0o0().OooO0OO("[Client] \"%s\" finish, server binder is null", remoteCommand);
        }
        C1387f8.OooO0o0().OooO0O0("[Client] finish ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~", new Object[0]);
        return remoteResult;
    }

    public <T> T OooO0oO(Class<T> cls, String str, Object obj, @Nullable Object... objArr) {
        return (T) Proxy.newProxyInstance(RemoteBridge.class.getClassLoader(), new Class[]{cls}, new OooO0OO(cls, str, obj, objArr));
    }

    public final void OooOO0O(AbstractC1918u6 u6Var, final RemoteCommand remoteCommand) throws RemoteException {
        LifecycleOwner lifecycleOwner;
        if (remoteCommand.OooO0o0 == 1) {
            final String str = OooO0o.get(this.OooO00o);
            if (str == null) {
                synchronized (RemoteBridge.class) {
                    str = OooO0o.get(this.OooO00o);
                    if (str == null) {
                        String OooOO0o = u6Var.OooOO0o();
                        if (!C1457h8.OooO0o(OooOO0o)) {
                            OooO0o.put(this.OooO00o, OooOO0o);
                            OooO(OooOO0o);
                        }
                        str = OooOO0o;
                    }
                }
            }
            if (C1457h8.OooO0o(str)) {
                C1387f8.OooO0o0().OooO0OO("[Client] retain command fail, for process name is null", new Object[0]);
                return;
            }
            WeakReference<LifecycleOwner> weakReference = remoteCommand.OooO0oO;
            Lifecycle.State state = null;
            final Lifecycle lifecycle = (weakReference == null || (lifecycleOwner = weakReference.get()) == null) ? null : lifecycleOwner.getLifecycle();
            if (lifecycle == null || lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                Set<RemoteCommand> set = OooO0o0.get(str);
                if (set == null) {
                    synchronized (RemoteBridge.class) {
                        set = OooO0o0.get(str);
                        if (set == null) {
                            set = Collections.newSetFromMap(new ConcurrentHashMap());
                            OooO0o0.put(str, set);
                        }
                    }
                }
                if (!set.contains(remoteCommand)) {
                    synchronized (this) {
                        if (!set.contains(remoteCommand)) {
                            set.add(remoteCommand);
                            if (lifecycle != null) {
                                lifecycle.addObserver(new LifecycleObserver(this) { // from class: com.didi.drouter.remote.RemoteBridge.2
                                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                                    public void onDestroy() {
                                        Set set2 = (Set) RemoteBridge.OooO0o0.get(str);
                                        if (set2 != null) {
                                            set2.remove(remoteCommand);
                                            C1387f8.OooO0o0().OooO0oO("[Client] remove resend command \"%s\"", remoteCommand);
                                        }
                                        lifecycle.removeObserver(this);
                                    }
                                });
                            }
                        }
                    }
                    C1387f8 OooO0o02 = C1387f8.OooO0o0();
                    Object[] objArr = new Object[2];
                    objArr[0] = remoteCommand;
                    if (lifecycle != null) {
                        state = lifecycle.getCurrentState();
                    }
                    objArr[1] = state;
                    OooO0o02.OooO0oO("[Client] retain resend command \"%s\", with current lifecycle: %s", objArr);
                    return;
                }
                return;
            }
            C1387f8.OooO0o0().OooO0OO("[Client] retain command fail, for lifecycle is assigned but destroyed", new Object[0]);
        }
    }

    public void OooOO0o(C1313d7 d7Var, C1349e7 e7Var, AbstractC1386f7 f7Var) {
        RemoteCommand remoteCommand = new RemoteCommand(0);
        remoteCommand.OooO0o = this;
        remoteCommand.OooO0o0 = this.OooO0O0;
        remoteCommand.OooO0oO = this.OooO0Oo;
        remoteCommand.OooO0oo = d7Var.OooOO0O().toString();
        remoteCommand.OooOO0o = d7Var.OooO0O0();
        remoteCommand.OooOOO0 = d7Var.OooO00o();
        if (f7Var != null) {
            remoteCommand.OooO = new OooO00o(this, remoteCommand, e7Var, d7Var);
        } else {
            C1456h7.OooO00o(d7Var);
        }
        OooO0o(remoteCommand);
    }
}
