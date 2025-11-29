package tencent.p614t1;

import android.content.Context;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import tencent.p703vs.C5964j;

/* renamed from: tencent.t1.h */
/* loaded from: classes.dex */
public final class AwesomeOneBtnDialog extends AwesomeDialogBuilder<AwesomeOneBtnDialog> {

    /* renamed from: f */
    public TextView f20447f = (TextView) m3424a(R.id.btDialogOk);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwesomeOneBtnDialog(Context context) {
        super(context);
        C5964j.m2153e(context, UContent.f3484Q);
        RelativeLayout relativeLayout = (RelativeLayout) m3424a(R.id.dialog_body);
    }

    @Override // tencent.p614t1.AwesomeDialogBuilder
    /* renamed from: b */
    public int mo3417b() {
        return R.layout.dialog_one_btn;
    }

    /* renamed from: h */
    public final AwesomeOneBtnDialog m3418h(String str) {
        C5964j.m2153e(str, "text");
        this.f20447f.setText(str);
        this.f20447f.setVisibility(0);
        return this;
    }
}
