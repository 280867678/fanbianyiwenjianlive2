package com.one.cucumber.p292ui.mine.promote;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.ActivityCompat;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.PromoteBadgeAdapter;
import com.one.cucumber.base.BaseCommonActivity;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.PromoBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.loading.PageStatus;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p286f.C8961a;
import com.one.cucumber.p286f.C8964d;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.promote.AsyncTaskC9999a;
import com.one.cucumber.p292ui.promotion.PurPromotionActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10634ao;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.utils.C10723w;
import com.one.cucumber.widget.CommonTitleBar;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.util.Collection;
import org.xutils.common.util.MD5;

/* renamed from: com.one.cucumber.ui.mine.promote.PromoteActivity */
/* loaded from: classes4.dex */
public class PromoteActivity extends BaseCommonActivity {

    /* renamed from: a */
    private static final int f33618a = 1;

    /* renamed from: b */
    private ImageView f33619b;

    /* renamed from: c */
    private TextView f33620c;

    /* renamed from: d */
    private TextView f33621d;

    /* renamed from: e */
    private TextView f33622e;

    /* renamed from: f */
    private PageStatus f33623f;

    /* renamed from: g */
    private boolean f33624g = false;

    /* renamed from: h */
    private PromoteBadgeAdapter f33625h = new PromoteBadgeAdapter();

    /* renamed from: i */
    private String f33626i;

    /* renamed from: j */
    private Bitmap f33627j;

    /* renamed from: a */
    public static void m38495a(Context context) {
        context.startActivity(new Intent(context, PromoteActivity.class));
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected int mo38011a() {
        return C8607R.C8611layout.activity_promote;
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected void mo38006a(@AbstractC0209ag Bundle bundle) {
        super.mo38006a(bundle);
        m41517m();
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: b */
    protected void mo38003b() {
        this.f33619b = (ImageView) findViewById(C8607R.C8610id.iv_qr_code);
        this.f33620c = (TextView) findViewById(C8607R.C8610id.tv_invite_code);
        this.f33621d = (TextView) findViewById(C8607R.C8610id.tv_promote_tips);
        this.f33622e = (TextView) findViewById(C8607R.C8610id.tv_promote_strategy);
        RecyclerView recyclerView = (RecyclerView) findViewById(C8607R.C8610id.recycler_badge);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.ui.mine.promote.PromoteActivity.1

            /* renamed from: b */
            private final int f33629b;

            {
                this.f33629b = PromoteActivity.this.getResources().getDimensionPixelOffset(C8607R.dimen.dp_24);
            }

            @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                rect.top = this.f33629b;
            }
        });
        recyclerView.setAdapter(this.f33625h);
        this.f33623f = PageStatus.with(this).backgroundColor(ContextCompat.getColor(this, C8607R.color.layer_background)).retry(new Runnable() { // from class: com.one.cucumber.ui.mine.promote.-$$Lambda$2OK9hS9X6saWZhZ_MZK53de9XYg
            @Override // java.lang.Runnable
            public final void run() {
                PromoteActivity.this.mo37999d();
            }
        });
        TextView a = CommonTitleBar.m35505a(this, C8607R.string.promote_record, C8607R.color.desc, C8607R.dimen.textSize_14);
        a.setId(C8607R.C8610id.btn_detailed);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(C8607R.dimen.dp_12);
        a.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
        ((CommonTitleBar) findViewById(C8607R.C8610id.title_bar)).m35500d(a);
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: c */
    protected void mo38320c() {
        m41529a(C8607R.C8610id.btn_detailed, C8607R.C8610id.btn_copy_invite_code, C8607R.C8610id.btn_copy_promote_url, C8607R.C8610id.btn_save_qr_code);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: d */
    public void mo37999d() {
        this.f33624g = false;
        this.f33623f.showLoading();
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l == null || TextUtils.isEmpty(l.getMyInviteCode())) {
            m38479n();
            return;
        }
        m38494a(l);
        m38478o();
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected void mo38328a(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.btn_detailed) {
            if (C10537c.m36867b(this)) {
                PurPromotionActivity.m38212a(this);
            }
        } else if (id == C8607R.C8610id.btn_copy_invite_code) {
            C8967c.m41225a(C8987b.C8999d.C9000a.C9011f.C9012a.f29701a);
            C10708m.m36162a(this, this.f33620c.getHint().toString());
            m41527b(C8607R.string.copy_success);
        } else if (id == C8607R.C8610id.btn_copy_promote_url) {
            C8967c.m41225a(C8987b.C8999d.C9000a.C9011f.C9012a.f29703c);
            C8932e.m41311a("我的", C9025c.C9102z.C9115m.f30189a, C9025c.C9102z.C9115m.f30191c);
            C8961a.m41243a().m41238c(C8964d.f29587e);
            C10537c.m36884a(this);
            m41527b(C8607R.string.copy_success);
        } else if (id == C8607R.C8610id.btn_save_qr_code) {
            C8967c.m41225a(C8987b.C8999d.C9000a.C9011f.C9012a.f29702b);
            if (ActivityCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                ActivityCompat.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1000);
                m41527b(C8607R.string.save_no_write_storage_permission);
                return;
            }
            m38475r();
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity, android.support.p019v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @AbstractC0208af String[] strArr, @AbstractC0208af int[] iArr) {
        if (iArr[0] == 0) {
            m38475r();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        m38477p();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.one.cucumber.ui.mine.promote.PromoteActivity$2] */
    /* renamed from: a */
    public void m38494a(UserInfoBean userInfoBean) {
        C10633an a = C10633an.m36595a();
        this.f33622e.setText(C10708m.m36146b(getString(C8607R.string.f_promote_strategy, new Object[]{a.m36553q().getHome_website(), userInfoBean.getMyInviteCode()})));
        this.f33620c.setText(C10708m.m36146b(getString(C8607R.string.f_my_invite_code, new Object[]{userInfoBean.getMyInviteCode()})));
        this.f33620c.setHint(userInfoBean.getMyInviteCode());
        String f = a.m36566f(C8911g.f29030aM);
        if (!TextUtils.isEmpty(f)) {
            this.f33626i = f;
        } else {
            this.f33626i = String.format("%s%s?t=%s", C8915i.m41417a(1007), a.m36566f(C8911g.f29042ac), C10680c.m36274o(userInfoBean.getMyInviteCode() + "||" + userInfoBean.getPkg()));
        }
        new AsyncTask<Void, Integer, Bitmap>() { // from class: com.one.cucumber.ui.mine.promote.PromoteActivity.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public Bitmap doInBackground(Void... voidArr) {
                publishProgress(Integer.valueOf(PromoteActivity.this.m38476q().exists() ? 1 : 0));
                return C10634ao.m36547a(PromoteActivity.this.f33626i, PromoteActivity.this.getResources().getDimensionPixelOffset(C8607R.dimen.dp_100), BitmapFactory.decodeResource(PromoteActivity.this.getResources(), C8607R.mipmap.ic_launcher));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void onProgressUpdate(Integer... numArr) {
                numArr[0].intValue();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void onPostExecute(Bitmap bitmap) {
                PromoteActivity.this.m38477p();
                PromoteActivity.this.f33627j = bitmap;
                PromoteActivity.this.f33619b.setImageBitmap(bitmap);
            }
        }.execute(new Void[0]);
    }

    /* renamed from: n */
    private void m38479n() {
        C8940b.m41304b(C8915i.f29165ah, UserInfoBean.class).m41253a(new RequestCallback<UserInfoBean>() { // from class: com.one.cucumber.ui.mine.promote.PromoteActivity.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<UserInfoBean> baseModel2, boolean z) {
                if (C10708m.m36158a(baseModel2)) {
                    UserInfoBean userInfoBean = baseModel2.dataList.get(0);
                    C10633an.m36595a().m36587a(userInfoBean);
                    PromoteActivity.this.m38494a(userInfoBean);
                    PromoteActivity.this.m38478o();
                    return;
                }
                PromoteActivity.this.f33623f.showLoadFailed();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<UserInfoBean> baseModel2, Throwable th) {
                PromoteActivity.this.f33623f.showLoadFailed();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m38478o() {
        C8940b.m41306a(C8915i.f29338dv, PromoBean.class).m41253a(new RequestCallback<PromoBean>() { // from class: com.one.cucumber.ui.mine.promote.PromoteActivity.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<PromoBean> baseModel2, boolean z) {
                if (C10708m.m36158a(baseModel2)) {
                    PromoteActivity.this.f33624g = true;
                    PromoBean promoBean = baseModel2.dataList.get(0);
                    PromoteActivity.this.f33621d.setText(C10708m.m36146b(PromoteActivity.this.getString(C8607R.string.f_promote_tips, new Object[]{Integer.valueOf(promoBean.getExentionDay())})));
                    PromoteActivity.this.f33625h.mo40618a((Collection) promoBean.getPromoList());
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                PromoteActivity.this.f33623f.hide();
                if (!PromoteActivity.this.f33624g) {
                    PromoteActivity.this.f33623f.showLoadFailed();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m38477p() {
        this.f33619b.setImageBitmap(null);
        C10708m.m36152a(this.f33627j);
        this.f33627j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public File m38476q() {
        String str;
        String str2 = MD5.md5(str) + C10723w.f36402a;
        File c = C10708m.m36143c(str2);
        m41524b("[getQrCodeFile] " + (this.f33626i + C16737c.f52603s + 1 + C16737c.f52603s + getPackageName()) + " >>>>>> " + str2 + " >>> " + c);
        return c;
    }

    /* renamed from: r */
    private void m38475r() {
        m41539a(C8607R.string.saving);
        new AsyncTaskC9999a(this, m38476q(), this.f33626i, new AsyncTaskC9999a.AbstractC10000a() { // from class: com.one.cucumber.ui.mine.promote.PromoteActivity.5
            @Override // com.one.cucumber.p292ui.mine.promote.AsyncTaskC9999a.AbstractC10000a
            /* renamed from: a */
            public void mo38468a() {
                PromoteActivity.this.m41521g();
                PromoteActivity.this.m41527b(C8607R.string.save_qr_code_success);
            }

            @Override // com.one.cucumber.p292ui.mine.promote.AsyncTaskC9999a.AbstractC10000a
            /* renamed from: a */
            public void mo38467a(Exception exc) {
                PromoteActivity.this.m41521g();
                PromoteActivity.this.m41527b(C8607R.string.save_qr_code_failed);
            }
        }).execute(new Void[0]);
    }
}
