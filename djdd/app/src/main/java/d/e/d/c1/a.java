package d.e.d.c1;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.widget.EditText;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.b;
import com.duoduo.util.h;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.p0;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.e;
import d.e.d.o;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FeedbackFragment.java */
/* loaded from: classes.dex */
public class a extends e implements View.OnClickListener {
    private static final String D0 = "FeedbackFragment";
    private EditText B0;
    private EditText C0;

    public a() {
        this.f0 = k0.b((int) R.string.settings_feedback);
    }

    private void E0() {
        if (!NetworkStateUtil.l()) {
            n0.a(k0.b((int) R.string.mine_no_net_tips));
            return;
        }
        String obj = this.B0.getText().toString();
        if (k0.e(obj)) {
            n0.a(k0.b((int) R.string.settings_input_fb_content));
            return;
        }
        String obj2 = this.C0.getText().toString();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("AppId", 100);
            jSONObject.put("SVer", b.VERSION_NAME);
            jSONObject.put("Ver", b.VERSION_CODE);
            jSONObject.put("OSVer", h.OS_VERSION);
            jSONObject.put("Brand", h.BRAND);
            jSONObject.put("Network", NetworkStateUtil.f());
            jSONObject.put("YYS", NetworkStateUtil.g());
            jSONObject.put("Msg", obj);
            jSONObject.put("Contact", obj2);
            jSONObject.put("Device", h.MODEL_NAME);
            jSONObject.put("Uid", h.DEVICE_ID);
            jSONObject.put("Channel", b.UMENG_CHANNEL);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        p0.a("fb", jSONObject);
        n0.a(k0.b((int) R.string.settings_feedback_suc));
        o.b(b());
    }

    @Override // d.e.d.h1.e
    protected void A0() {
        this.w0.setVisibility(0);
    }

    @Override // d.e.d.h1.e
    protected void C0() {
        o.b(b());
    }

    public final void a0() {
        a.super.a0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        super.d(view);
        this.B0 = (EditText) view.findViewById(R.id.et_fb_content);
        this.C0 = (EditText) view.findViewById(R.id.et_fb_contact);
        view.findViewById(R.id.tv_btn_submit).setOnClickListener(this);
        view.findViewById(R.id.tv_btn_normal_qa).setOnClickListener(this);
        RootActivity.a(view);
    }

    @Override // d.e.d.h1.c
    public void g(int i2) {
        super.g(i2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.tv_btn_normal_qa) {
            FragmentActivity b2 = b();
            String b3 = k0.b((int) R.string.settings_faq);
            o.a(b2, b3, d.e.b.a.d() + "/content/qa.html");
        } else if (id == R.id.tv_btn_submit) {
            E0();
        }
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_settings_feedback;
    }
}
