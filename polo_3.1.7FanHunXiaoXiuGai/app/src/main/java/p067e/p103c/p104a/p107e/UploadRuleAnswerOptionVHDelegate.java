package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.blmvl.blvl.bean.UploadRuleAnswerOptionBean;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ColorUtil;

/* renamed from: e.c.a.e.z1 */
/* loaded from: classes.dex */
public class UploadRuleAnswerOptionVHDelegate extends VHDelegateImpl<UploadRuleAnswerOptionBean> {

    /* renamed from: g */
    public TextView f12712g;

    /* renamed from: h */
    public CheckBox f12713h;

    /* renamed from: b */
    public final void m9948b(View view) {
        this.f12712g = (TextView) view.findViewById(R.id.tv_option);
        this.f12713h = (CheckBox) view.findViewById(R.id.checkbox);
        this.f12713h.setEnabled(false);
        this.f12713h.setFocusable(false);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_upload_rule_answer_option;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m9948b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(UploadRuleAnswerOptionBean uploadRuleAnswerOptionBean, int i) {
        super.mo9233a((UploadRuleAnswerOptionVHDelegate) uploadRuleAnswerOptionBean, i);
        if (uploadRuleAnswerOptionBean != null) {
            try {
                this.f12712g.setText(CustomWordUtil.m9462a(uploadRuleAnswerOptionBean.getName()));
                if (!uploadRuleAnswerOptionBean.isAnswerCorrect()) {
                    this.f12712g.setTextColor(ColorUtil.m9199a(m9232b(), R.color.color_ff4a4a));
                    this.f12713h.setButtonDrawable(R.drawable.checkbox_error);
                } else {
                    this.f12712g.setTextColor(ColorUtil.m9199a(m9232b(), R.color.color_666));
                    this.f12713h.setButtonDrawable(R.drawable.select_checkbox_selector);
                    this.f12713h.setChecked(uploadRuleAnswerOptionBean.isChecked());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
