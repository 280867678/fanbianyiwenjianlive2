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
import p006b.p007a.C0871a;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p006b.p042i.p043a.AbstractC1179a;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class CheckableImageButton extends AppCompatImageButton implements Checkable {

    /* renamed from: c */
    private static final int[] f18957c = {16842912};

    /* renamed from: d */
    private boolean f18958d;

    /* renamed from: e */
    private boolean f18959e;

    /* renamed from: f */
    private boolean f18960f;

    /* renamed from: com.google.android.material.internal.CheckableImageButton$a */
    /* loaded from: classes.dex */
    class C4917a extends C1091a {
        C4917a() {
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: f */
        public void mo10394f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo10394f(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: g */
        public void mo9474g(View view, C1124c c1124c) {
            super.mo9474g(view, c1124c);
            c1124c.m22764a0(CheckableImageButton.this.m10395a());
            c1124c.m22762b0(CheckableImageButton.this.isChecked());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.internal.CheckableImageButton$b */
    /* loaded from: classes.dex */
    public static class C4918b extends AbstractC1179a {
        public static final Parcelable.Creator<C4918b> CREATOR = new C4919a();

        /* renamed from: c */
        boolean f18962c;

        /* renamed from: com.google.android.material.internal.CheckableImageButton$b$a */
        /* loaded from: classes.dex */
        static class C4919a implements Parcelable.ClassLoaderCreator<C4918b> {
            C4919a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4918b createFromParcel(Parcel parcel) {
                return new C4918b(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4918b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4918b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4918b[] newArray(int i) {
                return new C4918b[i];
            }
        }

        public C4918b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m10393C(parcel);
        }

        public C4918b(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: C */
        private void m10393C(Parcel parcel) {
            boolean z = true;
            if (parcel.readInt() != 1) {
                z = false;
            }
            this.f18962c = z;
        }

        @Override // p006b.p042i.p043a.AbstractC1179a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f18962c ? 1 : 0);
        }
    }

    public CheckableImageButton(Context context) {
        this(context, null);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0871a.f4203D);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f18959e = true;
        this.f18960f = true;
        C1158w.m22574n0(this, new C4917a());
    }

    /* renamed from: a */
    public boolean m10395a() {
        return this.f18959e;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f18958d;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (this.f18958d) {
            int[] iArr = f18957c;
            return ImageButton.mergeDrawableStates(super.onCreateDrawableState(i + iArr.length), iArr);
        }
        return super.onCreateDrawableState(i);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4918b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4918b c4918b = (C4918b) parcelable;
        super.onRestoreInstanceState(c4918b.m22495n());
        setChecked(c4918b.f18962c);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C4918b c4918b = new C4918b(super.onSaveInstanceState());
        c4918b.f18962c = this.f18958d;
        return c4918b;
    }

    public void setCheckable(boolean z) {
        if (this.f18959e != z) {
            this.f18959e = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.f18959e || this.f18958d == z) {
            return;
        }
        this.f18958d = z;
        refreshDrawableState();
        sendAccessibilityEvent(IjkMediaMeta.FF_PROFILE_H264_INTRA);
    }

    public void setPressable(boolean z) {
        this.f18960f = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.f18960f) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f18958d);
    }
}
