package tencent.p734ws;

import java.util.Random;

/* renamed from: tencent.ws.a */
/* loaded from: classes.dex */
public abstract class PlatformRandom extends Random {
    @Override // tencent.p734ws.Random
    /* renamed from: a */
    public int mo1727a(int i) {
        return mo1728b().nextInt(i);
    }

    /* renamed from: b */
    public abstract Random mo1728b();
}
