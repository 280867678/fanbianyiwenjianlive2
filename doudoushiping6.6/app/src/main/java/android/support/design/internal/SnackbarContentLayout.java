package android.support.design.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.annotation.RestrictTo;
import android.support.design.C0318R;
import android.support.design.widget.BaseTransientBottomBar;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes2.dex */
public class SnackbarContentLayout extends LinearLayout implements BaseTransientBottomBar.AbstractC0364c {

    /* renamed from: a */
    private TextView f1057a;

    /* renamed from: b */
    private Button f1058b;

    /* renamed from: c */
    private int f1059c;

    /* renamed from: d */
    private int f1060d;

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0318R.styleable.SnackbarLayout);
        this.f1059c = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.SnackbarLayout_android_maxWidth, -1);
        this.f1060d = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.SnackbarLayout_maxActionInlineWidth, -1);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f1057a = (TextView) findViewById(C0318R.C0321id.snackbar_text);
        this.f1058b = (Button) findViewById(C0318R.C0321id.snackbar_action);
    }

    public TextView getMessageView() {
        return this.f1057a;
    }

    public Button getActionView() {
        return this.f1058b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
        if (m71633a(1, r0, r0 - r1) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
        if (m71633a(0, r0, r0) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
        r4 = false;
     */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r8, int r9) {
        /*
            r7 = this;
            super.onMeasure(r8, r9)
            int r0 = r7.f1059c
            if (r0 <= 0) goto L18
            int r0 = r7.getMeasuredWidth()
            int r1 = r7.f1059c
            if (r0 <= r1) goto L18
            r8 = 1073741824(0x40000000, float:2.0)
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r8)
            super.onMeasure(r8, r9)
        L18:
            android.content.res.Resources r0 = r7.getResources()
            int r1 = android.support.design.C0318R.dimen.design_snackbar_padding_vertical_2lines
            int r0 = r0.getDimensionPixelSize(r1)
            android.content.res.Resources r1 = r7.getResources()
            int r2 = android.support.design.C0318R.dimen.design_snackbar_padding_vertical
            int r1 = r1.getDimensionPixelSize(r2)
            android.widget.TextView r2 = r7.f1057a
            android.text.Layout r2 = r2.getLayout()
            int r2 = r2.getLineCount()
            r3 = 0
            r4 = 1
            if (r2 <= r4) goto L3c
            r2 = 1
            goto L3d
        L3c:
            r2 = 0
        L3d:
            if (r2 == 0) goto L56
            int r5 = r7.f1060d
            if (r5 <= 0) goto L56
            android.widget.Button r5 = r7.f1058b
            int r5 = r5.getMeasuredWidth()
            int r6 = r7.f1060d
            if (r5 <= r6) goto L56
            int r1 = r0 - r1
            boolean r0 = r7.m71633a(r4, r0, r1)
            if (r0 == 0) goto L61
            goto L62
        L56:
            if (r2 == 0) goto L59
            goto L5a
        L59:
            r0 = r1
        L5a:
            boolean r0 = r7.m71633a(r3, r0, r0)
            if (r0 == 0) goto L61
            goto L62
        L61:
            r4 = 0
        L62:
            if (r4 == 0) goto L67
            super.onMeasure(r8, r9)
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.design.internal.SnackbarContentLayout.onMeasure(int, int):void");
    }

    /* renamed from: a */
    private boolean m71633a(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.f1057a.getPaddingTop() == i2 && this.f1057a.getPaddingBottom() == i3) {
            return z;
        }
        m71632a(this.f1057a, i2, i3);
        return true;
    }

    /* renamed from: a */
    private static void m71632a(View view, int i, int i2) {
        if (ViewCompat.isPaddingRelative(view)) {
            ViewCompat.setPaddingRelative(view, ViewCompat.getPaddingStart(view), i, ViewCompat.getPaddingEnd(view), i2);
        } else {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
        }
    }

    @Override // android.support.design.widget.BaseTransientBottomBar.AbstractC0364c
    /* renamed from: a */
    public void mo71563a(int i, int i2) {
        this.f1057a.setAlpha(0.0f);
        long j = i2;
        long j2 = i;
        this.f1057a.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        if (this.f1058b.getVisibility() == 0) {
            this.f1058b.setAlpha(0.0f);
            this.f1058b.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        }
    }

    @Override // android.support.design.widget.BaseTransientBottomBar.AbstractC0364c
    /* renamed from: b */
    public void mo71562b(int i, int i2) {
        this.f1057a.setAlpha(1.0f);
        long j = i2;
        long j2 = i;
        this.f1057a.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        if (this.f1058b.getVisibility() == 0) {
            this.f1058b.setAlpha(1.0f);
            this.f1058b.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        }
    }
}
