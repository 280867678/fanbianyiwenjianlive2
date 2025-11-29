package com.google.android.exoplayer2.util;

import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class o00OOO0O<K, A> {
    public final OooO0o<K> OooO0OO;
    @Nullable
    public oOO0000<A> OooO0o0;
    public final List<OooO0O0> OooO00o = new ArrayList(1);
    public boolean OooO0O0 = false;
    public float OooO0Oo = 0.0f;
    @Nullable
    public A OooO0o = null;
    public float OooO0oO = -1.0f;
    public float OooO0oo = -1.0f;

    /* loaded from: classes3.dex */
    public static final class OooO<T> implements OooO0o<T> {
        public final List<? extends C1706oO<T>> OooO00o;
        public C1706oO<T> OooO0OO = null;
        public float OooO0Oo = -1.0f;
        @NonNull
        public C1706oO<T> OooO0O0 = OooO0o(0.0f);

        public OooO(List<? extends C1706oO<T>> list) {
            this.OooO00o = list;
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public boolean OooO00o(float f) {
            if (this.OooO0OO == this.OooO0O0 && this.OooO0Oo == f) {
                return true;
            }
            this.OooO0OO = this.OooO0O0;
            this.OooO0Oo = f;
            return false;
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        @NonNull
        public C1706oO<T> OooO0O0() {
            return this.OooO0O0;
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public boolean OooO0OO(float f) {
            if (this.OooO0O0.OooO00o(f)) {
                return !this.OooO0O0.OooO0oo();
            }
            this.OooO0O0 = OooO0o(f);
            return true;
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public float OooO0Oo() {
            List<? extends C1706oO<T>> list = this.OooO00o;
            return list.get(list.size() - 1).OooO0O0();
        }

        public final C1706oO<T> OooO0o(float f) {
            List<? extends C1706oO<T>> list = this.OooO00o;
            C1706oO<T> oOVar = list.get(list.size() - 1);
            if (f >= oOVar.OooO0o0()) {
                return oOVar;
            }
            for (int size = this.OooO00o.size() - 2; size >= 1; size--) {
                C1706oO<T> oOVar2 = this.OooO00o.get(size);
                if (this.OooO0O0 != oOVar2 && oOVar2.OooO00o(f)) {
                    return oOVar2;
                }
            }
            return this.OooO00o.get(0);
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public float OooO0o0() {
            return this.OooO00o.get(0).OooO0o0();
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public boolean isEmpty() {
            return false;
        }
    }

    /* loaded from: classes3.dex */
    public interface OooO0O0 {
        void OooO00o();
    }

    /* loaded from: classes3.dex */
    public static final class OooO0OO<T> implements OooO0o<T> {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public boolean OooO00o(float f) {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public C1706oO<T> OooO0O0() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public boolean OooO0OO(float f) {
            return false;
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public float OooO0Oo() {
            return 1.0f;
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public float OooO0o0() {
            return 0.0f;
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public boolean isEmpty() {
            return true;
        }
    }

    /* loaded from: classes3.dex */
    public interface OooO0o<T> {
        boolean OooO00o(float f);

        C1706oO<T> OooO0O0();

        boolean OooO0OO(float f);

        @FloatRange(from = 0.0d, m1101to = 1.0d)
        float OooO0Oo();

        @FloatRange(from = 0.0d, m1101to = 1.0d)
        float OooO0o0();

        boolean isEmpty();
    }

    /* loaded from: classes3.dex */
    public static final class OooOO0<T> implements OooO0o<T> {
        @NonNull
        public final C1706oO<T> OooO00o;
        public float OooO0O0 = -1.0f;

        public OooOO0(List<? extends C1706oO<T>> list) {
            this.OooO00o = list.get(0);
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public boolean OooO00o(float f) {
            if (this.OooO0O0 == f) {
                return true;
            }
            this.OooO0O0 = f;
            return false;
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public C1706oO<T> OooO0O0() {
            return this.OooO00o;
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public boolean OooO0OO(float f) {
            return !this.OooO00o.OooO0oo();
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public float OooO0Oo() {
            return this.OooO00o.OooO0O0();
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public float OooO0o0() {
            return this.OooO00o.OooO0o0();
        }

        @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0o
        public boolean isEmpty() {
            return false;
        }
    }

    public o00OOO0O(List<? extends C1706oO<K>> list) {
        this.OooO0OO = OooOOOO(list);
    }

    public static <T> OooO0o<T> OooOOOO(List<? extends C1706oO<T>> list) {
        if (list.isEmpty()) {
            return new OooO0OO();
        }
        if (list.size() == 1) {
            return new OooOO0(list);
        }
        return new OooO(list);
    }

    public abstract A OooO(C1706oO<K> oOVar, float f);

    public void OooO00o(OooO0O0 oooO0O0) {
        this.OooO00o.add(oooO0O0);
    }

    public C1706oO<K> OooO0O0() {
        o000OO0O.OooO00o("BaseKeyframeAnimation#getCurrentKeyframe");
        C1706oO<K> OooO0O02 = this.OooO0OO.OooO0O0();
        o000OO0O.OooO0O0("BaseKeyframeAnimation#getCurrentKeyframe");
        return OooO0O02;
    }

    @FloatRange(from = 0.0d, m1101to = 1.0d)
    public float OooO0OO() {
        if (this.OooO0oo == -1.0f) {
            this.OooO0oo = this.OooO0OO.OooO0Oo();
        }
        return this.OooO0oo;
    }

    public float OooO0Oo() {
        C1706oO<K> OooO0O02 = OooO0O0();
        if (OooO0O02.OooO0oo()) {
            return 0.0f;
        }
        return OooO0O02.OooO0Oo.getInterpolation(OooO0o0());
    }

    public float OooO0o() {
        return this.OooO0Oo;
    }

    public float OooO0o0() {
        if (this.OooO0O0) {
            return 0.0f;
        }
        C1706oO<K> OooO0O02 = OooO0O0();
        if (OooO0O02.OooO0oo()) {
            return 0.0f;
        }
        return (this.OooO0Oo - OooO0O02.OooO0o0()) / (OooO0O02.OooO0O0() - OooO0O02.OooO0o0());
    }

    @FloatRange(from = 0.0d, m1101to = 1.0d)
    public final float OooO0oO() {
        if (this.OooO0oO == -1.0f) {
            this.OooO0oO = this.OooO0OO.OooO0o0();
        }
        return this.OooO0oO;
    }

    public A OooO0oo() {
        A a;
        float OooO0o0 = OooO0o0();
        if (this.OooO0o0 == null && this.OooO0OO.OooO00o(OooO0o0)) {
            return this.OooO0o;
        }
        C1706oO<K> OooO0O02 = OooO0O0();
        Interpolator interpolator = OooO0O02.OooO0o0;
        if (interpolator == null || OooO0O02.OooO0o == null) {
            a = OooO(OooO0O02, OooO0Oo());
        } else {
            a = OooOO0(OooO0O02, OooO0o0, interpolator.getInterpolation(OooO0o0), OooO0O02.OooO0o.getInterpolation(OooO0o0));
        }
        this.OooO0o = a;
        return a;
    }

    public A OooOO0(C1706oO<K> oOVar, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void OooOO0O() {
        for (int i = 0; i < this.OooO00o.size(); i++) {
            this.OooO00o.get(i).OooO00o();
        }
    }

    public void OooOO0o() {
        this.OooO0O0 = true;
    }

    public void OooOOO(@Nullable oOO0000<A> ooo0000) {
        oOO0000<A> ooo00002 = this.OooO0o0;
        if (ooo00002 != null) {
            ooo00002.OooO0OO(null);
        }
        this.OooO0o0 = ooo0000;
        if (ooo0000 != null) {
            ooo0000.OooO0OO(this);
        }
    }

    public void OooOOO0(@FloatRange(from = 0.0d, m1101to = 1.0d) float f) {
        if (!this.OooO0OO.isEmpty()) {
            if (f < OooO0oO()) {
                f = OooO0oO();
            } else if (f > OooO0OO()) {
                f = OooO0OO();
            }
            if (f != this.OooO0Oo) {
                this.OooO0Oo = f;
                if (this.OooO0OO.OooO0OO(f)) {
                    OooOO0O();
                }
            }
        }
    }
}
