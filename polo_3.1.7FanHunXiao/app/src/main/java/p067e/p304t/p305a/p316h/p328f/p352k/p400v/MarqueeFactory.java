package p067e.p304t.p305a.p316h.p328f.p352k.p400v;

import android.content.Context;
import android.view.View;
import com.slzhibo.library.p018ui.view.widget.marqueen.MarqueeView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Observable;

/* renamed from: e.t.a.h.f.k.v.a */
/* loaded from: classes2.dex */
public abstract class MarqueeFactory<T extends View, E> extends Observable {

    /* renamed from: a */
    public Context f19692a;

    /* renamed from: b */
    public List<T> f19693b;

    /* renamed from: c */
    public List<E> f19694c;

    /* renamed from: d */
    public MarqueeView f19695d;

    public MarqueeFactory(Context context) {
        this.f19692a = context;
    }

    /* renamed from: a */
    public abstract T mo2052a(E e);

    /* renamed from: a */
    public void m2057a(List<E> list) {
        if (list != null) {
            this.f19694c = list;
            this.f19693b = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                this.f19693b.add(mo2052a((MarqueeFactory<T, E>) list.get(i)));
            }
            m2054d();
        }
    }

    /* renamed from: b */
    public List<T> m2056b() {
        List<T> list = this.f19693b;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    /* renamed from: c */
    public final boolean m2055c() {
        return this.f19695d != null;
    }

    /* renamed from: d */
    public final void m2054d() {
        if (m2055c()) {
            setChanged();
            notifyObservers("UPDATE_DATA");
        }
    }

    /* renamed from: a */
    public List<E> m2059a() {
        return this.f19694c;
    }

    /* renamed from: a */
    public void m2058a(MarqueeView marqueeView) {
        if (!m2055c()) {
            this.f19695d = marqueeView;
            addObserver(marqueeView);
            return;
        }
        throw new IllegalStateException(String.format("The %s has been attached to the %s!", toString(), this.f19695d.toString()));
    }
}
