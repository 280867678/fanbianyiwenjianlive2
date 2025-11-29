package e.t.a.h.f.k.v;

import android.content.Context;
import android.view.View;
import com.slzhibo.library.ui.view.widget.marqueen.MarqueeView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Observable;

/* compiled from: MarqueeFactory.java */
/* loaded from: classes2.dex */
public abstract class a<T extends View, E> extends Observable {

    /* renamed from: a  reason: collision with root package name */
    public Context f13624a;

    /* renamed from: b  reason: collision with root package name */
    public List<T> f13625b;

    /* renamed from: c  reason: collision with root package name */
    public List<E> f13626c;

    /* renamed from: d  reason: collision with root package name */
    public MarqueeView f13627d;

    public a(Context context) {
        this.f13624a = context;
    }

    public abstract T a(E e2);

    public void a(List<E> list) {
        if (list != null) {
            this.f13626c = list;
            this.f13625b = new ArrayList();
            for (int i2 = 0; i2 < list.size(); i2++) {
                this.f13625b.add(a((a<T, E>) list.get(i2)));
            }
            d();
        }
    }

    public List<T> b() {
        List<T> list = this.f13625b;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public final boolean c() {
        return this.f13627d != null;
    }

    public final void d() {
        if (c()) {
            setChanged();
            notifyObservers("UPDATE_DATA");
        }
    }

    public List<E> a() {
        return this.f13626c;
    }

    public void a(MarqueeView marqueeView) {
        if (!c()) {
            this.f13627d = marqueeView;
            addObserver(marqueeView);
            return;
        }
        throw new IllegalStateException(String.format("The %s has been attached to the %s!", toString(), this.f13627d.toString()));
    }
}
