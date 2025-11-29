package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.HelpCenterActivity;
import com.blmvl.blvl.bean.CommonProblemBean;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p107e.HelpCenterVHDelegate;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.RecyclerViewHelper;
import p067e.p103c.p104a.p113k.SpUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.ObjUtil;

/* loaded from: classes.dex */
public class HelpCenterActivity extends AbsActivity {

    /* renamed from: b */
    public TextView f525b;

    /* renamed from: c */
    public TextView f526c;

    /* renamed from: d */
    public RecyclerViewHelper f527d;

    /* renamed from: com.blmvl.blvl.activity.HelpCenterActivity$a */
    /* loaded from: classes.dex */
    public class C0628a extends RecyclerViewHelper {
        public C0628a(HelpCenterActivity helpCenterActivity, Context context, Activity activity) {
            super(context, activity);
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: a */
        public List mo9379a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return JSON.parseArray(str, CommonProblemBean.class);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return new ArrayList();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public VHDelegateImpl mo9376b(int i) {
            return new HelpCenterVHDelegate();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public String mo9377b() {
            return "/api/helper/list";
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: p */
        public String mo9357p() {
            return "getHelpData";
        }
    }

    /* renamed from: a */
    public static void m21108a(Context context) {
        IntentUtil.m9081a(context, HelpCenterActivity.class);
    }

    /* renamed from: G */
    public final void m21109G() {
        this.f526c = (TextView) findViewById(R.id.btn_game_customer_service);
        this.f525b = (TextView) findViewById(R.id.btn_contact);
        this.f526c.setVisibility(8);
        this.f525b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HelpCenterActivity.this.m21107a(view);
            }
        });
        if (SpUtil.m9573D().m9574C() == 1) {
            this.f526c.setVisibility(0);
            this.f526c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HelpCenterActivity.this.m21106b(view);
                }
            });
        }
        this.f527d = new C0628a(this, this, this);
    }

    /* renamed from: b */
    public /* synthetic */ void m21106b(View view) {
        CustomerServiceActivity.m21188a(this, 1);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (ObjUtil.m9224a(this.f527d)) {
            this.f527d.m9392C();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_help_center;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_online_customer_service));
        m21109G();
        LogUtil.m9410a("BL_HELP_CENTER_PAGE");
    }

    /* renamed from: a */
    public /* synthetic */ void m21107a(View view) {
        CustomerServiceActivity.m21188a(this, 0);
    }
}
