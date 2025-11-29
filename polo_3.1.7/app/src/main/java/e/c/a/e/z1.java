package e.c.a.e;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.blmvl.blvl.bean.UploadRuleAnswerOptionBean;
import e.c.a.k.n;
import e.f.a.b.d;
import e.f.a.d.f;
import me.pzyhe.gdlrup.R;

/* compiled from: UploadRuleAnswerOptionVHDelegate.java */
/* loaded from: classes.dex */
public class z1 extends d<UploadRuleAnswerOptionBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8307g;

    /* renamed from: h  reason: collision with root package name */
    public CheckBox f8308h;

    public final void b(View view) {
        this.f8307g = (TextView) view.findViewById(R.id.tv_option);
        this.f8308h = (CheckBox) view.findViewById(R.id.checkbox);
        this.f8308h.setEnabled(false);
        this.f8308h.setFocusable(false);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_upload_rule_answer_option;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(UploadRuleAnswerOptionBean uploadRuleAnswerOptionBean, int i2) {
        super.a((z1) uploadRuleAnswerOptionBean, i2);
        if (uploadRuleAnswerOptionBean != null) {
            try {
                this.f8307g.setText(n.a(uploadRuleAnswerOptionBean.getName()));
                if (!uploadRuleAnswerOptionBean.isAnswerCorrect()) {
                    this.f8307g.setTextColor(f.a(b(), R.color.color_ff4a4a));
                    this.f8308h.setButtonDrawable(R.drawable.checkbox_error);
                } else {
                    this.f8307g.setTextColor(f.a(b(), R.color.color_666));
                    this.f8308h.setButtonDrawable(R.drawable.select_checkbox_selector);
                    this.f8308h.setChecked(uploadRuleAnswerOptionBean.isChecked());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
