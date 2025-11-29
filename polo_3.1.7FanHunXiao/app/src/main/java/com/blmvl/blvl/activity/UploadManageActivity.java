package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import com.blmvl.blvl.activity.UploadManageActivity;
import com.blmvl.blvl.adapter.UploadManageAdapter;
import com.blmvl.blvl.event.GetUploadTaskEvent;
import com.blmvl.blvl.service.UploadService;
import com.comod.baselib.util.SpacesItemDecoration;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p112j.UploadManager;
import p067e.p103c.p104a.p113k.JumpUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;
import p522h.p523a.p524a.EventBus;
import p522h.p523a.p524a.Subscribe;

/* loaded from: classes.dex */
public class UploadManageActivity extends AbsActivity implements OnRefreshListener {

    /* renamed from: b */
    public RecyclerView f835b;

    /* renamed from: c */
    public SmartRefreshLayout f836c;

    /* renamed from: d */
    public LinearLayout f837d;

    /* renamed from: e */
    public UploadManageAdapter f838e;

    /* renamed from: f */
    public MultipleStatusLayout f839f;

    /* renamed from: a */
    public static void m20787a(Context context) {
        IntentUtil.m9081a(context, UploadManageActivity.class);
    }

    /* renamed from: G */
    public final void m20789G() {
        try {
            this.f835b = (RecyclerView) findViewById(R.id.recyclerView);
            this.f836c = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
            this.f836c.m18540a(SmartRefreshLayoutUtil.m9579b(this));
            this.f836c.m18537a(this);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
            linearLayoutManager.setOrientation(1);
            this.f835b.setLayoutManager(linearLayoutManager);
            this.f835b.addItemDecoration(new SpacesItemDecoration(0, DpUtil.m9101a(this, 12)));
            this.f839f = (MultipleStatusLayout) findViewById(R.id.multipleStatusLayout);
            this.f837d = (LinearLayout) findViewById(R.id.btn_post_video);
            this.f837d.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.s1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UploadManageActivity.this.m20786a(view);
                }
            });
            this.f839f.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.c.r1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UploadManageActivity.this.m20785b(view);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: N */
    public final void m20788N() {
        try {
            this.f839f.m20141a();
            UploadManager a = UploadService.m20178a();
            if (a == null) {
                startService(new Intent(this, UploadService.class));
            } else {
                this.f838e = new UploadManageAdapter(a);
                this.f835b.setAdapter(this.f838e);
                this.f838e.refreshAddItems(a.m9632a());
            }
            this.f836c.m18524d();
            if (this.f838e.getItemCount() == 0) {
                this.f839f.m20131c();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(@NonNull RefreshLayout jVar) {
        m20788N();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onGetUploadTaskEvent(GetUploadTaskEvent getUploadTaskEvent) {
        try {
            this.f836c.m18551a();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m20788N();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_upload_manage;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_upload_management));
        m20789G();
        EventBus.m309d().m310c(this);
        LogUtil.m9410a("BL_UPLOAD_MANAGE_PAGE");
    }

    /* renamed from: b */
    public /* synthetic */ void m20785b(View view) {
        try {
            if (this.f836c != null) {
                this.f836c.m18551a();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m20786a(View view) {
        JumpUtil.m9417a().m9415a(this);
    }
}
