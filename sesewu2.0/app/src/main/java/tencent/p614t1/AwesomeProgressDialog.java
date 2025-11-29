package tencent.p614t1;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import tencent.p179f0.ContextCompat;
import tencent.p703vs.C5964j;

/* renamed from: tencent.t1.i */
/* loaded from: classes.dex */
public final class AwesomeProgressDialog extends AwesomeDialogBuilder<AwesomeProgressDialog> {

    /* renamed from: f */
    public ProgressBar f20448f = (ProgressBar) m3424a(R.id.dialog_progress_bar);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwesomeProgressDialog(Context context) {
        super(context);
        C5964j.m2153e(context, UContent.f3484Q);
        RelativeLayout relativeLayout = (RelativeLayout) m3424a(R.id.dialog_body);
        Drawable indeterminateDrawable = this.f20448f.getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            Context context2 = this.f20443e;
            C5964j.m2155c(context2);
            Object obj = ContextCompat.f8603a;
            indeterminateDrawable.setColorFilter(context2.getColor(R.color.white), PorterDuff.Mode.SRC_IN);
        }
    }

    @Override // tencent.p614t1.AwesomeDialogBuilder
    /* renamed from: b */
    public int mo3417b() {
        return R.layout.dialog_progress;
    }
}
