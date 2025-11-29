package com.google.android.material.textfield;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.text.BidiFormatter;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.C3162R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.lody.virtual.server.p371pm.installer.PackageHelper;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {

    /* renamed from: a */
    public static final int f23790a = C3162R.C3169style.Widget_Design_TextInputLayout;
    @NonNull

    /* renamed from: A */
    public final TextView f23791A;

    /* renamed from: Aa */
    public ColorStateList f23792Aa;

    /* renamed from: B */
    public boolean f23793B;
    @ColorInt

    /* renamed from: Ba */
    public int f23794Ba;

    /* renamed from: C */
    public CharSequence f23795C;
    @ColorInt

    /* renamed from: Ca */
    public int f23796Ca;

    /* renamed from: D */
    public boolean f23797D;
    @ColorInt

    /* renamed from: Da */
    public int f23798Da;
    @Nullable

    /* renamed from: E */
    public MaterialShapeDrawable f23799E;
    @ColorInt

    /* renamed from: Ea */
    public int f23800Ea;
    @Nullable

    /* renamed from: F */
    public MaterialShapeDrawable f23801F;
    @ColorInt

    /* renamed from: Fa */
    public int f23802Fa;
    @NonNull

    /* renamed from: G */
    public ShapeAppearanceModel f23803G;

    /* renamed from: Ga */
    public boolean f23804Ga;

    /* renamed from: H */
    public final int f23805H;

    /* renamed from: Ha */
    public final CollapsingTextHelper f23806Ha;

    /* renamed from: I */
    public int f23807I;

    /* renamed from: Ia */
    public boolean f23808Ia;

    /* renamed from: J */
    public int f23809J;

    /* renamed from: Ja */
    public boolean f23810Ja;

    /* renamed from: K */
    public int f23811K;

    /* renamed from: Ka */
    public ValueAnimator f23812Ka;

    /* renamed from: L */
    public int f23813L;

    /* renamed from: La */
    public boolean f23814La;

    /* renamed from: M */
    public int f23815M;

    /* renamed from: Ma */
    public boolean f23816Ma;

    /* renamed from: N */
    public int f23817N;
    @ColorInt

    /* renamed from: O */
    public int f23818O;
    @ColorInt

    /* renamed from: P */
    public int f23819P;

    /* renamed from: Q */
    public final Rect f23820Q;

    /* renamed from: R */
    public final Rect f23821R;

    /* renamed from: S */
    public final RectF f23822S;

    /* renamed from: T */
    public Typeface f23823T;
    @NonNull

    /* renamed from: U */
    public final CheckableImageButton f23824U;

    /* renamed from: V */
    public ColorStateList f23825V;

    /* renamed from: W */
    public boolean f23826W;

    /* renamed from: aa */
    public PorterDuff.Mode f23827aa;
    @NonNull

    /* renamed from: b */
    public final FrameLayout f23828b;

    /* renamed from: ba */
    public boolean f23829ba;
    @NonNull

    /* renamed from: c */
    public final LinearLayout f23830c;
    @Nullable

    /* renamed from: ca */
    public Drawable f23831ca;
    @NonNull

    /* renamed from: d */
    public final LinearLayout f23832d;

    /* renamed from: da */
    public int f23833da;
    @NonNull

    /* renamed from: e */
    public final FrameLayout f23834e;

    /* renamed from: ea */
    public View.OnLongClickListener f23835ea;

    /* renamed from: f */
    public EditText f23836f;

    /* renamed from: fa */
    public final LinkedHashSet<OnEditTextAttachedListener> f23837fa;

    /* renamed from: g */
    public CharSequence f23838g;

    /* renamed from: ga */
    public int f23839ga;

    /* renamed from: h */
    public int f23840h;

    /* renamed from: ha */
    public final SparseArray<EndIconDelegate> f23841ha;

    /* renamed from: i */
    public int f23842i;
    @NonNull

    /* renamed from: ia */
    public final CheckableImageButton f23843ia;

    /* renamed from: j */
    public final IndicatorViewController f23844j;

    /* renamed from: ja */
    public final LinkedHashSet<OnEndIconChangedListener> f23845ja;

    /* renamed from: k */
    public boolean f23846k;

    /* renamed from: ka */
    public ColorStateList f23847ka;

    /* renamed from: l */
    public int f23848l;

    /* renamed from: la */
    public boolean f23849la;

    /* renamed from: m */
    public boolean f23850m;

    /* renamed from: ma */
    public PorterDuff.Mode f23851ma;
    @Nullable

    /* renamed from: n */
    public TextView f23852n;

    /* renamed from: na */
    public boolean f23853na;

    /* renamed from: o */
    public int f23854o;
    @Nullable

    /* renamed from: oa */
    public Drawable f23855oa;

    /* renamed from: p */
    public int f23856p;

    /* renamed from: pa */
    public int f23857pa;

    /* renamed from: q */
    public CharSequence f23858q;

    /* renamed from: qa */
    public Drawable f23859qa;

    /* renamed from: r */
    public boolean f23860r;

    /* renamed from: ra */
    public View.OnLongClickListener f23861ra;

    /* renamed from: s */
    public TextView f23862s;

    /* renamed from: sa */
    public View.OnLongClickListener f23863sa;
    @Nullable

    /* renamed from: t */
    public ColorStateList f23864t;
    @NonNull

    /* renamed from: ta */
    public final CheckableImageButton f23865ta;

    /* renamed from: u */
    public int f23866u;

    /* renamed from: ua */
    public ColorStateList f23867ua;
    @Nullable

    /* renamed from: v */
    public ColorStateList f23868v;

    /* renamed from: va */
    public ColorStateList f23869va;
    @Nullable

    /* renamed from: w */
    public ColorStateList f23870w;

    /* renamed from: wa */
    public ColorStateList f23871wa;
    @Nullable

    /* renamed from: x */
    public CharSequence f23872x;
    @ColorInt

    /* renamed from: xa */
    public int f23873xa;
    @NonNull

    /* renamed from: y */
    public final TextView f23874y;
    @ColorInt

    /* renamed from: ya */
    public int f23875ya;
    @Nullable

    /* renamed from: z */
    public CharSequence f23876z;
    @ColorInt

    /* renamed from: za */
    public int f23877za;

    /* loaded from: classes.dex */
    public static class AccessibilityDelegate extends AccessibilityDelegateCompat {

        /* renamed from: d */
        public final TextInputLayout f23878d;

        public AccessibilityDelegate(@NonNull TextInputLayout textInputLayout) {
            this.f23878d = textInputLayout;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public void mo19505a(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo19505a(view, accessibilityNodeInfoCompat);
            EditText editText = this.f23878d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f23878d.getHint();
            CharSequence error = this.f23878d.getError();
            CharSequence placeholderText = this.f23878d.getPlaceholderText();
            int counterMaxLength = this.f23878d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f23878d.getCounterOverflowDescription();
            boolean z = !TextUtils.isEmpty(text);
            boolean z2 = !TextUtils.isEmpty(hint);
            boolean z3 = !this.f23878d.m19543t();
            boolean z4 = !TextUtils.isEmpty(error);
            boolean z5 = false;
            boolean z6 = z4 || !TextUtils.isEmpty(counterOverflowDescription);
            String charSequence = z2 ? hint.toString() : "";
            if (z) {
                accessibilityNodeInfoCompat.m39372j(text);
            } else if (!TextUtils.isEmpty(charSequence)) {
                accessibilityNodeInfoCompat.m39372j(charSequence);
                if (z3 && placeholderText != null) {
                    accessibilityNodeInfoCompat.m39372j(charSequence + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                accessibilityNodeInfoCompat.m39372j(placeholderText);
            }
            if (!TextUtils.isEmpty(charSequence)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    accessibilityNodeInfoCompat.m39390e(charSequence);
                } else {
                    if (z) {
                        charSequence = ((Object) text) + ", " + charSequence;
                    }
                    accessibilityNodeInfoCompat.m39372j(charSequence);
                }
                if (!z) {
                    z5 = true;
                }
                accessibilityNodeInfoCompat.m39361o(z5);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            accessibilityNodeInfoCompat.m39398d(counterMaxLength);
            if (z6) {
                if (!z4) {
                    error = counterOverflowDescription;
                }
                accessibilityNodeInfoCompat.m39395d(error);
            }
            if (Build.VERSION.SDK_INT >= 17 && editText != null) {
                editText.setLabelFor(C3162R.C3166id.textinput_helper_text);
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface BoxBackgroundMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface EndIconMode {
    }

    /* loaded from: classes.dex */
    public interface OnEditTextAttachedListener {
        /* renamed from: a */
        void mo19536a(@NonNull TextInputLayout textInputLayout);
    }

    /* loaded from: classes.dex */
    public interface OnEndIconChangedListener {
        /* renamed from: a */
        void mo19535a(@NonNull TextInputLayout textInputLayout, int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.textfield.TextInputLayout.SavedState.1
            @Override // android.os.Parcelable.Creator
            @NonNull
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @Nullable
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, null);
            }
        };
        @Nullable

        /* renamed from: c */
        public CharSequence f23879c;

        /* renamed from: d */
        public boolean f23880d;
        @Nullable

        /* renamed from: e */
        public CharSequence f23881e;
        @Nullable

        /* renamed from: f */
        public CharSequence f23882f;
        @Nullable

        /* renamed from: g */
        public CharSequence f23883g;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @NonNull
        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f23879c) + " hint=" + ((Object) this.f23881e) + " helperText=" + ((Object) this.f23882f) + " placeholderText=" + ((Object) this.f23883g) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.f23879c, parcel, i);
            parcel.writeInt(this.f23880d ? 1 : 0);
            TextUtils.writeToParcel(this.f23881e, parcel, i);
            TextUtils.writeToParcel(this.f23882f, parcel, i);
            TextUtils.writeToParcel(this.f23883g, parcel, i);
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f23879c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f23880d = parcel.readInt() != 1 ? false : true;
            this.f23881e = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f23882f = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f23883g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }
    }

    public TextInputLayout(@NonNull Context context) {
        this(context, null);
    }

    private EndIconDelegate getEndIconDelegate() {
        EndIconDelegate endIconDelegate = this.f23841ha.get(this.f23839ga);
        return endIconDelegate != null ? endIconDelegate : this.f23841ha.get(0);
    }

    @Nullable
    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.f23865ta.getVisibility() == 0) {
            return this.f23865ta;
        }
        if (!m19548o() || !m19546q()) {
            return null;
        }
        return this.f23843ia;
    }

    private void setEditText(EditText editText) {
        if (this.f23836f == null) {
            if (this.f23839ga != 3 && !(editText instanceof TextInputEditText)) {
                Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.f23836f = editText;
            setMinWidth(this.f23840h);
            setMaxWidth(this.f23842i);
            m19539x();
            setTextInputAccessibilityDelegate(new AccessibilityDelegate(this));
            this.f23806Ha.m20622e(this.f23836f.getTypeface());
            this.f23806Ha.m20617g(this.f23836f.getTextSize());
            int gravity = this.f23836f.getGravity();
            this.f23806Ha.m20646b((gravity & PackageHelper.INSTALL_FAILED_NO_MATCHING_ABIS) | 48);
            this.f23806Ha.m20623e(gravity);
            this.f23836f.addTextChangedListener(new TextWatcher() { // from class: com.google.android.material.textfield.TextInputLayout.1
                @Override // android.text.TextWatcher
                public void afterTextChanged(@NonNull Editable editable) {
                    TextInputLayout textInputLayout = TextInputLayout.this;
                    textInputLayout.m19559d(!textInputLayout.f23816Ma);
                    TextInputLayout textInputLayout2 = TextInputLayout.this;
                    if (textInputLayout2.f23846k) {
                        textInputLayout2.m19573b(editable.length());
                    }
                    if (TextInputLayout.this.f23860r) {
                        TextInputLayout.this.m19564c(editable.length());
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }
            });
            if (this.f23869va == null) {
                this.f23869va = this.f23836f.getHintTextColors();
            }
            if (this.f23793B) {
                if (TextUtils.isEmpty(this.f23795C)) {
                    this.f23838g = this.f23836f.getHint();
                    setHint(this.f23838g);
                    this.f23836f.setHint((CharSequence) null);
                }
                this.f23797D = true;
            }
            if (this.f23852n != null) {
                m19573b(this.f23836f.getText().length());
            }
            m19607N();
            this.f23844j.m19672a();
            this.f23830c.bringToFront();
            this.f23832d.bringToFront();
            this.f23834e.bringToFront();
            this.f23865ta.bringToFront();
            m19549n();
            m19602S();
            m19600U();
            if (!isEnabled()) {
                editText.setEnabled(false);
            }
            m19575a(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setErrorIconVisible(boolean z) {
        int i = 0;
        this.f23865ta.setVisibility(z ? 0 : 8);
        FrameLayout frameLayout = this.f23834e;
        if (z) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        m19600U();
        if (!m19548o()) {
            m19608M();
        }
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.f23795C)) {
            this.f23795C = charSequence;
            this.f23806Ha.m20638b(charSequence);
            if (!this.f23804Ga) {
                m19538y();
            }
        }
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.f23860r != z) {
            if (z) {
                this.f23862s = new AppCompatTextView(getContext());
                this.f23862s.setId(C3162R.C3166id.textinput_placeholder);
                ViewCompat.m39604g(this.f23862s, 1);
                setPlaceholderTextAppearance(this.f23866u);
                setPlaceholderTextColor(this.f23864t);
                m19597a();
            } else {
                m19618C();
                this.f23862s = null;
            }
            this.f23860r = z;
        }
    }

    /* renamed from: A */
    public void m19620A() {
        m19584a(this.f23865ta, this.f23867ua);
    }

    /* renamed from: B */
    public void m19619B() {
        m19584a(this.f23824U, this.f23825V);
    }

    /* renamed from: C */
    public final void m19618C() {
        TextView textView = this.f23862s;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* renamed from: D */
    public final void m19617D() {
        if (m19614G()) {
            ViewCompat.m39644a(this.f23836f, this.f23799E);
        }
    }

    /* renamed from: E */
    public final boolean m19616E() {
        return (this.f23865ta.getVisibility() == 0 || ((m19548o() && m19546q()) || this.f23876z != null)) && this.f23832d.getMeasuredWidth() > 0;
    }

    /* renamed from: F */
    public final boolean m19615F() {
        return !(getStartIconDrawable() == null && this.f23872x == null) && this.f23830c.getMeasuredWidth() > 0;
    }

    /* renamed from: G */
    public final boolean m19614G() {
        EditText editText = this.f23836f;
        return (editText == null || this.f23799E == null || editText.getBackground() != null || this.f23809J == 0) ? false : true;
    }

    /* renamed from: H */
    public final void m19613H() {
        TextView textView = this.f23862s;
        if (textView != null && this.f23860r) {
            textView.setText(this.f23858q);
            this.f23862s.setVisibility(0);
            this.f23862s.bringToFront();
        }
    }

    /* renamed from: I */
    public final void m19612I() {
        if (this.f23809J != 1) {
            return;
        }
        if (MaterialResources.m20252b(getContext())) {
            this.f23811K = getResources().getDimensionPixelSize(C3162R.dimen.material_font_2_0_box_collapsed_padding_top);
        } else if (MaterialResources.m20257a(getContext())) {
            this.f23811K = getResources().getDimensionPixelSize(C3162R.dimen.material_font_1_3_box_collapsed_padding_top);
        }
    }

    /* renamed from: J */
    public final void m19611J() {
        if (this.f23852n != null) {
            EditText editText = this.f23836f;
            m19573b(editText == null ? 0 : editText.getText().length());
        }
    }

    /* renamed from: K */
    public final void m19610K() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f23852n;
        if (textView != null) {
            m19586a(textView, this.f23850m ? this.f23854o : this.f23856p);
            if (!this.f23850m && (colorStateList2 = this.f23868v) != null) {
                this.f23852n.setTextColor(colorStateList2);
            }
            if (this.f23850m && (colorStateList = this.f23870w) != null) {
                this.f23852n.setTextColor(colorStateList);
            }
        }
    }

    /* renamed from: L */
    public final void m19609L() {
        if (m19550m() && !this.f23804Ga && this.f23807I != this.f23813L) {
            m19551l();
            m19538y();
        }
    }

    /* renamed from: M */
    public final boolean m19608M() {
        boolean z;
        if (this.f23836f == null) {
            return false;
        }
        if (m19615F()) {
            int measuredWidth = this.f23830c.getMeasuredWidth() - this.f23836f.getPaddingLeft();
            if (this.f23831ca == null || this.f23833da != measuredWidth) {
                this.f23831ca = new ColorDrawable();
                this.f23833da = measuredWidth;
                this.f23831ca.setBounds(0, 0, this.f23833da, 1);
            }
            Drawable[] a = TextViewCompat.m39193a(this.f23836f);
            Drawable drawable = a[0];
            Drawable drawable2 = this.f23831ca;
            if (drawable != drawable2) {
                TextViewCompat.m39189a(this.f23836f, drawable2, a[1], a[2], a[3]);
                z = true;
            }
            z = false;
        } else {
            if (this.f23831ca != null) {
                Drawable[] a2 = TextViewCompat.m39193a(this.f23836f);
                TextViewCompat.m39189a(this.f23836f, null, a2[1], a2[2], a2[3]);
                this.f23831ca = null;
                z = true;
            }
            z = false;
        }
        if (m19616E()) {
            int measuredWidth2 = this.f23791A.getMeasuredWidth() - this.f23836f.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = measuredWidth2 + endIconToUpdateDummyDrawable.getMeasuredWidth() + MarginLayoutParamsCompat.m39722b((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams());
            }
            Drawable[] a3 = TextViewCompat.m39193a(this.f23836f);
            Drawable drawable3 = this.f23855oa;
            if (drawable3 == null || this.f23857pa == measuredWidth2) {
                if (this.f23855oa == null) {
                    this.f23855oa = new ColorDrawable();
                    this.f23857pa = measuredWidth2;
                    this.f23855oa.setBounds(0, 0, this.f23857pa, 1);
                }
                Drawable drawable4 = a3[2];
                Drawable drawable5 = this.f23855oa;
                if (drawable4 == drawable5) {
                    return z;
                }
                this.f23859qa = a3[2];
                TextViewCompat.m39189a(this.f23836f, a3[0], a3[1], drawable5, a3[3]);
            } else {
                this.f23857pa = measuredWidth2;
                drawable3.setBounds(0, 0, this.f23857pa, 1);
                TextViewCompat.m39189a(this.f23836f, a3[0], a3[1], this.f23855oa, a3[3]);
            }
            return true;
        } else if (this.f23855oa == null) {
            return z;
        } else {
            Drawable[] a4 = TextViewCompat.m39193a(this.f23836f);
            if (a4[2] == this.f23855oa) {
                TextViewCompat.m39189a(this.f23836f, a4[0], a4[1], this.f23859qa, a4[3]);
                z = true;
            }
            this.f23855oa = null;
            return z;
        }
    }

    /* renamed from: N */
    public void m19607N() {
        Drawable background;
        TextView textView;
        EditText editText = this.f23836f;
        if (editText != null && this.f23809J == 0 && (background = editText.getBackground()) != null) {
            if (DrawableUtils.m41919a(background)) {
                background = background.mutate();
            }
            if (this.f23844j.m19644d()) {
                background.setColorFilter(AppCompatDrawableManager.m42060a(this.f23844j.m19639g(), PorterDuff.Mode.SRC_IN));
            } else if (!this.f23850m || (textView = this.f23852n) == null) {
                DrawableCompat.m39961b(background);
                this.f23836f.refreshDrawableState();
            } else {
                background.setColorFilter(AppCompatDrawableManager.m42060a(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    /* renamed from: O */
    public final boolean m19606O() {
        int max;
        if (this.f23836f == null || this.f23836f.getMeasuredHeight() >= (max = Math.max(this.f23832d.getMeasuredHeight(), this.f23830c.getMeasuredHeight()))) {
            return false;
        }
        this.f23836f.setMinimumHeight(max);
        return true;
    }

    /* renamed from: P */
    public final void m19605P() {
        if (this.f23809J != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f23828b.getLayoutParams();
            int i = m19554i();
            if (i != layoutParams.topMargin) {
                layoutParams.topMargin = i;
                this.f23828b.requestLayout();
            }
        }
    }

    /* renamed from: Q */
    public final void m19604Q() {
        EditText editText;
        if (this.f23862s != null && (editText = this.f23836f) != null) {
            this.f23862s.setGravity(editText.getGravity());
            this.f23862s.setPadding(this.f23836f.getCompoundPaddingLeft(), this.f23836f.getCompoundPaddingTop(), this.f23836f.getCompoundPaddingRight(), this.f23836f.getCompoundPaddingBottom());
        }
    }

    /* renamed from: R */
    public final void m19603R() {
        EditText editText = this.f23836f;
        m19564c(editText == null ? 0 : editText.getText().length());
    }

    /* renamed from: S */
    public final void m19602S() {
        if (this.f23836f != null) {
            ViewCompat.m39623b(this.f23874y, m19540w() ? 0 : ViewCompat.m39585x(this.f23836f), this.f23836f.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(C3162R.dimen.material_input_text_to_prefix_suffix_padding), this.f23836f.getCompoundPaddingBottom());
        }
    }

    /* renamed from: T */
    public final void m19601T() {
        this.f23874y.setVisibility((this.f23872x == null || m19543t()) ? 8 : 0);
        m19608M();
    }

    /* renamed from: U */
    public final void m19600U() {
        if (this.f23836f != null) {
            ViewCompat.m39623b(this.f23791A, getContext().getResources().getDimensionPixelSize(C3162R.dimen.material_input_text_to_prefix_suffix_padding), this.f23836f.getPaddingTop(), (m19546q() || m19545r()) ? 0 : ViewCompat.m39586w(this.f23836f), this.f23836f.getPaddingBottom());
        }
    }

    /* renamed from: V */
    public final void m19599V() {
        int visibility = this.f23791A.getVisibility();
        int i = 0;
        boolean z = this.f23876z != null && !m19543t();
        TextView textView = this.f23791A;
        if (!z) {
            i = 8;
        }
        textView.setVisibility(i);
        if (visibility != this.f23791A.getVisibility()) {
            getEndIconDelegate().mo19674a(z);
        }
        m19608M();
    }

    /* renamed from: W */
    public void m19598W() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f23799E != null && this.f23809J != 0) {
            boolean z = false;
            boolean z2 = isFocused() || ((editText2 = this.f23836f) != null && editText2.hasFocus());
            boolean z3 = isHovered() || ((editText = this.f23836f) != null && editText.isHovered());
            if (!isEnabled()) {
                this.f23818O = this.f23802Fa;
            } else if (this.f23844j.m19644d()) {
                if (this.f23792Aa != null) {
                    m19566b(z2, z3);
                } else {
                    this.f23818O = this.f23844j.m19639g();
                }
            } else if (!this.f23850m || (textView = this.f23852n) == null) {
                if (z2) {
                    this.f23818O = this.f23877za;
                } else if (z3) {
                    this.f23818O = this.f23875ya;
                } else {
                    this.f23818O = this.f23873xa;
                }
            } else if (this.f23792Aa != null) {
                m19566b(z2, z3);
            } else {
                this.f23818O = textView.getCurrentTextColor();
            }
            if (getErrorIconDrawable() != null && this.f23844j.m19633m() && this.f23844j.m19644d()) {
                z = true;
            }
            setErrorIconVisible(z);
            m19620A();
            m19619B();
            m19537z();
            if (getEndIconDelegate().mo19673b()) {
                m19561c(this.f23844j.m19644d());
            }
            if (!z2 || !isEnabled()) {
                this.f23813L = this.f23815M;
            } else {
                this.f23813L = this.f23817N;
            }
            if (this.f23809J == 2) {
                m19609L();
            }
            if (this.f23809J == 1) {
                if (!isEnabled()) {
                    this.f23819P = this.f23796Ca;
                } else if (z3 && !z2) {
                    this.f23819P = this.f23800Ea;
                } else if (z2) {
                    this.f23819P = this.f23798Da;
                } else {
                    this.f23819P = this.f23794Ba;
                }
            }
            m19565c();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View view, int i, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & PackageHelper.INSTALL_FAILED_NO_MATCHING_ABIS) | 16;
            this.f23828b.addView(view, layoutParams2);
            this.f23828b.setLayoutParams(layoutParams);
            m19605P();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i, layoutParams);
    }

    /* renamed from: d */
    public void m19559d(boolean z) {
        m19575a(z, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(@NonNull ViewStructure viewStructure, int i) {
        EditText editText = this.f23836f;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.f23838g != null) {
            boolean z = this.f23797D;
            this.f23797D = false;
            CharSequence hint = editText.getHint();
            this.f23836f.setHint(this.f23838g);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
            } finally {
                this.f23836f.setHint(hint);
                this.f23797D = z;
            }
        } else {
            viewStructure.setAutofillId(getAutofillId());
            onProvideAutofillStructure(viewStructure, i);
            onProvideAutofillVirtualStructure(viewStructure, i);
            viewStructure.setChildCount(this.f23828b.getChildCount());
            for (int i2 = 0; i2 < this.f23828b.getChildCount(); i2++) {
                View childAt = this.f23828b.getChildAt(i2);
                ViewStructure newChild = viewStructure.newChild(i2);
                childAt.dispatchProvideAutofillStructure(newChild, i);
                if (childAt == this.f23836f) {
                    newChild.setHint(getHint());
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        this.f23816Ma = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f23816Ma = false;
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        m19571b(canvas);
        m19592a(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (!this.f23814La) {
            boolean z = true;
            this.f23814La = true;
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            CollapsingTextHelper collapsingTextHelper = this.f23806Ha;
            boolean a = collapsingTextHelper != null ? collapsingTextHelper.m20649a(drawableState) | false : false;
            if (this.f23836f != null) {
                if (!ViewCompat.m39666K(this) || !isEnabled()) {
                    z = false;
                }
                m19559d(z);
            }
            m19607N();
            m19598W();
            if (a) {
                invalidate();
            }
            this.f23814La = false;
        }
    }

    /* renamed from: e */
    public final void m19558e() {
        m19581a(this.f23843ia, this.f23849la, this.f23847ka, this.f23853na, this.f23851ma);
    }

    /* renamed from: f */
    public final void m19557f() {
        m19581a(this.f23824U, this.f23826W, this.f23825V, this.f23829ba, this.f23827aa);
    }

    /* renamed from: g */
    public final void m19556g() {
        int i = this.f23809J;
        if (i == 0) {
            this.f23799E = null;
            this.f23801F = null;
        } else if (i == 1) {
            this.f23799E = new MaterialShapeDrawable(this.f23803G);
            this.f23801F = new MaterialShapeDrawable();
        } else if (i == 2) {
            if (!this.f23793B || (this.f23799E instanceof CutoutDrawable)) {
                this.f23799E = new MaterialShapeDrawable(this.f23803G);
            } else {
                this.f23799E = new CutoutDrawable(this.f23803G);
            }
            this.f23801F = null;
        } else {
            throw new IllegalArgumentException(this.f23809J + " is illegal; only @BoxBackgroundMode constants are supported.");
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f23836f;
        if (editText != null) {
            return editText.getBaseline() + getPaddingTop() + m19554i();
        }
        return super.getBaseline();
    }

    @NonNull
    public MaterialShapeDrawable getBoxBackground() {
        int i = this.f23809J;
        if (i == 1 || i == 2) {
            return this.f23799E;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f23819P;
    }

    public int getBoxBackgroundMode() {
        return this.f23809J;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.f23799E.m20179c();
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.f23799E.m20174d();
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.f23799E.m20153s();
    }

    public float getBoxCornerRadiusTopStart() {
        return this.f23799E.m20154r();
    }

    public int getBoxStrokeColor() {
        return this.f23877za;
    }

    @Nullable
    public ColorStateList getBoxStrokeErrorColor() {
        return this.f23792Aa;
    }

    public int getBoxStrokeWidth() {
        return this.f23815M;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f23817N;
    }

    public int getCounterMaxLength() {
        return this.f23848l;
    }

    @Nullable
    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (!this.f23846k || !this.f23850m || (textView = this.f23852n) == null) {
            return null;
        }
        return textView.getContentDescription();
    }

    @Nullable
    public ColorStateList getCounterOverflowTextColor() {
        return this.f23868v;
    }

    @Nullable
    public ColorStateList getCounterTextColor() {
        return this.f23868v;
    }

    @Nullable
    public ColorStateList getDefaultHintTextColor() {
        return this.f23869va;
    }

    @Nullable
    public EditText getEditText() {
        return this.f23836f;
    }

    @Nullable
    public CharSequence getEndIconContentDescription() {
        return this.f23843ia.getContentDescription();
    }

    @Nullable
    public Drawable getEndIconDrawable() {
        return this.f23843ia.getDrawable();
    }

    public int getEndIconMode() {
        return this.f23839ga;
    }

    @NonNull
    public CheckableImageButton getEndIconView() {
        return this.f23843ia;
    }

    @Nullable
    public CharSequence getError() {
        if (this.f23844j.m19633m()) {
            return this.f23844j.m19640f();
        }
        return null;
    }

    @Nullable
    public CharSequence getErrorContentDescription() {
        return this.f23844j.m19642e();
    }

    @ColorInt
    public int getErrorCurrentTextColors() {
        return this.f23844j.m19639g();
    }

    @Nullable
    public Drawable getErrorIconDrawable() {
        return this.f23865ta.getDrawable();
    }

    @VisibleForTesting
    public final int getErrorTextCurrentColor() {
        return this.f23844j.m19639g();
    }

    @Nullable
    public CharSequence getHelperText() {
        if (this.f23844j.m19632n()) {
            return this.f23844j.m19637i();
        }
        return null;
    }

    @ColorInt
    public int getHelperTextCurrentTextColor() {
        return this.f23844j.m19636j();
    }

    @Nullable
    public CharSequence getHint() {
        if (this.f23793B) {
            return this.f23795C;
        }
        return null;
    }

    @VisibleForTesting
    public final float getHintCollapsedTextHeight() {
        return this.f23806Ha.m20615h();
    }

    @VisibleForTesting
    public final int getHintCurrentCollapsedTextColor() {
        return this.f23806Ha.m20611j();
    }

    @Nullable
    public ColorStateList getHintTextColor() {
        return this.f23871wa;
    }

    @AbstractC0070Px
    public int getMaxWidth() {
        return this.f23842i;
    }

    @AbstractC0070Px
    public int getMinWidth() {
        return this.f23840h;
    }

    @Nullable
    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f23843ia.getContentDescription();
    }

    @Nullable
    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f23843ia.getDrawable();
    }

    @Nullable
    public CharSequence getPlaceholderText() {
        if (this.f23860r) {
            return this.f23858q;
        }
        return null;
    }

    @StyleRes
    public int getPlaceholderTextAppearance() {
        return this.f23866u;
    }

    @Nullable
    public ColorStateList getPlaceholderTextColor() {
        return this.f23864t;
    }

    @Nullable
    public CharSequence getPrefixText() {
        return this.f23872x;
    }

    @Nullable
    public ColorStateList getPrefixTextColor() {
        return this.f23874y.getTextColors();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.f23874y;
    }

    @Nullable
    public CharSequence getStartIconContentDescription() {
        return this.f23824U.getContentDescription();
    }

    @Nullable
    public Drawable getStartIconDrawable() {
        return this.f23824U.getDrawable();
    }

    @Nullable
    public CharSequence getSuffixText() {
        return this.f23876z;
    }

    @Nullable
    public ColorStateList getSuffixTextColor() {
        return this.f23791A.getTextColors();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.f23791A;
    }

    @Nullable
    public Typeface getTypeface() {
        return this.f23823T;
    }

    /* renamed from: h */
    public final int m19555h() {
        return this.f23809J == 1 ? MaterialColors.m21053b(MaterialColors.m21055a(this, C3162R.attr.colorSurface, 0), this.f23819P) : this.f23819P;
    }

    /* renamed from: i */
    public final int m19554i() {
        float h;
        if (!this.f23793B) {
            return 0;
        }
        int i = this.f23809J;
        if (i == 0 || i == 1) {
            h = this.f23806Ha.m20615h();
        } else if (i != 2) {
            return 0;
        } else {
            h = this.f23806Ha.m20615h() / 2.0f;
        }
        return (int) h;
    }

    /* renamed from: j */
    public final boolean m19553j() {
        return this.f23809J == 2 && m19552k();
    }

    /* renamed from: k */
    public final boolean m19552k() {
        return this.f23813L > -1 && this.f23818O != 0;
    }

    /* renamed from: l */
    public final void m19551l() {
        if (m19550m()) {
            ((CutoutDrawable) this.f23799E).m19714F();
        }
    }

    /* renamed from: m */
    public final boolean m19550m() {
        return this.f23793B && !TextUtils.isEmpty(this.f23795C) && (this.f23799E instanceof CutoutDrawable);
    }

    /* renamed from: n */
    public final void m19549n() {
        Iterator<OnEditTextAttachedListener> it = this.f23837fa.iterator();
        while (it.hasNext()) {
            it.next().mo19536a(this);
        }
    }

    /* renamed from: o */
    public final boolean m19548o() {
        return this.f23839ga != 0;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.f23836f;
        if (editText != null) {
            Rect rect = this.f23820Q;
            DescendantOffsetUtils.m20590a(this, editText, rect);
            m19563c(rect);
            if (this.f23793B) {
                this.f23806Ha.m20617g(this.f23836f.getTextSize());
                int gravity = this.f23836f.getGravity();
                this.f23806Ha.m20646b((gravity & PackageHelper.INSTALL_FAILED_NO_MATCHING_ABIS) | 48);
                this.f23806Ha.m20623e(gravity);
                this.f23806Ha.m20657a(m19591a(rect));
                this.f23806Ha.m20642b(m19570b(rect));
                this.f23806Ha.m20673A();
                if (m19550m() && !this.f23804Ga) {
                    m19538y();
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        boolean O = m19606O();
        boolean M = m19608M();
        if (O || M) {
            this.f23836f.post(new Runnable() { // from class: com.google.android.material.textfield.TextInputLayout.3
                @Override // java.lang.Runnable
                public void run() {
                    TextInputLayout.this.f23836f.requestLayout();
                }
            });
        }
        m19604Q();
        m19602S();
        m19600U();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(@Nullable Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m39150a());
        setError(savedState.f23879c);
        if (savedState.f23880d) {
            this.f23843ia.post(new Runnable() { // from class: com.google.android.material.textfield.TextInputLayout.2
                @Override // java.lang.Runnable
                public void run() {
                    TextInputLayout.this.f23843ia.performClick();
                    TextInputLayout.this.f23843ia.jumpDrawablesToCurrentState();
                }
            });
        }
        setHint(savedState.f23881e);
        setHelperText(savedState.f23882f);
        setPlaceholderText(savedState.f23883g);
        requestLayout();
    }

    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (this.f23844j.m19644d()) {
            savedState.f23879c = getError();
        }
        savedState.f23880d = m19548o() && this.f23843ia.isChecked();
        savedState.f23881e = getHint();
        savedState.f23882f = getHelperText();
        savedState.f23883g = getPlaceholderText();
        return savedState;
    }

    /* renamed from: p */
    public final void m19547p() {
        TextView textView = this.f23862s;
        if (textView != null && this.f23860r) {
            textView.setText((CharSequence) null);
            this.f23862s.setVisibility(4);
        }
    }

    /* renamed from: q */
    public boolean m19546q() {
        return this.f23834e.getVisibility() == 0 && this.f23843ia.getVisibility() == 0;
    }

    /* renamed from: r */
    public final boolean m19545r() {
        return this.f23865ta.getVisibility() == 0;
    }

    /* renamed from: s */
    public boolean m19544s() {
        return this.f23844j.m19632n();
    }

    public void setBoxBackgroundColor(@ColorInt int i) {
        if (this.f23819P != i) {
            this.f23819P = i;
            this.f23794Ba = i;
            this.f23798Da = i;
            this.f23800Ea = i;
            m19565c();
        }
    }

    public void setBoxBackgroundColorResource(@ColorRes int i) {
        setBoxBackgroundColor(ContextCompat.m40149a(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        this.f23794Ba = colorStateList.getDefaultColor();
        this.f23819P = this.f23794Ba;
        this.f23796Ca = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f23798Da = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.f23800Ea = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        m19565c();
    }

    public void setBoxBackgroundMode(int i) {
        if (i != this.f23809J) {
            this.f23809J = i;
            if (this.f23836f != null) {
                m19539x();
            }
        }
    }

    public void setBoxStrokeColor(@ColorInt int i) {
        if (this.f23877za != i) {
            this.f23877za = i;
            m19598W();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f23873xa = colorStateList.getDefaultColor();
            this.f23802Fa = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f23875ya = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
            this.f23877za = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        } else if (this.f23877za != colorStateList.getDefaultColor()) {
            this.f23877za = colorStateList.getDefaultColor();
        }
        m19598W();
    }

    public void setBoxStrokeErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.f23792Aa != colorStateList) {
            this.f23792Aa = colorStateList;
            m19598W();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.f23815M = i;
        m19598W();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.f23817N = i;
        m19598W();
    }

    public void setBoxStrokeWidthFocusedResource(@DimenRes int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(@DimenRes int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.f23846k != z) {
            if (z) {
                this.f23852n = new AppCompatTextView(getContext());
                this.f23852n.setId(C3162R.C3166id.textinput_counter);
                Typeface typeface = this.f23823T;
                if (typeface != null) {
                    this.f23852n.setTypeface(typeface);
                }
                this.f23852n.setMaxLines(1);
                this.f23844j.m19664a(this.f23852n, 2);
                MarginLayoutParamsCompat.m39721b((ViewGroup.MarginLayoutParams) this.f23852n.getLayoutParams(), getResources().getDimensionPixelOffset(C3162R.dimen.mtrl_textinput_counter_margin_start));
                m19610K();
                m19611J();
            } else {
                this.f23844j.m19650b(this.f23852n, 2);
                this.f23852n = null;
            }
            this.f23846k = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.f23848l != i) {
            if (i > 0) {
                this.f23848l = i;
            } else {
                this.f23848l = -1;
            }
            if (this.f23846k) {
                m19611J();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.f23854o != i) {
            this.f23854o = i;
            m19610K();
        }
    }

    public void setCounterOverflowTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f23870w != colorStateList) {
            this.f23870w = colorStateList;
            m19610K();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.f23856p != i) {
            this.f23856p = i;
            m19610K();
        }
    }

    public void setCounterTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f23868v != colorStateList) {
            this.f23868v = colorStateList;
            m19610K();
        }
    }

    public void setDefaultHintTextColor(@Nullable ColorStateList colorStateList) {
        this.f23869va = colorStateList;
        this.f23871wa = colorStateList;
        if (this.f23836f != null) {
            m19559d(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        m19587a(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.f23843ia.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.f23843ia.setCheckable(z);
    }

    public void setEndIconContentDescription(@StringRes int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconDrawable(@DrawableRes int i) {
        setEndIconDrawable(i != 0 ? AppCompatResources.m42475c(getContext(), i) : null);
    }

    public void setEndIconMode(int i) {
        int i2 = this.f23839ga;
        this.f23839ga = i;
        m19595a(i2);
        setEndIconVisible(i != 0);
        if (getEndIconDelegate().mo19675a(this.f23809J)) {
            getEndIconDelegate().mo19626a();
            m19558e();
            return;
        }
        throw new IllegalStateException("The current box background mode " + this.f23809J + " is not supported by the end icon mode " + i);
    }

    public void setEndIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        m19583a(this.f23843ia, onClickListener, this.f23861ra);
    }

    public void setEndIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f23861ra = onLongClickListener;
        m19569b(this.f23843ia, onLongClickListener);
    }

    public void setEndIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.f23847ka != colorStateList) {
            this.f23847ka = colorStateList;
            this.f23849la = true;
            m19558e();
        }
    }

    public void setEndIconTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f23851ma != mode) {
            this.f23851ma = mode;
            this.f23853na = true;
            m19558e();
        }
    }

    public void setEndIconVisible(boolean z) {
        if (m19546q() != z) {
            this.f23843ia.setVisibility(z ? 0 : 8);
            m19600U();
            m19608M();
        }
    }

    public void setError(@Nullable CharSequence charSequence) {
        if (!this.f23844j.m19633m()) {
            if (!TextUtils.isEmpty(charSequence)) {
                setErrorEnabled(true);
            } else {
                return;
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            this.f23844j.m19649b(charSequence);
        } else {
            this.f23844j.m19635k();
        }
    }

    public void setErrorContentDescription(@Nullable CharSequence charSequence) {
        this.f23844j.m19657a(charSequence);
    }

    public void setErrorEnabled(boolean z) {
        this.f23844j.m19655a(z);
    }

    public void setErrorIconDrawable(@DrawableRes int i) {
        setErrorIconDrawable(i != 0 ? AppCompatResources.m42475c(getContext(), i) : null);
        m19620A();
    }

    public void setErrorIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        m19583a(this.f23865ta, onClickListener, this.f23863sa);
    }

    public void setErrorIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f23863sa = onLongClickListener;
        m19569b(this.f23865ta, onLongClickListener);
    }

    public void setErrorIconTintList(@Nullable ColorStateList colorStateList) {
        this.f23867ua = colorStateList;
        Drawable drawable = this.f23865ta.getDrawable();
        if (drawable != null) {
            drawable = DrawableCompat.m39953i(drawable).mutate();
            DrawableCompat.m39966a(drawable, colorStateList);
        }
        if (this.f23865ta.getDrawable() != drawable) {
            this.f23865ta.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(@Nullable PorterDuff.Mode mode) {
        Drawable drawable = this.f23865ta.getDrawable();
        if (drawable != null) {
            drawable = DrawableCompat.m39953i(drawable).mutate();
            DrawableCompat.m39963a(drawable, mode);
        }
        if (this.f23865ta.getDrawable() != drawable) {
            this.f23865ta.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(@StyleRes int i) {
        this.f23844j.m19643d(i);
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        this.f23844j.m19668a(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.f23808Ia != z) {
            this.f23808Ia = z;
            m19559d(false);
        }
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (!m19544s()) {
                setHelperTextEnabled(true);
            }
            this.f23844j.m19645c(charSequence);
        } else if (m19544s()) {
            setHelperTextEnabled(false);
        }
    }

    public void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        this.f23844j.m19651b(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.f23844j.m19648b(z);
    }

    public void setHelperTextTextAppearance(@StyleRes int i) {
        this.f23844j.m19641e(i);
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.f23793B) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.f23810Ja = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.f23793B) {
            this.f23793B = z;
            if (!this.f23793B) {
                this.f23797D = false;
                if (!TextUtils.isEmpty(this.f23795C) && TextUtils.isEmpty(this.f23836f.getHint())) {
                    this.f23836f.setHint(this.f23795C);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.f23836f.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f23795C)) {
                        setHint(hint);
                    }
                    this.f23836f.setHint((CharSequence) null);
                }
                this.f23797D = true;
            }
            if (this.f23836f != null) {
                m19605P();
            }
        }
    }

    public void setHintTextAppearance(@StyleRes int i) {
        this.f23806Ha.m20666a(i);
        this.f23871wa = this.f23806Ha.m20621f();
        if (this.f23836f != null) {
            m19559d(false);
            m19605P();
        }
    }

    public void setHintTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f23871wa != colorStateList) {
            if (this.f23869va == null) {
                this.f23806Ha.m20643b(colorStateList);
            }
            this.f23871wa = colorStateList;
            if (this.f23836f != null) {
                m19559d(false);
            }
        }
    }

    public void setMaxWidth(@AbstractC0070Px int i) {
        this.f23842i = i;
        EditText editText = this.f23836f;
        if (editText != null && i != -1) {
            editText.setMaxWidth(i);
        }
    }

    public void setMaxWidthResource(@DimenRes int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinWidth(@AbstractC0070Px int i) {
        this.f23840h = i;
        EditText editText = this.f23836f;
        if (editText != null && i != -1) {
            editText.setMinWidth(i);
        }
    }

    public void setMinWidthResource(@DimenRes int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@StringRes int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@DrawableRes int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? AppCompatResources.m42475c(getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        if (z && this.f23839ga != 1) {
            setEndIconMode(1);
        } else if (!z) {
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(@Nullable ColorStateList colorStateList) {
        this.f23847ka = colorStateList;
        this.f23849la = true;
        m19558e();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(@Nullable PorterDuff.Mode mode) {
        this.f23851ma = mode;
        this.f23853na = true;
        m19558e();
    }

    public void setPlaceholderText(@Nullable CharSequence charSequence) {
        if (!this.f23860r || !TextUtils.isEmpty(charSequence)) {
            if (!this.f23860r) {
                setPlaceholderTextEnabled(true);
            }
            this.f23858q = charSequence;
        } else {
            setPlaceholderTextEnabled(false);
        }
        m19603R();
    }

    public void setPlaceholderTextAppearance(@StyleRes int i) {
        this.f23866u = i;
        TextView textView = this.f23862s;
        if (textView != null) {
            TextViewCompat.m39178d(textView, i);
        }
    }

    public void setPlaceholderTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f23864t != colorStateList) {
            this.f23864t = colorStateList;
            TextView textView = this.f23862s;
            if (textView != null && colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
        }
    }

    public void setPrefixText(@Nullable CharSequence charSequence) {
        this.f23872x = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f23874y.setText(charSequence);
        m19601T();
    }

    public void setPrefixTextAppearance(@StyleRes int i) {
        TextViewCompat.m39178d(this.f23874y, i);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.f23874y.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z) {
        this.f23824U.setCheckable(z);
    }

    public void setStartIconContentDescription(@StringRes int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(@DrawableRes int i) {
        setStartIconDrawable(i != 0 ? AppCompatResources.m42475c(getContext(), i) : null);
    }

    public void setStartIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        m19583a(this.f23824U, onClickListener, this.f23835ea);
    }

    public void setStartIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f23835ea = onLongClickListener;
        m19569b(this.f23824U, onLongClickListener);
    }

    public void setStartIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.f23825V != colorStateList) {
            this.f23825V = colorStateList;
            this.f23826W = true;
            m19557f();
        }
    }

    public void setStartIconTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f23827aa != mode) {
            this.f23827aa = mode;
            this.f23829ba = true;
            m19557f();
        }
    }

    public void setStartIconVisible(boolean z) {
        if (m19540w() != z) {
            this.f23824U.setVisibility(z ? 0 : 8);
            m19602S();
            m19608M();
        }
    }

    public void setSuffixText(@Nullable CharSequence charSequence) {
        this.f23876z = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f23791A.setText(charSequence);
        m19599V();
    }

    public void setSuffixTextAppearance(@StyleRes int i) {
        TextViewCompat.m39178d(this.f23791A, i);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.f23791A.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(@Nullable AccessibilityDelegate accessibilityDelegate) {
        EditText editText = this.f23836f;
        if (editText != null) {
            ViewCompat.m39642a(editText, accessibilityDelegate);
        }
    }

    public void setTypeface(@Nullable Typeface typeface) {
        if (typeface != this.f23823T) {
            this.f23823T = typeface;
            this.f23806Ha.m20622e(typeface);
            this.f23844j.m19667a(typeface);
            TextView textView = this.f23852n;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    @VisibleForTesting
    /* renamed from: t */
    public final boolean m19543t() {
        return this.f23804Ga;
    }

    /* renamed from: u */
    public boolean m19542u() {
        return this.f23797D;
    }

    /* renamed from: v */
    public final boolean m19541v() {
        return this.f23809J == 1 && (Build.VERSION.SDK_INT < 16 || this.f23836f.getMinLines() <= 1);
    }

    /* renamed from: w */
    public boolean m19540w() {
        return this.f23824U.getVisibility() == 0;
    }

    /* renamed from: x */
    public final void m19539x() {
        m19556g();
        m19617D();
        m19598W();
        m19612I();
        m19574b();
        if (this.f23809J != 0) {
            m19605P();
        }
    }

    /* renamed from: y */
    public final void m19538y() {
        if (m19550m()) {
            RectF rectF = this.f23822S;
            this.f23806Ha.m20655a(rectF, this.f23836f.getWidth(), this.f23836f.getGravity());
            m19588a(rectF);
            this.f23807I = this.f23813L;
            rectF.top = 0.0f;
            rectF.bottom = this.f23807I;
            rectF.offset(-getPaddingLeft(), 0.0f);
            ((CutoutDrawable) this.f23799E).m19711a(rectF);
        }
    }

    /* renamed from: z */
    public void m19537z() {
        m19584a(this.f23843ia, this.f23847ka);
    }

    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.textInputStyle);
    }

    /* renamed from: b */
    public final void m19574b() {
        if (this.f23836f != null && this.f23809J == 1) {
            if (MaterialResources.m20252b(getContext())) {
                EditText editText = this.f23836f;
                ViewCompat.m39623b(editText, ViewCompat.m39585x(editText), getResources().getDimensionPixelSize(C3162R.dimen.material_filled_edittext_font_2_0_padding_top), ViewCompat.m39586w(this.f23836f), getResources().getDimensionPixelSize(C3162R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (MaterialResources.m20257a(getContext())) {
                EditText editText2 = this.f23836f;
                ViewCompat.m39623b(editText2, ViewCompat.m39585x(editText2), getResources().getDimensionPixelSize(C3162R.dimen.material_filled_edittext_font_1_3_padding_top), ViewCompat.m39586w(this.f23836f), getResources().getDimensionPixelSize(C3162R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
    }

    /* renamed from: c */
    public final void m19564c(int i) {
        if (i != 0 || this.f23804Ga) {
            m19547p();
        } else {
            m19613H();
        }
    }

    /* renamed from: d */
    public final void m19560d() {
        if (this.f23801F != null) {
            if (m19552k()) {
                this.f23801F.m20200a(ColorStateList.valueOf(this.f23818O));
            }
            invalidate();
        }
    }

    public void setEndIconContentDescription(@Nullable CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f23843ia.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(@Nullable Drawable drawable) {
        this.f23843ia.setImageDrawable(drawable);
        m19537z();
    }

    public void setStartIconContentDescription(@Nullable CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.f23824U.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(@Nullable Drawable drawable) {
        this.f23824U.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            m19619B();
            return;
        }
        setStartIconVisible(false);
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        setStartIconContentDescription((CharSequence) null);
    }

    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f23790a), attributeSet, i);
        int i2;
        this.f23840h = -1;
        this.f23842i = -1;
        this.f23844j = new IndicatorViewController(this);
        this.f23820Q = new Rect();
        this.f23821R = new Rect();
        this.f23822S = new RectF();
        this.f23837fa = new LinkedHashSet<>();
        this.f23839ga = 0;
        this.f23841ha = new SparseArray<>();
        this.f23845ja = new LinkedHashSet<>();
        this.f23806Ha = new CollapsingTextHelper(this);
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        this.f23828b = new FrameLayout(context2);
        this.f23828b.setAddStatesFromChildren(true);
        addView(this.f23828b);
        this.f23830c = new LinearLayout(context2);
        this.f23830c.setOrientation(0);
        this.f23830c.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        this.f23828b.addView(this.f23830c);
        this.f23832d = new LinearLayout(context2);
        this.f23832d.setOrientation(0);
        this.f23832d.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        this.f23828b.addView(this.f23832d);
        this.f23834e = new FrameLayout(context2);
        this.f23834e.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        this.f23806Ha.m20644b(AnimationUtils.f22132a);
        this.f23806Ha.m20661a(AnimationUtils.f22132a);
        this.f23806Ha.m20646b(8388659);
        TintTypedArray d = ThemeEnforcement.m20496d(context2, attributeSet, C3162R.styleable.TextInputLayout, i, f23790a, C3162R.styleable.TextInputLayout_counterTextAppearance, C3162R.styleable.TextInputLayout_counterOverflowTextAppearance, C3162R.styleable.TextInputLayout_errorTextAppearance, C3162R.styleable.TextInputLayout_helperTextTextAppearance, C3162R.styleable.TextInputLayout_hintTextAppearance);
        this.f23793B = d.m41682a(C3162R.styleable.TextInputLayout_hintEnabled, true);
        setHint(d.m41670e(C3162R.styleable.TextInputLayout_android_hint));
        this.f23810Ja = d.m41682a(C3162R.styleable.TextInputLayout_hintAnimationEnabled, true);
        this.f23808Ia = d.m41682a(C3162R.styleable.TextInputLayout_expandedHintEnabled, true);
        if (d.m41666g(C3162R.styleable.TextInputLayout_android_minWidth)) {
            setMinWidth(d.m41673c(C3162R.styleable.TextInputLayout_android_minWidth, -1));
        }
        if (d.m41666g(C3162R.styleable.TextInputLayout_android_maxWidth)) {
            setMaxWidth(d.m41673c(C3162R.styleable.TextInputLayout_android_maxWidth, -1));
        }
        this.f23803G = ShapeAppearanceModel.m20131a(context2, attributeSet, i, f23790a).m20111a();
        this.f23805H = context2.getResources().getDimensionPixelOffset(C3162R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f23811K = d.m41675b(C3162R.styleable.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.f23815M = d.m41673c(C3162R.styleable.TextInputLayout_boxStrokeWidth, context2.getResources().getDimensionPixelSize(C3162R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f23817N = d.m41673c(C3162R.styleable.TextInputLayout_boxStrokeWidthFocused, context2.getResources().getDimensionPixelSize(C3162R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f23813L = this.f23815M;
        float a = d.m41685a(C3162R.styleable.TextInputLayout_boxCornerRadiusTopStart, -1.0f);
        float a2 = d.m41685a(C3162R.styleable.TextInputLayout_boxCornerRadiusTopEnd, -1.0f);
        float a3 = d.m41685a(C3162R.styleable.TextInputLayout_boxCornerRadiusBottomEnd, -1.0f);
        float a4 = d.m41685a(C3162R.styleable.TextInputLayout_boxCornerRadiusBottomStart, -1.0f);
        ShapeAppearanceModel.Builder n = this.f23803G.m20112n();
        if (a >= 0.0f) {
            n.m20092d(a);
        }
        if (a2 >= 0.0f) {
            n.m20087e(a2);
        }
        if (a3 >= 0.0f) {
            n.m20097c(a3);
        }
        if (a4 >= 0.0f) {
            n.m20103b(a4);
        }
        this.f23803G = n.m20111a();
        ColorStateList a5 = MaterialResources.m20254a(context2, d, C3162R.styleable.TextInputLayout_boxBackgroundColor);
        if (a5 != null) {
            this.f23794Ba = a5.getDefaultColor();
            this.f23819P = this.f23794Ba;
            if (a5.isStateful()) {
                this.f23796Ca = a5.getColorForState(new int[]{-16842910}, -1);
                this.f23798Da = a5.getColorForState(new int[]{16842908, 16842910}, -1);
                this.f23800Ea = a5.getColorForState(new int[]{16843623, 16842910}, -1);
            } else {
                this.f23798Da = this.f23794Ba;
                ColorStateList b = AppCompatResources.m42476b(context2, C3162R.C3164color.mtrl_filled_background_color);
                this.f23796Ca = b.getColorForState(new int[]{-16842910}, -1);
                this.f23800Ea = b.getColorForState(new int[]{16843623}, -1);
            }
        } else {
            this.f23819P = 0;
            this.f23794Ba = 0;
            this.f23796Ca = 0;
            this.f23798Da = 0;
            this.f23800Ea = 0;
        }
        if (d.m41666g(C3162R.styleable.TextInputLayout_android_textColorHint)) {
            ColorStateList a6 = d.m41686a(C3162R.styleable.TextInputLayout_android_textColorHint);
            this.f23871wa = a6;
            this.f23869va = a6;
        }
        ColorStateList a7 = MaterialResources.m20254a(context2, d, C3162R.styleable.TextInputLayout_boxStrokeColor);
        this.f23877za = d.m41684a(C3162R.styleable.TextInputLayout_boxStrokeColor, 0);
        this.f23873xa = ContextCompat.m40149a(context2, C3162R.C3164color.mtrl_textinput_default_box_stroke_color);
        this.f23802Fa = ContextCompat.m40149a(context2, C3162R.C3164color.mtrl_textinput_disabled_color);
        this.f23875ya = ContextCompat.m40149a(context2, C3162R.C3164color.mtrl_textinput_hovered_box_stroke_color);
        if (a7 != null) {
            setBoxStrokeColorStateList(a7);
        }
        if (d.m41666g(C3162R.styleable.TextInputLayout_boxStrokeErrorColor)) {
            setBoxStrokeErrorColor(MaterialResources.m20254a(context2, d, C3162R.styleable.TextInputLayout_boxStrokeErrorColor));
        }
        if (d.m41665g(C3162R.styleable.TextInputLayout_hintTextAppearance, -1) != -1) {
            setHintTextAppearance(d.m41665g(C3162R.styleable.TextInputLayout_hintTextAppearance, 0));
        }
        int g = d.m41665g(C3162R.styleable.TextInputLayout_errorTextAppearance, 0);
        CharSequence e = d.m41670e(C3162R.styleable.TextInputLayout_errorContentDescription);
        boolean a8 = d.m41682a(C3162R.styleable.TextInputLayout_errorEnabled, false);
        this.f23865ta = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(C3162R.C3168layout.design_text_input_end_icon, (ViewGroup) this.f23832d, false);
        this.f23865ta.setId(C3162R.C3166id.text_input_error_icon);
        this.f23865ta.setVisibility(8);
        if (MaterialResources.m20257a(context2)) {
            MarginLayoutParamsCompat.m39721b((ViewGroup.MarginLayoutParams) this.f23865ta.getLayoutParams(), 0);
        }
        if (d.m41666g(C3162R.styleable.TextInputLayout_errorIconDrawable)) {
            setErrorIconDrawable(d.m41677b(C3162R.styleable.TextInputLayout_errorIconDrawable));
        }
        if (d.m41666g(C3162R.styleable.TextInputLayout_errorIconTint)) {
            setErrorIconTintList(MaterialResources.m20254a(context2, d, C3162R.styleable.TextInputLayout_errorIconTint));
        }
        if (d.m41666g(C3162R.styleable.TextInputLayout_errorIconTintMode)) {
            setErrorIconTintMode(ViewUtils.m20482a(d.m41671d(C3162R.styleable.TextInputLayout_errorIconTintMode, -1), (PorterDuff.Mode) null));
        }
        this.f23865ta.setContentDescription(getResources().getText(C3162R.string.error_icon_content_description));
        ViewCompat.m39602h(this.f23865ta, 2);
        this.f23865ta.setClickable(false);
        this.f23865ta.setPressable(false);
        this.f23865ta.setFocusable(false);
        int g2 = d.m41665g(C3162R.styleable.TextInputLayout_helperTextTextAppearance, 0);
        boolean a9 = d.m41682a(C3162R.styleable.TextInputLayout_helperTextEnabled, false);
        CharSequence e2 = d.m41670e(C3162R.styleable.TextInputLayout_helperText);
        int g3 = d.m41665g(C3162R.styleable.TextInputLayout_placeholderTextAppearance, 0);
        CharSequence e3 = d.m41670e(C3162R.styleable.TextInputLayout_placeholderText);
        int g4 = d.m41665g(C3162R.styleable.TextInputLayout_prefixTextAppearance, 0);
        CharSequence e4 = d.m41670e(C3162R.styleable.TextInputLayout_prefixText);
        int g5 = d.m41665g(C3162R.styleable.TextInputLayout_suffixTextAppearance, 0);
        CharSequence e5 = d.m41670e(C3162R.styleable.TextInputLayout_suffixText);
        boolean a10 = d.m41682a(C3162R.styleable.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(d.m41671d(C3162R.styleable.TextInputLayout_counterMaxLength, -1));
        this.f23856p = d.m41665g(C3162R.styleable.TextInputLayout_counterTextAppearance, 0);
        this.f23854o = d.m41665g(C3162R.styleable.TextInputLayout_counterOverflowTextAppearance, 0);
        this.f23824U = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(C3162R.C3168layout.design_text_input_start_icon, (ViewGroup) this.f23830c, false);
        this.f23824U.setVisibility(8);
        if (MaterialResources.m20257a(context2)) {
            MarginLayoutParamsCompat.m39723a((ViewGroup.MarginLayoutParams) this.f23824U.getLayoutParams(), 0);
        }
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        if (d.m41666g(C3162R.styleable.TextInputLayout_startIconDrawable)) {
            setStartIconDrawable(d.m41677b(C3162R.styleable.TextInputLayout_startIconDrawable));
            if (d.m41666g(C3162R.styleable.TextInputLayout_startIconContentDescription)) {
                setStartIconContentDescription(d.m41670e(C3162R.styleable.TextInputLayout_startIconContentDescription));
            }
            setStartIconCheckable(d.m41682a(C3162R.styleable.TextInputLayout_startIconCheckable, true));
        }
        if (d.m41666g(C3162R.styleable.TextInputLayout_startIconTint)) {
            setStartIconTintList(MaterialResources.m20254a(context2, d, C3162R.styleable.TextInputLayout_startIconTint));
        }
        if (d.m41666g(C3162R.styleable.TextInputLayout_startIconTintMode)) {
            setStartIconTintMode(ViewUtils.m20482a(d.m41671d(C3162R.styleable.TextInputLayout_startIconTintMode, -1), (PorterDuff.Mode) null));
        }
        setBoxBackgroundMode(d.m41671d(C3162R.styleable.TextInputLayout_boxBackgroundMode, 0));
        this.f23843ia = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(C3162R.C3168layout.design_text_input_end_icon, (ViewGroup) this.f23834e, false);
        this.f23834e.addView(this.f23843ia);
        this.f23843ia.setVisibility(8);
        if (MaterialResources.m20257a(context2)) {
            i2 = 0;
            MarginLayoutParamsCompat.m39721b((ViewGroup.MarginLayoutParams) this.f23843ia.getLayoutParams(), 0);
        } else {
            i2 = 0;
        }
        this.f23841ha.append(-1, new CustomEndIconDelegate(this));
        this.f23841ha.append(i2, new NoEndIconDelegate(this));
        this.f23841ha.append(1, new PasswordToggleEndIconDelegate(this));
        this.f23841ha.append(2, new ClearTextEndIconDelegate(this));
        this.f23841ha.append(3, new DropdownMenuEndIconDelegate(this));
        if (d.m41666g(C3162R.styleable.TextInputLayout_endIconMode)) {
            setEndIconMode(d.m41671d(C3162R.styleable.TextInputLayout_endIconMode, 0));
            if (d.m41666g(C3162R.styleable.TextInputLayout_endIconDrawable)) {
                setEndIconDrawable(d.m41677b(C3162R.styleable.TextInputLayout_endIconDrawable));
            }
            if (d.m41666g(C3162R.styleable.TextInputLayout_endIconContentDescription)) {
                setEndIconContentDescription(d.m41670e(C3162R.styleable.TextInputLayout_endIconContentDescription));
            }
            setEndIconCheckable(d.m41682a(C3162R.styleable.TextInputLayout_endIconCheckable, true));
        } else if (d.m41666g(C3162R.styleable.TextInputLayout_passwordToggleEnabled)) {
            setEndIconMode(d.m41682a(C3162R.styleable.TextInputLayout_passwordToggleEnabled, false) ? 1 : 0);
            setEndIconDrawable(d.m41677b(C3162R.styleable.TextInputLayout_passwordToggleDrawable));
            setEndIconContentDescription(d.m41670e(C3162R.styleable.TextInputLayout_passwordToggleContentDescription));
            if (d.m41666g(C3162R.styleable.TextInputLayout_passwordToggleTint)) {
                setEndIconTintList(MaterialResources.m20254a(context2, d, C3162R.styleable.TextInputLayout_passwordToggleTint));
            }
            if (d.m41666g(C3162R.styleable.TextInputLayout_passwordToggleTintMode)) {
                setEndIconTintMode(ViewUtils.m20482a(d.m41671d(C3162R.styleable.TextInputLayout_passwordToggleTintMode, -1), (PorterDuff.Mode) null));
            }
        }
        if (!d.m41666g(C3162R.styleable.TextInputLayout_passwordToggleEnabled)) {
            if (d.m41666g(C3162R.styleable.TextInputLayout_endIconTint)) {
                setEndIconTintList(MaterialResources.m20254a(context2, d, C3162R.styleable.TextInputLayout_endIconTint));
            }
            if (d.m41666g(C3162R.styleable.TextInputLayout_endIconTintMode)) {
                setEndIconTintMode(ViewUtils.m20482a(d.m41671d(C3162R.styleable.TextInputLayout_endIconTintMode, -1), (PorterDuff.Mode) null));
            }
        }
        this.f23874y = new AppCompatTextView(context2);
        this.f23874y.setId(C3162R.C3166id.textinput_prefix_text);
        this.f23874y.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        ViewCompat.m39604g(this.f23874y, 1);
        this.f23830c.addView(this.f23824U);
        this.f23830c.addView(this.f23874y);
        this.f23791A = new AppCompatTextView(context2);
        this.f23791A.setId(C3162R.C3166id.textinput_suffix_text);
        this.f23791A.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        ViewCompat.m39604g(this.f23791A, 1);
        this.f23832d.addView(this.f23791A);
        this.f23832d.addView(this.f23865ta);
        this.f23832d.addView(this.f23834e);
        setHelperTextEnabled(a9);
        setHelperText(e2);
        setHelperTextTextAppearance(g2);
        setErrorEnabled(a8);
        setErrorTextAppearance(g);
        setErrorContentDescription(e);
        setCounterTextAppearance(this.f23856p);
        setCounterOverflowTextAppearance(this.f23854o);
        setPlaceholderText(e3);
        setPlaceholderTextAppearance(g3);
        setPrefixText(e4);
        setPrefixTextAppearance(g4);
        setSuffixText(e5);
        setSuffixTextAppearance(g5);
        if (d.m41666g(C3162R.styleable.TextInputLayout_errorTextColor)) {
            setErrorTextColor(d.m41686a(C3162R.styleable.TextInputLayout_errorTextColor));
        }
        if (d.m41666g(C3162R.styleable.TextInputLayout_helperTextTextColor)) {
            setHelperTextColor(d.m41686a(C3162R.styleable.TextInputLayout_helperTextTextColor));
        }
        if (d.m41666g(C3162R.styleable.TextInputLayout_hintTextColor)) {
            setHintTextColor(d.m41686a(C3162R.styleable.TextInputLayout_hintTextColor));
        }
        if (d.m41666g(C3162R.styleable.TextInputLayout_counterTextColor)) {
            setCounterTextColor(d.m41686a(C3162R.styleable.TextInputLayout_counterTextColor));
        }
        if (d.m41666g(C3162R.styleable.TextInputLayout_counterOverflowTextColor)) {
            setCounterOverflowTextColor(d.m41686a(C3162R.styleable.TextInputLayout_counterOverflowTextColor));
        }
        if (d.m41666g(C3162R.styleable.TextInputLayout_placeholderTextColor)) {
            setPlaceholderTextColor(d.m41686a(C3162R.styleable.TextInputLayout_placeholderTextColor));
        }
        if (d.m41666g(C3162R.styleable.TextInputLayout_prefixTextColor)) {
            setPrefixTextColor(d.m41686a(C3162R.styleable.TextInputLayout_prefixTextColor));
        }
        if (d.m41666g(C3162R.styleable.TextInputLayout_suffixTextColor)) {
            setSuffixTextColor(d.m41686a(C3162R.styleable.TextInputLayout_suffixTextColor));
        }
        setCounterEnabled(a10);
        setEnabled(d.m41682a(C3162R.styleable.TextInputLayout_android_enabled, true));
        d.m41678b();
        ViewCompat.m39602h(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            ViewCompat.m39600i(this, 1);
        }
    }

    /* renamed from: a */
    public final void m19575a(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean isEnabled = isEnabled();
        EditText editText = this.f23836f;
        boolean z3 = editText != null && !TextUtils.isEmpty(editText.getText());
        EditText editText2 = this.f23836f;
        boolean z4 = editText2 != null && editText2.hasFocus();
        boolean d = this.f23844j.m19644d();
        ColorStateList colorStateList2 = this.f23869va;
        if (colorStateList2 != null) {
            this.f23806Ha.m20643b(colorStateList2);
            this.f23806Ha.m20633c(this.f23869va);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.f23869va;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f23802Fa) : this.f23802Fa;
            this.f23806Ha.m20643b(ColorStateList.valueOf(colorForState));
            this.f23806Ha.m20633c(ColorStateList.valueOf(colorForState));
        } else if (d) {
            this.f23806Ha.m20643b(this.f23844j.m19638h());
        } else if (this.f23850m && (textView = this.f23852n) != null) {
            this.f23806Ha.m20643b(textView.getTextColors());
        } else if (z4 && (colorStateList = this.f23871wa) != null) {
            this.f23806Ha.m20643b(colorStateList);
        }
        if (z3 || !this.f23808Ia || (isEnabled() && z4)) {
            if (z2 || this.f23804Ga) {
                m19576a(z);
            }
        } else if (z2 || !this.f23804Ga) {
            m19567b(z);
        }
    }

    public void setErrorIconDrawable(@Nullable Drawable drawable) {
        this.f23865ta.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.f23844j.m19633m());
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@Nullable CharSequence charSequence) {
        this.f23843ia.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@Nullable Drawable drawable) {
        this.f23843ia.setImageDrawable(drawable);
    }

    public void setHint(@StringRes int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    /* renamed from: c */
    public final void m19565c() {
        MaterialShapeDrawable materialShapeDrawable = this.f23799E;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(this.f23803G);
            if (m19553j()) {
                this.f23799E.m20207a(this.f23813L, this.f23818O);
            }
            this.f23819P = m19555h();
            this.f23799E.m20200a(ColorStateList.valueOf(this.f23819P));
            if (this.f23839ga == 3) {
                this.f23836f.getBackground().invalidateSelf();
            }
            m19560d();
            invalidate();
        }
    }

    /* renamed from: c */
    public final void m19561c(boolean z) {
        if (!z || getEndIconDrawable() == null) {
            m19558e();
            return;
        }
        Drawable mutate = DrawableCompat.m39953i(getEndIconDrawable()).mutate();
        DrawableCompat.m39960b(mutate, this.f23844j.m19639g());
        this.f23843ia.setImageDrawable(mutate);
    }

    /* renamed from: b */
    public void m19573b(int i) {
        boolean z = this.f23850m;
        int i2 = this.f23848l;
        if (i2 == -1) {
            this.f23852n.setText(String.valueOf(i));
            this.f23852n.setContentDescription(null);
            this.f23850m = false;
        } else {
            this.f23850m = i > i2;
            m19593a(getContext(), this.f23852n, i, this.f23848l, this.f23850m);
            if (z != this.f23850m) {
                m19610K();
            }
            this.f23852n.setText(BidiFormatter.m39840a().m39836a(getContext().getString(C3162R.string.character_counter_pattern, Integer.valueOf(i), Integer.valueOf(this.f23848l))));
        }
        if (this.f23836f != null && z != this.f23850m) {
            m19559d(false);
            m19598W();
            m19607N();
        }
    }

    /* renamed from: c */
    public final void m19563c(@NonNull Rect rect) {
        MaterialShapeDrawable materialShapeDrawable = this.f23801F;
        if (materialShapeDrawable != null) {
            int i = rect.bottom;
            materialShapeDrawable.setBounds(rect.left, i - this.f23817N, rect.right, i);
        }
    }

    /* renamed from: a */
    public static void m19593a(@NonNull Context context, @NonNull TextView textView, int i, int i2, boolean z) {
        textView.setContentDescription(context.getString(z ? C3162R.string.character_counter_overflowed_content_description : C3162R.string.character_counter_content_description, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    /* renamed from: a */
    public final void m19597a() {
        TextView textView = this.f23862s;
        if (textView != null) {
            this.f23828b.addView(textView);
            this.f23862s.setVisibility(0);
        }
    }

    /* renamed from: a */
    public static void m19587a(@NonNull ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                m19587a((ViewGroup) childAt, z);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
        if (r3.getTextColors().getDefaultColor() == (-65281)) goto L9;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m19586a(@androidx.annotation.NonNull android.widget.TextView r3, @androidx.annotation.StyleRes int r4) {
        /*
            r2 = this;
            r0 = 1
            androidx.core.widget.TextViewCompat.m39178d(r3, r4)     // Catch: java.lang.Exception -> L1a
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L1a
            r1 = 23
            if (r4 < r1) goto L18
            android.content.res.ColorStateList r4 = r3.getTextColors()     // Catch: java.lang.Exception -> L1a
            int r4 = r4.getDefaultColor()     // Catch: java.lang.Exception -> L1a
            r1 = -65281(0xffffffffffff00ff, float:NaN)
            if (r4 != r1) goto L18
            goto L1a
        L18:
            r4 = 0
            r0 = 0
        L1a:
            if (r0 == 0) goto L2e
            int r4 = com.google.android.material.C3162R.C3169style.TextAppearance_AppCompat_Caption
            androidx.core.widget.TextViewCompat.m39178d(r3, r4)
            android.content.Context r4 = r2.getContext()
            int r0 = com.google.android.material.C3162R.C3164color.design_error
            int r4 = androidx.core.content.ContextCompat.m40149a(r4, r0)
            r3.setTextColor(r4)
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.m19586a(android.widget.TextView, int):void");
    }

    /* renamed from: b */
    public final int m19572b(int i, boolean z) {
        int compoundPaddingRight = i - this.f23836f.getCompoundPaddingRight();
        return (this.f23872x == null || !z) ? compoundPaddingRight : compoundPaddingRight + (this.f23874y.getMeasuredWidth() - this.f23874y.getPaddingRight());
    }

    @NonNull
    /* renamed from: a */
    public final Rect m19591a(@NonNull Rect rect) {
        if (this.f23836f != null) {
            Rect rect2 = this.f23821R;
            boolean z = ViewCompat.m39591r(this) == 1;
            rect2.bottom = rect.bottom;
            int i = this.f23809J;
            if (i == 1) {
                rect2.left = m19594a(rect.left, z);
                rect2.top = rect.top + this.f23811K;
                rect2.right = m19572b(rect.right, z);
                return rect2;
            } else if (i != 2) {
                rect2.left = m19594a(rect.left, z);
                rect2.top = getPaddingTop();
                rect2.right = m19572b(rect.right, z);
                return rect2;
            } else {
                rect2.left = rect.left + this.f23836f.getPaddingLeft();
                rect2.top = rect.top - m19554i();
                rect2.right = rect.right - this.f23836f.getPaddingRight();
                return rect2;
            }
        } else {
            throw new IllegalStateException();
        }
    }

    @NonNull
    /* renamed from: b */
    public final Rect m19570b(@NonNull Rect rect) {
        if (this.f23836f != null) {
            Rect rect2 = this.f23821R;
            float n = this.f23806Ha.m20604n();
            rect2.left = rect.left + this.f23836f.getCompoundPaddingLeft();
            rect2.top = m19590a(rect, n);
            rect2.right = rect.right - this.f23836f.getCompoundPaddingRight();
            rect2.bottom = m19589a(rect, rect2, n);
            return rect2;
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    public static void m19569b(@NonNull CheckableImageButton checkableImageButton, @Nullable View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        m19582a(checkableImageButton, onLongClickListener);
    }

    /* renamed from: b */
    public final void m19571b(@NonNull Canvas canvas) {
        if (this.f23793B) {
            this.f23806Ha.m20659a(canvas);
        }
    }

    /* renamed from: b */
    public final void m19566b(boolean z, boolean z2) {
        int defaultColor = this.f23792Aa.getDefaultColor();
        int colorForState = this.f23792Aa.getColorForState(new int[]{16843623, 16842910}, defaultColor);
        int colorForState2 = this.f23792Aa.getColorForState(new int[]{16843518, 16842910}, defaultColor);
        if (z) {
            this.f23818O = colorForState2;
        } else if (z2) {
            this.f23818O = colorForState;
        } else {
            this.f23818O = defaultColor;
        }
    }

    /* renamed from: a */
    public final int m19594a(int i, boolean z) {
        int compoundPaddingLeft = i + this.f23836f.getCompoundPaddingLeft();
        return (this.f23872x == null || z) ? compoundPaddingLeft : (compoundPaddingLeft - this.f23874y.getMeasuredWidth()) + this.f23874y.getPaddingLeft();
    }

    /* renamed from: a */
    public final int m19590a(@NonNull Rect rect, float f) {
        if (m19541v()) {
            return (int) (rect.centerY() - (f / 2.0f));
        }
        return rect.top + this.f23836f.getCompoundPaddingTop();
    }

    /* renamed from: a */
    public final int m19589a(@NonNull Rect rect, @NonNull Rect rect2, float f) {
        if (m19541v()) {
            return (int) (rect2.top + f);
        }
        return rect.bottom - this.f23836f.getCompoundPaddingBottom();
    }

    /* renamed from: b */
    public final void m19567b(boolean z) {
        ValueAnimator valueAnimator = this.f23812Ka;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f23812Ka.cancel();
        }
        if (!z || !this.f23810Ja) {
            this.f23806Ha.m20614h(0.0f);
        } else {
            m19596a(0.0f);
        }
        if (m19550m() && ((CutoutDrawable) this.f23799E).m19715E()) {
            m19551l();
        }
        this.f23804Ga = true;
        m19547p();
        m19601T();
        m19599V();
    }

    /* renamed from: a */
    public void m19579a(@NonNull OnEndIconChangedListener onEndIconChangedListener) {
        this.f23845ja.add(onEndIconChangedListener);
    }

    /* renamed from: a */
    public void m19580a(@NonNull OnEditTextAttachedListener onEditTextAttachedListener) {
        this.f23837fa.add(onEditTextAttachedListener);
        if (this.f23836f != null) {
            onEditTextAttachedListener.mo19536a(this);
        }
    }

    /* renamed from: a */
    public final void m19595a(int i) {
        Iterator<OnEndIconChangedListener> it = this.f23845ja.iterator();
        while (it.hasNext()) {
            it.next().mo19535a(this, i);
        }
    }

    /* renamed from: a */
    public final void m19581a(@NonNull CheckableImageButton checkableImageButton, boolean z, ColorStateList colorStateList, boolean z2, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = DrawableCompat.m39953i(drawable).mutate();
            if (z) {
                DrawableCompat.m39966a(drawable, colorStateList);
            }
            if (z2) {
                DrawableCompat.m39963a(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* renamed from: a */
    public static void m19583a(@NonNull CheckableImageButton checkableImageButton, @Nullable View.OnClickListener onClickListener, @Nullable View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        m19582a(checkableImageButton, onLongClickListener);
    }

    /* renamed from: a */
    public static void m19582a(@NonNull CheckableImageButton checkableImageButton, @Nullable View.OnLongClickListener onLongClickListener) {
        boolean F = ViewCompat.m39671F(checkableImageButton);
        boolean z = false;
        int i = 1;
        boolean z2 = onLongClickListener != null;
        if (F || z2) {
            z = true;
        }
        checkableImageButton.setFocusable(z);
        checkableImageButton.setClickable(F);
        checkableImageButton.setPressable(F);
        checkableImageButton.setLongClickable(z2);
        if (!z) {
            i = 2;
        }
        ViewCompat.m39602h(checkableImageButton, i);
    }

    /* renamed from: a */
    public final void m19592a(Canvas canvas) {
        MaterialShapeDrawable materialShapeDrawable = this.f23801F;
        if (materialShapeDrawable != null) {
            Rect bounds = materialShapeDrawable.getBounds();
            bounds.top = bounds.bottom - this.f23813L;
            this.f23801F.draw(canvas);
        }
    }

    /* renamed from: a */
    public final void m19576a(boolean z) {
        ValueAnimator valueAnimator = this.f23812Ka;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f23812Ka.cancel();
        }
        if (!z || !this.f23810Ja) {
            this.f23806Ha.m20614h(1.0f);
        } else {
            m19596a(1.0f);
        }
        this.f23804Ga = false;
        if (m19550m()) {
            m19538y();
        }
        m19603R();
        m19601T();
        m19599V();
    }

    /* renamed from: a */
    public final void m19588a(@NonNull RectF rectF) {
        float f = rectF.left;
        int i = this.f23805H;
        rectF.left = f - i;
        rectF.right += i;
    }

    /* renamed from: a */
    public final void m19584a(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() != null && colorStateList != null && colorStateList.isStateful()) {
            int colorForState = colorStateList.getColorForState(m19585a(checkableImageButton), colorStateList.getDefaultColor());
            Drawable mutate = DrawableCompat.m39953i(drawable).mutate();
            DrawableCompat.m39966a(mutate, ColorStateList.valueOf(colorForState));
            checkableImageButton.setImageDrawable(mutate);
        }
    }

    /* renamed from: a */
    public final int[] m19585a(CheckableImageButton checkableImageButton) {
        int[] drawableState = getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
        return copyOf;
    }

    @VisibleForTesting
    /* renamed from: a */
    public void m19596a(float f) {
        if (this.f23806Ha.m20602p() != f) {
            if (this.f23812Ka == null) {
                this.f23812Ka = new ValueAnimator();
                this.f23812Ka.setInterpolator(AnimationUtils.f22133b);
                this.f23812Ka.setDuration(167L);
                this.f23812Ka.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.TextInputLayout.4
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                        TextInputLayout.this.f23806Ha.m20614h(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    }
                });
            }
            this.f23812Ka.setFloatValues(this.f23806Ha.m20602p(), f);
            this.f23812Ka.start();
        }
    }
}
