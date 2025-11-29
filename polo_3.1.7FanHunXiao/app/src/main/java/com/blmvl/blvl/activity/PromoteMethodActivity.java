package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.activity.PromoteMethodActivity;
import com.blmvl.blvl.adapter.PromoteMethodAdapter;
import com.blmvl.blvl.bean.PromoteMethodItem;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p248k.p249a.ImmersionBar;

/* loaded from: classes.dex */
public class PromoteMethodActivity extends AbsActivity {

    /* renamed from: b */
    public RecyclerView f681b;

    /* renamed from: c */
    public LinearLayout f682c;

    /* renamed from: a */
    public static void m20962a(Context context) {
        context.startActivity(new Intent(context, PromoteMethodActivity.class));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5070c(false);
        b.m5072c(R.color.white);
        b.m5045w();
    }

    /* renamed from: G */
    public final void m20963G() {
        try {
            this.f681b = (RecyclerView) findViewById(R.id.recyclerView);
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
            linearLayoutManager.setOrientation(1);
            this.f681b.setLayoutManager(linearLayoutManager);
            PromoteMethodAdapter promoteMethodAdapter = new PromoteMethodAdapter();
            this.f681b.setAdapter(promoteMethodAdapter);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < 6; i++) {
                PromoteMethodItem promoteMethodItem = new PromoteMethodItem();
                if (i == 0) {
                    promoteMethodItem.setTitle("通過微信群分享");
                    promoteMethodItem.setDesc("把推廣二維碼或者邀請鏈接分享到微信基友群通過微信群分享");
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(Integer.valueOf((int) R.mipmap.ic_wechat));
                    promoteMethodItem.setIcons(arrayList2);
                } else if (i == 1) {
                    promoteMethodItem.setTitle("通過QQ群分享");
                    promoteMethodItem.setDesc("把推廣二維碼或者邀請鏈接分享到QQ基友群");
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(Integer.valueOf((int) R.mipmap.ic_qq));
                    promoteMethodItem.setIcons(arrayList3);
                } else if (i == 2) {
                    promoteMethodItem.setTitle("通過微信、QQ好友分享");
                    promoteMethodItem.setDesc("把推廣二維碼或者邀請鏈接發送給好基友分享");
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(Integer.valueOf((int) R.mipmap.ic_wechat));
                    arrayList4.add(Integer.valueOf((int) R.mipmap.ic_qq));
                    promoteMethodItem.setIcons(arrayList4);
                } else if (i == 3) {
                    promoteMethodItem.setTitle("通過附近的人分享");
                    promoteMethodItem.setDesc("可以通過QQ附近的人、陌陌、探探、Soul等推廣");
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(Integer.valueOf((int) R.mipmap.ic_soul));
                    arrayList5.add(Integer.valueOf((int) R.mipmap.ic_momo));
                    arrayList5.add(Integer.valueOf((int) R.mipmap.ic_tantan));
                    arrayList5.add(Integer.valueOf((int) R.mipmap.ic_qq));
                    promoteMethodItem.setIcons(arrayList5);
                } else if (i == 4) {
                    promoteMethodItem.setTitle("通過百度貼吧、各大論壇推廣");
                    promoteMethodItem.setDesc("把二維碼圖片分享到貼吧及各大論壇社區");
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(Integer.valueOf((int) R.mipmap.ic_tieba));
                    promoteMethodItem.setIcons(arrayList6);
                } else {
                    promoteMethodItem.setTitle("通過新聞APP推廣");
                    promoteMethodItem.setDesc("可以通過網易新聞、今日頭條、皮皮蝦等新聞APP評論區推廣您的二維碼或鏈接");
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(Integer.valueOf((int) R.mipmap.ic_wangyi));
                    promoteMethodItem.setIcons(arrayList7);
                }
                arrayList.add(promoteMethodItem);
            }
            promoteMethodAdapter.addItems(arrayList);
            ImageView imageView = (ImageView) findViewById(R.id.img_back);
            TextView textView = (TextView) findViewById(R.id.tv_title);
            this.f682c = (LinearLayout) findViewById(R.id.layout_go_promote);
            this.f682c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.s0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PromoteMethodActivity.this.m20961a(view);
                }
            });
            LogUtil.m9410a("BL_PROMOTE_METHOD_PAGE");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_promote_method;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m20963G();
    }

    /* renamed from: a */
    public /* synthetic */ void m20961a(View view) {
        finish();
    }
}
