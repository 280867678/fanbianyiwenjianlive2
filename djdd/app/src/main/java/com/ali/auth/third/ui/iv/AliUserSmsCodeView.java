package com.ali.auth.third.ui.iv;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import com.ali.auth.third.ui.R;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class AliUserSmsCodeView extends View {

    /* renamed from: a  reason: collision with root package name */
    private StringBuilder f1165a;

    /* renamed from: e  reason: collision with root package name */
    private Paint f1169e;

    /* renamed from: g  reason: collision with root package name */
    private int f1171g;

    /* renamed from: h  reason: collision with root package name */
    private int f1172h;

    /* renamed from: i  reason: collision with root package name */
    private PointF[] f1173i;
    private Paint m;
    private RectF[] n;
    private RectF[] o;
    private b q;
    private a r;

    /* renamed from: b  reason: collision with root package name */
    private int f1166b = -16777216;

    /* renamed from: c  reason: collision with root package name */
    private float f1167c = 36.0f;

    /* renamed from: d  reason: collision with root package name */
    private int f1168d = 4;

    /* renamed from: f  reason: collision with root package name */
    private float f1170f = 6.0f;

    /* renamed from: j  reason: collision with root package name */
    private int f1174j = -16777216;

    /* renamed from: k  reason: collision with root package name */
    private int f1175k = -16777216;
    private float l = 1.0f;
    private boolean p = true;

    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًٌََِّّّْْْٖٕٖٕٕٕٜٙٞٝٗٞٝٛٚٔٞٗٙٛٞٞٙٝٛٝٓٚ  reason: not valid java name and contains not printable characters */
        private static int m436(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1016258425);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍٍَُُُِِِّّّْْٟٖٟٖٕٜٔٝٝٞٞ٘ٚ٘ٙٚٓٞٞٚٛٔ  reason: not valid java name and contains not printable characters */
        private static String m437(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 2920));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 5853));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 7412));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(String str);
    }

    /* loaded from: classes.dex */
    public interface b {
        /* renamed from: ًًًٌٍٍٍٍُُِِِِّّّّْْْْٕٕٕٟٕٜٟٟٖٙ٘ٛٚٗٞ٘ٞٛ  reason: not valid java name and contains not printable characters */
        private static int m438(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 586589603;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍََُُِِّْْٖٜٕٟٕٜٕٖٛٔٓٚٞٔ٘ٝٔٓٚٗٙٚٝٝٛٝ  reason: not valid java name and contains not printable characters */
        private static String m439(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 1990));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 62724));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31410));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(String str);
    }

    public AliUserSmsCodeView(Context context) {
        super(context);
        a(context, null);
    }

    public AliUserSmsCodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public AliUserSmsCodeView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context, attributeSet);
    }

    private void a() {
        if (this.f1169e == null) {
            this.f1169e = new Paint(1);
        }
        this.f1169e.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f1169e.setColor(this.f1166b);
        this.f1169e.setTextSize(this.f1167c);
        this.f1169e.setTextAlign(Paint.Align.CENTER);
        this.f1169e.setTypeface(Typeface.DEFAULT_BOLD);
        if (this.m == null) {
            this.m = new Paint(1);
        }
        this.m.setStyle(Paint.Style.STROKE);
        this.m.setColor(this.f1174j);
        this.m.setStrokeWidth(this.l);
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AliUserSmsCodeView);
            this.f1168d = obtainStyledAttributes.getInt(R.styleable.AliUserSmsCodeView_scTextCount, this.f1168d);
            this.f1166b = obtainStyledAttributes.getColor(R.styleable.AliUserSmsCodeView_scTextColor, this.f1166b);
            this.f1167c = obtainStyledAttributes.getDimension(R.styleable.AliUserSmsCodeView_scTextSize, TypedValue.applyDimension(2, this.f1167c, context.getResources().getDisplayMetrics()));
            this.f1170f = obtainStyledAttributes.getDimension(R.styleable.AliUserSmsCodeView_scDividerWidth, TypedValue.applyDimension(1, this.f1170f, context.getResources().getDisplayMetrics()));
            this.l = obtainStyledAttributes.getDimension(R.styleable.AliUserSmsCodeView_scUnderLineStrokeWidth, TypedValue.applyDimension(1, this.l, context.getResources().getDisplayMetrics()));
            this.f1174j = obtainStyledAttributes.getColor(R.styleable.AliUserSmsCodeView_scUnderLineColor, this.f1174j);
            this.f1175k = obtainStyledAttributes.getColor(R.styleable.AliUserSmsCodeView_scNextUnderLineColor, this.f1175k);
            obtainStyledAttributes.recycle();
        }
        this.f1165a = new StringBuilder(this.f1168d);
        int i2 = this.f1168d;
        this.f1173i = new PointF[i2];
        this.n = new RectF[i2];
        this.o = new RectF[i2];
        a();
        setFocusableInTouchMode(true);
    }

    private void b() {
        int i2;
        int i3;
        Paint.FontMetricsInt fontMetricsInt = this.f1169e.getFontMetricsInt();
        float measureText = this.f1169e.measureText(m430("脛").intern());
        float f2 = ((this.f1172h / 2) + ((i2 - fontMetricsInt.top) / 2.0f)) - fontMetricsInt.bottom;
        float f3 = (this.f1171g - ((i3 - 1) * this.f1170f)) / this.f1168d;
        int i4 = 0;
        while (i4 < this.f1168d) {
            float f4 = i4;
            float f5 = f4 * f3;
            this.f1173i[i4] = new PointF((this.f1170f * f4) + f5 + (f3 / 2.0f), f2);
            RectF[] rectFArr = this.n;
            float f6 = this.f1170f;
            int i5 = i4 + 1;
            rectFArr[i4] = new RectF(f5 + (f4 * f6), CropImageView.DEFAULT_ASPECT_RATIO, (i5 * f3) + (f4 * f6), this.f1172h);
            RectF[] rectFArr2 = this.o;
            PointF[] pointFArr = this.f1173i;
            float f7 = measureText / 2.0f;
            rectFArr2[i4] = new RectF(pointFArr[i4].x - f7, pointFArr[i4].y + fontMetricsInt.top, pointFArr[i4].x + f7, pointFArr[i4].y + fontMetricsInt.bottom);
            i4 = i5;
        }
    }

    /* renamed from: ًًًًًًٌٌٌٌٍٍَُُّّّْٜٟٟٕٔٔٗ٘ٙٔٞٓٞٔٝ٘ٚٓٞ٘٘  reason: not valid java name and contains not printable characters */
    private static String m430(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33067));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 52552));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25567));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍٍٍََُُِٟٕٕٟٜٜٜٗٛٗ٘ٓٔٙٛٚٛٗ٘ٓٔٞٓٙٓ٘ٙٓ  reason: not valid java name and contains not printable characters */
    private static int m431(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1302107597);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void clearText() {
        if (this.f1165a.length() != 0) {
            StringBuilder sb = this.f1165a;
            sb.delete(0, sb.length());
            b bVar = this.q;
            if (bVar != null) {
                bVar.a(this.f1165a.toString());
            }
            invalidate();
        }
    }

    public void drawUnderLine(Canvas canvas, Paint paint, RectF rectF, RectF rectF2) {
        canvas.drawLine(rectF2.left - (rectF2.width() / 2.0f), rectF.bottom, rectF2.right + (rectF2.width() / 2.0f), rectF.bottom, paint);
    }

    public void focus() {
        requestFocus();
        postDelayed(new Runnable() { // from class: com.ali.auth.third.ui.iv.AliUserSmsCodeView.1
            /* renamed from: ًًٌٍٍٍََََُُُِْٕٜٟٟٕٟٜٖٜٜٖٖٞٚٞٛٝٓ٘ٔٞٗٓٚٙ  reason: not valid java name and contains not printable characters */
            private static String m432(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 26071));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 29286));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 61427));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٍٍَُُُِِِِِّّْْٜٟٖٟٕٖٖٖٓٙٓٔٚٚٝٔٗٝٝٚٙٙٗٝ  reason: not valid java name and contains not printable characters */
            private static int m433(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 2109424671;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                InputMethodManager inputMethodManager = (InputMethodManager) AliUserSmsCodeView.this.getContext().getSystemService(m432("斾爈\uef83ﾊ斣爹\uef9eﾚ斣爎\uef9cﾛ").intern());
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(AliUserSmsCodeView.this, 2);
                }
            }
        }, 100L);
    }

    public String getText() {
        StringBuilder sb = this.f1165a;
        return sb != null ? sb.toString() : "";
    }

    public int getTextCount() {
        return this.f1168d;
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        BaseInputConnection baseInputConnection = new BaseInputConnection(this, false) { // from class: com.ali.auth.third.ui.iv.AliUserSmsCodeView.2
            /* renamed from: ًٌٌٍٍٍٍَََُِّْْٕٜٜٟٜٟٕٗٚٙٚٓ٘ٙٙٚ٘ٞٛٚٛٓٗٞٛ  reason: not valid java name and contains not printable characters */
            private static String m434(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 34611));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 60392));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 56068));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٍٍََِِِِّْٕٕٜٜٖٕٟٔٞٛٙٞ٘ٚٙٓٗٝٓٗٙٓٔٙٞٗٝ  reason: not valid java name and contains not printable characters */
            private static int m435(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 987961937;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
            public boolean deleteSurroundingText(int i2, int i3) {
                return sendKeyEvent(new KeyEvent(0, 67)) && sendKeyEvent(new KeyEvent(1, 67));
            }
        };
        editorInfo.actionLabel = null;
        editorInfo.inputType = 3;
        editorInfo.imeOptions = 5;
        return baseInputConnection;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a();
        int length = this.f1165a.length();
        for (int i2 = 0; i2 < this.f1168d; i2++) {
            if (i2 < length) {
                PointF[] pointFArr = this.f1173i;
                canvas.drawText(this.f1165a.toString(), i2, i2 + 1, pointFArr[i2].x, pointFArr[i2].y, this.f1169e);
            }
            int i3 = this.f1174j;
            if ((hasFocus() && i2 == length) || i2 < length) {
                i3 = this.f1175k;
            }
            this.m.setColor(i3);
            drawUnderLine(canvas, this.m, this.n[i2], this.o[i2]);
            setBackgroundColor(-1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
        if (r0 != null) goto L_0x001b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
        if (r0 != null) goto L_0x001b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
        r0.a(r3.f1165a.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
        invalidate();
     */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onKeyDown(int r4, android.view.KeyEvent r5) {
        /*
            r3 = this;
            r0 = 67
            if (r4 != r0) goto L_0x0028
            java.lang.StringBuilder r0 = r3.f1165a
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0028
            java.lang.StringBuilder r0 = r3.f1165a
            int r1 = r0.length()
            int r1 = r1 + (-1)
            r0.deleteCharAt(r1)
            com.ali.auth.third.ui.iv.AliUserSmsCodeView$b r0 = r3.q
            if (r0 == 0) goto L_0x0024
        L_0x001b:
            java.lang.StringBuilder r1 = r3.f1165a
            java.lang.String r1 = r1.toString()
            r0.a(r1)
        L_0x0024:
            r3.invalidate()
            goto L_0x0047
        L_0x0028:
            r0 = 7
            if (r4 < r0) goto L_0x0047
            r0 = 16
            if (r4 > r0) goto L_0x0047
            java.lang.StringBuilder r0 = r3.f1165a
            int r0 = r0.length()
            int r1 = r3.f1168d
            if (r0 >= r1) goto L_0x0047
            java.lang.StringBuilder r0 = r3.f1165a
            char r1 = r5.getDisplayLabel()
            r0.append(r1)
            com.ali.auth.third.ui.iv.AliUserSmsCodeView$b r0 = r3.q
            if (r0 == 0) goto L_0x0024
            goto L_0x001b
        L_0x0047:
            java.lang.StringBuilder r0 = r3.f1165a
            int r0 = r0.length()
            int r1 = r3.f1168d
            if (r0 < r1) goto L_0x0080
            boolean r0 = r3.p
            if (r0 == 0) goto L_0x0080
            com.ali.auth.third.ui.iv.AliUserSmsCodeView$a r0 = r3.r
            if (r0 == 0) goto L_0x0062
            java.lang.StringBuilder r1 = r3.f1165a
            java.lang.String r1 = r1.toString()
            r0.a(r1)
        L_0x0062:
            android.content.Context r0 = r3.getContext()
            java.lang.String r1 = "腂촦掯ﾊ腟촗掲ﾚ腟촠掰ﾛ"
            java.lang.String r1 = m430(r1)
            java.lang.String r1 = r1.intern()
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            if (r0 == 0) goto L_0x0080
            android.os.IBinder r1 = r3.getWindowToken()
            r2 = 0
            r0.hideSoftInputFromWindow(r1, r2)
        L_0x0080:
            boolean r4 = super.onKeyDown(r4, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ali.auth.third.ui.iv.AliUserSmsCodeView.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.f1171g = View.MeasureSpec.getSize(i2);
        this.f1172h = View.MeasureSpec.getSize(i3);
        b();
        setMeasuredDimension(this.f1171g, this.f1172h);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        if (motionEvent.getAction() != 0) {
            return true;
        }
        focus();
        return true;
    }

    public void setOnCompletedListener(a aVar) {
        this.r = aVar;
    }

    public void setOnTextChangedListener(b bVar) {
        this.q = bVar;
    }

    public void setTextCount(int i2) {
        if (this.f1168d != i2) {
            this.f1168d = i2;
            invalidate();
        }
    }
}
