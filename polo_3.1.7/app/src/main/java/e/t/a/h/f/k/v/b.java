package e.t.a.h.f.k.v;

import android.content.Context;
import android.widget.TextView;
import java.lang.CharSequence;

/* compiled from: SimpleMF.java */
/* loaded from: classes2.dex */
public class b<E extends CharSequence> extends a<TextView, E> {
    public b(Context context) {
        super(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e.t.a.h.f.k.v.a
    public /* bridge */ /* synthetic */ TextView a(Object obj) {
        return a((b<E>) ((CharSequence) obj));
    }

    public TextView a(E e2) {
        TextView textView = new TextView(this.f13624a);
        textView.setText(e2);
        return textView;
    }
}
