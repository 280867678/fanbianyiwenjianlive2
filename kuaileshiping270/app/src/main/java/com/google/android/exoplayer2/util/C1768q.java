package com.google.android.exoplayer2.util;

import android.view.View;

/* renamed from: com.google.android.exoplayer2.util.q */
/* loaded from: classes3.dex */
public final class C1768q {
    public static long OooO00o;

    /* renamed from: com.google.android.exoplayer2.util.q$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o implements View.OnClickListener {
        public final /* synthetic */ long OooO0Oo;
        public final /* synthetic */ AbstractC2015wv OooO0o0;

        public OooO00o(long j, AbstractC2015wv wvVar) {
            this.OooO0Oo = j;
            this.OooO0o0 = wvVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            long currentTimeMillis = System.currentTimeMillis();
            if (C1768q.OooO0OO() == 0 || currentTimeMillis - C1768q.OooO0OO() >= this.OooO0Oo) {
                C1768q.OooO0o0(currentTimeMillis);
                AbstractC2015wv wvVar = this.OooO0o0;
                C1907tw.OooO0Oo(view, "it");
                wvVar.invoke(view);
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.q$OooO0O0 */
    /* loaded from: classes3.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ AbstractC2015wv OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(long j, AbstractC2015wv wvVar) {
            super(1);
            this.OooO0Oo = wvVar;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "view");
            this.OooO0Oo.invoke(view);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    public static final void OooO(View view, boolean z) {
        C1907tw.OooO0o0(view, "$this$visibleOrGone");
        view.setVisibility(z ? 0 : 8);
    }

    public static final void OooO00o(View view, long j, AbstractC2015wv<? super View, C2122zs> wvVar) {
        C1907tw.OooO0o0(view, "$this$clickNoRepeat");
        C1907tw.OooO0o0(wvVar, "action");
        view.setOnClickListener(new OooO00o(j, wvVar));
    }

    public static /* synthetic */ void OooO0O0(View view, long j, AbstractC2015wv wvVar, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 800;
        }
        OooO00o(view, j, wvVar);
    }

    public static final long OooO0OO() {
        return OooO00o;
    }

    public static final void OooO0Oo(View view) {
        C1907tw.OooO0o0(view, "$this$gone");
        view.setVisibility(8);
    }

    public static final void OooO0o(View[] viewArr, long j, AbstractC2015wv<? super View, C2122zs> wvVar) {
        C1907tw.OooO0o0(viewArr, "views");
        C1907tw.OooO0o0(wvVar, "onClick");
        for (View view : viewArr) {
            if (view != null) {
                OooO00o(view, j, new OooO0O0(j, wvVar));
            }
        }
    }

    public static final void OooO0o0(long j) {
        OooO00o = j;
    }

    public static /* synthetic */ void OooO0oO(View[] viewArr, long j, AbstractC2015wv wvVar, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 500;
        }
        OooO0o(viewArr, j, wvVar);
    }

    public static final void OooO0oo(View view) {
        C1907tw.OooO0o0(view, "$this$visible");
        view.setVisibility(0);
    }
}
