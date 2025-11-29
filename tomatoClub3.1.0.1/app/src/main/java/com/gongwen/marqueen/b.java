package com.gongwen.marqueen;

import android.content.Context;
import android.widget.TextView;
import java.lang.CharSequence;

/* compiled from: SimpleMF.java */
/* loaded from: classes.dex */
public class b<E extends CharSequence> extends a<TextView, E> {
    public b(Context context) {
        super(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.gongwen.marqueen.a
    public /* bridge */ /* synthetic */ TextView a(Object obj) {
        return a((b<E>) ((CharSequence) obj));
    }

    public TextView a(E e) {
        TextView textView = new TextView(this.a);
        textView.setText(e);
        return textView;
    }
}
