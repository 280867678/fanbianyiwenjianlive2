package a.b.i;

import a.b.a;
import a.h.b.g;
import a.h.h.b;
import a.h.j.l;
import a.h.k.b;
import a.h.k.f;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public class z extends TextView implements l, f, b {

    /* renamed from: b  reason: collision with root package name */
    public final e f506b;

    /* renamed from: c  reason: collision with root package name */
    public final y f507c;

    /* renamed from: d  reason: collision with root package name */
    public final x f508d;

    /* renamed from: e  reason: collision with root package name */
    public Future<a.h.h.b> f509e;

    public z(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public z(Context context, AttributeSet attributeSet, int i) {
        super(u0.a(context), attributeSet, i);
        e eVar = new e(this);
        this.f506b = eVar;
        eVar.d(attributeSet, i);
        y yVar = new y(this);
        this.f507c = yVar;
        yVar.e(attributeSet, i);
        yVar.b();
        this.f508d = new x(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f506b;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.f507c;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (b.f963a) {
            return super.getAutoSizeMaxTextSize();
        }
        y yVar = this.f507c;
        if (yVar != null) {
            return Math.round(yVar.i.f302e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (b.f963a) {
            return super.getAutoSizeMinTextSize();
        }
        y yVar = this.f507c;
        if (yVar != null) {
            return Math.round(yVar.i.f301d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (b.f963a) {
            return super.getAutoSizeStepGranularity();
        }
        y yVar = this.f507c;
        if (yVar != null) {
            return Math.round(yVar.i.f300c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (b.f963a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        y yVar = this.f507c;
        return yVar != null ? yVar.i.f303f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (b.f963a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        y yVar = this.f507c;
        if (yVar != null) {
            return yVar.i.f298a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    @Override // a.h.j.l
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f506b;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // a.h.j.l
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f506b;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        v0 v0Var = this.f507c.h;
        if (v0Var != null) {
            return v0Var.f464a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        v0 v0Var = this.f507c.h;
        if (v0Var != null) {
            return v0Var.f465b;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future<a.h.h.b> future = this.f509e;
        if (future != null) {
            try {
                this.f509e = null;
                g.W(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        x xVar;
        return (Build.VERSION.SDK_INT >= 28 || (xVar = this.f508d) == null) ? super.getTextClassifier() : xVar.a();
    }

    public b.a getTextMetricsParamsCompat() {
        return g.B(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        a.h(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        y yVar = this.f507c;
        if (yVar != null && !a.h.k.b.f963a) {
            yVar.i.a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        Future<a.h.h.b> future = this.f509e;
        if (future != null) {
            try {
                this.f509e = null;
                g.W(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        y yVar = this.f507c;
        if (yVar != null && !a.h.k.b.f963a && yVar.d()) {
            this.f507c.i.a();
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (a.h.k.b.f963a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        y yVar = this.f507c;
        if (yVar != null) {
            yVar.g(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (a.h.k.b.f963a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        y yVar = this.f507c;
        if (yVar != null) {
            yVar.h(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (a.h.k.b.f963a) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        y yVar = this.f507c;
        if (yVar != null) {
            yVar.i(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f506b;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        e eVar = this.f506b;
        if (eVar != null) {
            eVar.f(i);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f507c;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f507c;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable b2 = i != 0 ? a.b.d.a.a.b(context, i) : null;
        Drawable b3 = i2 != 0 ? a.b.d.a.a.b(context, i2) : null;
        Drawable b4 = i3 != 0 ? a.b.d.a.a.b(context, i3) : null;
        if (i4 != 0) {
            drawable = a.b.d.a.a.b(context, i4);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(b2, b3, b4, drawable);
        y yVar = this.f507c;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable b2 = i != 0 ? a.b.d.a.a.b(context, i) : null;
        Drawable b3 = i2 != 0 ? a.b.d.a.a.b(context, i2) : null;
        Drawable b4 = i3 != 0 ? a.b.d.a.a.b(context, i3) : null;
        if (i4 != 0) {
            drawable = a.b.d.a.a.b(context, i4);
        }
        setCompoundDrawablesWithIntrinsicBounds(b2, b3, b4, drawable);
        y yVar = this.f507c;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(g.g0(this, callback));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i);
        } else {
            g.P(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i);
        } else {
            g.S(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        g.U(this, i);
    }

    public void setPrecomputedText(a.h.h.b bVar) {
        g.W(this, bVar);
    }

    @Override // a.h.j.l
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f506b;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    @Override // a.h.j.l
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f506b;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // a.h.k.f
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        y yVar = this.f507c;
        if (yVar.h == null) {
            yVar.h = new v0();
        }
        v0 v0Var = yVar.h;
        v0Var.f464a = colorStateList;
        v0Var.f467d = colorStateList != null;
        yVar.f493b = v0Var;
        yVar.f494c = v0Var;
        yVar.f495d = v0Var;
        yVar.f496e = v0Var;
        yVar.f497f = v0Var;
        yVar.f498g = v0Var;
        yVar.b();
    }

    @Override // a.h.k.f
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        y yVar = this.f507c;
        if (yVar.h == null) {
            yVar.h = new v0();
        }
        v0 v0Var = yVar.h;
        v0Var.f465b = mode;
        v0Var.f466c = mode != null;
        yVar.f493b = v0Var;
        yVar.f494c = v0Var;
        yVar.f495d = v0Var;
        yVar.f496e = v0Var;
        yVar.f497f = v0Var;
        yVar.f498g = v0Var;
        yVar.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        y yVar = this.f507c;
        if (yVar != null) {
            yVar.f(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        x xVar;
        if (Build.VERSION.SDK_INT >= 28 || (xVar = this.f508d) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            xVar.f488b = textClassifier;
        }
    }

    public void setTextFuture(Future<a.h.h.b> future) {
        this.f509e = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(b.a aVar) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 18) {
            TextDirectionHeuristic textDirectionHeuristic = aVar.f875b;
            int i2 = 1;
            if (!(textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL || textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
                if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
                    i2 = 2;
                } else if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
                    i2 = 3;
                } else if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
                    i2 = 4;
                } else if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
                    i2 = 5;
                } else if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
                    i2 = 6;
                } else if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL) {
                    i2 = 7;
                }
            }
            setTextDirection(i2);
        }
        if (i < 23) {
            float textScaleX = aVar.f874a.getTextScaleX();
            getPaint().set(aVar.f874a);
            if (textScaleX == getTextScaleX()) {
                setTextScaleX((textScaleX / 2.0f) + 1.0f);
            }
            setTextScaleX(textScaleX);
            return;
        }
        getPaint().set(aVar.f874a);
        setBreakStrategy(aVar.f876c);
        setHyphenationFrequency(aVar.f877d);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f2) {
        boolean z = a.h.k.b.f963a;
        if (z) {
            super.setTextSize(i, f2);
            return;
        }
        y yVar = this.f507c;
        if (yVar != null && !z && !yVar.d()) {
            yVar.i.f(i, f2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
        if (r0 != null) goto L_0x004b;
     */
    @Override // android.widget.TextView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setTypeface(android.graphics.Typeface r9, int r10) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L_0x004b
            if (r10 <= 0) goto L_0x004b
            android.content.Context r1 = r8.getContext()
            a.h.d.j r2 = a.h.d.d.f797a
            if (r1 == 0) goto L_0x0043
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 21
            if (r2 >= r3) goto L_0x003e
            a.h.d.j r2 = a.h.d.d.f797a
            r2.getClass()
            long r3 = a.h.d.j.g(r9)
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x0024
            r3 = r0
            goto L_0x0030
        L_0x0024:
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, a.h.c.b.c> r5 = r2.f809a
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.Object r3 = r5.get(r3)
            a.h.c.b.c r3 = (a.h.c.b.c) r3
        L_0x0030:
            if (r3 != 0) goto L_0x0033
            goto L_0x003b
        L_0x0033:
            android.content.res.Resources r0 = r1.getResources()
            android.graphics.Typeface r0 = r2.a(r1, r3, r0, r10)
        L_0x003b:
            if (r0 == 0) goto L_0x003e
            goto L_0x004b
        L_0x003e:
            android.graphics.Typeface r0 = android.graphics.Typeface.create(r9, r10)
            goto L_0x004b
        L_0x0043:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Context cannot be null"
            r9.<init>(r10)
            throw r9
        L_0x004b:
            if (r0 == 0) goto L_0x004e
            r9 = r0
        L_0x004e:
            super.setTypeface(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.i.z.setTypeface(android.graphics.Typeface, int):void");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f507c;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f507c;
        if (yVar != null) {
            yVar.b();
        }
    }
}
