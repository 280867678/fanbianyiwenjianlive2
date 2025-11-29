package tencent.p146e;

import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: tencent.e.d */
/* loaded from: classes.dex */
public abstract class OnBackPressedCallback {

    /* renamed from: a */
    public boolean f8108a;

    /* renamed from: b */
    public CopyOnWriteArrayList<Cancellable> f8109b = new CopyOnWriteArrayList<>();

    public OnBackPressedCallback(boolean z) {
        this.f8108a = z;
    }

    /* renamed from: a */
    public abstract void mo1027a();
}
