package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: a */
    private TypedValue f1124a;

    /* renamed from: b */
    private TypedValue f1125b;

    /* renamed from: c */
    private TypedValue f1126c;

    /* renamed from: d */
    private TypedValue f1127d;

    /* renamed from: e */
    private TypedValue f1128e;

    /* renamed from: f */
    private TypedValue f1129f;

    /* renamed from: g */
    private final Rect f1130g;

    /* renamed from: h */
    private AbstractC0197a f1131h;

    /* renamed from: androidx.appcompat.widget.ContentFrameLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC0197a {
        /* renamed from: a */
        void mo38060a();

        /* renamed from: b */
        void mo38059b();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1130g = new Rect();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m38061a(Rect rect) {
        fitSystemWindows(rect);
    }

    public void setAttachListener(AbstractC0197a aVar) {
        this.f1131h = aVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m38062a(int i, int i2, int i3, int i4) {
        this.f1130g.set(i, i2, i3, i4);
        if (ViewCompat.m35274ae(this)) {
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
        if (this.f1124a == null) {
            this.f1124a = new TypedValue();
        }
        return this.f1124a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f1125b == null) {
            this.f1125b = new TypedValue();
        }
        return this.f1125b;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f1126c == null) {
            this.f1126c = new TypedValue();
        }
        return this.f1126c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f1127d == null) {
            this.f1127d = new TypedValue();
        }
        return this.f1127d;
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f1128e == null) {
            this.f1128e = new TypedValue();
        }
        return this.f1128e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f1129f == null) {
            this.f1129f = new TypedValue();
        }
        return this.f1129f;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC0197a aVar = this.f1131h;
        if (aVar != null) {
            aVar.mo38060a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC0197a aVar = this.f1131h;
        if (aVar != null) {
            aVar.mo38059b();
        }
    }
}
