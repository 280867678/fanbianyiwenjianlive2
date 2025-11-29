package com.wasai.apk.dialog;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.p025v4.app.DialogFragment;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.ReportActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.BigUserBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class UserInfoDialogFragment extends DialogFragment {

    /* renamed from: a */
    private ImageView f22153a;

    /* renamed from: b */
    private TextView f22154b;

    /* renamed from: c */
    private TextView f22155c;

    /* renamed from: d */
    private TextView f22156d;

    /* renamed from: e */
    private TextView f22157e;

    /* renamed from: f */
    private TextView f22158f;

    /* renamed from: g */
    private TextView f22159g;

    /* renamed from: h */
    private LinearLayout f22160h;

    /* renamed from: i */
    private TextView f22161i;

    /* renamed from: j */
    private LinearLayout f22162j;

    /* renamed from: k */
    private TextView f22163k;

    /* renamed from: l */
    private TextView f22164l;

    /* renamed from: m */
    private Context f22165m;

    @Override // android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f22165m = getContext();
        View inflate = layoutInflater.inflate(R.layout.dialog_user_info_layout, viewGroup, false);
        m4298a(inflate);
        return inflate;
    }

    /* renamed from: a */
    private void m4298a(View view) {
        final int i;
        this.f22153a = (ImageView) view.findViewById(R.id.head_iv);
        this.f22154b = (TextView) view.findViewById(R.id.nick_tv);
        this.f22155c = (TextView) view.findViewById(R.id.age_tv);
        this.f22156d = (TextView) view.findViewById(R.id.job_tv);
        this.f22157e = (TextView) view.findViewById(R.id.id_card_tv);
        this.f22158f = (TextView) view.findViewById(R.id.location_tv);
        this.f22159g = (TextView) view.findViewById(R.id.sign_tv);
        this.f22160h = (LinearLayout) view.findViewById(R.id.fan_ll);
        this.f22161i = (TextView) view.findViewById(R.id.fan_tv);
        this.f22162j = (LinearLayout) view.findViewById(R.id.gift_ll);
        this.f22163k = (TextView) view.findViewById(R.id.gift_tv);
        this.f22164l = (TextView) view.findViewById(R.id.gift_des_tv);
        TextView textView = (TextView) view.findViewById(R.id.report_tv);
        Bundle arguments = getArguments();
        if (arguments != null && (i = arguments.getInt("actor_id")) > 0) {
            m4299a(i);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.UserInfoDialogFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Intent intent = new Intent(UserInfoDialogFragment.this.f22165m, ReportActivity.class);
                    intent.putExtra("actor_id", i);
                    UserInfoDialogFragment.this.startActivity(intent);
                }
            });
        }
    }

    @Override // android.support.p025v4.app.DialogFragment, android.support.p025v4.app.Fragment
    public void onStart() {
        WindowManager windowManager;
        super.onStart();
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.transparent)));
            DisplayMetrics displayMetrics = new DisplayMetrics();
            if (getActivity() != null && (windowManager = getActivity().getWindowManager()) != null) {
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.gravity = 80;
                attributes.width = -1;
                window.setAttributes(attributes);
            }
        }
    }

    /* renamed from: a */
    private void m4299a(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21917cg).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<BigUserBean>>() { // from class: com.wasai.apk.dialog.UserInfoDialogFragment.2
            /* renamed from: a */
            public void onResponse(BaseResponse<BigUserBean> baseResponse, int i2) {
                BigUserBean bigUserBean;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (bigUserBean = baseResponse.m_object) != null) {
                    String str = bigUserBean.t_handImg;
                    if (!TextUtils.isEmpty(str)) {
                        ImageLoadHelper.m4390c(UserInfoDialogFragment.this.getActivity(), str, UserInfoDialogFragment.this.f22153a);
                    } else {
                        UserInfoDialogFragment.this.f22153a.setImageResource(R.drawable.default_head_img);
                    }
                    UserInfoDialogFragment.this.f22154b.setText(bigUserBean.t_nickName);
                    if (bigUserBean.t_age > 0) {
                        UserInfoDialogFragment.this.f22155c.setText(String.valueOf(bigUserBean.t_age));
                        UserInfoDialogFragment.this.f22155c.setVisibility(0);
                    }
                    if (!TextUtils.isEmpty(bigUserBean.t_vocation)) {
                        UserInfoDialogFragment.this.f22156d.setText(bigUserBean.t_vocation);
                        UserInfoDialogFragment.this.f22156d.setVisibility(0);
                    }
                    UserInfoDialogFragment.this.f22157e.setText(UserInfoDialogFragment.this.f22165m.getResources().getString(R.string.chat_number_one) + bigUserBean.t_idcard);
                    UserInfoDialogFragment.this.f22158f.setText(bigUserBean.t_city);
                    String str2 = bigUserBean.t_autograph;
                    if (!TextUtils.isEmpty(str2)) {
                        UserInfoDialogFragment.this.f22159g.setText(str2);
                    } else {
                        UserInfoDialogFragment.this.f22159g.setText(UserInfoDialogFragment.this.f22165m.getResources().getString(R.string.lazy));
                    }
                    if (bigUserBean.followCount >= 0) {
                        UserInfoDialogFragment.this.f22161i.setText(String.valueOf(bigUserBean.followCount));
                        UserInfoDialogFragment.this.f22160h.setVisibility(0);
                    }
                    if (bigUserBean.t_role == 1) {
                        UserInfoDialogFragment.this.f22164l.setText(UserInfoDialogFragment.this.getText(R.string.gift));
                    } else {
                        UserInfoDialogFragment.this.f22164l.setText(UserInfoDialogFragment.this.getText(R.string.send_gift));
                    }
                    UserInfoDialogFragment.this.f22163k.setText(String.valueOf(bigUserBean.totalMoney));
                    UserInfoDialogFragment.this.f22162j.setVisibility(0);
                }
            }
        });
    }
}
