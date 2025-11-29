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
import p006b.p007a.C0845a;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p006b.p042i.p043a.AbstractC1153a;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class CheckableImageButton extends AppCompatImageButton implements Checkable {

    /* renamed from: c */
    private static final int[] f18771c = {16842912};

    /* renamed from: d */
    private boolean f18772d;

    /* renamed from: e */
    private boolean f18773e;

    /* renamed from: f */
    private boolean f18774f;

    /* renamed from: com.google.android.material.internal.CheckableImageButton$a */
    /* loaded from: classes.dex */
    class C4820a extends C1065a {
        C4820a() {
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: f */
        public void mo2822f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo2822f(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: g */
        public void mo2823g(View view, C1098c c1098c) {
            super.mo2823g(view, c1098c);
            c1098c.mo6014a0(CheckableImageButton.this.mo17418a());
            c1098c.mo6016b0(CheckableImageButton.this.isChecked());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.internal.CheckableImageButton$b */
    /* loaded from: classes.dex */
    public static class C4821b extends AbstractC1153a {
        public static final Parcelable.Creator<C4821b> CREATOR = new C4822a();

        /* renamed from: c */
        boolean f18776c;

        /* renamed from: com.google.android.material.internal.CheckableImageButton$b$a */
        /* loaded from: classes.dex */
        static class C4822a implements Parcelable.ClassLoaderCreator<C4821b> {
            C4822a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4821b createFromParcel(Parcel parcel) {
                return new C4821b(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4821b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4821b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4821b[] newArray(int i) {
                return new C4821b[i];
            }
        }

        public C4821b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m21533C(parcel);
        }

        public C4821b(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: C */
        private void m21533C(Parcel parcel) {
            boolean z = true;
            if (parcel.readInt() != 1) {
                z = false;
            }
            this.f18776c = z;
        }

        @Override // p006b.p042i.p043a.AbstractC1153a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f18776c ? 1 : 0);
        }
    }

    public CheckableImageButton(Context context) {
        this(context, null);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0845a.f4212D);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f18773e = true;
        this.f18774f = true;
        C1132w.m6319n0(this, new C4820a());
    }

    /* renamed from: a */
    public boolean mo17418a() {
        return this.f18773e;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f18772d;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (this.f18772d) {
            int[] iArr = f18771c;
            return ImageButton.mergeDrawableStates(super.onCreateDrawableState(i + iArr.length), iArr);
        }
        return super.onCreateDrawableState(i);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4821b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4821b c4821b = (C4821b) parcelable;
        super.onRestoreInstanceState(c4821b.mo6138l());
        setChecked(c4821b.f18776c);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C4821b c4821b = new C4821b(super.onSaveInstanceState());
        c4821b.f18776c = this.f18772d;
        return c4821b;
    }

    public void setCheckable(boolean z) {
        if (this.f18773e != z) {
            this.f18773e = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.f18773e || this.f18772d == z) {
            return;
        }
        this.f18772d = z;
        refreshDrawableState();
        sendAccessibilityEvent(IjkMediaMeta.FF_PROFILE_H264_INTRA);
    }

    public void setPressable(boolean z) {
        this.f18774f = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.f18774f) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f18772d);
    }
}
