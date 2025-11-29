package p423f.p441y;

import java.util.Random;

/* renamed from: f.y.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7246a extends AbstractC7249c {
    @Override // p423f.p441y.AbstractC7249c
    /* renamed from: b */
    public int mo25039b(int i) {
        return C7251d.m30667e(mo25042f().nextInt(), i);
    }

    @Override // p423f.p441y.AbstractC7249c
    /* renamed from: c */
    public int mo25040c() {
        return mo25042f().nextInt();
    }

    @Override // p423f.p441y.AbstractC7249c
    /* renamed from: d */
    public int mo25041d(int i) {
        return mo25042f().nextInt(i);
    }

    /* renamed from: f */
    public abstract Random mo25042f();
}
