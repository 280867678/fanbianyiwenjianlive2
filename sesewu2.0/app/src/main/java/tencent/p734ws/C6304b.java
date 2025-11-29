package tencent.p734ws;

import java.util.Random;
import tencent.p703vs.C5964j;

/* compiled from: PlatformRandom.kt */
/* renamed from: tencent.ws.b */
/* loaded from: classes.dex */
public final class C6304b extends PlatformRandom {

    /* renamed from: c */
    public final C6305a f23943c = new C6305a();

    /* compiled from: PlatformRandom.kt */
    /* renamed from: tencent.ws.b$a */
    /* loaded from: classes.dex */
    public static final class C6305a extends ThreadLocal<Random> {
        @Override // java.lang.ThreadLocal
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // tencent.p734ws.PlatformRandom
    /* renamed from: b */
    public Random mo1728b() {
        Random random = this.f23943c.get();
        C5964j.m2154d(random, "implStorage.get()");
        return random;
    }
}
