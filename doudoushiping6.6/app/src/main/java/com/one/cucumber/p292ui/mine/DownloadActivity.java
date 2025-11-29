package com.one.cucumber.p292ui.mine;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.os.Environment;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.widget.NestedScrollView;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.blankj.utilcode.util.C3607a;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8614a;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.DownloadHolder;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.download.PayDownloadEvent;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.DownloadActivity;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.VideoLocalPlayActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10712p;
import com.one.cucumber.utils.C10723w;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.video.C10833i;
import com.one.cucumber.widget.C11042g;
import de.greenrobot.event.EventBus;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jaygoo.library.m3u8downloader.C18702e;
import jaygoo.library.m3u8downloader.p476b.C18691e;
import org.xutils.C21620x;
import org.xutils.DbManager;
import org.xutils.p603ex.DbException;

/* renamed from: com.one.cucumber.ui.mine.DownloadActivity */
/* loaded from: classes4.dex */
public class DownloadActivity extends BaseActivity {

    /* renamed from: a */
    private TextView f32909a;

    /* renamed from: b */
    private LinearLayout f32910b;

    /* renamed from: c */
    private View f32911c;

    /* renamed from: d */
    private TextView f32912d;

    /* renamed from: e */
    private TextView f32913e;

    /* renamed from: f */
    private RecyclerView f32914f;

    /* renamed from: g */
    private TextView f32915g;

    /* renamed from: h */
    private NestedScrollView f32916h;

    /* renamed from: i */
    private DbManager f32917i;

    /* renamed from: j */
    private List<C9988c> f32918j;

    /* renamed from: k */
    private C9848b f32919k;

    /* renamed from: l */
    private boolean f32920l;

    /* renamed from: m */
    private boolean f32921m;

    /* renamed from: n */
    private int f32922n;

    /* renamed from: o */
    private C9989d f32923o;

    /* renamed from: p */
    private Gloading.Holder f32924p;

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_download;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.tv_edit, C8607R.C8610id.tv_check_all, C8607R.C8610id.tv_delete);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32909a = (TextView) findViewById(C8607R.C8610id.tv_edit);
        this.f32910b = (LinearLayout) findViewById(C8607R.C8610id.ll_edit);
        this.f32911c = findViewById(C8607R.C8610id.view_all);
        this.f32912d = (TextView) findViewById(C8607R.C8610id.tv_check_all);
        this.f32913e = (TextView) findViewById(C8607R.C8610id.tv_delete);
        this.f32914f = (RecyclerView) findViewById(C8607R.C8610id.lv_download);
        this.f32915g = (TextView) findViewById(C8607R.C8610id.tv_storage);
        this.f32916h = (NestedScrollView) findViewById(C8607R.C8610id.nestedScrollView);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_edit) {
            this.f32920l = !this.f32920l;
            if (this.f32920l) {
                C8932e.m41311a("我的", C9025c.C9102z.C9105c.f30084a, C9025c.C9102z.C9105c.f30085b);
            } else {
                C8932e.m41311a("我的", C9025c.C9102z.C9105c.f30084a, C9025c.C9102z.C9105c.f30089f);
            }
            m39066f();
            m39064g();
        } else if (id == C8607R.C8610id.tv_check_all) {
            this.f32921m = !this.f32921m;
            List<C9988c> list = this.f32918j;
            if (!(list == null || list.size() == 0)) {
                for (int i = 0; i < this.f32918j.size(); i++) {
                    this.f32918j.get(i).setChecked(this.f32921m);
                }
                this.f32919k.notifyDataSetChanged();
            }
            if (this.f32921m) {
                this.f32912d.setText(getString(C8607R.string.txt_cancel_check_all));
                C8932e.m41311a("我的", C9025c.C9102z.C9105c.f30084a, C9025c.C9102z.C9105c.f30087d);
            } else {
                this.f32912d.setText(getString(C8607R.string.txt_check_all));
            }
            m39060i();
            m39075b();
        } else if (id == C8607R.C8610id.tv_delete && m39084a()) {
            C8932e.m41311a("我的", C9025c.C9102z.C9105c.f30084a, C9025c.C9102z.C9105c.f30088e);
            m39057k();
        }
    }

    /* renamed from: c */
    private void m39072c() {
        String a = C10724x.m35999a(Environment.getExternalStorageDirectory().getFreeSpace() / 1024);
        String a2 = C10724x.m35999a(Environment.getExternalStorageDirectory().getTotalSpace() / 1024);
        TextView textView = this.f32915g;
        textView.setText(Html.fromHtml(String.format(getString(C8607R.string.txt_storage_used) + " <font color=\"#dcb182\">%1$s</font>," + getString(C8607R.string.txt_storage_free) + " <font color=\"#dcb182\">%2$s</font>", a, a2)));
    }

    /* renamed from: a */
    private void m39081a(PayDownloadEvent payDownloadEvent) {
        C9988c cVar = payDownloadEvent.downloadInfo;
        int i = C98466.f32930a[cVar.getState().ordinal()];
        if (i == 1) {
            m39083a(cVar.getDownId(), 1);
            C8932e.m41311a("我的", C9025c.C9102z.C9105c.f30084a, C9025c.C9102z.C9105c.f30093j);
        } else if (i == 2) {
            m39083a(cVar.getDownId(), 2);
            C8932e.m41311a("我的", C9025c.C9102z.C9105c.f30084a, C9025c.C9102z.C9105c.f30094k);
        }
    }

    /* renamed from: a */
    private void m39083a(int i, int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put("downId", Integer.valueOf(i));
        hashMap.put("downResult", Integer.valueOf(i2));
        C9314l.m40425a(this.mContext, C8915i.f29233bw, new TypeToken<HttpResult<Object>>() { // from class: com.one.cucumber.ui.mine.DownloadActivity.2
        }.getType(), (Map<String, Object>) hashMap, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<Object>() { // from class: com.one.cucumber.ui.mine.DownloadActivity.1
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<Object> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<Object> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                DownloadActivity.this.f32924p.showLoadFailed();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                DownloadActivity.this.f32924p.showNetError();
            }
        });
    }

    public void onEventMainThread(PayDownloadEvent payDownloadEvent) {
        m39081a(payDownloadEvent);
        C9988c cVar = payDownloadEvent.downloadInfo;
        if (cVar.getState() == DownloadState.FINISHED) {
            if (!this.f32918j.contains(cVar)) {
                this.f32919k.addData((C9848b) cVar);
            } else if (this.f32923o.m38517b() == 0) {
                this.f32919k.addData((C9848b) cVar);
                this.f32919k.remove(0);
                return;
            }
        } else if (!(this.f32923o.m38517b() != 0 || this.f32919k.getData().size() == 0 || this.f32919k.getItem(0).getState() == DownloadState.FINISHED)) {
            this.f32919k.remove(0);
            return;
        }
        m39070d();
    }

    /* renamed from: d */
    private void m39070d() {
        if (this.f32919k.getData().size() != 0) {
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < this.f32923o.f33602c.size(); i++) {
                C9988c cVar = this.f32923o.f33602c.get(i);
                if (this.f32919k.getData().get(0).getState() != DownloadState.FINISHED) {
                    this.f32918j.set(0, cVar);
                    this.f32919k.notifyItemChanged(0, new Integer(123));
                } else {
                    this.f32919k.setData(0, cVar);
                }
                switch (cVar.getState()) {
                    case ERROR:
                        return;
                    case STARTED:
                    case WAITING:
                    case PREPARE:
                    case LOADING:
                        z = true;
                        break;
                    case STOPPED:
                        z2 = true;
                        break;
                }
                if (z || z2) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRequestedOrientation(1);
        setStatusBarFullScreen();
        this.f32924p = Gloading.getDefault().wrap(this.f32916h).withRetry(new Runnable() { // from class: com.one.cucumber.ui.mine.DownloadActivity.3
            @Override // java.lang.Runnable
            public void run() {
            }
        });
        this.f32924p.showLoading();
        this.f32923o = C9989d.m38529a();
        this.f32914f.setLayoutManager(new LinearLayoutManager(this));
        m39062h();
        m39054n();
        if (this.f32923o.f33602c.size() > 0) {
            this.f32918j.add(0, this.f32923o.f33602c.get(0));
        }
        m39070d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m39068e();
        m39072c();
        List<C9988c> list = this.f32918j;
        if (list != null && list.size() != 0) {
            this.f32915g.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.mine.DownloadActivity.4
                @Override // java.lang.Runnable
                public void run() {
                    ((C9988c) DownloadActivity.this.f32918j.get(DownloadActivity.this.f32922n)).setPercent(C10712p.m36123a(C10633an.m36595a().m36558l().getUserId(), (C9988c) DownloadActivity.this.f32918j.get(DownloadActivity.this.f32922n)).getPercent());
                    for (int i = 0; i < DownloadActivity.this.f32918j.size(); i++) {
                        DownloadActivity.this.f32919k.notifyItemChanged(DownloadActivity.this.f32922n, new Integer(123));
                    }
                }
            }, 500L);
        }
    }

    /* renamed from: e */
    private void m39068e() {
        List<C9988c> list = this.f32918j;
        if (list == null || list.size() == 0) {
            this.f32924p.showEmpty(C8607R.C8609drawable.interaction_page_history_empty_img, C8607R.string.txt_empty_download);
            this.f32915g.setVisibility(8);
            this.f32909a.setVisibility(8);
            return;
        }
        this.f32915g.setVisibility(8);
        this.f32909a.setVisibility(0);
        this.f32924p.showLoadSuccess();
    }

    /* renamed from: a */
    public static void m39082a(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, DownloadActivity.class);
        context.startActivity(intent);
    }

    /* renamed from: f */
    private void m39066f() {
        if (this.f32920l) {
            this.f32909a.setText(getResources().getString(C8607R.string.txt_complete));
            this.f32910b.setVisibility(0);
            this.f32911c.setVisibility(0);
        } else {
            this.f32909a.setText(getResources().getString(C8607R.string.txt_edit));
            this.f32910b.setVisibility(8);
            this.f32911c.setVisibility(8);
        }
        List<C9988c> list = this.f32918j;
        if (!(list == null || list.size() == 0)) {
            for (int i = 0; i < this.f32918j.size(); i++) {
                this.f32918j.get(i).setChecked(false);
            }
            this.f32919k.notifyDataSetChanged();
        }
        this.f32921m = false;
        if (this.f32921m) {
            this.f32912d.setText(getString(C8607R.string.txt_cancel_check_all));
        } else {
            this.f32912d.setText(getString(C8607R.string.txt_check_all));
        }
        m39075b();
    }

    /* renamed from: g */
    private void m39064g() {
        this.f32919k.notifyDataSetChanged();
    }

    /* renamed from: h */
    private void m39062h() {
        this.f32917i = C21620x.getDb(C8614a.f27783c);
        try {
            this.f32918j = this.f32917i.selector(C9988c.class).where(TransferTable.f7661e, "=", DownloadState.FINISHED).findAll();
            this.f32919k = new C9848b(C8607R.C8611layout.item_downloaded, this.f32918j);
            this.f32919k.setOnItemClickListener(new C98455());
            this.f32914f.setAdapter(this.f32919k);
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.mine.DownloadActivity$5 */
    /* loaded from: classes4.dex */
    public class C98455 implements BaseQuickAdapter.OnItemClickListener {
        C98455() {
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            C9988c cVar = (C9988c) DownloadActivity.this.f32918j.get(i);
            if (cVar != null) {
                if (DownloadActivity.this.f32920l) {
                    DownloadActivity.this.m39077a(cVar, (ImageView) view.findViewById(C8607R.C8610id.iv_check));
                    return;
                }
                DownloadActivity.this.f32922n = i;
                if (C10833i.m35636b(cVar.getUrl())) {
                    long j = 0;
                    try {
                        j = Long.valueOf(cVar.getEncryKey()).longValue();
                    } catch (NumberFormatException unused) {
                    }
                    long j2 = j;
                    if (DownloadActivity.this.f32923o.m38517b() > 0 && i == 0) {
                        C8932e.m41311a("我的", C9025c.C9102z.C9105c.f30084a, C9025c.C9102z.C9105c.f30090g);
                        C3607a.m59693a(DownloadingActivity.class);
                    } else if (!cVar.isSquareVideo() && C10633an.m36595a().m36558l().getIsExpired() != 1) {
                        C11042g.m34867a((Activity) DownloadActivity.this.mContext, new AbstractC10556h() { // from class: com.one.cucumber.ui.mine.-$$Lambda$DownloadActivity$5$37O5WztRcnxds25NZxW96V5TMoY
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public final void refreshAction(Object obj) {
                                DownloadActivity.C98455.this.m39052b(obj);
                            }
                        }, new AbstractC10556h() { // from class: com.one.cucumber.ui.mine.-$$Lambda$DownloadActivity$5$remRmwPiWkWt_9ZSY8EvowolaZs
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public final void refreshAction(Object obj) {
                                DownloadActivity.C98455.this.m39053a(obj);
                            }
                        }, null, DownloadActivity.this.getString(C8607R.string.txt_vip_expired_title), DownloadActivity.this.getString(C8607R.string.txt_vip_expired_des), DownloadActivity.this.getString(C8607R.string.txt_vip_expired_get_vip), DownloadActivity.this.getString(C8607R.string.txt_purchase_vip), true);
                    } else {
                        C8932e.m41311a("我的", C9025c.C9102z.C9105c.f30084a, C9025c.C9102z.C9105c.f30086c, cVar.getDownId() + C10724x.m35987d(cVar.getLabel()));
                        cVar.isDouyin();
                        VideoLocalPlayActivity.m37197a(DownloadActivity.this, cVar.getFileSavePath(), j2, cVar.getLabel(), cVar.getDownId(), cVar.isSquareVideo());
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m39052b(Object obj) {
            PromoteActivity.m38495a(DownloadActivity.this.mContext);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m39053a(Object obj) {
            VipRechargeActivity.m38389a(DownloadActivity.this.mContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39077a(C9988c cVar, ImageView imageView) {
        if (cVar.isChecked()) {
            imageView.setBackgroundResource(C8607R.C8609drawable.common_icon_normal_circle);
            cVar.setChecked(false);
        } else {
            imageView.setBackgroundResource(C8607R.C8609drawable.common_icon_selected_circle_yellow);
            cVar.setChecked(true);
        }
        m39058j();
        if (this.f32921m) {
            this.f32912d.setText(getString(C8607R.string.txt_cancel_check_all));
        } else {
            this.f32912d.setText(getString(C8607R.string.txt_check_all));
        }
        m39060i();
        m39075b();
    }

    /* renamed from: i */
    private void m39060i() {
        if (this.f32923o.m38517b() > 0) {
            if (this.f32923o.m38528a(0).isChecked()) {
                for (int i = 0; i < this.f32923o.m38517b(); i++) {
                    this.f32923o.m38528a(i).setChecked(true);
                }
            }
        }
    }

    /* renamed from: j */
    private void m39058j() {
        List<C9988c> list = this.f32918j;
        if (!(list == null || list.size() == 0)) {
            for (int i = 0; i < this.f32918j.size(); i++) {
                if (!this.f32918j.get(i).isChecked()) {
                    this.f32921m = false;
                    return;
                }
            }
        }
        this.f32921m = true;
    }

    /* renamed from: com.one.cucumber.ui.mine.DownloadActivity$a */
    /* loaded from: classes4.dex */
    public class C9847a extends ClipDrawable {

        /* renamed from: a */
        public GradientDrawable f32931a;

        public C9847a(GradientDrawable gradientDrawable, int i, int i2) {
            super(gradientDrawable, i, i2);
            this.f32931a = gradientDrawable;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.mine.DownloadActivity$b */
    /* loaded from: classes4.dex */
    public class C9848b extends BaseQuickAdapter<C9988c, DownloadHolder> {
        public C9848b(int i, List list) {
            super(i, list);
        }

        /* renamed from: a */
        public void onBindViewHolder(DownloadHolder downloadHolder, int i) {
            super.onBindViewHolder((C9848b) downloadHolder, i);
        }

        /* renamed from: a */
        public void onBindViewHolder(@AbstractC0208af DownloadHolder downloadHolder, int i, @AbstractC0208af List<Object> list) {
            GradientDrawable gradientDrawable;
            if (list.isEmpty()) {
                super.onBindViewHolder(downloadHolder, i, list);
            } else if (list.get(0) instanceof Integer) {
                C9988c cVar = DownloadActivity.this.f32919k.getData().get(i);
                downloadHolder.setGone(C8607R.C8610id.iv_check, DownloadActivity.this.f32920l);
                if (!cVar.isChecked()) {
                    downloadHolder.setBackgroundRes(C8607R.C8610id.iv_check, C8607R.C8609drawable.common_icon_normal_circle);
                } else {
                    downloadHolder.setBackgroundRes(C8607R.C8610id.iv_check, C8607R.C8609drawable.common_icon_selected_circle_yellow);
                }
                C9988c a = C10712p.m36123a(C10633an.m36595a().m36558l().getUserId(), cVar);
                downloadHolder.f28146b.setText(a.getLabel().split("\\.")[0]);
                TextView textView = downloadHolder.f28152h;
                textView.setText(DownloadActivity.this.f32923o.f33602c.size() + "");
                downloadHolder.f28149e.setProgress(a.getProgress());
                downloadHolder.f28149e.setVisibility(0);
                downloadHolder.f28152h.setVisibility(0);
                downloadHolder.f28147c.setVisibility(0);
                LayerDrawable layerDrawable = (LayerDrawable) ((ProgressBar) downloadHolder.itemView.findViewById(C8607R.C8610id.pb_loading)).getProgressDrawable();
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(16908301);
                if (findDrawableByLayerId == null || !(findDrawableByLayerId instanceof C9847a)) {
                    GradientDrawable gradientDrawable2 = (GradientDrawable) this.mContext.getResources().getDrawable(C8607R.C8609drawable.shape_progressbar);
                    layerDrawable.setDrawableByLayerId(16908301, new C9847a(gradientDrawable2, 3, 1));
                    gradientDrawable = gradientDrawable2;
                } else {
                    gradientDrawable = ((C9847a) findDrawableByLayerId).f32931a;
                }
                gradientDrawable.setColor(this.mContext.getResources().getColor(C8607R.color.desc));
                downloadHolder.setTextColor(C8607R.C8610id.tv_status, this.mContext.getResources().getColor(C8607R.color.desc));
                float downloadLenght = (float) a.getDownloadLenght();
                int i2 = C8607R.C8610id.tv_length;
                downloadHolder.setText(i2, C10724x.m35999a(downloadLenght) + "/" + C10724x.m35999a(a.getFileLength()));
                switch (a.getState()) {
                    case FINISHED:
                        downloadHolder.f28149e.setVisibility(8);
                        downloadHolder.f28147c.setText(a.getPercent());
                        downloadHolder.f28148d.setText(C10724x.m35999a(a.getFileLength()));
                        downloadHolder.f28146b.setText(a.getLabel().split("\\.")[0]);
                        downloadHolder.f28152h.setVisibility(8);
                        return;
                    case ERROR:
                        downloadHolder.f28147c.setText(DownloadActivity.this.getResources().getString(C8607R.string.my_error));
                        downloadHolder.f28147c.setTextColor(this.mContext.getResources().getColor(C8607R.color.title));
                        return;
                    case STARTED:
                    case WAITING:
                    case PREPARE:
                    case LOADING:
                        downloadHolder.f28147c.setText(DownloadActivity.this.getResources().getString(C8607R.string.my_downloading));
                        gradientDrawable.setColor(this.mContext.getResources().getColor(C8607R.color.theme));
                        return;
                    case STOPPED:
                        downloadHolder.f28147c.setText(DownloadActivity.this.getResources().getString(C8607R.string.my_pause));
                        return;
                    default:
                        return;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(DownloadHolder downloadHolder, C9988c cVar) {
            GradientDrawable gradientDrawable;
            downloadHolder.setGone(C8607R.C8610id.iv_check, DownloadActivity.this.f32920l);
            if (!cVar.isChecked()) {
                downloadHolder.setBackgroundRes(C8607R.C8610id.iv_check, C8607R.C8609drawable.common_icon_normal_circle);
            } else {
                downloadHolder.setBackgroundRes(C8607R.C8610id.iv_check, C8607R.C8609drawable.common_icon_selected_circle_yellow);
            }
            C9988c a = C10712p.m36123a(C10633an.m36595a().m36558l().getUserId(), cVar);
            downloadHolder.setGone(C8607R.C8610id.tv_gif, a.isDouyin());
            downloadHolder.setImageResource(C8607R.C8610id.iv_img, C8607R.C8609drawable.icon_downloading);
            downloadHolder.setText(C8607R.C8610id.tv_title_first, a.getLabel().split("\\.")[0]);
            downloadHolder.setText(C8607R.C8610id.tv_status, a.getSpeed());
            downloadHolder.setVisible(C8607R.C8610id.pb_loading, true);
            int i = C8607R.C8610id.tv_download_num;
            downloadHolder.setText(i, DownloadActivity.this.f32923o.f33602c.size() + "");
            downloadHolder.setVisible(C8607R.C8610id.tv_download_num, true);
            downloadHolder.setProgress(C8607R.C8610id.pb_loading, a.getProgress());
            downloadHolder.setText(C8607R.C8610id.tv_mins, C10724x.m35985e(a.getMins()));
            downloadHolder.setVisible(C8607R.C8610id.tv_mins, false);
            LayerDrawable layerDrawable = (LayerDrawable) ((ProgressBar) downloadHolder.itemView.findViewById(C8607R.C8610id.pb_loading)).getProgressDrawable();
            Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(16908301);
            if (findDrawableByLayerId == null || !(findDrawableByLayerId instanceof C9847a)) {
                GradientDrawable gradientDrawable2 = (GradientDrawable) this.mContext.getResources().getDrawable(C8607R.C8609drawable.shape_progressbar_for);
                layerDrawable.setDrawableByLayerId(16908301, new C9847a(gradientDrawable2, 3, 1));
                gradientDrawable = gradientDrawable2;
            } else {
                gradientDrawable = ((C9847a) findDrawableByLayerId).f32931a;
            }
            gradientDrawable.setColor(this.mContext.getResources().getColor(C8607R.color.desc));
            downloadHolder.setTextColor(C8607R.C8610id.tv_status, this.mContext.getResources().getColor(C8607R.color.desc));
            downloadHolder.setText(C8607R.C8610id.tv_title, a.getLabel().split("\\.")[0]);
            switch (a.getState()) {
                case FINISHED:
                    downloadHolder.setVisible(C8607R.C8610id.iv_vip, a.getVipFlag() == 1);
                    downloadHolder.setVisible(C8607R.C8610id.iv_pay, a.getPayFlag() == 1);
                    downloadHolder.setVisible(C8607R.C8610id.tv_mins, true);
                    C8930b.m41335b(downloadHolder.f28150f, a.getCover(), C8930b.m41352a(10));
                    downloadHolder.setGone(C8607R.C8610id.pb_loading, false);
                    downloadHolder.setText(C8607R.C8610id.tv_status, a.getPercent());
                    downloadHolder.setText(C8607R.C8610id.tv_length, C10724x.m35999a(a.getFileLength()));
                    downloadHolder.setVisible(C8607R.C8610id.tv_length, true);
                    downloadHolder.setVisible(C8607R.C8610id.tv_status, true);
                    downloadHolder.setVisible(C8607R.C8610id.tv_download_num, false);
                    return;
                case ERROR:
                    downloadHolder.setText(C8607R.C8610id.tv_status, DownloadActivity.this.getResources().getString(C8607R.string.my_error));
                    downloadHolder.setTextColor(C8607R.C8610id.tv_status, this.mContext.getResources().getColor(C8607R.color.title));
                    return;
                case STARTED:
                case WAITING:
                case PREPARE:
                case LOADING:
                    downloadHolder.setText(C8607R.C8610id.tv_status, DownloadActivity.this.getResources().getString(C8607R.string.my_downloading));
                    gradientDrawable.setColor(this.mContext.getResources().getColor(C8607R.color.theme));
                    return;
                case STOPPED:
                    downloadHolder.setText(C8607R.C8610id.tv_status, DownloadActivity.this.getResources().getString(C8607R.string.my_pause));
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: a */
    public boolean m39084a() {
        for (int i = 0; i < this.f32918j.size(); i++) {
            if (this.f32918j.get(i).isChecked()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    private void m39057k() {
        this.f32909a.setClickable(false);
        this.f32912d.setClickable(false);
        this.f32913e.setClickable(false);
        this.f32914f.setClickable(false);
        m39056l();
        m39055m();
        m39068e();
        m39054n();
        C10650ay.m36472a(C8607R.string.txt_download_del_success);
        this.f32909a.setClickable(true);
        this.f32912d.setClickable(true);
        this.f32913e.setClickable(true);
        this.f32914f.setClickable(true);
    }

    /* renamed from: l */
    private void m39056l() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f32918j.size(); i++) {
            C9988c cVar = this.f32918j.get(i);
            if (cVar.isChecked()) {
                if (C10833i.m35636b(cVar.getUrl())) {
                    C10723w.m36039a(new File(C18702e.m14791a().m14775e(cVar.getFileName())).getParentFile().getAbsolutePath(), true);
                } else {
                    m39073b(cVar.getFileSavePath());
                }
                C18691e.m14856a(cVar.getUrl(), "");
                C10624ag.m36660a("jinmu", "DEL+" + cVar.getUrl());
                m39073b(cVar.getCoverFileSavePath());
                arrayList.add(cVar);
                try {
                    this.f32917i.delete(cVar);
                } catch (DbException unused) {
                    Toast.makeText(C21620x.app(), "移除任务失败", 1).show();
                }
            }
        }
        this.f32918j.removeAll(arrayList);
        this.f32919k.notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m39076a(String str) {
        File file = new File(str + ".tmp");
        if (file.exists() && file.isFile()) {
            file.delete();
        }
    }

    /* renamed from: m */
    private void m39055m() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f32923o.f33602c.size(); i++) {
            C9988c cVar = this.f32923o.f33602c.get(i);
            if (cVar.isChecked()) {
                C18691e.m14856a(cVar.getUrl(), "");
                C10624ag.m36660a("jinmu", "DEL+" + cVar.getUrl());
                C10723w.m36039a(new File(C18702e.m14791a().m14775e(cVar.getFileName())).getParentFile().getAbsolutePath(), true);
                EventBus.getDefault().post(new PayDownloadEvent(cVar));
                m39073b(cVar.getCoverFileSavePath());
                m39076a(cVar.getCoverFileSavePath());
                arrayList.add(cVar);
            }
        }
        try {
            this.f32923o.m38519a(arrayList);
        } catch (DbException unused) {
            Toast.makeText(C21620x.app(), "移除任务失败", 1).show();
        }
    }

    /* renamed from: n */
    private void m39054n() {
        List<C9988c> list = this.f32918j;
        if (list == null || list.size() == 0) {
            this.f32920l = false;
            m39066f();
            this.f32909a.setVisibility(8);
        }
    }

    /* renamed from: b */
    public static void m39073b(String str) {
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            file.delete();
        }
    }

    /* renamed from: b */
    public void m39075b() {
        int i;
        List<C9988c> list = this.f32918j;
        int i2 = 0;
        if (list == null || list.size() == 0) {
            i = 0;
        } else {
            i = 0;
            while (i2 < this.f32918j.size()) {
                if (this.f32918j.get(i2).isChecked()) {
                    i = (this.f32923o.m38517b() <= 0 || i2 != 0) ? i + 1 : i + this.f32923o.m38517b();
                }
                i2++;
            }
        }
        if (i != 0) {
            TextView textView = this.f32913e;
            textView.setText(getString(C8607R.string.txt_delete) + " (" + i + ")");
            this.f32913e.setTextColor(getResources().getColor(C8607R.color.desc));
            return;
        }
        this.f32913e.setText(getString(C8607R.string.txt_delete));
        this.f32913e.setTextColor(getResources().getColor(C8607R.color.desc));
    }
}
