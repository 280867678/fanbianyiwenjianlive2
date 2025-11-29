package com.google.android.exoplayer2;

import android.os.Looper;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.AbstractC6873x;
import com.google.android.exoplayer2.C6881y;
import com.google.android.exoplayer2.source.AbstractC6541s;

/* renamed from: com.google.android.exoplayer2.i */
/* loaded from: classes4.dex */
public interface AbstractC6242i extends AbstractC6873x {
    @Deprecated

    /* renamed from: a */
    public static final int f19337a = 1;
    @Deprecated

    /* renamed from: b */
    public static final int f19338b = 2;
    @Deprecated

    /* renamed from: c */
    public static final int f19339c = 3;
    @Deprecated

    /* renamed from: d */
    public static final int f19340d = 4;
    @Deprecated

    /* renamed from: e */
    public static final int f19341e = 0;
    @Deprecated

    /* renamed from: f */
    public static final int f19342f = 1;
    @Deprecated

    /* renamed from: g */
    public static final int f19343g = 2;

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.i$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6243a extends AbstractC6873x.AbstractC6876c {
    }

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.i$b */
    /* loaded from: classes4.dex */
    public interface AbstractC6244b extends C6881y.AbstractC6883b {
    }

    /* renamed from: a */
    Looper mo50113a();

    /* renamed from: a */
    C6881y mo50106a(C6881y.AbstractC6883b bVar);

    /* renamed from: a */
    void mo50111a(@AbstractC0209ag C5954ad adVar);

    /* renamed from: a */
    void mo50110a(AbstractC6541s sVar);

    /* renamed from: a */
    void mo50109a(AbstractC6541s sVar, boolean z, boolean z2);

    @Deprecated
    /* renamed from: a */
    void mo50104a(C6245c... cVarArr);

    @Deprecated
    /* renamed from: b */
    void mo50102b(C6245c... cVarArr);

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.i$c */
    /* loaded from: classes4.dex */
    public static final class C6245c {

        /* renamed from: a */
        public final C6881y.AbstractC6883b f19344a;

        /* renamed from: b */
        public final int f19345b;

        /* renamed from: c */
        public final Object f19346c;

        @Deprecated
        public C6245c(C6881y.AbstractC6883b bVar, int i, Object obj) {
            this.f19344a = bVar;
            this.f19345b = i;
            this.f19346c = obj;
        }
    }
}
