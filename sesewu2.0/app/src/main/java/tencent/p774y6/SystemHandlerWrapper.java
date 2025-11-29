package tencent.p774y6;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p774y6.HandlerWrapper;

/* renamed from: tencent.y6.j0 */
/* loaded from: classes.dex */
public final class SystemHandlerWrapper implements HandlerWrapper {

    /* renamed from: b */
    public static final List<C6956b> f26328b = new ArrayList(50);

    /* renamed from: a */
    public final Handler f26329a;

    /* compiled from: SystemHandlerWrapper.java */
    /* renamed from: tencent.y6.j0$b */
    /* loaded from: classes.dex */
    public static final class C6956b implements HandlerWrapper.AbstractC6963a {

        /* renamed from: a */
        public Message f26330a;

        public C6956b() {
        }

        /* renamed from: a */
        public final void m668a() {
            this.f26330a = null;
            List<C6956b> list = SystemHandlerWrapper.f26328b;
            synchronized (list) {
                if (list.size() < 50) {
                    list.add(this);
                }
            }
        }

        /* renamed from: b */
        public void m667b() {
            Message message = this.f26330a;
            Objects.requireNonNull(message);
            message.sendToTarget();
            m668a();
        }

        public C6956b(C6955a aVar) {
        }
    }

    public SystemHandlerWrapper(Handler handler) {
        this.f26329a = handler;
    }

    /* renamed from: d */
    public static C6956b m670d() {
        C6956b bVar;
        List<C6956b> list = f26328b;
        synchronized (list) {
            if (list.isEmpty()) {
                bVar = new C6956b(null);
            } else {
                bVar = list.remove(list.size() - 1);
            }
        }
        return bVar;
    }

    /* renamed from: a */
    public HandlerWrapper.AbstractC6963a m673a(int i) {
        C6956b d = m670d();
        d.f26330a = this.f26329a.obtainMessage(i);
        return d;
    }

    /* renamed from: b */
    public HandlerWrapper.AbstractC6963a m672b(int i, int i2, int i3) {
        C6956b d = m670d();
        d.f26330a = this.f26329a.obtainMessage(i, i2, i3);
        return d;
    }

    /* renamed from: c */
    public HandlerWrapper.AbstractC6963a m671c(int i, Object obj) {
        C6956b d = m670d();
        d.f26330a = this.f26329a.obtainMessage(i, obj);
        return d;
    }

    /* renamed from: e */
    public boolean m669e(int i) {
        return this.f26329a.sendEmptyMessage(i);
    }
}
