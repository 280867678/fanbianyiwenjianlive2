package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.he */
/* loaded from: classes6.dex */
public final class C1463he implements AbstractC1893tg<C1388f9> {
    @Override // com.google.android.exoplayer2.util.AbstractC1893tg
    public final /* synthetic */ void OooO00o(C1388f9 f9Var) {
        C1388f9 f9Var2 = f9Var;
        String str = f9Var2.OooO00o;
        String str2 = f9Var2.OooO0O0;
        if ((str == null || str.isEmpty()) && (str2 == null || str2.isEmpty())) {
            C1779qa.OooO0OO(2, "LocaleFrame", "Locale is empty, do not send the frame.");
        } else {
            C1208ac.OooO00o().OooO0O0(new C1673nd(new C1710od(str, str2)));
        }
        C1779qa.OooO0OO(4, "LocaleObserver", "Locale language: " + f9Var2.OooO00o + ". Locale country: " + f9Var2.OooO0O0);
    }
}
