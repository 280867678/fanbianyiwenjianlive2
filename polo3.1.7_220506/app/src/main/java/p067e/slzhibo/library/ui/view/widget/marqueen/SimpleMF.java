package p067e.slzhibo.library.ui.view.widget.marqueen;

import android.content.Context;
import android.widget.TextView;
import java.lang.CharSequence;

/* renamed from: e.t.a.h.f.k.v.b */
/* loaded from: classes2.dex */
public class SimpleMF<E extends CharSequence> extends MarqueeFactory<TextView, E> {
    public SimpleMF(Context context) {
        super(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p400v.MarqueeFactory
    /* renamed from: a */
    public /* bridge */ /* synthetic */ TextView mo2052a(Object obj) {
        return m2053a((SimpleMF<E>) ((CharSequence) obj));
    }

    /* renamed from: a */
    public TextView m2053a(E e) {
        TextView textView = new TextView(this.f19692a);
        textView.setText(e);
        return textView;
    }
}
