package defpackage;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;
import com.zzhoujay.richtext.spans.b;
import com.zzhoujay.richtext.spans.d;

/* compiled from: LongClickableLinkMovementMethod.java */
/* renamed from: cq  reason: default package */
/* loaded from: classes2.dex */
public class cq extends LinkMovementMethod {
    private long a;

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1 && action != 0) {
            return super.onTouchEvent(textView, spannable, motionEvent);
        }
        int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
        int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
        int scrollX = x + textView.getScrollX();
        int scrollY = y + textView.getScrollY();
        Layout layout = textView.getLayout();
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
        d[] dVarArr = (d[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, d.class);
        if (dVarArr.length != 0) {
            long currentTimeMillis = System.currentTimeMillis();
            d dVar = dVarArr[0];
            int spanStart = spannable.getSpanStart(dVar);
            int spanEnd = spannable.getSpanEnd(dVar);
            b[] bVarArr = (b[]) spannable.getSpans(spanStart, spanEnd, b.class);
            if (bVarArr.length > 0) {
                if (!bVarArr[0].a(scrollX)) {
                    Selection.removeSelection(spannable);
                    return false;
                }
            } else if (offsetForHorizontal < layout.getOffsetToLeftOf(spanStart) || offsetForHorizontal > layout.getOffsetToLeftOf(spanEnd + 1)) {
                Selection.removeSelection(spannable);
                return false;
            }
            if (action != 1) {
                Selection.setSelection(spannable, spanStart, spanEnd);
            } else if (currentTimeMillis - this.a <= 500) {
                dVar.onClick(textView);
            } else if (!dVar.onLongClick(textView)) {
                dVar.onClick(textView);
            }
            this.a = currentTimeMillis;
            return true;
        }
        Selection.removeSelection(spannable);
        return false;
    }
}
