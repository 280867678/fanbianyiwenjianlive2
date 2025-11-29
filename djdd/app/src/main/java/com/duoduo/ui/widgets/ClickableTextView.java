package com.duoduo.ui.widgets;

import android.content.Context;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.method.Touch;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.pgl.sys.ces.out.ISdkLite;
import skin.support.widget.SkinCompatTextView;

/* loaded from: classes.dex */
public class ClickableTextView extends SkinCompatTextView {

    /* renamed from: f  reason: collision with root package name */
    boolean f4412f = true;

    /* renamed from: g  reason: collision with root package name */
    boolean f4413g;

    /* loaded from: classes.dex */
    public static class a extends LinkMovementMethod {

        /* renamed from: a  reason: collision with root package name */
        static a f4414a;

        public static a getInstance() {
            if (f4414a == null) {
                f4414a = new a();
            }
            return f4414a;
        }

        /* renamed from: ًًٍََُُُّّٟٜٟٕٟٟٟٖٜٖٕٗٗٓٗٚٛٛٔٝ٘ٞ٘ٙٝٓٙٓٗٗ  reason: not valid java name and contains not printable characters */
        private static int m3537(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2052561116);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٌٍٍٍََُِِِِِِْْٟٜٟٟٖٕٖٟٗٗٛٛٓٙٛ٘ٚ٘ٗٗ  reason: not valid java name and contains not printable characters */
        private static String m3538(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 5454));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 4801));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 16545));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
        public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 1 && action != 0) {
                return Touch.onTouchEvent(textView, spannable, motionEvent);
            }
            int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
            int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
            int scrollX = x + textView.getScrollX();
            int scrollY = y + textView.getScrollY();
            Layout layout = textView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
            Object[] objArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (objArr.length != 0) {
                if (action == 1) {
                    objArr[0].onClick(textView);
                } else if (action == 0) {
                    Selection.setSelection(spannable, spannable.getSpanStart(objArr[0]), spannable.getSpanEnd(objArr[0]));
                }
                if (textView instanceof ClickableTextView) {
                    ((ClickableTextView) textView).f4413g = true;
                }
                return true;
            }
            Selection.removeSelection(spannable);
            Touch.onTouchEvent(textView, spannable, motionEvent);
            return false;
        }
    }

    public ClickableTextView(Context context) {
        super(context);
    }

    /* renamed from: ًٌٌٍٍٍََُُِّّّْْْْٖٖٕٟٟٜٖٖٝٗٞٔٚٔٔٔٔٛٓٞٗٙ  reason: not valid java name and contains not printable characters */
    private static int m3535(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1072565);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍٍَُُِْْٟٟٜٜٜٟٗٝٝٓٔٙٔٙٗٔٛ٘ٔ٘ٚٙٝٙٝٓٓٞٝ  reason: not valid java name and contains not printable characters */
    private static String m3536(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 5417));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49307));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 26281));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public boolean hasFocusable() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f4413g = false;
        return this.f4412f ? this.f4413g : ClickableTextView.super.onTouchEvent(motionEvent);
    }

    public ClickableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ClickableTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
