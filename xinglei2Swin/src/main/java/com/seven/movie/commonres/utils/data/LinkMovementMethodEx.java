package com.seven.movie.commonres.utils.data;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/seven/movie/commonres/utils/data/LinkMovementMethodEx;", "Landroid/text/method/LinkMovementMethod;", "listener", "Lcom/seven/movie/commonres/utils/data/LinkClickListener;", "(Lcom/seven/movie/commonres/utils/data/LinkClickListener;)V", "getListener", "()Lcom/seven/movie/commonres/utils/data/LinkClickListener;", "setListener", "onTouchEvent", "", "widget", "Landroid/widget/TextView;", "buffer", "Landroid/text/Spannable;", "event", "Landroid/view/MotionEvent;", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public class LinkMovementMethodEx extends LinkMovementMethod {
    @Nullable
    private LinkClickListener listener;

    @Nullable
    public final LinkClickListener getListener() {
        return this.listener;
    }

    public final void setListener(@Nullable LinkClickListener linkClickListener) {
        this.listener = linkClickListener;
    }

    public LinkMovementMethodEx(@NotNull LinkClickListener linkClickListener) {
        Intrinsics.checkNotNullParameter(linkClickListener, "listener");
        this.listener = linkClickListener;
    }

    public boolean onTouchEvent(@NotNull TextView textView, @NotNull Spannable spannable, @NotNull MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(textView, "widget");
        Intrinsics.checkNotNullParameter(spannable, "buffer");
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int action = motionEvent.getAction();
        if (action == 1 || action == 0) {
            float x = (motionEvent.getX() - ((float) textView.getTotalPaddingLeft())) + ((float) textView.getScrollX());
            float y = (motionEvent.getY() - ((float) textView.getTotalPaddingTop())) + ((float) textView.getScrollY());
            Layout layout = textView.getLayout();
            Intrinsics.checkNotNullExpressionValue(layout, "widget.layout");
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical((int) y), x);
            Object spans = spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            Intrinsics.checkNotNullExpressionValue(spans, "buffer.getSpans(off, off…lickableSpan::class.java)");
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spans;
            if (((clickableSpanArr.length == 0 ? 1 : 0) ^ 1) != 0) {
                if (action == 1) {
                    if ((clickableSpanArr[0] instanceof URLSpan) != null) {
                        spannable = clickableSpanArr[0];
                        if (spannable != null) {
                            URLSpan uRLSpan = (URLSpan) spannable;
                            motionEvent = this.listener;
                            if (motionEvent != null) {
                                Intrinsics.checkNotNull(motionEvent);
                                spannable = uRLSpan.getURL();
                                Intrinsics.checkNotNullExpressionValue(spannable, "url.url");
                                if (motionEvent.onLinkClick(spannable) != null) {
                                    return true;
                                }
                            }
                            clickableSpanArr[0].onClick(textView);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.text.style.URLSpan");
                        }
                    }
                } else if (action == 0) {
                    Selection.setSelection(spannable, spannable.getSpanStart(clickableSpanArr[0]), spannable.getSpanEnd(clickableSpanArr[0]));
                }
                return true;
            }
            Selection.removeSelection(spannable);
        }
        return super.onTouchEvent(textView, spannable, motionEvent);
    }
}
