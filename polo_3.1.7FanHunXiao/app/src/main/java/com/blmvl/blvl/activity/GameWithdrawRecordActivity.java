package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.GameWithdrawRecordBean;
import com.comod.baselib.util.SpacesItemDecoration;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p107e.GameWithdrawRecordVHDelegate;
import p067e.p103c.p104a.p113k.RecyclerViewHelper;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ObjUtil;

/* loaded from: classes.dex */
public class GameWithdrawRecordActivity extends AbsActivity {

    /* renamed from: b */
    public RecyclerViewHelper f523b;

    /* renamed from: com.blmvl.blvl.activity.GameWithdrawRecordActivity$a */
    /* loaded from: classes.dex */
    public class C0627a extends RecyclerViewHelper {
        public C0627a(Context context, Activity activity) {
            super(context, activity);
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: a */
        public List mo9379a(String str) {
            return !TextUtils.isEmpty(str) ? JSON.parseArray(JSON.parseObject(str).getString(LitePalParser.NODE_LIST), GameWithdrawRecordBean.class) : new ArrayList();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public VHDelegateImpl mo9376b(int i) {
            return new GameWithdrawRecordVHDelegate();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public String mo9377b() {
            return "/api/game/drawList";
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: e */
        public RecyclerView.ItemDecoration mo9369e() {
            return new SpacesItemDecoration(DpUtil.m9101a(GameWithdrawRecordActivity.this, 15));
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: p */
        public String mo9357p() {
            return "getGameWithdrawRecord";
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_withdraw_record));
        this.f523b = new C0627a(this, this);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (ObjUtil.m9224a(this.f523b)) {
            this.f523b.m9392C();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.layout_abs_title_recyclerview_list;
    }
}
