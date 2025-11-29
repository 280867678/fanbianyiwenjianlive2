package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.util.o00;
import com.google.android.exoplayer2.util.o000O;
import com.google.android.exoplayer2.util.o000O0;
import com.google.android.exoplayer2.util.o000O0O0;
import com.google.android.exoplayer2.util.o000O0Oo;
import com.google.android.exoplayer2.util.o000OO00;
import com.google.android.exoplayer2.util.o000OO0O;
import com.google.android.exoplayer2.util.o00O00;
import com.google.android.exoplayer2.util.o00O000;
import com.google.android.exoplayer2.util.o00O000o;
import com.google.android.exoplayer2.util.o00O00O;
import com.google.android.exoplayer2.util.o00O00OO;
import com.google.android.exoplayer2.util.o00oOoo;
import com.google.android.exoplayer2.util.o0O00OOO;
import com.google.android.exoplayer2.util.o0O0ooO;
import com.google.android.exoplayer2.util.oO0OO0O;
import com.google.android.exoplayer2.util.oOO0000;
import com.google.android.exoplayer2.util.oOO00O;
import com.google.android.exoplayer2.util.oOo00o00;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class LottieAnimationView extends AppCompatImageView {
    public boolean OooO;
    @Nullable
    public o00<Throwable> OooO0o;
    public String OooOO0;
    @RawRes
    public int OooOO0O;
    @Nullable
    public o00O000o<o000O0O0> OooOo0;
    @Nullable
    public o000O0O0 OooOo0O;
    public static final String OooOo0o = LottieAnimationView.class.getSimpleName();
    public static final o00<Throwable> OooOo = new OooO00o();
    public final o00<o000O0O0> OooO0Oo = new OooO0O0();
    public final o00<Throwable> OooO0o0 = new OooO0OO();
    @DrawableRes
    public int OooO0oO = 0;
    public final o000OO00 OooO0oo = new o000OO00();
    public boolean OooOO0o = false;
    public boolean OooOOO0 = false;
    public boolean OooOOO = false;
    public boolean OooOOOO = false;
    public boolean OooOOOo = false;
    public boolean OooOOo0 = true;
    public o00O00O OooOOo = o00O00O.AUTOMATIC;
    public final Set<o0O0ooO> OooOOoo = new HashSet();
    public int OooOo00 = 0;

    /* loaded from: classes3.dex */
    public class OooO implements Callable<o00O000<o000O0O0>> {
        public final /* synthetic */ String OooO00o;

        public OooO(String str) {
            this.OooO00o = str;
        }

        /* renamed from: OooO00o */
        public o00O000<o000O0O0> call() {
            return LottieAnimationView.this.OooOOo0 ? o000O.OooO0o(LottieAnimationView.this.getContext(), this.OooO00o) : o000O.OooO0oO(LottieAnimationView.this.getContext(), this.OooO00o, null);
        }
    }

    /* loaded from: classes3.dex */
    public class OooO00o implements o00<Throwable> {
        /* renamed from: OooO0O0 */
        public void OooO00o(Throwable th) {
            if (oOo00o00.OooOO0O(th)) {
                oO0OO0O.OooO0Oo("Unable to load composition.", th);
                return;
            }
            throw new IllegalStateException("Unable to parse composition", th);
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0O0 implements o00<o000O0O0> {
        public OooO0O0() {
        }

        /* renamed from: OooO0O0 */
        public void OooO00o(o000O0O0 o000o0o0) {
            LottieAnimationView.this.setComposition(o000o0o0);
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0OO implements o00<Throwable> {
        public OooO0OO() {
        }

        /* renamed from: OooO0O0 */
        public void OooO00o(Throwable th) {
            if (LottieAnimationView.this.OooO0oO != 0) {
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                lottieAnimationView.setImageResource(lottieAnimationView.OooO0oO);
            }
            (LottieAnimationView.this.OooO0o == null ? LottieAnimationView.OooOo : LottieAnimationView.this.OooO0o).OooO00o(th);
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0o implements Callable<o00O000<o000O0O0>> {
        public final /* synthetic */ int OooO00o;

        public OooO0o(int i) {
            this.OooO00o = i;
        }

        /* renamed from: OooO00o */
        public o00O000<o000O0O0> call() {
            return LottieAnimationView.this.OooOOo0 ? o000O.OooOOOO(LottieAnimationView.this.getContext(), this.OooO00o) : o000O.OooOOOo(LottieAnimationView.this.getContext(), this.OooO00o, null);
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class OooOO0 {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[o00O00O.values().length];
            OooO00o = iArr;
            try {
                iArr[o00O00O.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[o00O00O.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[o00O00O.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new OooO00o();
        public int OooO;
        public String OooO0Oo;
        public float OooO0o;
        public int OooO0o0;
        public boolean OooO0oO;
        public String OooO0oo;
        public int OooOO0;

        /* loaded from: classes3.dex */
        public class OooO00o implements Parcelable.Creator<SavedState> {
            /* renamed from: OooO00o */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* renamed from: OooO0O0 */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, OooO00o oooO00o) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.OooO0Oo);
            parcel.writeFloat(this.OooO0o);
            parcel.writeInt(this.OooO0oO ? 1 : 0);
            parcel.writeString(this.OooO0oo);
            parcel.writeInt(this.OooO);
            parcel.writeInt(this.OooOO0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.OooO0Oo = parcel.readString();
            this.OooO0o = parcel.readFloat();
            this.OooO0oO = parcel.readInt() != 1 ? false : true;
            this.OooO0oo = parcel.readString();
            this.OooO = parcel.readInt();
            this.OooOO0 = parcel.readInt();
        }
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        OooOOO0(attributeSet, R$attr.lottieAnimationViewStyle);
    }

    private void setCompositionTask(o00O000o<o000O0O0> o00o000o) {
        OooO0oo();
        OooO0oO();
        o00o000o.OooO0o(this.OooO0Oo);
        o00o000o.OooO0o0(this.OooO0o0);
        this.OooOo0 = o00o000o;
    }

    public void OooO(boolean z) {
        this.OooO0oo.OooOOO0(z);
    }

    @MainThread
    public void OooO0o() {
        this.OooOOO = false;
        this.OooOOO0 = false;
        this.OooOO0o = false;
        this.OooO0oo.OooO0oo();
        OooOO0();
    }

    public <T> void OooO0o0(o0O00OOO o0o00ooo, T t, oOO0000<T> ooo0000) {
        this.OooO0oo.OooO0OO(o0o00ooo, t, ooo0000);
    }

    public final void OooO0oO() {
        o00O000o<o000O0O0> o00o000o = this.OooOo0;
        if (o00o000o != null) {
            o00o000o.OooOO0O(this.OooO0Oo);
            this.OooOo0.OooOO0(this.OooO0o0);
        }
    }

    public final void OooO0oo() {
        this.OooOo0O = null;
        this.OooO0oo.OooO();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0044, code lost:
        if (r3 != false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void OooOO0() {
        /*
            r5 = this;
            int[] r0 = com.airbnb.lottie.LottieAnimationView.OooOO0.OooO00o
            com.google.android.exoplayer2.util.o00O00O r1 = r5.OooOOo
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 2
            r2 = 1
            if (r0 == r2) goto L46
            if (r0 == r1) goto L13
            r3 = 3
            if (r0 == r3) goto L15
        L13:
            r1 = 1
            goto L46
        L15:
            com.google.android.exoplayer2.util.o000O0O0 r0 = r5.OooOo0O
            r3 = 0
            if (r0 == 0) goto L27
            boolean r0 = r0.OooOOo0()
            if (r0 == 0) goto L27
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 28
            if (r0 >= r4) goto L27
            goto L44
        L27:
            com.google.android.exoplayer2.util.o000O0O0 r0 = r5.OooOo0O
            if (r0 == 0) goto L33
            int r0 = r0.OooOOO0()
            r4 = 4
            if (r0 <= r4) goto L33
            goto L44
        L33:
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 21
            if (r0 >= r4) goto L3a
            goto L44
        L3a:
            r4 = 24
            if (r0 == r4) goto L44
            r4 = 25
            if (r0 != r4) goto L43
            goto L44
        L43:
            r3 = 1
        L44:
            if (r3 == 0) goto L13
        L46:
            int r0 = r5.getLayerType()
            if (r1 == r0) goto L50
            r0 = 0
            r5.setLayerType(r1, r0)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieAnimationView.OooOO0():void");
    }

    public final o00O000o<o000O0O0> OooOO0O(String str) {
        if (isInEditMode()) {
            return new o00O000o<>(new OooO(str), true);
        }
        return this.OooOOo0 ? o000O.OooO0Oo(getContext(), str) : o000O.OooO0o0(getContext(), str, null);
    }

    public final o00O000o<o000O0O0> OooOO0o(@RawRes int i) {
        if (isInEditMode()) {
            return new o00O000o<>(new OooO0o(i), true);
        }
        return this.OooOOo0 ? o000O.OooOOO0(getContext(), i) : o000O.OooOOO(getContext(), i, null);
    }

    public boolean OooOOO() {
        return this.OooO0oo.Oooo00o();
    }

    public final void OooOOO0(@Nullable AttributeSet attributeSet, @AttrRes int i) {
        String string;
        boolean z = false;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.LottieAnimationView, i, 0);
        this.OooOOo0 = obtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_cacheComposition, true);
        boolean hasValue = obtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_rawRes);
        boolean hasValue2 = obtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_fileName);
        boolean hasValue3 = obtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_url);
        if (!hasValue || !hasValue2) {
            if (hasValue) {
                int resourceId = obtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_rawRes, 0);
                if (resourceId != 0) {
                    setAnimation(resourceId);
                }
            } else if (hasValue2) {
                String string2 = obtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_fileName);
                if (string2 != null) {
                    setAnimation(string2);
                }
            } else if (hasValue3 && (string = obtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_url)) != null) {
                setAnimationFromUrl(string);
            }
            setFallbackResource(obtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_fallbackRes, 0));
            if (obtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_autoPlay, false)) {
                this.OooOOO = true;
                this.OooOOOo = true;
            }
            if (obtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_loop, false)) {
                this.OooO0oo.OooooOo(-1);
            }
            if (obtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_repeatMode)) {
                setRepeatMode(obtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_repeatMode, 1));
            }
            if (obtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_repeatCount)) {
                setRepeatCount(obtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_repeatCount, -1));
            }
            if (obtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_speed)) {
                setSpeed(obtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_speed, 1.0f));
            }
            setImageAssetsFolder(obtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_imageAssetsFolder));
            setProgress(obtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_progress, 0.0f));
            OooO(obtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
            if (obtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_colorFilter)) {
                OooO0o0(new o0O00OOO("**"), o00oOoo.Oooo0OO, new oOO0000(new oOO00O(AppCompatResources.getColorStateList(getContext(), obtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_colorFilter, -1)).getDefaultColor())));
            }
            if (obtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_scale)) {
                this.OooO0oo.OoooooO(obtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_scale, 1.0f));
            }
            if (obtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_renderMode)) {
                int i2 = obtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_renderMode, o00O00O.AUTOMATIC.ordinal());
                if (i2 >= o00O00O.values().length) {
                    i2 = o00O00O.AUTOMATIC.ordinal();
                }
                setRenderMode(o00O00O.values()[i2]);
            }
            setIgnoreDisabledSystemAnimations(obtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
            obtainStyledAttributes.recycle();
            o000OO00 o000oo00 = this.OooO0oo;
            if (oOo00o00.OooO0o(getContext()) != 0.0f) {
                z = true;
            }
            o000oo00.o0OoOo0(Boolean.valueOf(z));
            OooOO0();
            this.OooO = true;
            return;
        }
        throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
    }

    @MainThread
    public void OooOOOO() {
        this.OooOOOo = false;
        this.OooOOO = false;
        this.OooOOO0 = false;
        this.OooOO0o = false;
        this.OooO0oo.Oooo0O0();
        OooOO0();
    }

    @MainThread
    public void OooOOOo() {
        if (isShown()) {
            this.OooO0oo.Oooo0OO();
            OooOO0();
            return;
        }
        this.OooOO0o = true;
    }

    public void OooOOo(InputStream inputStream, @Nullable String str) {
        setCompositionTask(o000O.OooO0oo(inputStream, str));
    }

    @MainThread
    public void OooOOo0() {
        if (isShown()) {
            this.OooO0oo.Oooo0o();
            OooOO0();
            return;
        }
        this.OooOO0o = false;
        this.OooOOO0 = true;
    }

    public void OooOOoo(String str, @Nullable String str2) {
        OooOOo(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public final void OooOo00() {
        boolean OooOOO = OooOOO();
        setImageDrawable(null);
        setImageDrawable(this.OooO0oo);
        if (OooOOO) {
            this.OooO0oo.Oooo0o();
        }
    }

    @Override // android.view.View
    public void buildDrawingCache(boolean z) {
        o000OO0O.OooO00o("buildDrawingCache");
        this.OooOo00++;
        super.buildDrawingCache(z);
        if (this.OooOo00 == 1 && getWidth() > 0 && getHeight() > 0 && getLayerType() == 1 && getDrawingCache(z) == null) {
            setRenderMode(o00O00O.HARDWARE);
        }
        this.OooOo00--;
        o000OO0O.OooO0O0("buildDrawingCache");
    }

    @Nullable
    public o000O0O0 getComposition() {
        return this.OooOo0O;
    }

    public long getDuration() {
        o000O0O0 o000o0o0 = this.OooOo0O;
        if (o000o0o0 != null) {
            return o000o0o0.OooO0Oo();
        }
        return 0L;
    }

    public int getFrame() {
        return this.OooO0oo.OooOOoo();
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.OooO0oo.OooOo0O();
    }

    public float getMaxFrame() {
        return this.OooO0oo.OooOo0o();
    }

    public float getMinFrame() {
        return this.OooO0oo.OooOoO0();
    }

    @Nullable
    public o00O00 getPerformanceTracker() {
        return this.OooO0oo.OooOoO();
    }

    @FloatRange(from = 0.0d, m1101to = 1.0d)
    public float getProgress() {
        return this.OooO0oo.OooOoOO();
    }

    public int getRepeatCount() {
        return this.OooO0oo.OooOoo0();
    }

    public int getRepeatMode() {
        return this.OooO0oo.OooOoo();
    }

    public float getScale() {
        return this.OooO0oo.OooOooO();
    }

    public float getSpeed() {
        return this.OooO0oo.OooOooo();
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        o000OO00 o000oo00 = this.OooO0oo;
        if (drawable2 == o000oo00) {
            super.invalidateDrawable(o000oo00);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && (this.OooOOOo || this.OooOOO)) {
            OooOOOo();
            this.OooOOOo = false;
            this.OooOOO = false;
        }
        if (Build.VERSION.SDK_INT < 23) {
            onVisibilityChanged(this, getVisibility());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        if (OooOOO()) {
            OooO0o();
            this.OooOOO = true;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        String str = savedState.OooO0Oo;
        this.OooOO0 = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.OooOO0);
        }
        int i = savedState.OooO0o0;
        this.OooOO0O = i;
        if (i != 0) {
            setAnimation(i);
        }
        setProgress(savedState.OooO0o);
        if (savedState.OooO0oO) {
            OooOOOo();
        }
        this.OooO0oo.OoooO(savedState.OooO0oo);
        setRepeatMode(savedState.OooO);
        setRepeatCount(savedState.OooOO0);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.OooO0Oo = this.OooOO0;
        savedState.OooO0o0 = this.OooOO0O;
        savedState.OooO0o = this.OooO0oo.OooOoOO();
        savedState.OooO0oO = this.OooO0oo.Oooo00o() || (!ViewCompat.isAttachedToWindow(this) && this.OooOOO);
        savedState.OooO0oo = this.OooO0oo.OooOo0O();
        savedState.OooO = this.OooO0oo.OooOoo();
        savedState.OooOO0 = this.OooO0oo.OooOoo0();
        return savedState;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        if (this.OooO) {
            if (isShown()) {
                if (this.OooOOO0) {
                    OooOOo0();
                } else if (this.OooOO0o) {
                    OooOOOo();
                }
                this.OooOOO0 = false;
                this.OooOO0o = false;
            } else if (OooOOO()) {
                OooOOOO();
                this.OooOOO0 = true;
            }
        }
    }

    public void setAnimation(@RawRes int i) {
        this.OooOO0O = i;
        this.OooOO0 = null;
        setCompositionTask(OooOO0o(i));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        OooOOoo(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.OooOOo0 ? o000O.OooOOo0(getContext(), str) : o000O.OooOOo(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.OooO0oo.Oooo0oO(z);
    }

    public void setCacheComposition(boolean z) {
        this.OooOOo0 = z;
    }

    public void setComposition(@NonNull o000O0O0 o000o0o0) {
        if (o000OO0O.OooO00o) {
            String str = "Set Composition \n" + o000o0o0;
        }
        this.OooO0oo.setCallback(this);
        this.OooOo0O = o000o0o0;
        this.OooOOOO = true;
        boolean Oooo0oo = this.OooO0oo.Oooo0oo(o000o0o0);
        this.OooOOOO = false;
        OooOO0();
        if (getDrawable() != this.OooO0oo || Oooo0oo) {
            if (!Oooo0oo) {
                OooOo00();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            for (o0O0ooO o0o0ooo : this.OooOOoo) {
                o0o0ooo.OooO00o(o000o0o0);
            }
        }
    }

    public void setFailureListener(@Nullable o00<Throwable> o00Var) {
        this.OooO0o = o00Var;
    }

    public void setFallbackResource(@DrawableRes int i) {
        this.OooO0oO = i;
    }

    public void setFontAssetDelegate(o000O0 o000o0) {
        this.OooO0oo.Oooo(o000o0);
    }

    public void setFrame(int i) {
        this.OooO0oo.OoooO00(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.OooO0oo.OoooO0(z);
    }

    public void setImageAssetDelegate(o000O0Oo o000o0oo) {
        this.OooO0oo.OoooO0O(o000o0oo);
    }

    public void setImageAssetsFolder(String str) {
        this.OooO0oo.OoooO(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        OooO0oO();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        OooO0oO();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        OooO0oO();
        super.setImageResource(i);
    }

    public void setMaxFrame(int i) {
        this.OooO0oo.OoooOO0(i);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, m1101to = 1.0d) float f) {
        this.OooO0oo.OoooOOO(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.OooO0oo.OoooOo0(str);
    }

    public void setMinFrame(int i) {
        this.OooO0oo.OoooOoO(i);
    }

    public void setMinProgress(float f) {
        this.OooO0oo.Ooooo00(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.OooO0oo.Ooooo0o(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.OooO0oo.OooooO0(z);
    }

    public void setProgress(@FloatRange(from = 0.0d, m1101to = 1.0d) float f) {
        this.OooO0oo.OooooOO(f);
    }

    public void setRenderMode(o00O00O o00o00o) {
        this.OooOOo = o00o00o;
        OooOO0();
    }

    public void setRepeatCount(int i) {
        this.OooO0oo.OooooOo(i);
    }

    public void setRepeatMode(int i) {
        this.OooO0oo.Oooooo0(i);
    }

    public void setSafeMode(boolean z) {
        this.OooO0oo.Oooooo(z);
    }

    public void setScale(float f) {
        this.OooO0oo.OoooooO(f);
        if (getDrawable() == this.OooO0oo) {
            OooOo00();
        }
    }

    public void setSpeed(float f) {
        this.OooO0oo.Ooooooo(f);
    }

    public void setTextDelegate(o00O00OO o00o00oo) {
        this.OooO0oo.ooOO(o00o00oo);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        o000OO00 o000oo00;
        if (!this.OooOOOO && drawable == (o000oo00 = this.OooO0oo) && o000oo00.Oooo00o()) {
            OooOOOO();
        } else if (!this.OooOOOO && (drawable instanceof o000OO00)) {
            o000OO00 o000oo002 = (o000OO00) drawable;
            if (o000oo002.Oooo00o()) {
                o000oo002.Oooo0O0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.OooO0oo.o000oOoO(str);
    }

    public void setMinFrame(String str) {
        this.OooO0oo.OoooOoo(str);
    }

    public void setAnimation(String str) {
        this.OooOO0 = str;
        this.OooOO0O = 0;
        setCompositionTask(OooOO0O(str));
    }
}
