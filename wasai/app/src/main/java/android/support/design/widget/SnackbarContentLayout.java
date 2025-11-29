package android.support.design.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.design.C0101a;
import android.support.design.p023h.ContentViewCallback;
import android.support.p025v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout implements ContentViewCallback {

    /* renamed from: a */
    private TextView f1232a;

    /* renamed from: b */
    private Button f1233b;

    /* renamed from: c */
    private int f1234c;

    /* renamed from: d */
    private int f1235d;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0101a.C0110i.SnackbarLayout);
        this.f1234c = obtainStyledAttributes.getDimensionPixelSize(C0101a.C0110i.SnackbarLayout_android_maxWidth, -1);
        this.f1235d = obtainStyledAttributes.getDimensionPixelSize(C0101a.C0110i.SnackbarLayout_maxActionInlineWidth, -1);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f1232a = (TextView) findViewById(C0101a.C0106e.snackbar_text);
        this.f1233b = (Button) findViewById(C0101a.C0106e.snackbar_action);
    }

    public TextView getMessageView() {
        return this.f1232a;
    }

    public Button getActionView() {
        return this.f1233b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
        if (m25196a(1, r0, r0 - r1) != false) goto L_0x0062;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
        if (m25196a(0, r0, r0) != false) goto L_0x0062;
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
            int r0 = r7.f1234c
            if (r0 <= 0) goto L_0x0018
            int r0 = r7.getMeasuredWidth()
            int r1 = r7.f1234c
            if (r0 <= r1) goto L_0x0018
            r8 = 1073741824(0x40000000, float:2.0)
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r8)
            super.onMeasure(r8, r9)
        L_0x0018:
            android.content.res.Resources r0 = r7.getResources()
            int r1 = android.support.design.C0101a.C0104c.design_snackbar_padding_vertical_2lines
            int r0 = r0.getDimensionPixelSize(r1)
            android.content.res.Resources r1 = r7.getResources()
            int r2 = android.support.design.C0101a.C0104c.design_snackbar_padding_vertical
            int r1 = r1.getDimensionPixelSize(r2)
            android.widget.TextView r2 = r7.f1232a
            android.text.Layout r2 = r2.getLayout()
            int r2 = r2.getLineCount()
            r3 = 0
            r4 = 1
            if (r2 <= r4) goto L_0x003c
            r2 = 1
            goto L_0x003d
        L_0x003c:
            r2 = 0
        L_0x003d:
            if (r2 == 0) goto L_0x0056
            int r5 = r7.f1235d
            if (r5 <= 0) goto L_0x0056
            android.widget.Button r5 = r7.f1233b
            int r5 = r5.getMeasuredWidth()
            int r6 = r7.f1235d
            if (r5 <= r6) goto L_0x0056
            int r1 = r0 - r1
            boolean r0 = r7.m25196a(r4, r0, r1)
            if (r0 == 0) goto L_0x0061
            goto L_0x0062
        L_0x0056:
            if (r2 == 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            r0 = r1
        L_0x005a:
            boolean r0 = r7.m25196a(r3, r0, r0)
            if (r0 == 0) goto L_0x0061
            goto L_0x0062
        L_0x0061:
            r4 = 0
        L_0x0062:
            if (r4 == 0) goto L_0x0067
            super.onMeasure(r8, r9)
        L_0x0067:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.design.widget.SnackbarContentLayout.onMeasure(int, int):void");
    }

    /* renamed from: a */
    private boolean m25196a(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.f1232a.getPaddingTop() == i2 && this.f1232a.getPaddingBottom() == i3) {
            return z;
        }
        m25195a(this.f1232a, i2, i3);
        return true;
    }

    /* renamed from: a */
    private static void m25195a(View view, int i, int i2) {
        if (ViewCompat.m23656r(view)) {
            ViewCompat.m23697a(view, ViewCompat.m23669g(view), i, ViewCompat.m23667h(view), i2);
        } else {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
        }
    }

    @Override // android.support.design.p023h.ContentViewCallback
    /* renamed from: a */
    public void mo25197a(int i, int i2) {
        this.f1232a.setAlpha(0.0f);
        long j = i2;
        long j2 = i;
        this.f1232a.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        if (this.f1233b.getVisibility() == 0) {
            this.f1233b.setAlpha(0.0f);
            this.f1233b.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        }
    }

    @Override // android.support.design.p023h.ContentViewCallback
    /* renamed from: b */
    public void mo25194b(int i, int i2) {
        this.f1232a.setAlpha(1.0f);
        long j = i2;
        long j2 = i;
        this.f1232a.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        if (this.f1233b.getVisibility() == 0) {
            this.f1233b.setAlpha(1.0f);
            this.f1233b.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        }
    }
}
