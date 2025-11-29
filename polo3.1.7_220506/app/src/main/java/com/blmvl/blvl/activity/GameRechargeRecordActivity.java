package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.GameRechargeRecordBean;
import com.comod.baselib.util.SpacesItemDecoration;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p107e.GameRechargeRecordVHDelegate;
import p067e.p103c.p104a.p113k.RecyclerViewHelper;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class GameRechargeRecordActivity extends AbsActivity {

    /* renamed from: b */
    public RecyclerViewHelper f500b;

    /* renamed from: com.blmvl.blvl.activity.GameRechargeRecordActivity$a */
    /* loaded from: classes.dex */
    public class C0619a extends RecyclerViewHelper {
        public C0619a(Context context, Activity activity) {
            super(context, activity);
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: a */
        public List mo9379a(String str) {
            return !TextUtils.isEmpty(str) ? JSON.parseArray(JSON.parseObject(str).getString(LitePalParser.NODE_LIST), GameRechargeRecordBean.class) : new ArrayList();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public VHDelegateImpl mo9376b(int i) {
            return new GameRechargeRecordVHDelegate();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public String mo9377b() {
            return "/api/game/orderList";
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: e */
        public RecyclerView.ItemDecoration mo9369e() {
            return new SpacesItemDecoration(DpUtil.m9101a(GameRechargeRecordActivity.this, 15));
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: p */
        public String mo9357p() {
            return "getGameRechargeRecord";
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_recharge_record));
        this.f500b = new C0619a(this, this);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (ObjUtil.m9224a(this.f500b)) {
            this.f500b.m9392C();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.layout_abs_title_recyclerview_list;
    }
}
