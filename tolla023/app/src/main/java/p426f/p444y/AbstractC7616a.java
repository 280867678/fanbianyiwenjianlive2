package p426f.p444y;

import java.util.Random;

/* renamed from: f.y.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7616a extends AbstractC7619c {
    @Override // p426f.p444y.AbstractC7619c
    /* renamed from: b */
    public int mo1947b(int i) {
        return C7621d.m1940e(mo1938f().nextInt(), i);
    }

    @Override // p426f.p444y.AbstractC7619c
    /* renamed from: c */
    public int mo1946c() {
        return mo1938f().nextInt();
    }

    @Override // p426f.p444y.AbstractC7619c
    /* renamed from: d */
    public int mo1945d(int i) {
        return mo1938f().nextInt(i);
    }

    /* renamed from: f */
    public abstract Random mo1938f();
}
