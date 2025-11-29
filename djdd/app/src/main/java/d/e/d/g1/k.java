package d.e.d.g1;

import android.app.DatePickerDialog;
import android.graphics.Bitmap;
import android.text.ClipboardManager;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.duoduo.ui.widgets.RoundImageView;
import com.duoduo.util.a0;
import com.duoduo.util.i;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.w0.l;
import com.duoduo.util.w0.o;
import com.shoujiduoduo.dj.R;
import d.e.b.f.x;
import d.e.b.g.q;
import d.e.d.u0.b;
import g.s;
import java.io.File;
import java.io.IOException;
import java.util.Calendar;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: UGCEditUserInfoFragment.java */
/* loaded from: classes.dex */
public class k extends d.e.d.h1.e implements View.OnClickListener {
    private static final String Q0 = "UGCEditUserInfoFragment";
    private EditText B0;
    private TextView C0;
    private TextView D0;
    private EditText E0;
    private RadioGroup F0;
    private RadioButton G0;
    private RadioButton H0;
    private View I0;
    private TextView J0;
    private ProgressBar K0;
    private int L0 = -1;
    private String M0 = null;
    private String N0 = null;
    private RoundImageView O0;
    private String P0;

    /* compiled from: UGCEditUserInfoFragment.java */
    /* loaded from: classes.dex */
    class a implements RadioGroup.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i2) {
            switch (i2) {
                case R.id.rb_sex_female /* 2131297038 */:
                    k.this.L0 = 0;
                    return;
                case R.id.rb_sex_male /* 2131297039 */:
                    k.this.L0 = 1;
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: UGCEditUserInfoFragment.java */
    /* loaded from: classes.dex */
    class b implements a0.f {
        b() {
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            k.this.J0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UGCEditUserInfoFragment.java */
    /* loaded from: classes.dex */
    public class c implements b.AbstractC0255b {
        c() {
        }

        @Override // d.e.d.u0.b.AbstractC0255b
        public void a(int i2, Bitmap bitmap) {
            if (i2 == 0 && bitmap != null) {
                String str = i.a(11) + "TempHeader.jpg";
                d.e.d.u0.b.a(str, bitmap);
                k.this.a(str, bitmap);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UGCEditUserInfoFragment.java */
    /* loaded from: classes.dex */
    public class e implements b.AbstractC0255b {
        e() {
        }

        @Override // d.e.d.u0.b.AbstractC0255b
        public void a(int i2, Bitmap bitmap) {
            if (i2 != 0 || bitmap == null) {
                n0.a(k0.b((int) R.string.ui_sel_pic_fail) + i2);
                return;
            }
            String str = i.a(11) + "UserPhoto.jpg";
            d.e.d.u0.b.a(str, bitmap);
            k.this.M0 = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UGCEditUserInfoFragment.java */
    /* loaded from: classes.dex */
    public class f implements b.AbstractC0255b {
        f() {
        }

        @Override // d.e.d.u0.b.AbstractC0255b
        public void a(int i2, Bitmap bitmap) {
            if (i2 != 0 || bitmap == null) {
                n0.a(k0.b((int) R.string.ugc_sel_bgpic_fail) + i2);
                return;
            }
            String str = i.a(11) + "BgCover.jpg";
            d.e.d.u0.b.a(str, bitmap);
            k.this.N0 = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UGCEditUserInfoFragment.java */
    /* loaded from: classes.dex */
    public class g implements DatePickerDialog.OnDateSetListener {
        g() {
        }

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(DatePicker datePicker, int i2, int i3, int i4) {
            StringBuilder sb;
            String str;
            int i5 = i3 + 1;
            if (i5 < 10) {
                sb = new StringBuilder();
                sb.append("0");
            } else {
                sb = new StringBuilder();
                sb.append("");
            }
            sb.append(i5);
            String sb2 = sb.toString();
            if (i4 < 10) {
                str = "0" + i4;
            } else {
                str = "" + i4;
            }
            k.this.C0.setText(i2 + "-" + sb2 + "-" + str);
        }
    }

    public k() {
        this.f0 = k0.b((int) R.string.ugc_edit_info);
    }

    private void E0() {
        ((ClipboardManager) b().getSystemService("clipboard")).setText("" + q.k().f8059c.f3717a);
        n0.a(k0.b((int) R.string.ugc_copy_suc));
    }

    private void F0() {
        d.e.d.u0.b.a().a(b(), 1, 1, 500, 500, new f());
    }

    private void G0() {
        d.e.d.u0.b.a().a(b(), 1, 1, 200, 200, new e());
    }

    private void H0() {
        Calendar instance = Calendar.getInstance();
        new DatePickerDialog(b(), new g(), instance.get(1), instance.get(2), instance.get(5)).show();
    }

    private void I0() {
        d.e.d.u0.b.a().a(b(), 1, 1, 200, 200, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0() {
        if (q.k().f8059c.f3725i < 5) {
            n0.a(n0.e.Warning, com.duoduo.util.g.TIP_NO_UPLOAD_ACCESS);
            return;
        }
        String trim = this.B0.getText().toString().trim();
        String obj = this.E0.getText().toString();
        String charSequence = this.C0.getText().toString();
        if (!k0.a(k0.b((int) R.string.ugc_name), trim, 1, 15) || !k0.a(k0.b((int) R.string.ugc_desc), obj, 1, 300)) {
            return;
        }
        if (k0.c(trim)) {
            n0.b(n0.e.Warning, "姓名不能包含\\/:*?\"<>|");
        } else if (k0.f(trim)) {
            n0.b(n0.e.Warning, com.duoduo.util.g.TIP_USERNAME_IS_ILLEGAL);
        } else if (k0.d(obj)) {
            n0.b(n0.e.Warning, com.duoduo.util.g.TIP_DESC_IS_ILLEGAL);
        } else if (this.L0 == -1) {
            n0.c(k0.b((int) R.string.ugc_sel_gender));
        } else {
            s.a aVar = new s.a();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("Id", q.k().f8059c.f3717a);
                jSONObject.put(d.e.b.e.c.NAME, trim);
                jSONObject.put("Intro", obj);
                jSONObject.put("Birthday", charSequence);
                jSONObject.put("Gender", this.L0);
                jSONObject.put("Session", q.k().f8059c.f3719c);
                aVar.a("data", com.duoduo.util.s0.c.h(jSONObject.toString()));
                aVar.a("act", "edt");
                com.duoduo.util.q.a(d.e.b.c.D(), aVar, new h(trim, charSequence, obj));
                this.I0.setVisibility(0);
            } catch (Exception e2) {
                n0.a(k0.b((int) R.string.ugc_message_err_tips) + e2.getMessage());
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_user_birthday /* 2131296450 */:
                H0();
                return;
            case R.id.btn_user_id /* 2131296451 */:
                E0();
                return;
            case R.id.iv_user_header /* 2131296745 */:
                I0();
                return;
            case R.id.tv_btn_submit /* 2131297364 */:
                if (!q.k().f8059c.f3720d.equals(this.B0.getText().toString().trim())) {
                    a0.a(b(), k0.b((int) R.string.ugc_edit_name_tips), k0.b((int) R.string.ugc_edit_name), new b(), k0.b((int) R.string.alert_dialog_cancel), null, true);
                    return;
                } else {
                    J0();
                    return;
                }
            case R.id.tv_user_cover /* 2131297483 */:
                F0();
                return;
            case R.id.tv_user_pic /* 2131297491 */:
                G0();
                return;
            default:
                return;
        }
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_ugc_userinfo;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        this.I0 = view.findViewById(R.id.state_loading);
        this.J0 = (TextView) view.findViewById(R.id.tv_progress);
        this.K0 = (ProgressBar) view.findViewById(R.id.pb_progress);
        this.B0 = (EditText) view.findViewById(R.id.et_user_name);
        this.C0 = (TextView) view.findViewById(R.id.btn_user_birthday);
        this.E0 = (EditText) view.findViewById(R.id.et_user_intro);
        this.D0 = (TextView) view.findViewById(R.id.btn_user_id);
        this.O0 = (RoundImageView) view.findViewById(R.id.iv_user_header);
        this.O0.setOnClickListener(this);
        this.F0 = (RadioGroup) view.findViewById(R.id.rg_sex);
        this.G0 = (RadioButton) view.findViewById(R.id.rb_sex_male);
        this.H0 = (RadioButton) view.findViewById(R.id.rb_sex_female);
        this.F0.setOnCheckedChangeListener(new a());
        if (q.k().f8059c.f3722f == 1) {
            this.G0.setChecked(true);
        } else if (q.k().f8059c.f3722f == 0) {
            this.H0.setChecked(true);
        }
        this.D0.setOnClickListener(this);
        this.D0.setText(String.format(k0.b((int) R.string.ugc_click_copy), Integer.valueOf(q.k().f8059c.f3717a)));
        this.B0.setText(q.k().f8059c.f3720d);
        if (!k0.e(q.k().f8059c.r)) {
            this.E0.setText(q.k().f8059c.r);
        }
        if (!k0.e(q.k().f8059c.q)) {
            this.C0.setText(q.k().f8059c.q);
        }
        if (!k0.e(q.k().f8059c.f3723g)) {
            com.duoduo.util.u0.b.c(q.k().f8059c.b(), this.O0, R.drawable.default_user_page_cover);
        } else {
            this.O0.setImageResource(R.drawable.default_user_page_cover);
        }
        this.C0.setOnClickListener(this);
        view.findViewById(R.id.tv_user_pic).setOnClickListener(this);
        view.findViewById(R.id.tv_user_cover).setOnClickListener(this);
        view.findViewById(R.id.tv_btn_submit).setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UGCEditUserInfoFragment.java */
    /* loaded from: classes.dex */
    public class d implements com.duoduo.util.w0.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Bitmap f8544a;

        d(Bitmap bitmap) {
            this.f8544a = bitmap;
        }

        @Override // com.duoduo.util.w0.c
        public void a(IOException iOException) {
            com.duoduo.util.v0.a.a(k.Q0, iOException.getMessage());
            k.this.I0.setVisibility(8);
            n0.c(String.format(k0.b((int) R.string.ugc_update_header_fail_tips), iOException.getMessage()));
        }

        @Override // com.duoduo.util.w0.c
        public void a(int i2, int i3) {
            String b2 = k0.b((int) R.string.ugc_post_prog_tips);
            double d2 = i2;
            double d3 = i3;
            Double.isNaN(d2);
            Double.isNaN(d3);
            String format = String.format(b2, com.duoduo.util.c.b(i2), com.duoduo.util.c.b(i3), Integer.valueOf((int) ((d2 / d3) * 100.0d)));
            com.duoduo.util.v0.a.a(k.Q0, format);
            k.this.K0.setProgress((i2 * 100) / i3);
            k.this.J0.setText(format);
        }

        @Override // com.duoduo.util.w0.c
        public void a(int i2, String str) {
            com.duoduo.util.v0.a.a(k.Q0, str);
            try {
                String c2 = com.duoduo.util.s0.c.c(str);
                if (c2 != null) {
                    JSONObject jSONObject = new JSONObject(c2);
                    if (!jSONObject.has("RetCode") || jSONObject.getInt("RetCode") != 200) {
                        n0.d(k0.b((int) R.string.ugc_update_header_fail) + c2);
                    } else {
                        q.k().f8059c.f3723g = jSONObject.optString("IconUrl");
                        k.this.O0.setImageBitmap(this.f8544a);
                        d.e.b.a.IsNeedRefreshUserInfo = true;
                        i.b.a.c.e().c(new x(d.e.b.f.h.UserInfoChanged, 1));
                        n0.d(k0.b((int) R.string.ugc_update_header_suc));
                    }
                } else {
                    n0.d(k0.b((int) R.string.ugc_update_header_fail) + str);
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
                com.duoduo.util.v0.a.a(k.Q0, "未知错误：" + str);
            }
            k.this.I0.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UGCEditUserInfoFragment.java */
    /* loaded from: classes.dex */
    public class h implements o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f8549a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f8550b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f8551c;

        h(String str, String str2, String str3) {
            this.f8549a = str;
            this.f8550b = str2;
            this.f8551c = str3;
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.v0.a.a(k.Q0, iOException.getMessage());
            k.this.I0.setVisibility(8);
            n0.c(String.format(k0.b((int) R.string.ugc_edit_info_fail_tips), iOException.getMessage()));
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            com.duoduo.util.v0.a.a(k.Q0, str);
            String e2 = com.duoduo.util.s0.c.e(str);
            if (e2 != null) {
                l a2 = l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    q.k().f8059c.f3720d = this.f8549a;
                    q.k().f8059c.f3722f = k.this.L0;
                    q.k().f8059c.q = this.f8550b;
                    q.k().f8059c.r = this.f8551c;
                    d.e.b.a.IsNeedRefreshUserInfo = true;
                    com.duoduo.util.q.a(a2.f5080b, (int) R.string.ugc_post_edit_suc);
                    d.e.d.o.a(k.this.b(), 3, 1);
                    i.b.a.c.e().c(new x(d.e.b.f.h.UserInfoChanged, 1));
                } else if (i3 == 201) {
                    com.duoduo.util.q.a(a2.f5080b, (int) R.string.ugc_post_suc);
                    d.e.d.o.a(k.this.b(), 3, 1);
                } else {
                    com.duoduo.util.q.a(a2.f5079a + " : " + a2.f5080b, (int) R.string.ugc_edit_fail);
                }
            } else {
                n0.c(k0.b((int) R.string.ugc_edit_fail) + str);
            }
            k.this.I0.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Bitmap bitmap) {
        if (q.k().f8059c.f3725i == -1) {
            n0.a("您暂时无法修改头像");
            return;
        }
        HashMap hashMap = new HashMap();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", q.k().f8059c.f3717a);
            jSONObject.put("OpenId", q.k().f8059c.f3718b);
            hashMap.put("act", "chicon");
            hashMap.put("data", com.duoduo.util.s0.c.h(jSONObject.toString()));
            HashMap hashMap2 = new HashMap();
            if (!k0.e(str)) {
                File file = new File(str);
                try {
                    if (file.exists()) {
                        hashMap2.put("CoverData", file);
                    } else {
                        return;
                    }
                } catch (SecurityException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            com.duoduo.util.q.c(d.e.b.c.C(), hashMap, hashMap2, new d(bitmap));
            this.I0.setVisibility(0);
        } catch (Exception e3) {
            n0.a(k0.b((int) R.string.ugc_message_err_tips) + e3.getMessage());
        }
    }
}
