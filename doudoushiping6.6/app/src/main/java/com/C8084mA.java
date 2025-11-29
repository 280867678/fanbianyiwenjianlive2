package com;

import arm.tg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: ۢۢۢۢۢۖۖۢۢۢۖۖۢۢۖۖۢۖۢۢۢۖۖۢۢۖۖۢۖۖ */
/* renamed from: com.mA */
/* loaded from: classes6.dex */
public final class C8084mA extends tg implements Iterable<tg> {

    /* renamed from: a */
    public final List<tg> f26295a = new ArrayList();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C8084mA) && ((C8084mA) obj).f26295a.equals(this.f26295a));
    }

    public int hashCode() {
        return this.f26295a.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<tg> iterator() {
        return this.f26295a.iterator();
    }
}
