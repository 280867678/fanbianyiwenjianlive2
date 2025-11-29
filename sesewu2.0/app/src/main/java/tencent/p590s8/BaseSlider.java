package tencent.p590s8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p241h0.ColorUtils;
import tencent.p333k.AppCompatResources;
import tencent.p342k8.DescendantOffsetUtils;
import tencent.p342k8.ThemeEnforcement;
import tencent.p342k8.ViewOverlayApi18;
import tencent.p342k8.ViewOverlayImpl;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p559r8.CornerTreatment;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p583s1.outline;
import tencent.p644u0.ExploreByTouchHelper;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimationUtils;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p745x8.MaterialThemeOverlay;
import tencent.p807z8.TooltipDrawable;

/* renamed from: tencent.s8.c */
/* loaded from: classes.dex */
public abstract class BaseSlider<S extends BaseSlider<S, L, T>, L extends BaseOnChangeListener<S>, T extends BaseOnSliderTouchListener<S>> extends View {

    /* renamed from: l0 */
    public static final String f20133l0 = BaseSlider.class.getSimpleName();

    /* renamed from: A */
    public int f20134A;

    /* renamed from: B */
    public float f20135B;

    /* renamed from: C */
    public MotionEvent f20136C;

    /* renamed from: D */
    public LabelFormatter f20137D;

    /* renamed from: O */
    public boolean f20138O;

    /* renamed from: P */
    public float f20139P;

    /* renamed from: Q */
    public float f20140Q;

    /* renamed from: R */
    public ArrayList<Float> f20141R;

    /* renamed from: S */
    public int f20142S;

    /* renamed from: T */
    public int f20143T;

    /* renamed from: U */
    public float f20144U;

    /* renamed from: V */
    public float[] f20145V;

    /* renamed from: W */
    public boolean f20146W;

    /* renamed from: a */
    public final Paint f20147a;

    /* renamed from: a0 */
    public int f20148a0;

    /* renamed from: b */
    public final Paint f20149b;

    /* renamed from: b0 */
    public boolean f20150b0;

    /* renamed from: c */
    public final Paint f20151c;

    /* renamed from: c0 */
    public boolean f20152c0;

    /* renamed from: d */
    public final Paint f20153d;

    /* renamed from: d0 */
    public ColorStateList f20154d0;

    /* renamed from: e */
    public final Paint f20155e;

    /* renamed from: e0 */
    public ColorStateList f20156e0;

    /* renamed from: f */
    public final Paint f20157f;

    /* renamed from: f0 */
    public ColorStateList f20158f0;

    /* renamed from: g */
    public final C5264e f20159g;

    /* renamed from: g0 */
    public ColorStateList f20160g0;

    /* renamed from: h */
    public final AccessibilityManager f20161h;

    /* renamed from: h0 */
    public ColorStateList f20162h0;

    /* renamed from: i */
    public BaseSlider<S, L, T>.RunnableC5263d f20163i;

    /* renamed from: i0 */
    public final MaterialShapeDrawable f20164i0;

    /* renamed from: j */
    public final AbstractC5267g f20165j;

    /* renamed from: j0 */
    public float f20166j0;

    /* renamed from: k */
    public final List<TooltipDrawable> f20167k;

    /* renamed from: k0 */
    public int f20168k0;

    /* renamed from: l */
    public final List<L> f20169l;

    /* renamed from: m */
    public final List<T> f20170m;

    /* renamed from: n */
    public boolean f20171n;

    /* renamed from: o */
    public ValueAnimator f20172o;

    /* renamed from: p */
    public ValueAnimator f20173p;

    /* renamed from: q */
    public final int f20174q;

    /* renamed from: r */
    public int f20175r;

    /* renamed from: s */
    public int f20176s;

    /* renamed from: t */
    public int f20177t;

    /* renamed from: u */
    public int f20178u;

    /* renamed from: v */
    public int f20179v;

    /* renamed from: w */
    public int f20180w;

    /* renamed from: x */
    public int f20181x;

    /* renamed from: y */
    public int f20182y;

    /* renamed from: z */
    public int f20183z;

    /* compiled from: BaseSlider.java */
    /* renamed from: tencent.s8.c$a */
    /* loaded from: classes.dex */
    public class C5260a implements AbstractC5267g {

        /* renamed from: a */
        public final /* synthetic */ AttributeSet f20184a;

        /* renamed from: b */
        public final /* synthetic */ int f20185b;

        public C5260a(AttributeSet attributeSet, int i) {
            this.f20184a = attributeSet;
            this.f20185b = i;
        }
    }

    /* compiled from: BaseSlider.java */
    /* renamed from: tencent.s8.c$b */
    /* loaded from: classes.dex */
    public class C5261b implements ValueAnimator.AnimatorUpdateListener {
        public C5261b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            for (TooltipDrawable aVar : BaseSlider.this.f20167k) {
                aVar.f27409W = 1.2f;
                aVar.f27407U = floatValue;
                aVar.f27408V = floatValue;
                aVar.f27410X = AnimationUtils.m2382b(0.0f, 1.0f, 0.19f, 1.0f, floatValue);
                aVar.invalidateSelf();
            }
            BaseSlider cVar = BaseSlider.this;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            cVar.postInvalidateOnAnimation();
        }
    }

    /* compiled from: BaseSlider.java */
    /* renamed from: tencent.s8.c$c */
    /* loaded from: classes.dex */
    public class C5262c extends AnimatorListenerAdapter {
        public C5262c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            for (TooltipDrawable aVar : BaseSlider.this.f20167k) {
                ((ViewOverlayApi18) AnimatorSetCompat.m2365P(BaseSlider.this)).f12723a.remove(aVar);
            }
        }
    }

    /* compiled from: BaseSlider.java */
    /* renamed from: tencent.s8.c$d */
    /* loaded from: classes.dex */
    public class RunnableC5263d implements Runnable {

        /* renamed from: a */
        public int f20186a = -1;

        public RunnableC5263d(C5260a aVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSlider.this.f20159g.m3200y(this.f20186a, 4);
        }
    }

    /* compiled from: BaseSlider.java */
    /* renamed from: tencent.s8.c$e */
    /* loaded from: classes.dex */
    public static class C5264e extends ExploreByTouchHelper {

        /* renamed from: q */
        public final BaseSlider<?, ?, ?> f20187q;

        /* renamed from: r */
        public Rect f20188r = new Rect();

        public C5264e(BaseSlider<?, ?, ?> cVar) {
            super(cVar);
            this.f20187q = cVar;
        }

        @Override // tencent.p644u0.ExploreByTouchHelper
        /* renamed from: o */
        public int mo3210o(float f, float f2) {
            for (int i = 0; i < this.f20187q.getValues().size(); i++) {
                this.f20187q.m3542v(i, this.f20188r);
                if (this.f20188r.contains((int) f, (int) f2)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // tencent.p644u0.ExploreByTouchHelper
        /* renamed from: p */
        public void mo3209p(List<Integer> list) {
            for (int i = 0; i < this.f20187q.getValues().size(); i++) {
                list.add(Integer.valueOf(i));
            }
        }

        @Override // tencent.p644u0.ExploreByTouchHelper
        /* renamed from: t */
        public boolean mo3205t(int i, int i2, Bundle bundle) {
            if (!this.f20187q.isEnabled()) {
                return false;
            }
            if (i2 == 4096 || i2 == 8192) {
                float b = this.f20187q.m3562b(20);
                if (i2 == 8192) {
                    b = -b;
                }
                if (this.f20187q.m3553k()) {
                    b = -b;
                }
                if (!this.f20187q.m3544t(i, AppOpsManagerCompat.m9001g(this.f20187q.getValues().get(i).floatValue() + b, this.f20187q.getValueFrom(), this.f20187q.getValueTo()))) {
                    return false;
                }
                this.f20187q.m3541w();
                this.f20187q.postInvalidate();
                m3208q(i);
                return true;
            }
            if (i2 == 16908349 && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                if (this.f20187q.m3544t(i, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))) {
                    this.f20187q.m3541w();
                    this.f20187q.postInvalidate();
                    m3208q(i);
                    return true;
                }
            }
            return false;
        }

        @Override // tencent.p644u0.ExploreByTouchHelper
        /* renamed from: v */
        public void mo3203v(int i, AccessibilityNodeInfoCompat bVar) {
            String str;
            bVar.m5059a(AccessibilityNodeInfoCompat.C4257a.f16867o);
            List<Float> values = this.f20187q.getValues();
            float floatValue = values.get(i).floatValue();
            float valueFrom = this.f20187q.getValueFrom();
            float valueTo = this.f20187q.getValueTo();
            if (this.f20187q.isEnabled()) {
                if (floatValue > valueFrom) {
                    bVar.f16854a.addAction(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
                }
                if (floatValue < valueTo) {
                    bVar.f16854a.addAction(RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT);
                }
            }
            bVar.f16854a.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, valueFrom, valueTo, floatValue));
            bVar.f16854a.setClassName(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.f20187q.getContentDescription() != null) {
                sb.append(this.f20187q.getContentDescription());
                sb.append(",");
            }
            if (values.size() > 1) {
                if (i == this.f20187q.getValues().size() - 1) {
                    str = this.f20187q.getContext().getString(R.string.material_slider_range_end);
                } else {
                    str = i == 0 ? this.f20187q.getContext().getString(R.string.material_slider_range_start) : "";
                }
                sb.append(str);
                sb.append(this.f20187q.m3556h(floatValue));
            }
            bVar.f16854a.setContentDescription(sb.toString());
            this.f20187q.m3542v(i, this.f20188r);
            bVar.f16854a.setBoundsInParent(this.f20188r);
        }
    }

    /* compiled from: BaseSlider.java */
    /* renamed from: tencent.s8.c$f */
    /* loaded from: classes.dex */
    public static class C5265f extends View.BaseSavedState {
        public static final Parcelable.Creator<C5265f> CREATOR = new C5266a();

        /* renamed from: a */
        public float f20189a;

        /* renamed from: b */
        public float f20190b;

        /* renamed from: c */
        public ArrayList<Float> f20191c;

        /* renamed from: d */
        public float f20192d;

        /* renamed from: e */
        public boolean f20193e;

        /* compiled from: BaseSlider.java */
        /* renamed from: tencent.s8.c$f$a */
        /* loaded from: classes.dex */
        public static class C5266a implements Parcelable.Creator<C5265f> {
            @Override // android.os.Parcelable.Creator
            public C5265f createFromParcel(Parcel parcel) {
                return new C5265f(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public C5265f[] newArray(int i) {
                return new C5265f[i];
            }
        }

        public C5265f(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.f20189a);
            parcel.writeFloat(this.f20190b);
            parcel.writeList(this.f20191c);
            parcel.writeFloat(this.f20192d);
            parcel.writeBooleanArray(new boolean[]{this.f20193e});
        }

        public C5265f(Parcel parcel, C5260a aVar) {
            super(parcel);
            this.f20189a = parcel.readFloat();
            this.f20190b = parcel.readFloat();
            ArrayList<Float> arrayList = new ArrayList<>();
            this.f20191c = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.f20192d = parcel.readFloat();
            this.f20193e = parcel.createBooleanArray()[0];
        }
    }

    /* compiled from: BaseSlider.java */
    /* renamed from: tencent.s8.c$g */
    /* loaded from: classes.dex */
    public interface AbstractC5267g {
    }

    public BaseSlider(Context context) {
        this(context, null);
    }

    private float[] getActiveRange() {
        float floatValue = ((Float) Collections.max(getValues())).floatValue();
        float floatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.f20141R.size() == 1) {
            floatValue2 = this.f20139P;
        }
        float o = m3549o(floatValue2);
        float o2 = m3549o(floatValue);
        return m3553k() ? new float[]{o2, o} : new float[]{o, o2};
    }

    private float getValueOfTouchPosition() {
        double d;
        float f;
        int i;
        float f2 = this.f20166j0;
        float f3 = this.f20144U;
        if (f3 > 0.0f) {
            d = Math.round(f2 * i) / ((int) ((this.f20140Q - this.f20139P) / f3));
        } else {
            d = f2;
        }
        if (m3553k()) {
            d = 1.0d - d;
        }
        float f4 = this.f20140Q;
        return (float) ((d * (f4 - f)) + this.f20139P);
    }

    private float getValueOfTouchPositionAbsolute() {
        float f = this.f20166j0;
        if (m3553k()) {
            f = 1.0f - f;
        }
        float f2 = this.f20140Q;
        float f3 = this.f20139P;
        return outline.m3639a(f2, f3, f, f3);
    }

    private void setValuesInternal(ArrayList<Float> arrayList) {
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList);
            if (this.f20141R.size() != arrayList.size() || !this.f20141R.equals(arrayList)) {
                this.f20141R = arrayList;
                int i = 1;
                this.f20152c0 = true;
                this.f20143T = 0;
                m3541w();
                if (this.f20167k.size() > this.f20141R.size()) {
                    List<TooltipDrawable> subList = this.f20167k.subList(this.f20141R.size(), this.f20167k.size());
                    for (TooltipDrawable aVar : subList) {
                        AtomicInteger atomicInteger = ViewCompat.f15283a;
                        if (isAttachedToWindow()) {
                            m3559e(aVar);
                        }
                    }
                    subList.clear();
                }
                while (this.f20167k.size() < this.f20141R.size()) {
                    C5260a aVar2 = (C5260a) this.f20165j;
                    TypedArray d = ThemeEnforcement.m7401d(BaseSlider.this.getContext(), aVar2.f20184a, C5582a.f21229S, aVar2.f20185b, 2131755812, new int[0]);
                    Context context = BaseSlider.this.getContext();
                    int resourceId = d.getResourceId(8, 2131755843);
                    TooltipDrawable aVar3 = new TooltipDrawable(context, null, 0, resourceId);
                    TypedArray d2 = ThemeEnforcement.m7401d(aVar3.f27412z, null, C5582a.f21240b0, 0, resourceId, new int[0]);
                    aVar3.f27405S = aVar3.f27412z.getResources().getDimensionPixelSize(R.dimen.mtrl_tooltip_arrowSize);
                    ShapeAppearanceModel lVar = aVar3.f19615a.f19637a;
                    Objects.requireNonNull(lVar);
                    ShapeAppearanceModel.C5079b bVar = new ShapeAppearanceModel.C5079b(lVar);
                    bVar.f19685k = aVar3.m113D();
                    aVar3.f19615a.f19637a = bVar.m3844a();
                    aVar3.invalidateSelf();
                    CharSequence text = d2.getText(5);
                    if (!TextUtils.equals(aVar3.f27411y, text)) {
                        aVar3.f27411y = text;
                        aVar3.f27398B.f12717d = true;
                        aVar3.invalidateSelf();
                    }
                    aVar3.f27398B.m7406b(AnimatorSetCompat.m2359V(aVar3.f27412z, d2, 0), aVar3.f27412z);
                    aVar3.m3862q(ColorStateList.valueOf(d2.getColor(6, ColorUtils.m8384a(ColorUtils.m8382c(AnimatorSetCompat.m2325o0(aVar3.f27412z, R.attr.colorOnBackground, TooltipDrawable.class.getCanonicalName()), 153), ColorUtils.m8382c(AnimatorSetCompat.m2325o0(aVar3.f27412z, 16842801, TooltipDrawable.class.getCanonicalName()), 229)))));
                    aVar3.m3855x(ColorStateList.valueOf(AnimatorSetCompat.m2325o0(aVar3.f27412z, R.attr.colorSurface, TooltipDrawable.class.getCanonicalName())));
                    aVar3.f27401O = d2.getDimensionPixelSize(1, 0);
                    aVar3.f27402P = d2.getDimensionPixelSize(3, 0);
                    aVar3.f27403Q = d2.getDimensionPixelSize(4, 0);
                    aVar3.f27404R = d2.getDimensionPixelSize(2, 0);
                    d2.recycle();
                    d.recycle();
                    this.f20167k.add(aVar3);
                    AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                    if (isAttachedToWindow()) {
                        m3563a(aVar3);
                    }
                }
                if (this.f20167k.size() == 1) {
                    i = 0;
                }
                for (TooltipDrawable aVar4 : this.f20167k) {
                    aVar4.m3854y(i);
                }
                m3558f();
                postInvalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("At least one value must be set");
    }

    /* renamed from: a */
    public final void m3563a(TooltipDrawable aVar) {
        ViewGroup O = AnimatorSetCompat.m2366O(this);
        Objects.requireNonNull(aVar);
        if (O != null) {
            int[] iArr = new int[2];
            O.getLocationOnScreen(iArr);
            aVar.f27406T = iArr[0];
            O.getWindowVisibleDisplayFrame(aVar.f27400D);
            O.addOnLayoutChangeListener(aVar.f27399C);
        }
    }

    /* renamed from: b */
    public final float m3562b(int i) {
        float f;
        float f2;
        float f3 = this.f20144U;
        if (f3 == 0.0f) {
            f3 = 1.0f;
        }
        return (this.f20140Q - this.f20139P) / f3 <= i ? f3 : Math.round(f / f2) * f3;
    }

    /* renamed from: c */
    public final int m3561c() {
        int i = this.f20181x;
        int i2 = 0;
        if (this.f20178u == 1) {
            i2 = this.f20167k.get(0).getIntrinsicHeight();
        }
        return i + i2;
    }

    /* renamed from: d */
    public final ValueAnimator m3560d(boolean z) {
        float f = 0.0f;
        float f2 = z ? 0.0f : 1.0f;
        ValueAnimator valueAnimator = z ? this.f20173p : this.f20172o;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            f2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            valueAnimator.cancel();
        }
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.setDuration(z ? 83L : 117L);
        ofFloat.setInterpolator(z ? AnimationUtils.f22479e : AnimationUtils.f22477c);
        ofFloat.addUpdateListener(new C5261b());
        return ofFloat;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f20159g.m3211n(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.f20147a.setColor(m3555i(this.f20162h0));
        this.f20149b.setColor(m3555i(this.f20160g0));
        this.f20155e.setColor(m3555i(this.f20158f0));
        this.f20157f.setColor(m3555i(this.f20156e0));
        for (TooltipDrawable aVar : this.f20167k) {
            if (aVar.isStateful()) {
                aVar.setState(getDrawableState());
            }
        }
        if (this.f20164i0.isStateful()) {
            this.f20164i0.setState(getDrawableState());
        }
        this.f20153d.setColor(m3555i(this.f20154d0));
        this.f20153d.setAlpha(63);
    }

    /* renamed from: e */
    public final void m3559e(TooltipDrawable aVar) {
        ViewOverlayImpl P = AnimatorSetCompat.m2365P(this);
        if (P != null) {
            ((ViewOverlayApi18) P).f12723a.remove(aVar);
            ViewGroup O = AnimatorSetCompat.m2366O(this);
            Objects.requireNonNull(aVar);
            if (O != null) {
                O.removeOnLayoutChangeListener(aVar.f27399C);
            }
        }
    }

    /* renamed from: f */
    public final void m3558f() {
        for (L l : this.f20169l) {
            Iterator<Float> it = this.f20141R.iterator();
            while (it.hasNext()) {
                l.m3566a(this, it.next().floatValue(), false);
            }
        }
    }

    /* renamed from: g */
    public final void m3557g() {
        if (this.f20171n) {
            this.f20171n = false;
            ValueAnimator d = m3560d(false);
            this.f20173p = d;
            this.f20172o = null;
            d.addListener(new C5262c());
            this.f20173p.start();
        }
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.f20159g.f20948k;
    }

    public int getActiveThumbIndex() {
        return this.f20142S;
    }

    public int getFocusedThumbIndex() {
        return this.f20143T;
    }

    public int getHaloRadius() {
        return this.f20183z;
    }

    public ColorStateList getHaloTintList() {
        return this.f20154d0;
    }

    public int getLabelBehavior() {
        return this.f20178u;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.f20144U;
    }

    public float getThumbElevation() {
        return this.f20164i0.f19615a.f19651o;
    }

    public int getThumbRadius() {
        return this.f20182y;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.f20164i0.f19615a.f19641e;
    }

    public float getThumbStrokeWidth() {
        return this.f20164i0.f19615a.f19648l;
    }

    public ColorStateList getThumbTintList() {
        return this.f20164i0.f19615a.f19640d;
    }

    public ColorStateList getTickActiveTintList() {
        return this.f20156e0;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.f20158f0;
    }

    public ColorStateList getTickTintList() {
        if (this.f20158f0.equals(this.f20156e0)) {
            return this.f20156e0;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public ColorStateList getTrackActiveTintList() {
        return this.f20160g0;
    }

    public int getTrackHeight() {
        return this.f20179v;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.f20162h0;
    }

    public int getTrackSidePadding() {
        return this.f20180w;
    }

    public ColorStateList getTrackTintList() {
        if (this.f20162h0.equals(this.f20160g0)) {
            return this.f20160g0;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.f20148a0;
    }

    public float getValueFrom() {
        return this.f20139P;
    }

    public float getValueTo() {
        return this.f20140Q;
    }

    public List<Float> getValues() {
        return new ArrayList(this.f20141R);
    }

    /* renamed from: h */
    public final String m3556h(float f) {
        LabelFormatter dVar = this.f20137D;
        if (dVar != null) {
            return dVar.m3538a(f);
        }
        return String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
    }

    /* renamed from: i */
    public final int m3555i(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    /* renamed from: j */
    public final boolean m3554j() {
        ViewParent parent = getParent();
        while (true) {
            boolean z = false;
            if (!(parent instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) {
                z = true;
            }
            if (z && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = parent.getParent();
        }
    }

    /* renamed from: k */
    public final boolean m3553k() {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        return getLayoutDirection() == 1;
    }

    /* renamed from: l */
    public final void m3552l() {
        if (this.f20144U > 0.0f) {
            m3540x();
            int min = Math.min((int) (((this.f20140Q - this.f20139P) / this.f20144U) + 1.0f), (this.f20148a0 / (this.f20179v * 2)) + 1);
            float[] fArr = this.f20145V;
            if (fArr == null || fArr.length != min * 2) {
                this.f20145V = new float[min * 2];
            }
            float f = this.f20148a0 / (min - 1);
            for (int i = 0; i < min * 2; i += 2) {
                float[] fArr2 = this.f20145V;
                fArr2[i] = ((i / 2) * f) + this.f20180w;
                fArr2[i + 1] = m3561c();
            }
        }
    }

    /* renamed from: m */
    public final boolean m3551m(int i) {
        int i2 = this.f20143T;
        long j = i2 + i;
        long size = this.f20141R.size() - 1;
        if (j < 0) {
            j = 0;
        } else if (j > size) {
            j = size;
        }
        int i3 = (int) j;
        this.f20143T = i3;
        if (i3 == i2) {
            return false;
        }
        if (this.f20142S != -1) {
            this.f20142S = i3;
        }
        m3541w();
        postInvalidate();
        return true;
    }

    /* renamed from: n */
    public final boolean m3550n(int i) {
        if (m3553k()) {
            i = i == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i;
        }
        return m3551m(i);
    }

    /* renamed from: o */
    public final float m3549o(float f) {
        float f2 = this.f20139P;
        float f3 = (f - f2) / (this.f20140Q - f2);
        return m3553k() ? 1.0f - f3 : f3;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (TooltipDrawable aVar : this.f20167k) {
            m3563a(aVar);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        BaseSlider<S, L, T>.RunnableC5263d dVar = this.f20163i;
        if (dVar != null) {
            removeCallbacks(dVar);
        }
        this.f20171n = false;
        for (TooltipDrawable aVar : this.f20167k) {
            m3559e(aVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f20152c0) {
            m3540x();
            m3552l();
        }
        super.onDraw(canvas);
        int c = m3561c();
        int i = this.f20148a0;
        float[] activeRange = getActiveRange();
        int i2 = this.f20180w;
        float f = i;
        float f2 = (activeRange[1] * f) + i2;
        float f3 = i2 + i;
        if (f2 < f3) {
            float f4 = c;
            canvas.drawLine(f2, f4, f3, f4, this.f20147a);
        }
        float f5 = this.f20180w;
        float f6 = (activeRange[0] * f) + f5;
        if (f6 > f5) {
            float f7 = c;
            canvas.drawLine(f5, f7, f6, f7, this.f20147a);
        }
        if (((Float) Collections.max(getValues())).floatValue() > this.f20139P) {
            int i3 = this.f20148a0;
            float[] activeRange2 = getActiveRange();
            float f8 = this.f20180w;
            float f9 = i3;
            float f10 = c;
            canvas.drawLine((activeRange2[0] * f9) + f8, f10, (activeRange2[1] * f9) + f8, f10, this.f20149b);
        }
        if (this.f20146W && this.f20144U > 0.0f) {
            float[] activeRange3 = getActiveRange();
            int round = Math.round(activeRange3[0] * ((this.f20145V.length / 2) - 1));
            int round2 = Math.round(activeRange3[1] * ((this.f20145V.length / 2) - 1));
            int i4 = round * 2;
            canvas.drawPoints(this.f20145V, 0, i4, this.f20155e);
            int i5 = round2 * 2;
            canvas.drawPoints(this.f20145V, i4, i5 - i4, this.f20157f);
            float[] fArr = this.f20145V;
            canvas.drawPoints(fArr, i5, fArr.length - i5, this.f20155e);
        }
        if ((this.f20138O || isFocused()) && isEnabled()) {
            int i6 = this.f20148a0;
            if (m3545s()) {
                int o = (int) ((m3549o(this.f20141R.get(this.f20143T).floatValue()) * i6) + this.f20180w);
                if (Build.VERSION.SDK_INT < 28) {
                    int i7 = this.f20183z;
                    canvas.clipRect(o - i7, c - i7, o + i7, i7 + c, Region.Op.UNION);
                }
                canvas.drawCircle(o, c, this.f20183z, this.f20153d);
            }
            if (!(this.f20142S == -1 || this.f20178u == 2)) {
                if (!this.f20171n) {
                    this.f20171n = true;
                    ValueAnimator d = m3560d(true);
                    this.f20172o = d;
                    this.f20173p = null;
                    d.start();
                }
                Iterator<TooltipDrawable> it = this.f20167k.iterator();
                for (int i8 = 0; i8 < this.f20141R.size() && it.hasNext(); i8++) {
                    if (i8 != this.f20143T) {
                        m3546r(it.next(), this.f20141R.get(i8).floatValue());
                    }
                }
                if (it.hasNext()) {
                    m3546r(it.next(), this.f20141R.get(this.f20143T).floatValue());
                } else {
                    throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.f20167k.size()), Integer.valueOf(this.f20141R.size())));
                }
            }
        }
        int i9 = this.f20148a0;
        if (!isEnabled()) {
            Iterator<Float> it2 = this.f20141R.iterator();
            while (it2.hasNext()) {
                canvas.drawCircle((m3549o(it2.next().floatValue()) * i9) + this.f20180w, c, this.f20182y, this.f20151c);
            }
        }
        Iterator<Float> it3 = this.f20141R.iterator();
        while (it3.hasNext()) {
            canvas.save();
            int o2 = this.f20180w + ((int) (m3549o(it3.next().floatValue()) * i9));
            int i10 = this.f20182y;
            canvas.translate(o2 - i10, c - i10);
            this.f20164i0.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!z) {
            this.f20142S = -1;
            m3557g();
            this.f20159g.m3214k(this.f20143T);
            return;
        }
        if (i == 1) {
            m3551m(Integer.MAX_VALUE);
        } else if (i == 2) {
            m3551m(Integer.MIN_VALUE);
        } else if (i == 17) {
            m3550n(Integer.MAX_VALUE);
        } else if (i == 66) {
            m3550n(Integer.MIN_VALUE);
        }
        this.f20159g.m3201x(this.f20143T);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        float f;
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.f20141R.size() == 1) {
            this.f20142S = 0;
        }
        Float f2 = null;
        Boolean bool = null;
        if (this.f20142S == -1) {
            if (i != 61) {
                if (i != 66) {
                    if (i != 81) {
                        if (i != 69) {
                            if (i != 70) {
                                switch (i) {
                                    case 21:
                                        m3550n(-1);
                                        bool = Boolean.TRUE;
                                        break;
                                    case 22:
                                        m3550n(1);
                                        bool = Boolean.TRUE;
                                        break;
                                }
                            }
                        } else {
                            m3551m(-1);
                            bool = Boolean.TRUE;
                        }
                    }
                    m3551m(1);
                    bool = Boolean.TRUE;
                }
                this.f20142S = this.f20143T;
                postInvalidate();
                bool = Boolean.TRUE;
            } else if (keyEvent.hasNoModifiers()) {
                bool = Boolean.valueOf(m3551m(1));
            } else if (keyEvent.isShiftPressed()) {
                bool = Boolean.valueOf(m3551m(-1));
            } else {
                bool = Boolean.FALSE;
            }
            return bool != null ? bool.booleanValue() : super.onKeyDown(i, keyEvent);
        }
        boolean isLongPress = this.f20150b0 | keyEvent.isLongPress();
        this.f20150b0 = isLongPress;
        if (isLongPress) {
            f = m3562b(20);
        } else {
            f = this.f20144U;
            if (f == 0.0f) {
                f = 1.0f;
            }
        }
        if (i == 21) {
            if (!m3553k()) {
                f = -f;
            }
            f2 = Float.valueOf(f);
        } else if (i == 22) {
            if (m3553k()) {
                f = -f;
            }
            f2 = Float.valueOf(f);
        } else if (i == 69) {
            f2 = Float.valueOf(-f);
        } else if (i == 70 || i == 81) {
            f2 = Float.valueOf(f);
        }
        if (f2 != null) {
            if (m3544t(this.f20142S, f2.floatValue() + this.f20141R.get(this.f20142S).floatValue())) {
                m3541w();
                postInvalidate();
            }
            return true;
        }
        if (i != 23) {
            if (i != 61) {
                if (i != 66) {
                    return super.onKeyDown(i, keyEvent);
                }
            } else if (keyEvent.hasNoModifiers()) {
                return m3551m(1);
            } else {
                if (keyEvent.isShiftPressed()) {
                    return m3551m(-1);
                }
                return false;
            }
        }
        this.f20142S = -1;
        m3557g();
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.f20150b0 = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = this.f20177t;
        int i4 = 0;
        if (this.f20178u == 1) {
            i4 = this.f20167k.get(0).getIntrinsicHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3 + i4, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        C5265f fVar = (C5265f) parcelable;
        super.onRestoreInstanceState(fVar.getSuperState());
        this.f20139P = fVar.f20189a;
        this.f20140Q = fVar.f20190b;
        setValuesInternal(fVar.f20191c);
        this.f20144U = fVar.f20192d;
        if (fVar.f20193e) {
            requestFocus();
        }
        m3558f();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C5265f fVar = new C5265f(super.onSaveInstanceState());
        fVar.f20189a = this.f20139P;
        fVar.f20190b = this.f20140Q;
        fVar.f20191c = new ArrayList<>(this.f20141R);
        fVar.f20192d = this.f20144U;
        fVar.f20193e = hasFocus();
        return fVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        this.f20148a0 = Math.max(i - (this.f20180w * 2), 0);
        m3552l();
        m3541w();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        float x = motionEvent.getX();
        float f = (x - this.f20180w) / this.f20148a0;
        this.f20166j0 = f;
        float max = Math.max(0.0f, f);
        this.f20166j0 = max;
        this.f20166j0 = Math.min(1.0f, max);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f20135B = x;
            if (!m3554j()) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (mo3547q()) {
                    requestFocus();
                    this.f20138O = true;
                    m3543u();
                    m3541w();
                    invalidate();
                    m3548p();
                }
            }
        } else if (actionMasked == 1) {
            this.f20138O = false;
            MotionEvent motionEvent2 = this.f20136C;
            if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.f20136C.getX() - motionEvent.getX()) <= this.f20174q && Math.abs(this.f20136C.getY() - motionEvent.getY()) <= this.f20174q && mo3547q()) {
                m3548p();
            }
            if (this.f20142S != -1) {
                m3543u();
                this.f20142S = -1;
                for (T t : this.f20170m) {
                    t.m3564b(this);
                }
            }
            m3557g();
            invalidate();
        } else if (actionMasked == 2) {
            if (!this.f20138O) {
                if (m3554j() && Math.abs(x - this.f20135B) < this.f20174q) {
                    return false;
                }
                getParent().requestDisallowInterceptTouchEvent(true);
                m3548p();
            }
            if (mo3547q()) {
                this.f20138O = true;
                m3543u();
                m3541w();
                invalidate();
            }
        }
        setPressed(this.f20138O);
        this.f20136C = MotionEvent.obtain(motionEvent);
        return true;
    }

    /* renamed from: p */
    public final void m3548p() {
        for (T t : this.f20170m) {
            t.m3565a(this);
        }
    }

    /* renamed from: q */
    public boolean mo3547q() {
        if (this.f20142S != -1) {
            return true;
        }
        float valueOfTouchPositionAbsolute = getValueOfTouchPositionAbsolute();
        float o = (m3549o(valueOfTouchPositionAbsolute) * this.f20148a0) + this.f20180w;
        this.f20142S = 0;
        float abs = Math.abs(this.f20141R.get(0).floatValue() - valueOfTouchPositionAbsolute);
        for (int i = 1; i < this.f20141R.size(); i++) {
            float abs2 = Math.abs(this.f20141R.get(i).floatValue() - valueOfTouchPositionAbsolute);
            float o2 = (m3549o(this.f20141R.get(i).floatValue()) * this.f20148a0) + this.f20180w;
            if (Float.compare(abs2, abs) > 1) {
                break;
            }
            boolean z = !m3553k() ? o2 - o < 0.0f : o2 - o > 0.0f;
            if (Float.compare(abs2, abs) < 0) {
                this.f20142S = i;
            } else {
                if (Float.compare(abs2, abs) != 0) {
                    continue;
                } else if (Math.abs(o2 - o) < this.f20174q) {
                    this.f20142S = -1;
                    return false;
                } else if (z) {
                    this.f20142S = i;
                }
            }
            abs = abs2;
        }
        return this.f20142S != -1;
    }

    /* renamed from: r */
    public final void m3546r(TooltipDrawable aVar, float f) {
        String h = m3556h(f);
        if (!TextUtils.equals(aVar.f27411y, h)) {
            aVar.f27411y = h;
            aVar.f27398B.f12717d = true;
            aVar.invalidateSelf();
        }
        int o = (this.f20180w + ((int) (m3549o(f) * this.f20148a0))) - (aVar.getIntrinsicWidth() / 2);
        int c = m3561c() - (this.f20134A + this.f20182y);
        aVar.setBounds(o, c - aVar.getIntrinsicHeight(), aVar.getIntrinsicWidth() + o, c);
        Rect rect = new Rect(aVar.getBounds());
        DescendantOffsetUtils.m7415c(AnimatorSetCompat.m2366O(this), this, rect);
        aVar.setBounds(rect);
        ((ViewOverlayApi18) AnimatorSetCompat.m2365P(this)).f12723a.add(aVar);
    }

    /* renamed from: s */
    public final boolean m3545s() {
        return !(getBackground() instanceof RippleDrawable);
    }

    public void setActiveThumbIndex(int i) {
        this.f20142S = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i) {
        if (i < 0 || i >= this.f20141R.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.f20143T = i;
        this.f20159g.m3201x(i);
        postInvalidate();
    }

    public void setHaloRadius(int i) {
        if (i != this.f20183z) {
            this.f20183z = i;
            Drawable background = getBackground();
            if (m3545s() || !(background instanceof RippleDrawable)) {
                postInvalidate();
            } else {
                ((RippleDrawable) background).setRadius(this.f20183z);
            }
        }
    }

    public void setHaloRadiusResource(int i) {
        setHaloRadius(getResources().getDimensionPixelSize(i));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f20154d0)) {
            this.f20154d0 = colorStateList;
            Drawable background = getBackground();
            if (m3545s() || !(background instanceof RippleDrawable)) {
                this.f20153d.setColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
                this.f20153d.setAlpha(63);
                invalidate();
                return;
            }
            ((RippleDrawable) background).setColor(colorStateList);
        }
    }

    public void setLabelBehavior(int i) {
        if (this.f20178u != i) {
            this.f20178u = i;
            requestLayout();
        }
    }

    public void setLabelFormatter(LabelFormatter dVar) {
        this.f20137D = dVar;
    }

    public void setSeparationUnit(int i) {
        this.f20168k0 = i;
    }

    public void setStepSize(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.toString(f), Float.toString(this.f20139P), Float.toString(this.f20140Q)));
        } else if (this.f20144U != f) {
            this.f20144U = f;
            this.f20152c0 = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f) {
        MaterialShapeDrawable hVar = this.f20164i0;
        MaterialShapeDrawable.C5077b bVar = hVar.f19615a;
        if (bVar.f19651o != f) {
            bVar.f19651o = f;
            hVar.m3878B();
        }
    }

    public void setThumbElevationResource(int i) {
        setThumbElevation(getResources().getDimension(i));
    }

    public void setThumbRadius(int i) {
        if (i != this.f20182y) {
            this.f20182y = i;
            this.f20180w = this.f20175r + Math.max(i - this.f20176s, 0);
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (isLaidOut()) {
                this.f20148a0 = Math.max(getWidth() - (this.f20180w * 2), 0);
                m3552l();
            }
            MaterialShapeDrawable hVar = this.f20164i0;
            ShapeAppearanceModel.C5079b bVar = new ShapeAppearanceModel.C5079b();
            CornerTreatment t = AnimatorSetCompat.m2316t(0);
            bVar.f19675a = t;
            ShapeAppearanceModel.C5079b.m3843b(t);
            bVar.f19676b = t;
            ShapeAppearanceModel.C5079b.m3843b(t);
            bVar.f19677c = t;
            ShapeAppearanceModel.C5079b.m3843b(t);
            bVar.f19678d = t;
            ShapeAppearanceModel.C5079b.m3843b(t);
            bVar.m3842c(this.f20182y);
            hVar.f19615a.f19637a = bVar.m3844a();
            hVar.invalidateSelf();
            MaterialShapeDrawable hVar2 = this.f20164i0;
            int i2 = this.f20182y;
            hVar2.setBounds(0, 0, i2 * 2, i2 * 2);
            postInvalidate();
        }
    }

    public void setThumbRadiusResource(int i) {
        setThumbRadius(getResources().getDimensionPixelSize(i));
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.f20164i0.m3855x(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i) {
        if (i != 0) {
            Context context = getContext();
            ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
            setThumbStrokeColor(context.getColorStateList(i));
        }
    }

    public void setThumbStrokeWidth(float f) {
        MaterialShapeDrawable hVar = this.f20164i0;
        hVar.f19615a.f19648l = f;
        hVar.invalidateSelf();
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i) {
        if (i != 0) {
            setThumbStrokeWidth(getResources().getDimension(i));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f20164i0.f19615a.f19640d)) {
            this.f20164i0.m3862q(colorStateList);
            invalidate();
        }
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f20156e0)) {
            this.f20156e0 = colorStateList;
            this.f20157f.setColor(m3555i(colorStateList));
            invalidate();
        }
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f20158f0)) {
            this.f20158f0 = colorStateList;
            this.f20155e.setColor(m3555i(colorStateList));
            invalidate();
        }
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z) {
        if (this.f20146W != z) {
            this.f20146W = z;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f20160g0)) {
            this.f20160g0 = colorStateList;
            this.f20149b.setColor(m3555i(colorStateList));
            invalidate();
        }
    }

    public void setTrackHeight(int i) {
        if (this.f20179v != i) {
            this.f20179v = i;
            this.f20147a.setStrokeWidth(i);
            this.f20149b.setStrokeWidth(this.f20179v);
            this.f20155e.setStrokeWidth(this.f20179v / 2.0f);
            this.f20157f.setStrokeWidth(this.f20179v / 2.0f);
            postInvalidate();
        }
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f20162h0)) {
            this.f20162h0 = colorStateList;
            this.f20147a.setColor(m3555i(colorStateList));
            invalidate();
        }
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f) {
        this.f20139P = f;
        this.f20152c0 = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.f20140Q = f;
        this.f20152c0 = true;
        postInvalidate();
    }

    public void setValues(Float... fArr) {
        ArrayList<Float> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, fArr);
        setValuesInternal(arrayList);
    }

    /* renamed from: t */
    public final boolean m3544t(int i, float f) {
        if (Math.abs(f - this.f20141R.get(i).floatValue()) < 1.0E-4d) {
            return false;
        }
        float f2 = 0.0f;
        float minSeparation = this.f20144U == 0.0f ? getMinSeparation() : 0.0f;
        if (this.f20168k0 == 0) {
            if (minSeparation != 0.0f) {
                float f3 = this.f20139P;
                f2 = outline.m3639a(f3, this.f20140Q, (minSeparation - this.f20180w) / this.f20148a0, f3);
            }
            minSeparation = f2;
        }
        if (m3553k()) {
            minSeparation = -minSeparation;
        }
        int i2 = i + 1;
        int i3 = i - 1;
        this.f20141R.set(i, Float.valueOf(AppOpsManagerCompat.m9001g(f, i3 < 0 ? this.f20139P : minSeparation + this.f20141R.get(i3).floatValue(), i2 >= this.f20141R.size() ? this.f20140Q : this.f20141R.get(i2).floatValue() - minSeparation)));
        this.f20143T = i;
        for (L l : this.f20169l) {
            l.m3566a(this, this.f20141R.get(i).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.f20161h;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            BaseSlider<S, L, T>.RunnableC5263d dVar = this.f20163i;
            if (dVar == null) {
                this.f20163i = new RunnableC5263d(null);
            } else {
                removeCallbacks(dVar);
            }
            BaseSlider<S, L, T>.RunnableC5263d dVar2 = this.f20163i;
            dVar2.f20186a = i;
            postDelayed(dVar2, 200L);
        }
        return true;
    }

    /* renamed from: u */
    public final boolean m3543u() {
        return m3544t(this.f20142S, getValueOfTouchPosition());
    }

    /* renamed from: v */
    public void m3542v(int i, Rect rect) {
        int o = this.f20180w + ((int) (m3549o(getValues().get(i).floatValue()) * this.f20148a0));
        int c = m3561c();
        int i2 = this.f20182y;
        rect.set(o - i2, c - i2, o + i2, c + i2);
    }

    /* renamed from: w */
    public final void m3541w() {
        if (!m3545s() && getMeasuredWidth() > 0) {
            Drawable background = getBackground();
            if (background instanceof RippleDrawable) {
                int o = (int) ((m3549o(this.f20141R.get(this.f20143T).floatValue()) * this.f20148a0) + this.f20180w);
                int c = m3561c();
                int i = this.f20183z;
                background.setHotspotBounds(o - i, c - i, o + i, c + i);
            }
        }
    }

    /* renamed from: x */
    public final void m3540x() {
        if (this.f20152c0) {
            float f = this.f20139P;
            float f2 = this.f20140Q;
            if (f >= f2) {
                throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.toString(this.f20139P), Float.toString(this.f20140Q)));
            } else if (f2 <= f) {
                throw new IllegalStateException(String.format("valueTo(%s) must be greater than valueFrom(%s)", Float.toString(this.f20140Q), Float.toString(this.f20139P)));
            } else if (this.f20144U <= 0.0f || m3539y(f2)) {
                Iterator<Float> it = this.f20141R.iterator();
                while (it.hasNext()) {
                    Float next = it.next();
                    if (next.floatValue() < this.f20139P || next.floatValue() > this.f20140Q) {
                        throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", Float.toString(next.floatValue()), Float.toString(this.f20139P), Float.toString(this.f20140Q)));
                    } else if (this.f20144U > 0.0f && !m3539y(next.floatValue())) {
                        throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", Float.toString(next.floatValue()), Float.toString(this.f20139P), Float.toString(this.f20144U), Float.toString(this.f20144U)));
                    }
                }
                float f3 = this.f20144U;
                if (f3 != 0.0f) {
                    if (((int) f3) != f3) {
                        Log.w(f20133l0, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "stepSize", Float.valueOf(f3)));
                    }
                    float f4 = this.f20139P;
                    if (((int) f4) != f4) {
                        Log.w(f20133l0, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "valueFrom", Float.valueOf(f4)));
                    }
                    float f5 = this.f20140Q;
                    if (((int) f5) != f5) {
                        Log.w(f20133l0, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "valueTo", Float.valueOf(f5)));
                    }
                }
                this.f20152c0 = false;
            } else {
                throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.toString(this.f20144U), Float.toString(this.f20139P), Float.toString(this.f20140Q)));
            }
        }
    }

    /* renamed from: y */
    public final boolean m3539y(float f) {
        double doubleValue = new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(this.f20139P))).divide(new BigDecimal(Float.toString(this.f20144U)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(doubleValue)) - doubleValue) < 1.0E-4d;
    }

    public BaseSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.sliderStyle);
    }

    public BaseSlider(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755812), attributeSet, i);
        this.f20167k = new ArrayList();
        this.f20169l = new ArrayList();
        this.f20170m = new ArrayList();
        this.f20171n = false;
        this.f20138O = false;
        this.f20141R = new ArrayList<>();
        this.f20142S = -1;
        this.f20143T = -1;
        this.f20144U = 0.0f;
        this.f20146W = true;
        this.f20150b0 = false;
        MaterialShapeDrawable hVar = new MaterialShapeDrawable();
        this.f20164i0 = hVar;
        this.f20168k0 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f20147a = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        Paint paint2 = new Paint();
        this.f20149b = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        Paint paint3 = new Paint(1);
        this.f20151c = paint3;
        paint3.setStyle(Paint.Style.FILL);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.f20153d = paint4;
        paint4.setStyle(Paint.Style.FILL);
        Paint paint5 = new Paint();
        this.f20155e = paint5;
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        Paint paint6 = new Paint();
        this.f20157f = paint6;
        paint6.setStyle(Paint.Style.STROKE);
        paint6.setStrokeCap(Paint.Cap.ROUND);
        Resources resources = context2.getResources();
        this.f20177t = resources.getDimensionPixelSize(R.dimen.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_slider_track_side_padding);
        this.f20175r = dimensionPixelOffset;
        this.f20180w = dimensionPixelOffset;
        this.f20176s = resources.getDimensionPixelSize(R.dimen.mtrl_slider_thumb_radius);
        this.f20181x = resources.getDimensionPixelOffset(R.dimen.mtrl_slider_track_top);
        this.f20134A = resources.getDimensionPixelSize(R.dimen.mtrl_slider_label_padding);
        this.f20165j = new C5260a(attributeSet, i);
        int[] iArr = C5582a.f21229S;
        ThemeEnforcement.m7404a(context2, attributeSet, i, 2131755812);
        ThemeEnforcement.m7403b(context2, attributeSet, iArr, i, 2131755812, new int[0]);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, 2131755812);
        this.f20139P = obtainStyledAttributes.getFloat(3, 0.0f);
        this.f20140Q = obtainStyledAttributes.getFloat(4, 1.0f);
        setValues(Float.valueOf(this.f20139P));
        this.f20144U = obtainStyledAttributes.getFloat(2, 0.0f);
        int i2 = 18;
        boolean hasValue = obtainStyledAttributes.hasValue(18);
        int i3 = hasValue ? 18 : 20;
        i2 = !hasValue ? 19 : i2;
        ColorStateList M = AnimatorSetCompat.m2368M(context2, obtainStyledAttributes, i3);
        if (M == null) {
            ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
            M = context2.getColorStateList(R.color.material_slider_inactive_track_color);
        }
        setTrackInactiveTintList(M);
        ColorStateList M2 = AnimatorSetCompat.m2368M(context2, obtainStyledAttributes, i2);
        if (M2 == null) {
            ThreadLocal<TypedValue> threadLocal2 = AppCompatResources.f12326a;
            M2 = context2.getColorStateList(R.color.material_slider_active_track_color);
        }
        setTrackActiveTintList(M2);
        hVar.m3862q(AnimatorSetCompat.m2368M(context2, obtainStyledAttributes, 9));
        if (obtainStyledAttributes.hasValue(12)) {
            setThumbStrokeColor(AnimatorSetCompat.m2368M(context2, obtainStyledAttributes, 12));
        }
        setThumbStrokeWidth(obtainStyledAttributes.getDimension(13, 0.0f));
        ColorStateList M3 = AnimatorSetCompat.m2368M(context2, obtainStyledAttributes, 5);
        if (M3 == null) {
            ThreadLocal<TypedValue> threadLocal3 = AppCompatResources.f12326a;
            M3 = context2.getColorStateList(R.color.material_slider_halo_color);
        }
        setHaloTintList(M3);
        this.f20146W = obtainStyledAttributes.getBoolean(17, true);
        int i4 = 14;
        boolean hasValue2 = obtainStyledAttributes.hasValue(14);
        int i5 = hasValue2 ? 14 : 16;
        i4 = !hasValue2 ? 15 : i4;
        ColorStateList M4 = AnimatorSetCompat.m2368M(context2, obtainStyledAttributes, i5);
        if (M4 == null) {
            ThreadLocal<TypedValue> threadLocal4 = AppCompatResources.f12326a;
            M4 = context2.getColorStateList(R.color.material_slider_inactive_tick_marks_color);
        }
        setTickInactiveTintList(M4);
        ColorStateList M5 = AnimatorSetCompat.m2368M(context2, obtainStyledAttributes, i4);
        if (M5 == null) {
            ThreadLocal<TypedValue> threadLocal5 = AppCompatResources.f12326a;
            M5 = context2.getColorStateList(R.color.material_slider_active_tick_marks_color);
        }
        setTickActiveTintList(M5);
        setThumbRadius(obtainStyledAttributes.getDimensionPixelSize(11, 0));
        setHaloRadius(obtainStyledAttributes.getDimensionPixelSize(6, 0));
        setThumbElevation(obtainStyledAttributes.getDimension(10, 0.0f));
        setTrackHeight(obtainStyledAttributes.getDimensionPixelSize(21, 0));
        this.f20178u = obtainStyledAttributes.getInt(7, 0);
        if (!obtainStyledAttributes.getBoolean(0, true)) {
            setEnabled(false);
        }
        obtainStyledAttributes.recycle();
        setFocusable(true);
        setClickable(true);
        hVar.m3858u(2);
        this.f20174q = ViewConfiguration.get(context2).getScaledTouchSlop();
        C5264e eVar = new C5264e(this);
        this.f20159g = eVar;
        ViewCompat.m6522q(this, eVar);
        this.f20161h = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    public void setValues(List<Float> list) {
        setValuesInternal(new ArrayList<>(list));
    }
}
