package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0212aj;
import android.support.annotation.AbstractC0225au;
import android.support.annotation.AbstractC0243q;
import android.support.p022v7.widget.AppCompatImageView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.JsonReader;
import android.util.SparseArray;
import android.view.View;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.model.C2591e;
import com.airbnb.lottie.p054e.AbstractC2534l;
import com.airbnb.lottie.p054e.C2524b;
import com.airbnb.lottie.p054e.C2532j;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.StringReader;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* renamed from: a */
    public static final CacheStrategy f4554a = CacheStrategy.Weak;

    /* renamed from: b */
    private static final String f4555b = LottieAnimationView.class.getSimpleName();

    /* renamed from: c */
    private static final SparseArray<C2535f> f4556c = new SparseArray<>();

    /* renamed from: d */
    private static final SparseArray<WeakReference<C2535f>> f4557d = new SparseArray<>();

    /* renamed from: e */
    private static final Map<String, C2535f> f4558e = new HashMap();

    /* renamed from: f */
    private static final Map<String, WeakReference<C2535f>> f4559f = new HashMap();

    /* renamed from: i */
    private CacheStrategy f4562i;

    /* renamed from: j */
    private String f4563j;
    @AbstractC0212aj

    /* renamed from: k */
    private int f4564k;
    @AbstractC0209ag

    /* renamed from: o */
    private AbstractC2470b f4568o;
    @AbstractC0209ag

    /* renamed from: p */
    private C2535f f4569p;

    /* renamed from: g */
    private final AbstractC2553j f4560g = new AbstractC2553j() { // from class: com.airbnb.lottie.LottieAnimationView.1
        @Override // com.airbnb.lottie.AbstractC2553j
        /* renamed from: a */
        public void mo67390a(@AbstractC0209ag C2535f fVar) {
            if (fVar != null) {
                LottieAnimationView.this.setComposition(fVar);
            }
            LottieAnimationView.this.f4568o = null;
        }
    };

    /* renamed from: h */
    private final C2537g f4561h = new C2537g();

    /* renamed from: l */
    private boolean f4565l = false;

    /* renamed from: m */
    private boolean f4566m = false;

    /* renamed from: n */
    private boolean f4567n = false;

    /* loaded from: classes2.dex */
    public enum CacheStrategy {
        None,
        Weak,
        Strong
    }

    public LottieAnimationView(Context context) {
        super(context);
        m67761a((AttributeSet) null);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m67761a(attributeSet);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m67761a(attributeSet);
    }

    /* renamed from: a */
    private void m67761a(@AbstractC0209ag AttributeSet attributeSet) {
        String string;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C2421R.styleable.LottieAnimationView);
        this.f4562i = CacheStrategy.values()[obtainStyledAttributes.getInt(C2421R.styleable.LottieAnimationView_lottie_cacheStrategy, f4554a.ordinal())];
        if (!isInEditMode()) {
            boolean hasValue = obtainStyledAttributes.hasValue(C2421R.styleable.LottieAnimationView_lottie_rawRes);
            boolean hasValue2 = obtainStyledAttributes.hasValue(C2421R.styleable.LottieAnimationView_lottie_fileName);
            if (hasValue && hasValue2) {
                throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use use only one at once.");
            } else if (hasValue) {
                int resourceId = obtainStyledAttributes.getResourceId(C2421R.styleable.LottieAnimationView_lottie_rawRes, 0);
                if (resourceId != 0) {
                    setAnimation(resourceId);
                }
            } else if (hasValue2 && (string = obtainStyledAttributes.getString(C2421R.styleable.LottieAnimationView_lottie_fileName)) != null) {
                setAnimation(string);
            }
        }
        if (obtainStyledAttributes.getBoolean(C2421R.styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.f4565l = true;
            this.f4566m = true;
        }
        if (obtainStyledAttributes.getBoolean(C2421R.styleable.LottieAnimationView_lottie_loop, false)) {
            this.f4561h.m67419e(-1);
        }
        if (obtainStyledAttributes.hasValue(C2421R.styleable.LottieAnimationView_lottie_repeatMode)) {
            setRepeatMode(obtainStyledAttributes.getInt(C2421R.styleable.LottieAnimationView_lottie_repeatMode, 1));
        }
        if (obtainStyledAttributes.hasValue(C2421R.styleable.LottieAnimationView_lottie_repeatCount)) {
            setRepeatCount(obtainStyledAttributes.getInt(C2421R.styleable.LottieAnimationView_lottie_repeatCount, -1));
        }
        setImageAssetsFolder(obtainStyledAttributes.getString(C2421R.styleable.LottieAnimationView_lottie_imageAssetsFolder));
        setProgress(obtainStyledAttributes.getFloat(C2421R.styleable.LottieAnimationView_lottie_progress, 0.0f));
        m67755a(obtainStyledAttributes.getBoolean(C2421R.styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        if (obtainStyledAttributes.hasValue(C2421R.styleable.LottieAnimationView_lottie_colorFilter)) {
            m67758a(new C2591e("**"), (C2591e) AbstractC2552i.f4915x, (C2532j<C2591e>) new C2532j(new C2557l(obtainStyledAttributes.getColor(C2421R.styleable.LottieAnimationView_lottie_colorFilter, 0))));
        }
        if (obtainStyledAttributes.hasValue(C2421R.styleable.LottieAnimationView_lottie_scale)) {
            this.f4561h.m67420e(obtainStyledAttributes.getFloat(C2421R.styleable.LottieAnimationView_lottie_scale, 1.0f));
        }
        obtainStyledAttributes.recycle();
        m67730u();
    }

    @Override // android.support.p022v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        m67765a();
        m67732s();
        super.setImageResource(i);
    }

    @Override // android.support.p022v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        m67762a(drawable, true);
    }

    /* renamed from: a */
    private void m67762a(Drawable drawable, boolean z) {
        if (z && drawable != this.f4561h) {
            m67765a();
        }
        m67732s();
        super.setImageDrawable(drawable);
    }

    @Override // android.support.p022v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        m67765a();
        m67732s();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@AbstractC0208af Drawable drawable) {
        Drawable drawable2 = getDrawable();
        C2537g gVar = this.f4561h;
        if (drawable2 == gVar) {
            super.invalidateDrawable(gVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4580a = this.f4563j;
        savedState.f4581b = this.f4564k;
        savedState.f4582c = this.f4561h.m67462C();
        savedState.f4583d = this.f4561h.m67402v();
        savedState.f4584e = this.f4561h.m67421e();
        savedState.f4585f = this.f4561h.m67405s();
        savedState.f4586g = this.f4561h.m67404t();
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f4563j = savedState.f4580a;
        if (!TextUtils.isEmpty(this.f4563j)) {
            setAnimation(this.f4563j);
        }
        this.f4564k = savedState.f4581b;
        int i = this.f4564k;
        if (i != 0) {
            setAnimation(i);
        }
        setProgress(savedState.f4582c);
        if (savedState.f4583d) {
            m67744g();
        }
        this.f4561h.m67440a(savedState.f4584e);
        setRepeatMode(savedState.f4585f);
        setRepeatCount(savedState.f4586g);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f4566m && this.f4565l) {
            m67744g();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        if (m67739l()) {
            m67738m();
            this.f4565l = true;
        }
        m67765a();
        super.onDetachedFromWindow();
    }

    @AbstractC0225au
    /* renamed from: a */
    void m67765a() {
        C2537g gVar = this.f4561h;
        if (gVar != null) {
            gVar.m67418f();
        }
    }

    /* renamed from: a */
    public void m67755a(boolean z) {
        this.f4561h.m67437a(z);
    }

    /* renamed from: b */
    public boolean m67754b() {
        return this.f4561h.m67424d();
    }

    @Deprecated
    /* renamed from: c */
    public void m67750c() {
        m67749c(true);
    }

    @Deprecated
    /* renamed from: b */
    public void m67751b(boolean z) {
        m67749c(z);
    }

    /* renamed from: d */
    public void m67748d() {
        m67749c(true);
    }

    /* renamed from: c */
    public void m67749c(boolean z) {
        this.f4567n = z;
        m67730u();
    }

    public boolean getUseHardwareAcceleration() {
        return this.f4567n;
    }

    public void setAnimation(@AbstractC0212aj int i) {
        setAnimation(i, this.f4562i);
    }

    public void setAnimation(@AbstractC0212aj final int i, final CacheStrategy cacheStrategy) {
        this.f4564k = i;
        this.f4563j = null;
        if (f4557d.indexOfKey(i) > 0) {
            C2535f fVar = f4557d.get(i).get();
            if (fVar != null) {
                setComposition(fVar);
                return;
            }
        } else if (f4556c.indexOfKey(i) > 0) {
            setComposition(f4556c.get(i));
            return;
        }
        m67731t();
        m67732s();
        this.f4568o = C2535f.C2536a.m67475a(getContext(), i, new AbstractC2553j() { // from class: com.airbnb.lottie.LottieAnimationView.2
            @Override // com.airbnb.lottie.AbstractC2553j
            /* renamed from: a */
            public void mo67390a(C2535f fVar2) {
                if (cacheStrategy == CacheStrategy.Strong) {
                    LottieAnimationView.f4556c.put(i, fVar2);
                } else if (cacheStrategy == CacheStrategy.Weak) {
                    LottieAnimationView.f4557d.put(i, new WeakReference(fVar2));
                }
                LottieAnimationView.this.setComposition(fVar2);
            }
        });
    }

    public void setAnimation(String str) {
        setAnimation(str, this.f4562i);
    }

    public void setAnimation(final String str, final CacheStrategy cacheStrategy) {
        this.f4563j = str;
        this.f4564k = 0;
        if (f4559f.containsKey(str)) {
            C2535f fVar = f4559f.get(str).get();
            if (fVar != null) {
                setComposition(fVar);
                return;
            }
        } else if (f4558e.containsKey(str)) {
            setComposition(f4558e.get(str));
            return;
        }
        m67731t();
        m67732s();
        this.f4568o = C2535f.C2536a.m67473a(getContext(), str, new AbstractC2553j() { // from class: com.airbnb.lottie.LottieAnimationView.3
            @Override // com.airbnb.lottie.AbstractC2553j
            /* renamed from: a */
            public void mo67390a(C2535f fVar2) {
                if (cacheStrategy == CacheStrategy.Strong) {
                    LottieAnimationView.f4558e.put(str, fVar2);
                } else if (cacheStrategy == CacheStrategy.Weak) {
                    LottieAnimationView.f4559f.put(str, new WeakReference(fVar2));
                }
                LottieAnimationView.this.setComposition(fVar2);
            }
        });
    }

    @Deprecated
    public void setAnimation(JSONObject jSONObject) {
        setAnimation(new JsonReader(new StringReader(jSONObject.toString())));
    }

    public void setAnimationFromJson(String str) {
        setAnimation(new JsonReader(new StringReader(str)));
    }

    public void setAnimation(JsonReader jsonReader) {
        m67731t();
        m67732s();
        this.f4568o = C2535f.C2536a.m67470a(jsonReader, this.f4560g);
    }

    /* renamed from: s */
    private void m67732s() {
        AbstractC2470b bVar = this.f4568o;
        if (bVar != null) {
            bVar.mo67622a();
            this.f4568o = null;
        }
    }

    public void setComposition(@AbstractC0208af C2535f fVar) {
        this.f4561h.setCallback(this);
        this.f4569p = fVar;
        boolean a = this.f4561h.m67446a(fVar);
        m67730u();
        if (getDrawable() != this.f4561h || a) {
            setImageDrawable(null);
            setImageDrawable(this.f4561h);
            requestLayout();
        }
    }

    @AbstractC0209ag
    public C2535f getComposition() {
        return this.f4569p;
    }

    /* renamed from: e */
    public boolean m67746e() {
        return this.f4561h.m67456a();
    }

    /* renamed from: f */
    public boolean m67745f() {
        return this.f4561h.m67436b();
    }

    /* renamed from: g */
    public void m67744g() {
        this.f4561h.m67415i();
        m67730u();
    }

    /* renamed from: h */
    public void m67743h() {
        this.f4561h.m67413k();
        m67730u();
    }

    public void setMinFrame(int i) {
        this.f4561h.m67453a(i);
    }

    public float getMinFrame() {
        return this.f4561h.m67412l();
    }

    public void setMinProgress(float f) {
        this.f4561h.m67455a(f);
    }

    public void setMaxFrame(int i) {
        this.f4561h.m67434b(i);
    }

    public float getMaxFrame() {
        return this.f4561h.m67411m();
    }

    public void setMaxProgress(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        this.f4561h.m67435b(f);
    }

    public void setMinAndMaxFrame(int i, int i2) {
        this.f4561h.m67452a(i, i2);
    }

    public void setMinAndMaxProgress(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f2) {
        this.f4561h.m67454a(f, f2);
    }

    /* renamed from: i */
    public void m67742i() {
        this.f4561h.m67410n();
    }

    public void setSpeed(float f) {
        this.f4561h.m67427c(f);
    }

    public float getSpeed() {
        return this.f4561h.m67409o();
    }

    /* renamed from: a */
    public void m67763a(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f4561h.m67450a(animatorUpdateListener);
    }

    /* renamed from: b */
    public void m67752b(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f4561h.m67432b(animatorUpdateListener);
    }

    /* renamed from: j */
    public void m67741j() {
        this.f4561h.m67408p();
    }

    /* renamed from: a */
    public void m67764a(Animator.AnimatorListener animatorListener) {
        this.f4561h.m67451a(animatorListener);
    }

    /* renamed from: b */
    public void m67753b(Animator.AnimatorListener animatorListener) {
        this.f4561h.m67433b(animatorListener);
    }

    /* renamed from: k */
    public void m67740k() {
        this.f4561h.m67407q();
    }

    @Deprecated
    /* renamed from: d */
    public void m67747d(boolean z) {
        this.f4561h.m67419e(z ? -1 : 0);
    }

    public void setRepeatMode(int i) {
        this.f4561h.m67422d(i);
    }

    public int getRepeatMode() {
        return this.f4561h.m67405s();
    }

    public void setRepeatCount(int i) {
        this.f4561h.m67419e(i);
    }

    public int getRepeatCount() {
        return this.f4561h.m67404t();
    }

    /* renamed from: l */
    public boolean m67739l() {
        return this.f4561h.m67402v();
    }

    public void setImageAssetsFolder(String str) {
        this.f4561h.m67440a(str);
    }

    @AbstractC0209ag
    public String getImageAssetsFolder() {
        return this.f4561h.m67421e();
    }

    @AbstractC0209ag
    /* renamed from: a */
    public Bitmap m67756a(String str, @AbstractC0209ag Bitmap bitmap) {
        return this.f4561h.m67439a(str, bitmap);
    }

    public void setImageAssetDelegate(AbstractC2514d dVar) {
        this.f4561h.m67447a(dVar);
    }

    public void setFontAssetDelegate(C2474c cVar) {
        this.f4561h.m67448a(cVar);
    }

    public void setTextDelegate(C2558m mVar) {
        this.f4561h.m67444a(mVar);
    }

    /* renamed from: a */
    public List<C2591e> m67759a(C2591e eVar) {
        return this.f4561h.m67443a(eVar);
    }

    /* renamed from: a */
    public <T> void m67758a(C2591e eVar, T t, C2532j<T> jVar) {
        this.f4561h.m67442a(eVar, (C2591e) t, (C2532j<C2591e>) jVar);
    }

    /* renamed from: a */
    public <T> void m67757a(C2591e eVar, T t, final AbstractC2534l<T> lVar) {
        this.f4561h.m67442a(eVar, (C2591e) t, (C2532j<C2591e>) new C2532j<T>() { // from class: com.airbnb.lottie.LottieAnimationView.4
            /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
            @Override // com.airbnb.lottie.p054e.C2532j
            /* renamed from: a */
            public T mo67397a(C2524b<T> bVar) {
                return lVar.m67494a(bVar);
            }
        });
    }

    public void setScale(float f) {
        this.f4561h.m67420e(f);
        if (getDrawable() == this.f4561h) {
            m67762a((Drawable) null, false);
            m67762a((Drawable) this.f4561h, false);
        }
    }

    public float getScale() {
        return this.f4561h.m67399y();
    }

    /* renamed from: m */
    public void m67738m() {
        this.f4561h.m67464A();
        m67730u();
    }

    /* renamed from: n */
    public void m67737n() {
        this.f4561h.m67463B();
        m67730u();
    }

    public void setFrame(int i) {
        this.f4561h.m67426c(i);
    }

    public int getFrame() {
        return this.f4561h.m67406r();
    }

    public void setProgress(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        this.f4561h.m67423d(f);
    }

    @AbstractC0243q(m72211a = 0.0d, m72210b = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    public float getProgress() {
        return this.f4561h.m67462C();
    }

    public long getDuration() {
        C2535f fVar = this.f4569p;
        if (fVar != null) {
            return fVar.m67485d();
        }
        return 0L;
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.f4561h.m67429b(z);
    }

    @AbstractC0209ag
    public C2554k getPerformanceTracker() {
        return this.f4561h.m67417g();
    }

    /* renamed from: t */
    private void m67731t() {
        this.f4569p = null;
        this.f4561h.m67416h();
    }

    /* renamed from: u */
    private void m67730u() {
        int i = 1;
        if (this.f4567n && this.f4561h.m67402v()) {
            i = 2;
        }
        setLayerType(i, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.airbnb.lottie.LottieAnimationView.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        String f4580a;

        /* renamed from: b */
        int f4581b;

        /* renamed from: c */
        float f4582c;

        /* renamed from: d */
        boolean f4583d;

        /* renamed from: e */
        String f4584e;

        /* renamed from: f */
        int f4585f;

        /* renamed from: g */
        int f4586g;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f4580a = parcel.readString();
            this.f4582c = parcel.readFloat();
            this.f4583d = parcel.readInt() != 1 ? false : true;
            this.f4584e = parcel.readString();
            this.f4585f = parcel.readInt();
            this.f4586g = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f4580a);
            parcel.writeFloat(this.f4582c);
            parcel.writeInt(this.f4583d ? 1 : 0);
            parcel.writeString(this.f4584e);
            parcel.writeInt(this.f4585f);
            parcel.writeInt(this.f4586g);
        }
    }
}
