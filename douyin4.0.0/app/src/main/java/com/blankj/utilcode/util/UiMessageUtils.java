package com.blankj.utilcode.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.blankj.utilcode.util.be */
/* loaded from: classes.dex */
public final class UiMessageUtils implements Handler.Callback {

    /* renamed from: a */
    private static final String f12777a = "UiMessageUtils";

    /* renamed from: b */
    private static final boolean f12778b = UtilsBridge.m29862k();

    /* renamed from: c */
    private final Handler f12779c;

    /* renamed from: d */
    private final C1971b f12780d;

    /* renamed from: e */
    private final SparseArray<List<AbstractC1972c>> f12781e;

    /* renamed from: f */
    private final List<AbstractC1972c> f12782f;

    /* renamed from: g */
    private final List<AbstractC1972c> f12783g;

    /* compiled from: UiMessageUtils.java */
    /* renamed from: com.blankj.utilcode.util.be$c */
    /* loaded from: classes.dex */
    public interface AbstractC1972c {
        /* renamed from: a */
        void m30001a(@NonNull C1971b bVar);
    }

    /* renamed from: a */
    public static UiMessageUtils m30015a() {
        return C1970a.f12784a;
    }

    private UiMessageUtils() {
        this.f12779c = new Handler(Looper.getMainLooper(), this);
        this.f12780d = new C1971b(null);
        this.f12781e = new SparseArray<>();
        this.f12782f = new ArrayList();
        this.f12783g = new ArrayList();
    }

    /* renamed from: a */
    public final void m30014a(int i) {
        this.f12779c.sendEmptyMessage(i);
    }

    /* renamed from: a */
    public final void m30012a(int i, @NonNull Object obj) {
        if (obj != null) {
            Handler handler = this.f12779c;
            handler.sendMessage(handler.obtainMessage(i, obj));
            return;
        }
        throw new NullPointerException("Argument 'obj' of type Object (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m30013a(int i, @NonNull AbstractC1972c cVar) {
        if (cVar != null) {
            synchronized (this.f12781e) {
                List<AbstractC1972c> list = this.f12781e.get(i);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f12781e.put(i, list);
                }
                if (!list.contains(cVar)) {
                    list.add(cVar);
                }
            }
            return;
        }
        throw new NullPointerException("Argument 'listener' of type UiMessageCallback (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m30010a(@NonNull AbstractC1972c cVar) {
        if (cVar != null) {
            synchronized (this.f12782f) {
                if (!this.f12782f.contains(cVar)) {
                    this.f12782f.add(cVar);
                } else if (f12778b) {
                    Log.w(f12777a, "Listener is already added. " + cVar.toString());
                }
            }
            return;
        }
        throw new NullPointerException("Argument 'listener' of type UiMessageCallback (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public void m30007b(@NonNull AbstractC1972c cVar) {
        if (cVar != null) {
            synchronized (this.f12782f) {
                if (f12778b && !this.f12782f.contains(cVar)) {
                    Log.w(f12777a, "Trying to remove a listener that is not registered. " + cVar.toString());
                }
                this.f12782f.remove(cVar);
            }
            return;
        }
        throw new NullPointerException("Argument 'listener' of type UiMessageCallback (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public void m30009b(int i) {
        List<AbstractC1972c> list;
        if (f12778b && ((list = this.f12781e.get(i)) == null || list.size() == 0)) {
            Log.w(f12777a, "Trying to remove specific listeners that are not registered. ID " + i);
        }
        synchronized (this.f12781e) {
            this.f12781e.delete(i);
        }
    }

    /* renamed from: b */
    public void m30008b(int i, @NonNull AbstractC1972c cVar) {
        if (cVar != null) {
            synchronized (this.f12781e) {
                List<AbstractC1972c> list = this.f12781e.get(i);
                if (list == null || list.isEmpty()) {
                    if (f12778b) {
                        Log.w(f12777a, "Trying to remove specific listener that is not registered. ID " + i + ", " + cVar);
                    }
                } else if (!f12778b || list.contains(cVar)) {
                    list.remove(cVar);
                } else {
                    Log.w(f12777a, "Trying to remove specific listener that is not registered. ID " + i + ", " + cVar);
                    return;
                }
                return;
            }
        }
        throw new NullPointerException("Argument 'listener' of type UiMessageCallback (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        this.f12780d.m30004a(message);
        if (f12778b) {
            m30011a(this.f12780d);
        }
        synchronized (this.f12781e) {
            List<AbstractC1972c> list = this.f12781e.get(message.what);
            if (list != null) {
                if (list.size() == 0) {
                    this.f12781e.remove(message.what);
                } else {
                    this.f12783g.addAll(list);
                    for (AbstractC1972c cVar : this.f12783g) {
                        cVar.m30001a(this.f12780d);
                    }
                    this.f12783g.clear();
                }
            }
        }
        synchronized (this.f12782f) {
            if (this.f12782f.size() > 0) {
                this.f12783g.addAll(this.f12782f);
                for (AbstractC1972c cVar2 : this.f12783g) {
                    cVar2.m30001a(this.f12780d);
                }
                this.f12783g.clear();
            }
        }
        this.f12780d.m30004a(null);
        return true;
    }

    /* renamed from: a */
    private void m30011a(@NonNull C1971b bVar) {
        if (bVar != null) {
            List<AbstractC1972c> list = this.f12781e.get(bVar.m30005a());
            if ((list == null || list.size() == 0) && this.f12782f.size() == 0) {
                Log.w(f12777a, "Delivering FAILED for message ID " + bVar.m30005a() + ". No listeners. " + bVar.toString());
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Delivering message ID ");
            sb.append(bVar.m30005a());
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
            synchronized (this.f12782f) {
                if (this.f12782f.size() == 0) {
                    sb.append(0);
                } else {
                    sb.append(this.f12782f.size());
                    sb.append(" [");
                    for (int i2 = 0; i2 < this.f12782f.size(); i2++) {
                        sb.append(this.f12782f.get(i2).getClass().getSimpleName());
                        if (i2 < this.f12782f.size() - 1) {
                            sb.append(",");
                        }
                    }
                    sb.append("], Message: ");
                }
            }
            sb.append(bVar.toString());
            Log.v(f12777a, sb.toString());
            return;
        }
        throw new NullPointerException("Argument 'msg' of type UiMessage (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* compiled from: UiMessageUtils.java */
    /* renamed from: com.blankj.utilcode.util.be$b */
    /* loaded from: classes.dex */
    public static final class C1971b {

        /* renamed from: a */
        private Message f12785a;

        private C1971b(Message message) {
            this.f12785a = message;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m30004a(Message message) {
            this.f12785a = message;
        }

        /* renamed from: a */
        public int m30005a() {
            return this.f12785a.what;
        }

        /* renamed from: b */
        public Object m30002b() {
            return this.f12785a.obj;
        }

        public String toString() {
            return "{ id=" + m30005a() + ", obj=" + m30002b() + " }";
        }
    }

    /* compiled from: UiMessageUtils.java */
    /* renamed from: com.blankj.utilcode.util.be$a */
    /* loaded from: classes.dex */
    private static final class C1970a {

        /* renamed from: a */
        private static final UiMessageUtils f12784a = new UiMessageUtils();

        private C1970a() {
        }
    }
}
