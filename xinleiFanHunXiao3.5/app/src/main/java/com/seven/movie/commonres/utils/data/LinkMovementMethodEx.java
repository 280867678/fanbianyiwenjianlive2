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

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/commonres/utils/data/LinkMovementMethodEx;", "Landroid/text/method/LinkMovementMethod;", "listener", "Lcom/seven/movie/commonres/utils/data/LinkClickListener;", "(Lcom/seven/movie/commonres/utils/data/LinkClickListener;)V", "getListener", "()Lcom/seven/movie/commonres/utils/data/LinkClickListener;", "setListener", "onTouchEvent", "", "widget", "Landroid/widget/TextView;", "buffer", "Landroid/text/Spannable;", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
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

    public LinkMovementMethodEx(@NotNull LinkClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(@NotNull TextView widget, @NotNull Spannable buffer, @NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action == 1 || action == 0) {
            float x = event.getX();
            float y = event.getY();
            float totalPaddingLeft = x - widget.getTotalPaddingLeft();
            float totalPaddingTop = y - widget.getTotalPaddingTop();
            float scrollX = totalPaddingLeft + widget.getScrollX();
            float scrollY = totalPaddingTop + widget.getScrollY();
            Layout layout = widget.getLayout();
            Intrinsics.checkNotNullExpressionValue(layout, "widget.layout");
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical((int) scrollY), scrollX);
            Object[] spans = buffer.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            Intrinsics.checkNotNullExpressionValue(spans, "buffer.getSpans(off, off…lickableSpan::class.java)");
            Object[] objArr = (ClickableSpan[]) spans;
            if (!(objArr.length == 0)) {
                if (action == 1) {
                    if (objArr[0] instanceof URLSpan) {
                        ClickableSpan clickableSpan = objArr[0];
                        if (clickableSpan != null) {
                            URLSpan uRLSpan = (URLSpan) clickableSpan;
                            LinkClickListener linkClickListener = this.listener;
                            if (linkClickListener != null) {
                                Intrinsics.checkNotNull(linkClickListener);
                                String url = uRLSpan.getURL();
                                Intrinsics.checkNotNullExpressionValue(url, "url.url");
                                if (linkClickListener.onLinkClick(url)) {
                                    return true;
                                }
                            }
                            objArr[0].onClick(widget);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.text.style.URLSpan");
                        }
                    }
                } else if (action == 0) {
                    Selection.setSelection(buffer, buffer.getSpanStart(objArr[0]), buffer.getSpanEnd(objArr[0]));
                }
                return true;
            }
            Selection.removeSelection(buffer);
        }
        return super.onTouchEvent(widget, buffer, event);
    }
}
