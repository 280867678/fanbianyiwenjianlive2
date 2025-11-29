package e.f.a.e;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.comod.baselib.R$id;
import com.comod.baselib.R$layout;
import e.f.a.d.n;

/* compiled from: CustomToast.java */
/* loaded from: classes.dex */
public class a extends Toast {
    public a(Context context, CharSequence charSequence, int i2, int i3, int i4, int i5) {
        super(context);
        a(context, charSequence, i2, i3, i4, i5);
    }

    public static Toast makeText(Context context, CharSequence charSequence, int i2) {
        return new a(context, charSequence, i2, 80, 0, n.a(context, 50));
    }

    public final void a(Context context, CharSequence charSequence, int i2, int i3, int i4, int i5) {
        View inflate = LayoutInflater.from(context).inflate(R$layout.custom_toast, (ViewGroup) null);
        ((TextView) inflate.findViewById(R$id.tv_content)).setText(charSequence);
        setDuration(i2);
        setGravity(i3, i4, i5);
        setView(inflate);
    }

    public static Toast a(Context context, CharSequence charSequence, int i2) {
        return new a(context, charSequence, i2, 17, 0, 0);
    }
}
