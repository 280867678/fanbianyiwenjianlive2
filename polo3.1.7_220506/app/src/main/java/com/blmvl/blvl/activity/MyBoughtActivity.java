package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.bean.VideoBean;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p107e.MyBoughtVHDelegate;
import p067e.p103c.p104a.p113k.RecyclerViewHelper;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ObjUtil;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class MyBoughtActivity extends AbsActivity {

    /* renamed from: b */
    public RecyclerViewHelper f615b;

    /* renamed from: com.blmvl.blvl.activity.MyBoughtActivity$a */
    /* loaded from: classes.dex */
    public class C0644a extends RecyclerViewHelper {
        public C0644a(MyBoughtActivity myBoughtActivity, Context context, Activity activity) {
            super(context, activity);
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: a */
        public List mo9379a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    JSONObject parseObject = JSON.parseObject(str);
                    if (parseObject.containsKey(LitePalParser.NODE_LIST)) {
                        String string = parseObject.getString(LitePalParser.NODE_LIST);
                        if (!TextUtils.isEmpty(string)) {
                            return JSON.parseArray(string, VideoBean.class);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return new ArrayList();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public VHDelegateImpl mo9376b(int i) {
            return new MyBoughtVHDelegate();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public String mo9377b() {
            return "/api/ChargeVideo/maiguo";
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: c */
        public int mo9374c() {
            return R.layout.item_video_mid_video_default;
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: p */
        public String mo9357p() {
            return "getBoughtVideoData";
        }
    }

    /* renamed from: G */
    public final void m21019G() {
        this.f615b = new C0644a(this, this, this);
        this.f615b.m9390E();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_my_bought));
        m21019G();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (ObjUtil.m9224a(this.f615b)) {
            this.f615b.m9392C();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.layout_abs_title_recyclerview_list;
    }
}
