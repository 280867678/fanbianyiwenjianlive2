package cd;

import android.app.ActionBar;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.lang.reflect.Method;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̙̗̖̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22955 {

    /* renamed from: ̖̗̙̖̙̗  reason: not valid java name and contains not printable characters */
    public Method f69629;

    /* renamed from: ̖̗̙̙̙̖  reason: not valid java name and contains not printable characters */
    public ImageView f69630;

    /* renamed from: ̙̖̗̗̙̙  reason: not valid java name and contains not printable characters */
    public Method f69631;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22955(Activity activity) {
        try {
            this.f69629 = ActionBar.class.getDeclaredMethod(CryptoBox.decrypt("8FDA9976A1CB6AD889653C0646514C7CC41FA9C3DDD8FA2C"), Drawable.class);
            this.f69631 = ActionBar.class.getDeclaredMethod(CryptoBox.decrypt("8FDA9976A1CB6AD8436BF586027440F7926F3D4665DE7D94CE6B17078E7D01FA"), Integer.TYPE);
        } catch (NoSuchMethodException unused) {
            View findViewById = activity.findViewById(16908332);
            if (findViewById != null) {
                ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
                if (viewGroup.getChildCount() == 2) {
                    View childAt = viewGroup.getChildAt(0);
                    View childAt2 = childAt.getId() != 16908332 ? childAt : viewGroup.getChildAt(1);
                    if (childAt2 instanceof ImageView) {
                        this.f69630 = (ImageView) childAt2;
                    }
                }
            }
        }
    }
}
