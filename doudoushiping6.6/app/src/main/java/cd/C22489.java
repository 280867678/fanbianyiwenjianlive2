package cd;

import android.content.SharedPreferences;
import com.cloudinject.feature.App;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̗̗̗̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22489 {

    /* renamed from: ̖̖̖̙̗̙̙  reason: not valid java name and contains not printable characters */
    private static final String f68201 = "g";

    /* renamed from: ̖̖̙̖̖̙̗  reason: not valid java name and contains not printable characters */
    private static final String f68202 = "b";

    /* renamed from: ̖̖̙̙̗̖̙  reason: not valid java name and contains not printable characters */
    private static final String f68203 = "d";

    /* renamed from: ̖̙̖̙̗̖̖  reason: not valid java name and contains not printable characters */
    private static final String f68204 = "h";

    /* renamed from: ̖̙̖̙̙̗̖  reason: not valid java name and contains not printable characters */
    private static final String f68205 = "c";

    /* renamed from: ̖̙̙̖̖̙̖  reason: not valid java name and contains not printable characters */
    private static final String f68206 = "a";

    /* renamed from: ̙̖̙̖̙̖̗  reason: not valid java name and contains not printable characters */
    private static final String f68207 = "f";

    /* renamed from: ̙̖̙̙̙̗̙  reason: not valid java name and contains not printable characters */
    private static final String f68208 = "e";

    /* renamed from: ̙̙̖̖̗̙̖  reason: not valid java name and contains not printable characters */
    private static SharedPreferences f68209 = App.getContext().getSharedPreferences(CryptoBox.decrypt("31DF57D8D6EF3F90"), 0);

    public static String getImei() {
        return f68209.getString(CryptoBox.decrypt("3996248F1B7DB6D6"), "");
    }

    /* renamed from: ̙̙̙  reason: not valid java name and contains not printable characters */
    public static String m72882(String str) {
        f68209.edit().putString(CryptoBox.decrypt("3996248F1B7DB6D6"), str).apply();
        return str;
    }

    /* renamed from: ̗̖̗̗̗̖  reason: not valid java name and contains not printable characters */
    public static String m72873() {
        return f68209.getString(CryptoBox.decrypt("B559C2A6DA0CA9D8"), "");
    }

    /* renamed from: ̖̖̙  reason: not valid java name and contains not printable characters */
    public static void m72871(String str) {
        f68209.edit().putString(CryptoBox.decrypt("B559C2A6DA0CA9D8"), str).apply();
    }

    /* renamed from: ̗̙̗̗̙̗  reason: not valid java name and contains not printable characters */
    public static String m72878() {
        return f68209.getString(CryptoBox.decrypt("DE453909265F17CD"), CryptoBox.decrypt("16ABC304991985C4"));
    }

    /* renamed from: ̙̙̗  reason: not valid java name and contains not printable characters */
    public static void m72881(String str) {
        f68209.edit().putString(CryptoBox.decrypt("DE453909265F17CD"), str).apply();
    }

    public static String getHost() {
        return C22359.m72641().getString(CryptoBox.decrypt("6699B57D100066D4FDE008D0C05ACBBF"), C22359.m72641().getString(CryptoBox.decrypt("D831E7BB9E94ABF4"), C22400.HOST));
    }

    public static void setHost(String str) {
        f68209.edit().putString(CryptoBox.decrypt("500273F9288CEB77"), str).apply();
        C22400.reload();
    }

    /* renamed from: ̗̙̗̗̙̖  reason: not valid java name and contains not printable characters */
    public static String m72877() {
        return C22359.m72641().getString(CryptoBox.decrypt("715E042F67B345B5420EB9460FA156EA535AC348BC33823C"), C22359.m72641().getString(CryptoBox.decrypt("CEFDF5660E4D8517"), C22400.f68052));
    }

    /* renamed from: ̙̖̙  reason: not valid java name and contains not printable characters */
    public static void m72879(String str) {
        f68209.edit().putString(CryptoBox.decrypt("DE3EFB66B936BA52"), str).apply();
        C22400.reload();
    }

    /* renamed from: ̗̙̗̗̗̙  reason: not valid java name and contains not printable characters */
    public static String m72876() {
        return f68209.getString(CryptoBox.decrypt("4CEA1AF75EBFEE95"), "");
    }

    /* renamed from: ̙̙̖  reason: not valid java name and contains not printable characters */
    public static void m72880(String str) {
        f68209.edit().putString(CryptoBox.decrypt("4CEA1AF75EBFEE95"), str).apply();
        C22400.reload();
    }

    /* renamed from: ̗̙̗̗̗̗  reason: not valid java name and contains not printable characters */
    public static String m72875() {
        return f68209.getString(CryptoBox.decrypt("D98640EA4A311696"), "");
    }

    /* renamed from: ̖̖̗  reason: not valid java name and contains not printable characters */
    public static void m72870(String str) {
        f68209.edit().putString(CryptoBox.decrypt("D98640EA4A311696"), str).apply();
    }

    /* renamed from: ̖̙̙  reason: not valid java name and contains not printable characters */
    public static void m72872(String str) {
        f68209.edit().putString(CryptoBox.decrypt("F628A1E0C10978F9"), C22410.m72730(str)).apply();
    }

    /* renamed from: ̗̗̖̖̖̙  reason: not valid java name and contains not printable characters */
    public static String m72874() {
        return C22410.m72729(f68209.getString(CryptoBox.decrypt("F628A1E0C10978F9"), ""));
    }
}
