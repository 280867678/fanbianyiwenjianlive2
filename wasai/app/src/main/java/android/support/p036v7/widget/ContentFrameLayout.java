package android.support.p036v7.widget;

import android.content.Context;
import android.graphics.Rect;
import android.support.p025v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;

/* renamed from: android.support.v7.widget.ContentFrameLayout */
/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: a */
    private TypedValue f3451a;

    /* renamed from: b */
    private TypedValue f3452b;

    /* renamed from: c */
    private TypedValue f3453c;

    /* renamed from: d */
    private TypedValue f3454d;

    /* renamed from: e */
    private TypedValue f3455e;

    /* renamed from: f */
    private TypedValue f3456f;

    /* renamed from: g */
    private final Rect f3457g;

    /* renamed from: h */
    private AbstractC0632a f3458h;

    /* renamed from: android.support.v7.widget.ContentFrameLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC0632a {
        /* renamed from: a */
        void mo22813a();

        /* renamed from: b */
        void mo22812b();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3457g = new Rect();
    }

    /* renamed from: a */
    public void m22814a(Rect rect) {
        fitSystemWindows(rect);
    }

    public void setAttachListener(AbstractC0632a aVar) {
        this.f3458h = aVar;
    }

    /* renamed from: a */
    public void m22815a(int i, int i2, int i3, int i4) {
        this.f3457g.set(i, i2, i3, i4);
        if (ViewCompat.m23651w(this)) {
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
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public TypedValue getMinWidthMajor() {
        if (this.f3451a == null) {
            this.f3451a = new TypedValue();
        }
        return this.f3451a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f3452b == null) {
            this.f3452b = new TypedValue();
        }
        return this.f3452b;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f3453c == null) {
            this.f3453c = new TypedValue();
        }
        return this.f3453c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f3454d == null) {
            this.f3454d = new TypedValue();
        }
        return this.f3454d;
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f3455e == null) {
            this.f3455e = new TypedValue();
        }
        return this.f3455e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f3456f == null) {
            this.f3456f = new TypedValue();
        }
        return this.f3456f;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC0632a aVar = this.f3458h;
        if (aVar != null) {
            aVar.mo22813a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC0632a aVar = this.f3458h;
        if (aVar != null) {
            aVar.mo22812b();
        }
    }
}
