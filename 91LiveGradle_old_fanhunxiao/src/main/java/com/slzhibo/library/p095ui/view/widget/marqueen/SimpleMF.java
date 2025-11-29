package com.slzhibo.library.p095ui.view.widget.marqueen;

import android.content.Context;
import android.widget.TextView;
import java.lang.CharSequence;

/* renamed from: com.slzhibo.library.ui.view.widget.marqueen.SimpleMF */
public class SimpleMF<E extends CharSequence> extends MarqueeFactory<TextView, E> {
    public SimpleMF(Context context) {
        super(context);
    }

    public TextView generateMarqueeItemView(E e) {
        TextView textView = new TextView(this.mContext);
        textView.setText(e);
        return textView;
    }
}
