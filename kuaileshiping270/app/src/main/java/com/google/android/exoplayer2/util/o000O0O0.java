package com.google.android.exoplayer2.util;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class o000O0O0 {
    public List<ooo0Oo0> OooO;
    public Map<String, List<ooo0Oo0>> OooO0OO;
    public Map<String, o000OOo0> OooO0Oo;
    public List<o0O00oO0> OooO0o;
    public Map<String, o0O00O> OooO0o0;
    public SparseArrayCompat<o0O00OO> OooO0oO;
    public LongSparseArray<ooo0Oo0> OooO0oo;
    public Rect OooOO0;
    public float OooOO0O;
    public float OooOO0o;
    public boolean OooOOO;
    public float OooOOO0;
    public final o00O00 OooO00o = new o00O00();
    public final HashSet<String> OooO0O0 = new HashSet<>();
    public int OooOOOO = 0;

    public float OooO() {
        return this.OooOOO0;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void OooO00o(String str) {
        oO0OO0O.OooO0OO(str);
        this.OooO0O0.add(str);
    }

    public Rect OooO0O0() {
        return this.OooOO0;
    }

    public SparseArrayCompat<o0O00OO> OooO0OO() {
        return this.OooO0oO;
    }

    public float OooO0Oo() {
        return (OooO0o0() / this.OooOOO0) * 1000.0f;
    }

    public float OooO0o() {
        return this.OooOO0o;
    }

    public float OooO0o0() {
        return this.OooOO0o - this.OooOO0O;
    }

    public Map<String, o0O00O> OooO0oO() {
        return this.OooO0o0;
    }

    public float OooO0oo(float f) {
        return oO0oO000.OooOO0O(this.OooOO0O, this.OooOO0o, f);
    }

    public Map<String, o000OOo0> OooOO0() {
        return this.OooO0Oo;
    }

    public List<ooo0Oo0> OooOO0O() {
        return this.OooO;
    }

    @Nullable
    public o0O00oO0 OooOO0o(String str) {
        int size = this.OooO0o.size();
        for (int i = 0; i < size; i++) {
            o0O00oO0 o0o00oo0 = this.OooO0o.get(i);
            if (o0o00oo0.OooO00o(str)) {
                return o0o00oo0;
            }
        }
        return null;
    }

    public o00O00 OooOOO() {
        return this.OooO00o;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int OooOOO0() {
        return this.OooOOOO;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public List<ooo0Oo0> OooOOOO(String str) {
        return this.OooO0OO.get(str);
    }

    public float OooOOOo() {
        return this.OooOO0O;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void OooOOo(int i) {
        this.OooOOOO += i;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean OooOOo0() {
        return this.OooOOO;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void OooOOoo(Rect rect, float f, float f2, float f3, List<ooo0Oo0> list, LongSparseArray<ooo0Oo0> longSparseArray, Map<String, List<ooo0Oo0>> map, Map<String, o000OOo0> map2, SparseArrayCompat<o0O00OO> sparseArrayCompat, Map<String, o0O00O> map3, List<o0O00oO0> list2) {
        this.OooOO0 = rect;
        this.OooOO0O = f;
        this.OooOO0o = f2;
        this.OooOOO0 = f3;
        this.OooO = list;
        this.OooO0oo = longSparseArray;
        this.OooO0OO = map;
        this.OooO0Oo = map2;
        this.OooO0oO = sparseArrayCompat;
        this.OooO0o0 = map3;
        this.OooO0o = list2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void OooOo0(boolean z) {
        this.OooOOO = z;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ooo0Oo0 OooOo00(long j) {
        return this.OooO0oo.get(j);
    }

    public void OooOo0O(boolean z) {
        this.OooO00o.OooO0O0(z);
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        for (ooo0Oo0 ooo0oo0 : this.OooO) {
            sb.append(ooo0oo0.OooOoO0("\t"));
        }
        return sb.toString();
    }
}
