package com.blankj.utilcode.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* compiled from: UiMessageUtils.java */
/* loaded from: classes.dex */
public final class e1 implements Handler.Callback {
    private static final String t0 = "UiMessageUtils";
    private static final boolean u0 = i1.l();
    private final Handler o0;
    private final c p0;
    private final SparseArray<List<d>> q0;
    private final List<d> r0;
    private final List<d> s0;

    /* compiled from: UiMessageUtils.java */
    /* loaded from: classes.dex */
    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private static final e1 f3570a = new e1();

        private b() {
        }
    }

    /* compiled from: UiMessageUtils.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private Message f3571a;

        public Object b() {
            return this.f3571a.obj;
        }

        public String toString() {
            return "{ id=" + a() + ", obj=" + b() + " }";
        }

        private c(Message message) {
            this.f3571a = message;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Message message) {
            this.f3571a = message;
        }

        public int a() {
            return this.f3571a.what;
        }
    }

    /* compiled from: UiMessageUtils.java */
    /* loaded from: classes.dex */
    public interface d {
        void a(@NonNull c cVar);
    }

    public static e1 a() {
        return b.f3570a;
    }

    public final void b(int i) {
        this.o0.sendEmptyMessage(i);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        this.p0.a(message);
        if (u0) {
            a(this.p0);
        }
        synchronized (this.q0) {
            List<d> list = this.q0.get(message.what);
            if (list != null) {
                if (list.size() == 0) {
                    this.q0.remove(message.what);
                } else {
                    this.s0.addAll(list);
                    for (d dVar : this.s0) {
                        dVar.a(this.p0);
                    }
                    this.s0.clear();
                }
            }
        }
        synchronized (this.r0) {
            if (this.r0.size() > 0) {
                this.s0.addAll(this.r0);
                for (d dVar2 : this.s0) {
                    dVar2.a(this.p0);
                }
                this.s0.clear();
            }
        }
        this.p0.a(null);
        return true;
    }

    private e1() {
        this.o0 = new Handler(Looper.getMainLooper(), this);
        this.p0 = new c(null);
        this.q0 = new SparseArray<>();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
    }

    public final void a(int i, @NonNull Object obj) {
        if (obj != null) {
            Handler handler = this.o0;
            handler.sendMessage(handler.obtainMessage(i, obj));
            return;
        }
        throw new NullPointerException("Argument 'obj' of type Object (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void b(@NonNull d dVar) {
        if (dVar != null) {
            synchronized (this.r0) {
                if (u0 && !this.r0.contains(dVar)) {
                    Log.w(t0, "Trying to remove a listener that is not registered. " + dVar.toString());
                }
                this.r0.remove(dVar);
            }
            return;
        }
        throw new NullPointerException("Argument 'listener' of type UiMessageCallback (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(int i, @NonNull d dVar) {
        if (dVar != null) {
            synchronized (this.q0) {
                List<d> list = this.q0.get(i);
                if (list == null) {
                    list = new ArrayList<>();
                    this.q0.put(i, list);
                }
                if (!list.contains(dVar)) {
                    list.add(dVar);
                }
            }
            return;
        }
        throw new NullPointerException("Argument 'listener' of type UiMessageCallback (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void b(int i, @NonNull d dVar) {
        if (dVar != null) {
            synchronized (this.q0) {
                List<d> list = this.q0.get(i);
                if (list == null || list.isEmpty()) {
                    if (u0) {
                        Log.w(t0, "Trying to remove specific listener that is not registered. ID " + i + ", " + dVar);
                    }
                } else if (!u0 || list.contains(dVar)) {
                    list.remove(dVar);
                } else {
                    Log.w(t0, "Trying to remove specific listener that is not registered. ID " + i + ", " + dVar);
                    return;
                }
                return;
            }
        }
        throw new NullPointerException("Argument 'listener' of type UiMessageCallback (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull d dVar) {
        if (dVar != null) {
            synchronized (this.r0) {
                if (!this.r0.contains(dVar)) {
                    this.r0.add(dVar);
                } else if (u0) {
                    Log.w(t0, "Listener is already added. " + dVar.toString());
                }
            }
            return;
        }
        throw new NullPointerException("Argument 'listener' of type UiMessageCallback (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(int i) {
        List<d> list;
        if (u0 && ((list = this.q0.get(i)) == null || list.size() == 0)) {
            Log.w(t0, "Trying to remove specific listeners that are not registered. ID " + i);
        }
        synchronized (this.q0) {
            this.q0.delete(i);
        }
    }

    private void a(@NonNull c cVar) {
        if (cVar != null) {
            List<d> list = this.q0.get(cVar.a());
            if ((list == null || list.size() == 0) && this.r0.size() == 0) {
                Log.w(t0, "Delivering FAILED for message ID " + cVar.a() + ". No listeners. " + cVar.toString());
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Delivering message ID ");
            sb.append(cVar.a());
            sb.append(", Specific listeners: ");
            if (list == null || list.size() == 0) {
                sb.append(0);
            } else {
                sb.append(list.size());
                sb.append(" [");
                for (int i = 0; i < list.size(); i++) {
                    sb.append(list.get(i).getClass().getSimpleName());
                    if (i < list.size() - 1) {
                        sb.append(",");
                    }
                }
                sb.append("]");
            }
            sb.append(", Universal listeners: ");
            synchronized (this.r0) {
                if (this.r0.size() == 0) {
                    sb.append(0);
                } else {
                    sb.append(this.r0.size());
                    sb.append(" [");
                    for (int i2 = 0; i2 < this.r0.size(); i2++) {
                        sb.append(this.r0.get(i2).getClass().getSimpleName());
                        if (i2 < this.r0.size() - 1) {
                            sb.append(",");
                        }
                    }
                    sb.append("], Message: ");
                }
            }
            sb.append(cVar.toString());
            Log.v(t0, sb.toString());
            return;
        }
        throw new NullPointerException("Argument 'msg' of type UiMessage (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }
}
