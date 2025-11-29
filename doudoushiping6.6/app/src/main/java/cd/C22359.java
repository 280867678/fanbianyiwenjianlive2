package cd;

import android.content.Context;
import android.content.SharedPreferences;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̗̖̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22359 {

    /* renamed from: ̙̖̖̗̙̙̗  reason: not valid java name and contains not printable characters */
    private static volatile C22359 f67925;

    /* renamed from: ̖̙̖̗̖̙̖  reason: not valid java name and contains not printable characters */
    private SharedPreferences f67926;

    /* renamed from: ̙̙̖̗̙̖̗  reason: not valid java name and contains not printable characters */
    private String f67927 = CryptoBox.decrypt("C98DCD01A14E341D");

    /* renamed from: ̗̗̗̖̗̙  reason: not valid java name and contains not printable characters */
    public static C22359 m72641() {
        if (f67925 == null) {
            synchronized (C22359.class) {
                f67925 = new C22359();
            }
        }
        return f67925;
    }

    public void init(Context context) {
        this.f67926 = context.getSharedPreferences(CryptoBox.decrypt("EC25A03A424D3ED64BF9C526E290B8E2E034627122D44E22"), 0);
    }

    /* renamed from: ̗ */
    public void m69631(String str, String str2, int i) {
        if (i == 0) {
            SharedPreferences.Editor edit = this.f67926.edit();
            edit.putString(str, str2 + this.f67927 + i).apply();
            return;
        }
        SharedPreferences.Editor edit2 = this.f67926.edit();
        edit2.putString(str, str2 + this.f67927 + (System.currentTimeMillis() + (i * 1000))).apply();
    }

    public String getString(String str) {
        try {
            String string = this.f67926.getString(str, null);
            if (C22415.m69520(string)) {
                return null;
            }
            String[] split = string.split(CryptoBox.decrypt("BDBAA606328A389B") + this.f67927 + CryptoBox.decrypt("AFC4242028B84ED7"));
            if (split.length < 2) {
                return null;
            }
            String str2 = split[0];
            long parseLong = Long.parseLong(split[1]);
            if (parseLong == 0 || parseLong > System.currentTimeMillis()) {
                return str2;
            }
            remove(str);
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public String getString(String str, String str2) {
        try {
            String string = this.f67926.getString(str, null);
            if (C22415.m69520(string)) {
                return str2;
            }
            String[] split = string.split(this.f67927);
            if (split.length < 2) {
                return str2;
            }
            String str3 = split[0];
            long parseLong = Long.parseLong(split[1]);
            if (parseLong == 0) {
                return str3;
            }
            C22358.m72640(CryptoBox.decrypt("CA6489512A9E17D7D8751F076716C464") + parseLong + CryptoBox.decrypt("453A22F91EDD6D8778544FAA6B899687E2E36D8A9A1411D4") + System.currentTimeMillis());
            if (parseLong > System.currentTimeMillis()) {
                return str3;
            }
            remove(str);
            return str2;
        } catch (Throwable th) {
            th.printStackTrace();
            return str2;
        }
    }

    public void remove(String str) {
        this.f67926.edit().remove(str).apply();
    }
}
