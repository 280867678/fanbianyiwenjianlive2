package defpackage;

import java.util.Random;

/* compiled from: PlatformRandom.kt */
/* renamed from: zt  reason: default package */
/* loaded from: classes2.dex */
public abstract class zt extends bu {
    @Override // defpackage.bu
    public int a(int i) {
        return cu.b(c().nextInt(), i);
    }

    @Override // defpackage.bu
    public int b(int i) {
        return c().nextInt(i);
    }

    public abstract Random c();

    @Override // defpackage.bu
    public int a() {
        return c().nextInt();
    }
}
