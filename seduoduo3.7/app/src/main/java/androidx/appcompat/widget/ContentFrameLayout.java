package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: a */
    public TypedValue f1068a;

    /* renamed from: b */
    public TypedValue f1069b;

    /* renamed from: c */
    public TypedValue f1070c;

    /* renamed from: d */
    public TypedValue f1071d;

    /* renamed from: e */
    public TypedValue f1072e;

    /* renamed from: f */
    public TypedValue f1073f;

    /* renamed from: g */
    public final Rect f1074g;

    /* renamed from: h */
    public OnAttachListener f1075h;

    /* loaded from: classes.dex */
    public interface OnAttachListener {
        /* renamed from: a */
        void mo41930a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m41931a(Rect rect) {
        fitSystemWindows(rect);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f1072e == null) {
            this.f1072e = new TypedValue();
        }
        return this.f1072e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f1073f == null) {
            this.f1073f = new TypedValue();
        }
        return this.f1073f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f1070c == null) {
            this.f1070c = new TypedValue();
        }
        return this.f1070c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f1071d == null) {
            this.f1071d = new TypedValue();
        }
        return this.f1071d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f1068a == null) {
            this.f1068a = new TypedValue();
        }
        return this.f1068a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f1069b == null) {
            this.f1069b = new TypedValue();
        }
        return this.f1069b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        OnAttachListener onAttachListener = this.f1075h;
        if (onAttachListener != null) {
            onAttachListener.mo41930a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        OnAttachListener onAttachListener = this.f1075h;
        if (onAttachListener != null) {
            onAttachListener.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(OnAttachListener onAttachListener) {
        this.f1075h = onAttachListener;
    }

    public ContentFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public void m41932a(int i, int i2, int i3, int i4) {
        this.f1074g.set(i, i2, i3, i4);
        if (ViewCompat.m39666K(this)) {
            requestLayout();
        }
    }

    public ContentFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1074g = new Rect();
    }
}
