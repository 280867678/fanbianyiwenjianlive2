package com.google.android.exoplayer2;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.drm.AbstractC6065d;
import com.google.android.exoplayer2.drm.C6077h;
import com.google.android.exoplayer2.p192a.C5944a;
import com.google.android.exoplayer2.trackselection.AbstractC6690h;
import com.google.android.exoplayer2.util.AbstractC6817c;

/* renamed from: com.google.android.exoplayer2.j */
/* loaded from: classes4.dex */
public final class C6246j {
    private C6246j() {
    }

    @Deprecated
    /* renamed from: a */
    public static C5955ae m50125a(Context context, AbstractC6690h hVar, AbstractC6301o oVar) {
        return m50119a(new C6240h(context), hVar, oVar);
    }

    @Deprecated
    /* renamed from: a */
    public static C5955ae m50124a(Context context, AbstractC6690h hVar, AbstractC6301o oVar, @AbstractC0209ag AbstractC6065d<C6077h> dVar) {
        return m50118a(new C6240h(context), hVar, oVar, dVar);
    }

    @Deprecated
    /* renamed from: a */
    public static C5955ae m50123a(Context context, AbstractC6690h hVar, AbstractC6301o oVar, @AbstractC0209ag AbstractC6065d<C6077h> dVar, int i) {
        return m50118a(new C6240h(context, i), hVar, oVar, dVar);
    }

    @Deprecated
    /* renamed from: a */
    public static C5955ae m50122a(Context context, AbstractC6690h hVar, AbstractC6301o oVar, @AbstractC0209ag AbstractC6065d<C6077h> dVar, int i, long j) {
        return m50118a(new C6240h(context, i, j), hVar, oVar, dVar);
    }

    /* renamed from: a */
    public static C5955ae m50126a(Context context, AbstractC6690h hVar) {
        return m50121a(new C6240h(context), hVar);
    }

    /* renamed from: a */
    public static C5955ae m50121a(AbstractC5953ac acVar, AbstractC6690h hVar) {
        return m50119a(acVar, hVar, new C6236f());
    }

    /* renamed from: a */
    public static C5955ae m50120a(AbstractC5953ac acVar, AbstractC6690h hVar, @AbstractC0209ag AbstractC6065d<C6077h> dVar) {
        return m50118a(acVar, hVar, new C6236f(), dVar);
    }

    /* renamed from: a */
    public static C5955ae m50119a(AbstractC5953ac acVar, AbstractC6690h hVar, AbstractC6301o oVar) {
        return new C5955ae(acVar, hVar, oVar, null);
    }

    /* renamed from: a */
    public static C5955ae m50118a(AbstractC5953ac acVar, AbstractC6690h hVar, AbstractC6301o oVar, @AbstractC0209ag AbstractC6065d<C6077h> dVar) {
        return new C5955ae(acVar, hVar, oVar, dVar);
    }

    /* renamed from: a */
    public static C5955ae m50117a(AbstractC5953ac acVar, AbstractC6690h hVar, AbstractC6301o oVar, @AbstractC0209ag AbstractC6065d<C6077h> dVar, C5944a.C5945a aVar) {
        return new C5955ae(acVar, hVar, oVar, dVar, aVar);
    }

    /* renamed from: a */
    public static AbstractC6242i m50116a(AbstractC6884z[] zVarArr, AbstractC6690h hVar) {
        return m50115a(zVarArr, hVar, new C6236f());
    }

    /* renamed from: a */
    public static AbstractC6242i m50115a(AbstractC6884z[] zVarArr, AbstractC6690h hVar, AbstractC6301o oVar) {
        return new C6247k(zVarArr, hVar, oVar, AbstractC6817c.f22495a);
    }
}
