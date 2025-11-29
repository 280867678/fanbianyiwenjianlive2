package tencent.p614t1;

import android.content.Context;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import tencent.p703vs.C5964j;

/* renamed from: tencent.t1.j */
/* loaded from: classes.dex */
public final class AwesomeTwoBtnDialog extends AwesomeDialogBuilder<AwesomeTwoBtnDialog> {

    /* renamed from: f */
    public TextView f20449f = (TextView) m3424a(R.id.btDialogYes);

    /* renamed from: g */
    public TextView f20450g = (TextView) m3424a(R.id.btDialogNo);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwesomeTwoBtnDialog(Context context) {
        super(context);
        C5964j.m2153e(context, UContent.f3484Q);
        RelativeLayout relativeLayout = (RelativeLayout) m3424a(R.id.dialog_body);
        m3422d(true);
    }

    @Override // tencent.p614t1.AwesomeDialogBuilder
    /* renamed from: b */
    public int mo3417b() {
        return R.layout.dialog_two_btn;
    }

    /* renamed from: h */
    public final AwesomeTwoBtnDialog m3416h(String str) {
        C5964j.m2153e(str, "text");
        TextView textView = this.f20450g;
        if (textView != null) {
            C5964j.m2155c(textView);
            textView.setText(str);
            TextView textView2 = this.f20450g;
            C5964j.m2155c(textView2);
            textView2.setVisibility(0);
        }
        return this;
    }

    /* renamed from: i */
    public final AwesomeTwoBtnDialog m3415i(String str) {
        C5964j.m2153e(str, "text");
        TextView textView = this.f20449f;
        if (textView != null) {
            C5964j.m2155c(textView);
            textView.setText(str);
            TextView textView2 = this.f20449f;
            C5964j.m2155c(textView2);
            textView2.setVisibility(0);
        }
        return this;
    }
}
