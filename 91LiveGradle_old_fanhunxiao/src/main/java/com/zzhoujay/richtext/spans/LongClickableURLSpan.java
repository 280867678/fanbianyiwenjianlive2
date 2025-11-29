package com.zzhoujay.richtext.spans;

import android.annotation.SuppressLint;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import com.zzhoujay.richtext.LinkHolder;
import com.zzhoujay.richtext.callback.OnUrlClickListener;
import com.zzhoujay.richtext.callback.OnUrlLongClickListener;

@SuppressLint({"ParcelCreator"})
public class LongClickableURLSpan extends URLSpan implements LongClickableSpan {
    private final LinkHolder linkHolder;
    private final OnUrlClickListener onUrlClickListener;
    private final OnUrlLongClickListener onUrlLongClickListener;

    public LongClickableURLSpan(LinkHolder linkHolder2, OnUrlClickListener onUrlClickListener2, OnUrlLongClickListener onUrlLongClickListener2) {
        super(linkHolder2.getUrl());
        this.onUrlClickListener = onUrlClickListener2;
        this.onUrlLongClickListener = onUrlLongClickListener2;
        this.linkHolder = linkHolder2;
    }

    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.linkHolder.getColor());
        textPaint.setUnderlineText(this.linkHolder.isUnderLine());
    }

    @Override // com.zzhoujay.richtext.spans.Clickable
    public void onClick(View view) {
        OnUrlClickListener onUrlClickListener2 = this.onUrlClickListener;
        if (onUrlClickListener2 == null || !onUrlClickListener2.urlClicked(getURL())) {
            super.onClick(view);
        }
    }

    @Override // com.zzhoujay.richtext.spans.LongClickable
    public boolean onLongClick(View view) {
        OnUrlLongClickListener onUrlLongClickListener2 = this.onUrlLongClickListener;
        return onUrlLongClickListener2 != null && onUrlLongClickListener2.urlLongClick(getURL());
    }
}
