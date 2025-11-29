package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

@GwtCompatible
/* loaded from: classes.dex */
public abstract class Ticker {

    /* renamed from: a */
    public static final Ticker f24543a = new Ticker() { // from class: com.google.common.base.Ticker.1
        @Override // com.google.common.base.Ticker
        /* renamed from: a */
        public long mo18910a() {
            return Platform.m19040b();
        }
    };

    /* renamed from: b */
    public static Ticker m18940b() {
        return f24543a;
    }

    /* renamed from: a */
    public abstract long mo18910a();
}
