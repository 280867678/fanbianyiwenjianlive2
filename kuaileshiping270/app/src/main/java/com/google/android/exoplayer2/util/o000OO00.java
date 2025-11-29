package com.google.android.exoplayer2.util;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class o000OO00 extends Drawable implements Drawable.Callback, Animatable {
    public o000O0O0 OooO0o0;
    public final ValueAnimator.AnimatorUpdateListener OooOO0o;
    @Nullable
    public String OooOOO;
    @Nullable
    public o0O00 OooOOO0;
    @Nullable
    public o000O0Oo OooOOOO;
    @Nullable
    public o0O000o0 OooOOOo;
    @Nullable
    public o00O00OO OooOOo;
    @Nullable
    public o000O0 OooOOo0;
    public boolean OooOOoo;
    public boolean OooOo;
    @Nullable
    public oO0Oo OooOo00;
    public boolean OooOo0O;
    public boolean OooOo0o;
    public final Matrix OooO0Oo = new Matrix();
    public final oO0Oo0o0 OooO0o = new oO0Oo0o0();
    public float OooO0oO = 1.0f;
    public boolean OooO0oo = true;
    public boolean OooO = false;
    public boolean OooOO0 = false;
    public final ArrayList<o000oOoO> OooOO0O = new ArrayList<>();
    public int OooOo0 = 255;
    public boolean OooOoO0 = true;
    public boolean OooOoO = false;

    /* loaded from: classes3.dex */
    public class OooO implements o000oOoO {
        public final /* synthetic */ o0O00OOO OooO00o;
        public final /* synthetic */ Object OooO0O0;
        public final /* synthetic */ oOO0000 OooO0OO;

        public OooO(o0O00OOO o0o00ooo, Object obj, oOO0000 ooo0000) {
            this.OooO00o = o0o00ooo;
            this.OooO0O0 = obj;
            this.OooO0OO = ooo0000;
        }

        @Override // com.google.android.exoplayer2.util.o000OO00.o000oOoO
        public void OooO00o(o000O0O0 o000o0o0) {
            o000OO00.this.OooO0OO(this.OooO00o, this.OooO0O0, this.OooO0OO);
        }
    }

    /* loaded from: classes3.dex */
    public class OooO00o implements o000oOoO {
        public final /* synthetic */ String OooO00o;

        public OooO00o(String str) {
            this.OooO00o = str;
        }

        @Override // com.google.android.exoplayer2.util.o000OO00.o000oOoO
        public void OooO00o(o000O0O0 o000o0o0) {
            o000OO00.this.OoooOo0(this.OooO00o);
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0O0 implements o000oOoO {
        public final /* synthetic */ int OooO00o;
        public final /* synthetic */ int OooO0O0;

        public OooO0O0(int i, int i2) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
        }

        @Override // com.google.android.exoplayer2.util.o000OO00.o000oOoO
        public void OooO00o(o000O0O0 o000o0o0) {
            o000OO00.this.OoooOOo(this.OooO00o, this.OooO0O0);
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0OO implements o000oOoO {
        public final /* synthetic */ int OooO00o;

        public OooO0OO(int i) {
            this.OooO00o = i;
        }

        @Override // com.google.android.exoplayer2.util.o000OO00.o000oOoO
        public void OooO00o(o000O0O0 o000o0o0) {
            o000OO00.this.OoooO00(this.OooO00o);
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0o implements o000oOoO {
        public final /* synthetic */ float OooO00o;

        public OooO0o(float f) {
            this.OooO00o = f;
        }

        @Override // com.google.android.exoplayer2.util.o000OO00.o000oOoO
        public void OooO00o(o000O0O0 o000o0o0) {
            o000OO00.this.OooooOO(this.OooO00o);
        }
    }

    /* loaded from: classes3.dex */
    public class OooOO0 implements ValueAnimator.AnimatorUpdateListener {
        public OooOO0() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (o000OO00.this.OooOo00 != null) {
                o000OO00.this.OooOo00.Oooo0O0(o000OO00.this.OooO0o.OooOOO0());
            }
        }
    }

    /* loaded from: classes3.dex */
    public class OooOO0O implements o000oOoO {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.o000OO00.o000oOoO
        public void OooO00o(o000O0O0 o000o0o0) {
            o000OO00.this.Oooo0OO();
        }
    }

    /* loaded from: classes3.dex */
    public class OooOOO implements o000oOoO {
        public final /* synthetic */ int OooO00o;

        public OooOOO(int i) {
            this.OooO00o = i;
        }

        @Override // com.google.android.exoplayer2.util.o000OO00.o000oOoO
        public void OooO00o(o000O0O0 o000o0o0) {
            o000OO00.this.OoooOoO(this.OooO00o);
        }
    }

    /* loaded from: classes3.dex */
    public class OooOOO0 implements o000oOoO {
        public OooOOO0() {
        }

        @Override // com.google.android.exoplayer2.util.o000OO00.o000oOoO
        public void OooO00o(o000O0O0 o000o0o0) {
            o000OO00.this.Oooo0o();
        }
    }

    /* loaded from: classes3.dex */
    public class OooOOOO implements o000oOoO {
        public final /* synthetic */ float OooO00o;

        public OooOOOO(float f) {
            this.OooO00o = f;
        }

        @Override // com.google.android.exoplayer2.util.o000OO00.o000oOoO
        public void OooO00o(o000O0O0 o000o0o0) {
            o000OO00.this.Ooooo00(this.OooO00o);
        }
    }

    /* loaded from: classes3.dex */
    public class OooOo implements o000oOoO {
        public final /* synthetic */ float OooO00o;

        public OooOo(float f) {
            this.OooO00o = f;
        }

        @Override // com.google.android.exoplayer2.util.o000OO00.o000oOoO
        public void OooO00o(o000O0O0 o000o0o0) {
            o000OO00.this.OoooOOO(this.OooO00o);
        }
    }

    /* loaded from: classes3.dex */
    public class OooOo00 implements o000oOoO {
        public final /* synthetic */ int OooO00o;

        public OooOo00(int i) {
            this.OooO00o = i;
        }

        @Override // com.google.android.exoplayer2.util.o000OO00.o000oOoO
        public void OooO00o(o000O0O0 o000o0o0) {
            o000OO00.this.OoooOO0(this.OooO00o);
        }
    }

    /* loaded from: classes3.dex */
    public class Oooo0 implements o000oOoO {
        public final /* synthetic */ String OooO00o;

        public Oooo0(String str) {
            this.OooO00o = str;
        }

        @Override // com.google.android.exoplayer2.util.o000OO00.o000oOoO
        public void OooO00o(o000O0O0 o000o0o0) {
            o000OO00.this.o000oOoO(this.OooO00o);
        }
    }

    /* loaded from: classes3.dex */
    public class Oooo000 implements o000oOoO {
        public final /* synthetic */ String OooO00o;

        public Oooo000(String str) {
            this.OooO00o = str;
        }

        @Override // com.google.android.exoplayer2.util.o000OO00.o000oOoO
        public void OooO00o(o000O0O0 o000o0o0) {
            o000OO00.this.OoooOoo(this.OooO00o);
        }
    }

    /* loaded from: classes3.dex */
    public interface o000oOoO {
        void OooO00o(o000O0O0 o000o0o0);
    }

    public o000OO00() {
        OooOO0 oooOO0 = new OooOO0();
        this.OooOO0o = oooOO0;
        this.OooO0o.addUpdateListener(oooOO0);
    }

    public void OooO() {
        if (this.OooO0o.isRunning()) {
            this.OooO0o.cancel();
        }
        this.OooO0o0 = null;
        this.OooOo00 = null;
        this.OooOOO0 = null;
        this.OooO0o.OooOO0O();
        invalidateSelf();
    }

    public <T> void OooO0OO(o0O00OOO o0o00ooo, T t, @Nullable oOO0000<T> ooo0000) {
        oO0Oo oo0oo = this.OooOo00;
        if (oo0oo == null) {
            this.OooOO0O.add(new OooO(o0o00ooo, t, ooo0000));
            return;
        }
        boolean z = true;
        if (o0o00ooo == o0O00OOO.OooO0OO) {
            oo0oo.OooO0oO(t, ooo0000);
        } else if (o0o00ooo.OooO0Oo() != null) {
            o0o00ooo.OooO0Oo().OooO0oO(t, ooo0000);
        } else {
            List<o0O00OOO> Oooo0o0 = Oooo0o0(o0o00ooo);
            for (int i = 0; i < Oooo0o0.size(); i++) {
                Oooo0o0.get(i).OooO0Oo().OooO0oO(t, ooo0000);
            }
            z = true ^ Oooo0o0.isEmpty();
        }
        if (z) {
            invalidateSelf();
            if (t == o00oOoo.OooOooo) {
                OooooOO(OooOoOO());
            }
        }
    }

    public final boolean OooO0Oo() {
        return this.OooO0oo || this.OooO;
    }

    public final boolean OooO0o() {
        o000O0O0 o000o0o0 = this.OooO0o0;
        return o000o0o0 == null || getBounds().isEmpty() || OooO0o0(getBounds()) == OooO0o0(o000o0o0.OooO0O0());
    }

    public final float OooO0o0(Rect rect) {
        return rect.width() / rect.height();
    }

    public final void OooO0oO() {
        oO0Oo oo0oo = new oO0Oo(this, oO0OOO00.OooO00o(this.OooO0o0), this.OooO0o0.OooOO0O(), this.OooO0o0);
        this.OooOo00 = oo0oo;
        if (this.OooOo0o) {
            oo0oo.Oooo00o(true);
        }
    }

    public void OooO0oo() {
        this.OooOO0O.clear();
        this.OooO0o.cancel();
    }

    public final void OooOO0(@NonNull Canvas canvas) {
        if (!OooO0o()) {
            OooOO0O(canvas);
        } else {
            OooOO0o(canvas);
        }
    }

    public final void OooOO0O(Canvas canvas) {
        float f;
        oO0Oo oo0oo = this.OooOo00;
        o000O0O0 o000o0o0 = this.OooO0o0;
        if (oo0oo != null && o000o0o0 != null) {
            int i = -1;
            Rect bounds = getBounds();
            float width = bounds.width() / o000o0o0.OooO0O0().width();
            float height = bounds.height() / o000o0o0.OooO0O0().height();
            if (this.OooOoO0) {
                float min = Math.min(width, height);
                if (min < 1.0f) {
                    f = 1.0f / min;
                    width /= f;
                    height /= f;
                } else {
                    f = 1.0f;
                }
                if (f > 1.0f) {
                    i = canvas.save();
                    float width2 = bounds.width() / 2.0f;
                    float height2 = bounds.height() / 2.0f;
                    float f2 = width2 * min;
                    float f3 = min * height2;
                    canvas.translate(width2 - f2, height2 - f3);
                    canvas.scale(f, f, f2, f3);
                }
            }
            this.OooO0Oo.reset();
            this.OooO0Oo.preScale(width, height);
            oo0oo.OooO0o(canvas, this.OooO0Oo, this.OooOo0);
            if (i > 0) {
                canvas.restoreToCount(i);
            }
        }
    }

    public final void OooOO0o(Canvas canvas) {
        float f;
        oO0Oo oo0oo = this.OooOo00;
        o000O0O0 o000o0o0 = this.OooO0o0;
        if (oo0oo != null && o000o0o0 != null) {
            float f2 = this.OooO0oO;
            float OooOo2 = OooOo(canvas, o000o0o0);
            if (f2 > OooOo2) {
                f = this.OooO0oO / OooOo2;
            } else {
                OooOo2 = f2;
                f = 1.0f;
            }
            int i = -1;
            if (f > 1.0f) {
                i = canvas.save();
                float width = o000o0o0.OooO0O0().width() / 2.0f;
                float height = o000o0o0.OooO0O0().height() / 2.0f;
                float f3 = width * OooOo2;
                float f4 = height * OooOo2;
                canvas.translate((OooOooO() * width) - f3, (OooOooO() * height) - f4);
                canvas.scale(f, f, f3, f4);
            }
            this.OooO0Oo.reset();
            this.OooO0Oo.preScale(OooOo2, OooOo2);
            oo0oo.OooO0o(canvas, this.OooO0Oo, this.OooOo0);
            if (i > 0) {
                canvas.restoreToCount(i);
            }
        }
    }

    public boolean OooOOO() {
        return this.OooOOoo;
    }

    public void OooOOO0(boolean z) {
        if (this.OooOOoo != z) {
            if (Build.VERSION.SDK_INT < 19) {
                oO0OO0O.OooO0OO("Merge paths are not supported pre-Kit Kat.");
                return;
            }
            this.OooOOoo = z;
            if (this.OooO0o0 != null) {
                OooO0oO();
            }
        }
    }

    @MainThread
    public void OooOOOO() {
        this.OooOO0O.clear();
        this.OooO0o.OooOO0o();
    }

    public o000O0O0 OooOOOo() {
        return this.OooO0o0;
    }

    public final o0O000o0 OooOOo() {
        if (getCallback() == null) {
            return null;
        }
        if (this.OooOOOo == null) {
            this.OooOOOo = new o0O000o0(getCallback(), this.OooOOo0);
        }
        return this.OooOOOo;
    }

    @Nullable
    public final Context OooOOo0() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public int OooOOoo() {
        return (int) this.OooO0o.OooOOO();
    }

    public final float OooOo(@NonNull Canvas canvas, o000O0O0 o000o0o0) {
        return Math.min(canvas.getWidth() / o000o0o0.OooO0O0().width(), canvas.getHeight() / o000o0o0.OooO0O0().height());
    }

    public final o0O00 OooOo0() {
        if (getCallback() == null) {
            return null;
        }
        o0O00 o0o00 = this.OooOOO0;
        if (o0o00 != null && !o0o00.OooO0O0(OooOOo0())) {
            this.OooOOO0 = null;
        }
        if (this.OooOOO0 == null) {
            this.OooOOO0 = new o0O00(getCallback(), this.OooOOO, this.OooOOOO, this.OooO0o0.OooOO0());
        }
        return this.OooOOO0;
    }

    @Nullable
    public Bitmap OooOo00(String str) {
        o0O00 OooOo0 = OooOo0();
        if (OooOo0 != null) {
            return OooOo0.OooO00o(str);
        }
        o000O0O0 o000o0o0 = this.OooO0o0;
        o000OOo0 o000ooo0 = o000o0o0 == null ? null : o000o0o0.OooOO0().get(str);
        if (o000ooo0 != null) {
            return o000ooo0.OooO00o();
        }
        return null;
    }

    @Nullable
    public String OooOo0O() {
        return this.OooOOO;
    }

    public float OooOo0o() {
        return this.OooO0o.OooOOOo();
    }

    @Nullable
    public o00O00 OooOoO() {
        o000O0O0 o000o0o0 = this.OooO0o0;
        if (o000o0o0 != null) {
            return o000o0o0.OooOOO();
        }
        return null;
    }

    public float OooOoO0() {
        return this.OooO0o.OooOOo0();
    }

    @FloatRange(from = 0.0d, m1101to = 1.0d)
    public float OooOoOO() {
        return this.OooO0o.OooOOO0();
    }

    @SuppressLint({"WrongConstant"})
    public int OooOoo() {
        return this.OooO0o.getRepeatMode();
    }

    public int OooOoo0() {
        return this.OooO0o.getRepeatCount();
    }

    public float OooOooO() {
        return this.OooO0oO;
    }

    public float OooOooo() {
        return this.OooO0o.OooOOo();
    }

    public void Oooo(o000O0 o000o0) {
        this.OooOOo0 = o000o0;
        o0O000o0 o0o000o0 = this.OooOOOo;
        if (o0o000o0 != null) {
            o0o000o0.OooO0OO(o000o0);
        }
    }

    public boolean Oooo0() {
        return this.OooOo;
    }

    @Nullable
    public o00O00OO Oooo000() {
        return this.OooOOo;
    }

    @Nullable
    public Typeface Oooo00O(String str, String str2) {
        o0O000o0 OooOOo = OooOOo();
        if (OooOOo != null) {
            return OooOOo.OooO0O0(str, str2);
        }
        return null;
    }

    public boolean Oooo00o() {
        oO0Oo0o0 oo0oo0o0 = this.OooO0o;
        if (oo0oo0o0 == null) {
            return false;
        }
        return oo0oo0o0.isRunning();
    }

    public void Oooo0O0() {
        this.OooOO0O.clear();
        this.OooO0o.OooOo00();
    }

    @MainThread
    public void Oooo0OO() {
        if (this.OooOo00 == null) {
            this.OooOO0O.add(new OooOO0O());
            return;
        }
        if (OooO0Oo() || OooOoo0() == 0) {
            this.OooO0o.OooOo0();
        }
        if (!OooO0Oo()) {
            OoooO00((int) (OooOooo() < 0.0f ? OooOoO0() : OooOo0o()));
            this.OooO0o.OooOO0o();
        }
    }

    @MainThread
    public void Oooo0o() {
        if (this.OooOo00 == null) {
            this.OooOO0O.add(new OooOOO0());
            return;
        }
        if (OooO0Oo() || OooOoo0() == 0) {
            this.OooO0o.OooOoO0();
        }
        if (!OooO0Oo()) {
            OoooO00((int) (OooOooo() < 0.0f ? OooOoO0() : OooOo0o()));
            this.OooO0o.OooOO0o();
        }
    }

    public List<o0O00OOO> Oooo0o0(o0O00OOO o0o00ooo) {
        if (this.OooOo00 == null) {
            oO0OO0O.OooO0OO("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.OooOo00.OooO0OO(o0o00ooo, 0, arrayList, new o0O00OOO(new String[0]));
        return arrayList;
    }

    public void Oooo0oO(boolean z) {
        this.OooOo = z;
    }

    public boolean Oooo0oo(o000O0O0 o000o0o0) {
        if (this.OooO0o0 == o000o0o0) {
            return false;
        }
        this.OooOoO = false;
        OooO();
        this.OooO0o0 = o000o0o0;
        OooO0oO();
        this.OooO0o.OooOoOO(o000o0o0);
        OooooOO(this.OooO0o.getAnimatedFraction());
        OoooooO(this.OooO0oO);
        Iterator it = new ArrayList(this.OooOO0O).iterator();
        while (it.hasNext()) {
            o000oOoO o000oooo = (o000oOoO) it.next();
            if (o000oooo != null) {
                o000oooo.OooO00o(o000o0o0);
            }
            it.remove();
        }
        this.OooOO0O.clear();
        o000o0o0.OooOo0O(this.OooOo0O);
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof ImageView)) {
            return true;
        }
        ImageView imageView = (ImageView) callback;
        imageView.setImageDrawable(null);
        imageView.setImageDrawable(this);
        return true;
    }

    public void OoooO(@Nullable String str) {
        this.OooOOO = str;
    }

    public void OoooO0(boolean z) {
        this.OooO = z;
    }

    public void OoooO00(int i) {
        if (this.OooO0o0 == null) {
            this.OooOO0O.add(new OooO0OO(i));
        } else {
            this.OooO0o.OooOoo0(i);
        }
    }

    public void OoooO0O(o000O0Oo o000o0oo) {
        this.OooOOOO = o000o0oo;
        o0O00 o0o00 = this.OooOOO0;
        if (o0o00 != null) {
            o0o00.OooO0Oo(o000o0oo);
        }
    }

    public void OoooOO0(int i) {
        if (this.OooO0o0 == null) {
            this.OooOO0O.add(new OooOo00(i));
        } else {
            this.OooO0o.OooOoo(i + 0.99f);
        }
    }

    public void OoooOOO(@FloatRange(from = 0.0d, m1101to = 1.0d) float f) {
        o000O0O0 o000o0o0 = this.OooO0o0;
        if (o000o0o0 == null) {
            this.OooOO0O.add(new OooOo(f));
        } else {
            OoooOO0((int) oO0oO000.OooOO0O(o000o0o0.OooOOOo(), this.OooO0o0.OooO0o(), f));
        }
    }

    public void OoooOOo(int i, int i2) {
        if (this.OooO0o0 == null) {
            this.OooOO0O.add(new OooO0O0(i, i2));
        } else {
            this.OooO0o.OooOooO(i, i2 + 0.99f);
        }
    }

    public void OoooOo0(String str) {
        o000O0O0 o000o0o0 = this.OooO0o0;
        if (o000o0o0 == null) {
            this.OooOO0O.add(new OooO00o(str));
            return;
        }
        o0O00oO0 OooOO0o = o000o0o0.OooOO0o(str);
        if (OooOO0o != null) {
            int i = (int) OooOO0o.OooO0O0;
            OoooOOo(i, ((int) OooOO0o.OooO0OO) + i);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void OoooOoO(int i) {
        if (this.OooO0o0 == null) {
            this.OooOO0O.add(new OooOOO(i));
        } else {
            this.OooO0o.OooOooo(i);
        }
    }

    public void OoooOoo(String str) {
        o000O0O0 o000o0o0 = this.OooO0o0;
        if (o000o0o0 == null) {
            this.OooOO0O.add(new Oooo000(str));
            return;
        }
        o0O00oO0 OooOO0o = o000o0o0.OooOO0o(str);
        if (OooOO0o != null) {
            OoooOoO((int) OooOO0o.OooO0O0);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void Ooooo00(float f) {
        o000O0O0 o000o0o0 = this.OooO0o0;
        if (o000o0o0 == null) {
            this.OooOO0O.add(new OooOOOO(f));
        } else {
            OoooOoO((int) oO0oO000.OooOO0O(o000o0o0.OooOOOo(), this.OooO0o0.OooO0o(), f));
        }
    }

    public void Ooooo0o(boolean z) {
        if (this.OooOo0o != z) {
            this.OooOo0o = z;
            oO0Oo oo0oo = this.OooOo00;
            if (oo0oo != null) {
                oo0oo.Oooo00o(z);
            }
        }
    }

    public void OooooO0(boolean z) {
        this.OooOo0O = z;
        o000O0O0 o000o0o0 = this.OooO0o0;
        if (o000o0o0 != null) {
            o000o0o0.OooOo0O(z);
        }
    }

    public void OooooOO(@FloatRange(from = 0.0d, m1101to = 1.0d) float f) {
        if (this.OooO0o0 == null) {
            this.OooOO0O.add(new OooO0o(f));
            return;
        }
        o000OO0O.OooO00o("Drawable#setProgress");
        this.OooO0o.OooOoo0(this.OooO0o0.OooO0oo(f));
        o000OO0O.OooO0O0("Drawable#setProgress");
    }

    public void OooooOo(int i) {
        this.OooO0o.setRepeatCount(i);
    }

    public void Oooooo(boolean z) {
        this.OooOO0 = z;
    }

    public void Oooooo0(int i) {
        this.OooO0o.setRepeatMode(i);
    }

    public void OoooooO(float f) {
        this.OooO0oO = f;
    }

    public void Ooooooo(float f) {
        this.OooO0o.Oooo000(f);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.OooOoO = false;
        o000OO0O.OooO00o("Drawable#draw");
        if (this.OooOO0) {
            try {
                OooOO0(canvas);
            } catch (Throwable th) {
                oO0OO0O.OooO0O0("Lottie crashed in draw!", th);
            }
        } else {
            OooOO0(canvas);
        }
        o000OO0O.OooO0O0("Drawable#draw");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.OooOo0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        o000O0O0 o000o0o0 = this.OooO0o0;
        if (o000o0o0 == null) {
            return -1;
        }
        return (int) (o000o0o0.OooO0O0().height() * OooOooO());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        o000O0O0 o000o0o0 = this.OooO0o0;
        if (o000o0o0 == null) {
            return -1;
        }
        return (int) (o000o0o0.OooO0O0().width() * OooOooO());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (!this.OooOoO) {
            this.OooOoO = true;
            Drawable.Callback callback = getCallback();
            if (callback != null) {
                callback.invalidateDrawable(this);
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return Oooo00o();
    }

    public void o000oOoO(String str) {
        o000O0O0 o000o0o0 = this.OooO0o0;
        if (o000o0o0 == null) {
            this.OooOO0O.add(new Oooo0(str));
            return;
        }
        o0O00oO0 OooOO0o = o000o0o0.OooOO0o(str);
        if (OooOO0o != null) {
            OoooOO0((int) (OooOO0o.OooO0O0 + OooOO0o.OooO0OO));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public boolean o00O0O() {
        return this.OooOOo == null && this.OooO0o0.OooO0OO().size() > 0;
    }

    public void o0OoOo0(Boolean bool) {
        this.OooO0oo = bool.booleanValue();
    }

    public void ooOO(o00O00OO o00o00oo) {
        this.OooOOo = o00o00oo;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, m1100to = 255) int i) {
        this.OooOo0 = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        oO0OO0O.OooO0OO("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && !((View) callback).isInEditMode()) {
            Oooo0OO();
        }
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void stop() {
        OooOOOO();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }
}
