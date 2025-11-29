package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: a */
    private TypedValue f1118a;

    /* renamed from: b */
    private TypedValue f1119b;

    /* renamed from: c */
    private TypedValue f1120c;

    /* renamed from: d */
    private TypedValue f1121d;

    /* renamed from: e */
    private TypedValue f1122e;

    /* renamed from: f */
    private TypedValue f1123f;

    /* renamed from: g */
    private final Rect f1124g;

    /* renamed from: h */
    private AbstractC0201a f1125h;

    /* renamed from: androidx.appcompat.widget.ContentFrameLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC0201a {
        /* renamed from: a */
        void mo42983a();

        /* renamed from: b */
        void mo42982b();
    }

    public ContentFrameLayout(@NonNull Context context) {
        this(context, null);
    }

    public ContentFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1124g = new Rect();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m42984a(Rect rect) {
        fitSystemWindows(rect);
    }

    public void setAttachListener(AbstractC0201a aVar) {
        this.f1125h = aVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m42985a(int i, int i2, int i3, int i4) {
        this.f1124g.set(i, i2, i3, i4);
        if (ViewCompat.m39035ag(this)) {
            requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public TypedValue getMinWidthMajor() {
        if (this.f1118a == null) {
            this.f1118a = new TypedValue();
        }
        return this.f1118a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f1119b == null) {
            this.f1119b = new TypedValue();
        }
        return this.f1119b;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f1120c == null) {
            this.f1120c = new TypedValue();
        }
        return this.f1120c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f1121d == null) {
            this.f1121d = new TypedValue();
        }
        return this.f1121d;
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f1122e == null) {
            this.f1122e = new TypedValue();
        }
        return this.f1122e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f1123f == null) {
            this.f1123f = new TypedValue();
        }
        return this.f1123f;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC0201a aVar = this.f1125h;
        if (aVar != null) {
            aVar.mo42983a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC0201a aVar = this.f1125h;
        if (aVar != null) {
            aVar.mo42982b();
        }
    }
}
