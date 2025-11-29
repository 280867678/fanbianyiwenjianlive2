package io.fabric.sdk.android;

import android.util.Log;

/* renamed from: io.fabric.sdk.android.c */
/* loaded from: classes.dex */
public class C17557c implements AbstractC17571l {

    /* renamed from: a */
    private int f55731a;

    public C17557c(int i) {
        this.f55731a = i;
    }

    public C17557c() {
        this.f55731a = 4;
    }

    @Override // io.fabric.sdk.android.AbstractC17571l
    /* renamed from: a */
    public boolean mo18002a(String str, int i) {
        return this.f55731a <= i;
    }

    @Override // io.fabric.sdk.android.AbstractC17571l
    /* renamed from: a */
    public int mo18006a() {
        return this.f55731a;
    }

    @Override // io.fabric.sdk.android.AbstractC17571l
    /* renamed from: a */
    public void mo18005a(int i) {
        this.f55731a = i;
    }

    @Override // io.fabric.sdk.android.AbstractC17571l
    /* renamed from: a */
    public void mo18000a(String str, String str2, Throwable th) {
        if (mo18002a(str, 3)) {
            Log.d(str, str2, th);
        }
    }

    @Override // io.fabric.sdk.android.AbstractC17571l
    /* renamed from: b */
    public void mo17998b(String str, String str2, Throwable th) {
        if (mo18002a(str, 2)) {
            Log.v(str, str2, th);
        }
    }

    @Override // io.fabric.sdk.android.AbstractC17571l
    /* renamed from: c */
    public void mo17996c(String str, String str2, Throwable th) {
        if (mo18002a(str, 4)) {
            Log.i(str, str2, th);
        }
    }

    @Override // io.fabric.sdk.android.AbstractC17571l
    /* renamed from: d */
    public void mo17994d(String str, String str2, Throwable th) {
        if (mo18002a(str, 5)) {
            Log.w(str, str2, th);
        }
    }

    @Override // io.fabric.sdk.android.AbstractC17571l
    /* renamed from: e */
    public void mo17992e(String str, String str2, Throwable th) {
        if (mo18002a(str, 6)) {
            Log.e(str, str2, th);
        }
    }

    @Override // io.fabric.sdk.android.AbstractC17571l
    /* renamed from: a */
    public void mo18001a(String str, String str2) {
        mo18000a(str, str2, (Throwable) null);
    }

    @Override // io.fabric.sdk.android.AbstractC17571l
    /* renamed from: b */
    public void mo17999b(String str, String str2) {
        mo17998b(str, str2, null);
    }

    @Override // io.fabric.sdk.android.AbstractC17571l
    /* renamed from: c */
    public void mo17997c(String str, String str2) {
        mo17996c(str, str2, null);
    }

    @Override // io.fabric.sdk.android.AbstractC17571l
    /* renamed from: d */
    public void mo17995d(String str, String str2) {
        mo17994d(str, str2, null);
    }

    @Override // io.fabric.sdk.android.AbstractC17571l
    /* renamed from: e */
    public void mo17993e(String str, String str2) {
        mo17992e(str, str2, null);
    }

    @Override // io.fabric.sdk.android.AbstractC17571l
    /* renamed from: a */
    public void mo18004a(int i, String str, String str2) {
        mo18003a(i, str, str2, false);
    }

    @Override // io.fabric.sdk.android.AbstractC17571l
    /* renamed from: a */
    public void mo18003a(int i, String str, String str2, boolean z) {
        if (z || mo18002a(str, i)) {
            Log.println(i, str, str2);
        }
    }
}
