package cd;

import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̗̗̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22374 {
    /* renamed from: ̙̙̖̙  reason: not valid java name and contains not printable characters */
    public static boolean m72680(String str) {
        return C22415.m72736(str) && (str.startsWith(CryptoBox.decrypt("0C0285679C042A08")) || str.startsWith(CryptoBox.decrypt("B2528FFF4F0FF3F0")));
    }
}
