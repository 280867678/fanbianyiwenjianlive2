package defpackage;

import java.util.Random;
import kotlin.jvm.internal.h;

/* compiled from: PlatformRandom.kt */
/* renamed from: au  reason: default package */
/* loaded from: classes2.dex */
public final class au extends zt {
    private final a c = new a();

    /* compiled from: PlatformRandom.kt */
    /* renamed from: au$a */
    /* loaded from: classes2.dex */
    public static final class a extends ThreadLocal<Random> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // defpackage.zt
    public Random c() {
        Random random = this.c.get();
        h.a((Object) random, "implStorage.get()");
        return random;
    }
}
