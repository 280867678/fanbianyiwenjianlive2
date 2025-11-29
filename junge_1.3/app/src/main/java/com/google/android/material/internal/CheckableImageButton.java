package com.google.android.material.internal;

import a.b.i.l;
import a.h.j.m;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.Checkable;
import android.widget.ImageButton;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class CheckableImageButton extends l implements Checkable {

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f2774g = {16842912};

    /* renamed from: d  reason: collision with root package name */
    public boolean f2775d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2776e = true;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2777f = true;

    /* loaded from: classes.dex */
    public static class a extends a.j.a.a {
        public static final Parcelable.Creator<a> CREATOR = new C0058a();

        /* renamed from: d  reason: collision with root package name */
        public boolean f2778d;

        /* renamed from: com.google.android.material.internal.CheckableImageButton$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0058a implements Parcelable.ClassLoaderCreator<a> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new a(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new a[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new a(parcel, classLoader);
            }
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2778d = parcel.readInt() != 1 ? false : true;
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // a.j.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f980b, i);
            parcel.writeInt(this.f2778d ? 1 : 0);
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.imageButtonStyle);
        m.v(this, new b.b.a.a.r.a(this));
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f2775d;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (!this.f2775d) {
            return super.onCreateDrawableState(i);
        }
        int[] iArr = f2774g;
        return ImageButton.mergeDrawableStates(super.onCreateDrawableState(i + iArr.length), iArr);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.f980b);
        setChecked(aVar.f2778d);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f2778d = this.f2775d;
        return aVar;
    }

    public void setCheckable(boolean z) {
        if (this.f2776e != z) {
            this.f2776e = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f2776e && this.f2775d != z) {
            this.f2775d = z;
            refreshDrawableState();
            sendAccessibilityEvent(2048);
        }
    }

    public void setPressable(boolean z) {
        this.f2777f = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.f2777f) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f2775d);
    }
}
