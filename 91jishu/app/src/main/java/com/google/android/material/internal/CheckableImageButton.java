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
import p006b.p007a.C0863a;
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p006b.p042i.p043a.AbstractC1171a;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class CheckableImageButton extends AppCompatImageButton implements Checkable {

    /* renamed from: c */
    private static final int[] f18784c = {16842912};

    /* renamed from: d */
    private boolean f18785d;

    /* renamed from: e */
    private boolean f18786e;

    /* renamed from: f */
    private boolean f18787f;

    /* renamed from: com.google.android.material.internal.CheckableImageButton$a */
    /* loaded from: classes.dex */
    class C4844a extends C1083a {
        C4844a() {
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: f */
        public void mo9484f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo9484f(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: g */
        public void mo8564g(View view, C1116c c1116c) {
            super.mo8564g(view, c1116c);
            c1116c.m21719a0(CheckableImageButton.this.m9485a());
            c1116c.m21717b0(CheckableImageButton.this.isChecked());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.internal.CheckableImageButton$b */
    /* loaded from: classes.dex */
    public static class C4845b extends AbstractC1171a {
        public static final Parcelable.Creator<C4845b> CREATOR = new C4846a();

        /* renamed from: c */
        boolean f18789c;

        /* renamed from: com.google.android.material.internal.CheckableImageButton$b$a */
        /* loaded from: classes.dex */
        static class C4846a implements Parcelable.ClassLoaderCreator<C4845b> {
            C4846a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4845b createFromParcel(Parcel parcel) {
                return new C4845b(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4845b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4845b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4845b[] newArray(int i) {
                return new C4845b[i];
            }
        }

        public C4845b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m9483C(parcel);
        }

        public C4845b(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: C */
        private void m9483C(Parcel parcel) {
            boolean z = true;
            if (parcel.readInt() != 1) {
                z = false;
            }
            this.f18789c = z;
        }

        @Override // p006b.p042i.p043a.AbstractC1171a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f18789c ? 1 : 0);
        }
    }

    public CheckableImageButton(Context context) {
        this(context, null);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0863a.f4218D);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f18786e = true;
        this.f18787f = true;
        C1150w.m21529n0(this, new C4844a());
    }

    /* renamed from: a */
    public boolean m9485a() {
        return this.f18786e;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f18785d;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (this.f18785d) {
            int[] iArr = f18784c;
            return ImageButton.mergeDrawableStates(super.onCreateDrawableState(i + iArr.length), iArr);
        }
        return super.onCreateDrawableState(i);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4845b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4845b c4845b = (C4845b) parcelable;
        super.onRestoreInstanceState(c4845b.m21450l());
        setChecked(c4845b.f18789c);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C4845b c4845b = new C4845b(super.onSaveInstanceState());
        c4845b.f18789c = this.f18785d;
        return c4845b;
    }

    public void setCheckable(boolean z) {
        if (this.f18786e != z) {
            this.f18786e = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.f18786e || this.f18785d == z) {
            return;
        }
        this.f18785d = z;
        refreshDrawableState();
        sendAccessibilityEvent(IjkMediaMeta.FF_PROFILE_H264_INTRA);
    }

    public void setPressable(boolean z) {
        this.f18787f = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.f18787f) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f18785d);
    }
}
