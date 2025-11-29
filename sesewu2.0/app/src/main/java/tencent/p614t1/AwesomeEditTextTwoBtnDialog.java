package tencent.p614t1;

import android.content.Context;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import tencent.p703vs.C5964j;

/* renamed from: tencent.t1.g */
/* loaded from: classes.dex */
public final class AwesomeEditTextTwoBtnDialog extends AwesomeDialogBuilder<AwesomeEditTextTwoBtnDialog> {

    /* renamed from: f */
    public EditText f20444f = (EditText) m3424a(R.id.input_area);

    /* renamed from: g */
    public TextView f20445g = (TextView) m3424a(R.id.btDialogYes);

    /* renamed from: h */
    public TextView f20446h = (TextView) m3424a(R.id.btDialogNo);

    /* compiled from: AwesomeEditTextTwoBtnDialog.kt */
    /* renamed from: tencent.t1.g$a */
    /* loaded from: classes.dex */
    public interface AbstractC5391a {
        /* renamed from: a */
        void mo1748a(String str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwesomeEditTextTwoBtnDialog(Context context) {
        super(context);
        C5964j.m2153e(context, UContent.f3484Q);
        RelativeLayout relativeLayout = (RelativeLayout) m3424a(R.id.dialog_body);
        m3422d(true);
    }

    @Override // tencent.p614t1.AwesomeDialogBuilder
    /* renamed from: b */
    public int mo3417b() {
        return R.layout.dialog_edittext_two_btn;
    }
}
