package com.google.android.material.internal;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import android.widget.ImageButton;
import androidx.appcompat.widget.AppCompatImageButton;
import com.qq.ssw6.R;
import tencent.p458o0.AccessibilityDelegateCompat;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p613t0.AbsSavedState;

/* loaded from: classes.dex */
public class CheckableImageButton extends AppCompatImageButton implements Checkable {

    /* renamed from: f */
    public static final int[] f2252f = {16842912};

    /* renamed from: c */
    public boolean f2253c;

    /* renamed from: d */
    public boolean f2254d;

    /* renamed from: e */
    public boolean f2255e;

    /* renamed from: com.google.android.material.internal.CheckableImageButton$a */
    /* loaded from: classes.dex */
    public class C0399a extends AccessibilityDelegateCompat {
        public C0399a() {
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: c */
        public void mo3216c(View view, AccessibilityEvent accessibilityEvent) {
            this.f15228a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: d */
        public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
            this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
            bVar.f16854a.setCheckable(CheckableImageButton.this.f2254d);
            bVar.f16854a.setChecked(CheckableImageButton.this.isChecked());
        }
    }

    /* renamed from: com.google.android.material.internal.CheckableImageButton$b */
    /* loaded from: classes.dex */
    public static class C0400b extends AbsSavedState {
        public static final Parcelable.Creator<C0400b> CREATOR = new C0401a();

        /* renamed from: c */
        public boolean f2256c;

        /* renamed from: com.google.android.material.internal.CheckableImageButton$b$a */
        /* loaded from: classes.dex */
        public static class C0401a implements Parcelable.ClassLoaderCreator<C0400b> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public C0400b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0400b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new C0400b[i];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new C0400b(parcel, null);
            }
        }

        public C0400b(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // tencent.p613t0.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f20428a, i);
            parcel.writeInt(this.f2256c ? 1 : 0);
        }

        public C0400b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2256c = parcel.readInt() != 1 ? false : true;
        }
    }

    public CheckableImageButton(Context context) {
        this(context, null);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f2253c;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (!this.f2253c) {
            return super.onCreateDrawableState(i);
        }
        int[] iArr = f2252f;
        return ImageButton.mergeDrawableStates(super.onCreateDrawableState(i + iArr.length), iArr);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0400b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0400b bVar = (C0400b) parcelable;
        super.onRestoreInstanceState(bVar.f20428a);
        setChecked(bVar.f2256c);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0400b bVar = new C0400b(super.onSaveInstanceState());
        bVar.f2256c = this.f2253c;
        return bVar;
    }

    public void setCheckable(boolean z) {
        if (this.f2254d != z) {
            this.f2254d = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f2254d && this.f2253c != z) {
            this.f2253c = z;
            refreshDrawableState();
            sendAccessibilityEvent(2048);
        }
    }

    public void setPressable(boolean z) {
        this.f2255e = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.f2255e) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f2253c);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.imageButtonStyle);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2254d = true;
        this.f2255e = true;
        ViewCompat.m6522q(this, new C0399a());
    }
}
