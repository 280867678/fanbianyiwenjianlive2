package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import java.util.Objects;
import tencent.p302j.AppCompatDelegateImpl;
import tencent.p302j.C2515k;
import tencent.p457o.MenuBuilder;
import tencent.p488p.DecorContentParent;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: a */
    public TypedValue f300a;

    /* renamed from: b */
    public TypedValue f301b;

    /* renamed from: c */
    public TypedValue f302c;

    /* renamed from: d */
    public TypedValue f303d;

    /* renamed from: e */
    public TypedValue f304e;

    /* renamed from: f */
    public TypedValue f305f;

    /* renamed from: g */
    public final Rect f306g;

    /* renamed from: h */
    public AbstractC0054a f307h;

    /* renamed from: androidx.appcompat.widget.ContentFrameLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC0054a {
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f304e == null) {
            this.f304e = new TypedValue();
        }
        return this.f304e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f305f == null) {
            this.f305f = new TypedValue();
        }
        return this.f305f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f302c == null) {
            this.f302c = new TypedValue();
        }
        return this.f302c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f303d == null) {
            this.f303d = new TypedValue();
        }
        return this.f303d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f300a == null) {
            this.f300a = new TypedValue();
        }
        return this.f300a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f301b == null) {
            this.f301b = new TypedValue();
        }
        return this.f301b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC0054a aVar = this.f307h;
        if (aVar != null) {
            Objects.requireNonNull((C2515k) aVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC0054a aVar = this.f307h;
        if (aVar != null) {
            AppCompatDelegateImpl iVar = ((C2515k) aVar).this$0;
            DecorContentParent rVar = iVar.f11046k;
            if (rVar != null) {
                rVar.mo5108l();
            }
            if (iVar.f11051p != null) {
                iVar.f11036e.getDecorView().removeCallbacks(iVar.f11052q);
                if (iVar.f11051p.isShowing()) {
                    try {
                        iVar.f11051p.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                iVar.f11051p = null;
            }
            iVar.m8042J();
            MenuBuilder gVar = iVar.m8037O(0).f11073h;
            if (gVar != null) {
                gVar.m6670c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(AbstractC0054a aVar) {
        this.f307h = aVar;
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f306g = new Rect();
    }
}
