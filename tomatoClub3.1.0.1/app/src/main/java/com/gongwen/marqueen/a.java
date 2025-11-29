package com.gongwen.marqueen;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Observable;

/* compiled from: MarqueeFactory.java */
/* loaded from: classes.dex */
public abstract class a<T extends View, E> extends Observable {
    protected Context a;
    protected List<T> b;
    protected List<E> c;
    private MarqueeView d;

    public a(Context context) {
        this.a = context;
    }

    private boolean c() {
        return this.d != null;
    }

    private void d() {
        if (c()) {
            setChanged();
            notifyObservers("UPDATE_DATA");
        }
    }

    protected abstract T a(E e);

    public void a(List<E> list) {
        if (list != null) {
            this.c = list;
            this.b = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                this.b.add(a((a<T, E>) list.get(i)));
            }
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<T> b() {
        List<T> list = this.b;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public List<E> a() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(MarqueeView marqueeView) {
        if (!c()) {
            this.d = marqueeView;
            addObserver(marqueeView);
            return;
        }
        throw new IllegalStateException(String.format("The %s has been attached to the %s!", toString(), this.d.toString()));
    }
}
