package tencent.p316jd;

import android.app.Dialog;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p302j.AppCompatDialogFragment;
import tencent.p676v1.C5708a;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;

/* renamed from: tencent.jd.r0 */
/* loaded from: classes.dex */
public final class HotADDialogFragment extends AppCompatDialogFragment {

    /* renamed from: x0 */
    public static final /* synthetic */ int f11805x0 = 0;

    /* renamed from: u0 */
    public Map<Integer, View> f11806u0 = new LinkedHashMap();

    /* renamed from: v0 */
    public String f11807v0 = "";

    /* renamed from: w0 */
    public String f11808w0 = "";

    @Override // tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        view.setOnClickListener(new View.OnClickListener() { // from class: tencent.jd.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HotADDialogFragment r0Var = HotADDialogFragment.this;
                int i = HotADDialogFragment.f11805x0;
                C5964j.m2153e(r0Var, "this$0");
                C5708a.m2935B0(r0Var.m950K0(), r0Var.f11808w0);
            }
        });
        GlideUtil.m2232c(this, (ImageView) m7722e1(R.id.hot_ad_img), this.f11807v0);
        ((ImageView) m7722e1(R.id.hot_ad_close_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.jd.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HotADDialogFragment r0Var = HotADDialogFragment.this;
                int i = HotADDialogFragment.f11805x0;
                C5964j.m2153e(r0Var, "this$0");
                r0Var.m974Z0(false, false);
            }
        });
    }

    @Override // tencent.p302j.AppCompatDialogFragment, tencent.p768y0.DialogFragment
    /* renamed from: a1 */
    public Dialog mo493a1(Bundle bundle) {
        Dialog a1 = super.mo493a1(bundle);
        C5964j.m2154d(a1, "super.onCreateDialog(savedInstanceState)");
        Window window = a1.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.requestFeature(1);
        }
        return a1;
    }

    /* renamed from: e1 */
    public View m7722e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f11806u0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.f25994P;
        if (view2 == null || (findViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // tencent.p768y0.DialogFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        this.f25976k0 = false;
        Dialog dialog = this.f25981p0;
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Bundle bundle2 = this.f26013f;
        if (bundle2 != null) {
            String string = bundle2.getString("key_activity_param_1");
            String str = "";
            if (string == null) {
                string = str;
            }
            this.f11807v0 = string;
            String string2 = bundle2.getString("key_activity_param_2");
            if (string2 != null) {
                str = string2;
            }
            this.f11808w0 = str;
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: j0 */
    public View mo490j0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C5964j.m2153e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.hot_ad_dialog, viewGroup);
    }

    @Override // tencent.p768y0.DialogFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f11806u0.clear();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        Dialog dialog = this.f25981p0;
        C5964j.m2155c(dialog);
        Window window = dialog.getWindow();
        C5964j.m2155c(window);
        C5964j.m2154d(window, "dialog!!.window!!");
        Point point = new Point();
        Display defaultDisplay = window.getWindowManager().getDefaultDisplay();
        C5964j.m2154d(defaultDisplay, "window.windowManager.defaultDisplay");
        defaultDisplay.getSize(point);
        window.setLayout((int) (point.x * 0.95d), -2);
        window.setGravity(17);
        this.f25992D = true;
    }
}
