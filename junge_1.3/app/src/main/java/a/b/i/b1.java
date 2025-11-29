package a.b.i;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class b1 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f315a;

    /* renamed from: b  reason: collision with root package name */
    public final View f316b;

    /* renamed from: c  reason: collision with root package name */
    public final TextView f317c;

    /* renamed from: d  reason: collision with root package name */
    public final WindowManager.LayoutParams f318d;

    /* renamed from: e  reason: collision with root package name */
    public final Rect f319e = new Rect();

    /* renamed from: f  reason: collision with root package name */
    public final int[] f320f = new int[2];

    /* renamed from: g  reason: collision with root package name */
    public final int[] f321g = new int[2];

    public b1(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f318d = layoutParams;
        this.f315a = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.f316b = inflate;
        this.f317c = (TextView) inflate.findViewById(R.id.message);
        layoutParams.setTitle(b1.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131820549;
        layoutParams.flags = 24;
    }

    public void a() {
        if (this.f316b.getParent() != null) {
            ((WindowManager) this.f315a.getSystemService("window")).removeView(this.f316b);
        }
    }
}
