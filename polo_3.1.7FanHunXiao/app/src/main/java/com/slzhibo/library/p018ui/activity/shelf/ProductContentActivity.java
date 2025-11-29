package com.slzhibo.library.p018ui.activity.shelf;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.support.p004v7.widget.SimpleItemAnimator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferNetworkLossHandler;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferState;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.model.HJProductKeyEntity;
import com.slzhibo.library.p018ui.activity.shelf.ProductContentActivity;
import com.slzhibo.library.p018ui.adapter.HJProductContentAdapter;
import com.slzhibo.library.p018ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.widget.MediaGridInset;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p067e.p068a.p084r.p085a.p086a.TransferListener;
import p067e.p099b.p100a.p102b.ConvertUtils;
import p067e.p099b.p100a.p102b.SPUtils;
import p067e.p304t.p305a.p316h.p317a.p322e.View$OnClickListenerC5113k;
import p067e.p304t.p305a.p316h.p327e.ProductContentPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IProductContentView;
import p067e.p304t.p305a.p432i.UriUtils;
import p067e.p304t.p305a.p432i.p437k0.ProductEntityManage;
import p067e.p304t.p305a.p432i.p437k0.UploadAmazonUtils;
import p481f.p482a.Observable;
import p481f.p482a.ObservableSource;
import p481f.p482a.p483a0.Consumer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;

/* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentActivity */
/* loaded from: classes2.dex */
public class ProductContentActivity extends BaseActivity<ProductContentPresenter> implements IProductContentView {

    /* renamed from: A */
    public TransferListener f5607A;

    /* renamed from: B */
    public SmartRefreshLayout f5608B;

    /* renamed from: C */
    public String f5609C;

    /* renamed from: D */
    public TransferNetworkLossHandler f5610D;

    /* renamed from: n */
    public TextView f5611n;

    /* renamed from: o */
    public RecyclerView f5612o;

    /* renamed from: p */
    public RelativeLayout f5613p;

    /* renamed from: q */
    public ImageView f5614q;

    /* renamed from: r */
    public TextView f5615r;

    /* renamed from: s */
    public HJProductContentAdapter f5616s;

    /* renamed from: t */
    public boolean f5617t;

    /* renamed from: v */
    public List<HJProductContentEntity> f5619v;

    /* renamed from: x */
    public String f5621x;

    /* renamed from: y */
    public boolean f5622y;

    /* renamed from: z */
    public UploadAmazonUtils f5623z;

    /* renamed from: u */
    public List<HJProductContentEntity> f5618u = new ArrayList();

    /* renamed from: w */
    public List<HJProductContentEntity> f5620w = new ArrayList();

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentActivity$a */
    /* loaded from: classes2.dex */
    public class C2226a implements OnLoadMoreListener {
        public C2226a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            ProductContentActivity productContentActivity = ProductContentActivity.this;
            productContentActivity.f4606h++;
            ProductContentActivity productContentActivity2 = ProductContentActivity.this;
            ((ProductContentPresenter) productContentActivity.f4602d).m3629a(productContentActivity2.f4606h, productContentActivity2.f5609C, false);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentActivity$c */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2228c implements View.OnClickListener {
        public View$OnClickListenerC2228c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ProductContentActivity.this.m17115j0();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentActivity$d */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2229d implements View.OnClickListener {
        public View$OnClickListenerC2229d(ProductContentActivity productContentActivity) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentActivity$e */
    /* loaded from: classes2.dex */
    public class C2230e implements Consumer<List<HJProductContentEntity>> {
        public C2230e() {
        }

        /* renamed from: a */
        public void accept(List<HJProductContentEntity> list) throws Exception {
            ProductContentActivity productContentActivity = ProductContentActivity.this;
            productContentActivity.m17114k(productContentActivity.f5619v.size() - 1);
            for (int i = 0; i < list.size(); i++) {
                HJProductContentEntity hJProductContentEntity = list.get(i);
                hJProductContentEntity.selectStatus = 3;
                ((ProductContentPresenter) ProductContentActivity.this.f4602d).m3628a(hJProductContentEntity);
            }
            ProductContentActivity.this.f5616s.notifyDataSetChanged();
            ProductEntityManage.m1257g().m1268a();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentActivity$f */
    /* loaded from: classes2.dex */
    public class C2231f implements Function<List<HJProductContentEntity>, ObservableSource<List<HJProductContentEntity>>> {
        public C2231f() {
        }

        /* renamed from: a */
        public ObservableSource<List<HJProductContentEntity>> apply(List<HJProductContentEntity> list) throws Exception {
            Iterator<HJProductContentEntity> it = list.iterator();
            while (it.hasNext()) {
                HJProductContentEntity next = it.next();
                for (HJProductContentEntity hJProductContentEntity : ProductContentActivity.this.f5619v) {
                    if (next.cursor_id == hJProductContentEntity.cursor_id) {
                        it.remove();
                    }
                }
            }
            ProductContentActivity.this.f5620w.addAll(0, list);
            ProductContentActivity.this.f5619v.addAll(1, list);
            return Observable.m503a(list);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentActivity$g */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C2232g {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5629a = new int[TransferState.values().length];

        static {
            try {
                f5629a[TransferState.FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5629a[TransferState.COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5629a[TransferState.IN_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IProductContentView
    /* renamed from: A */
    public void mo3073A() {
        this.f5608B.finishLoadMore();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_hj_activity_product_content;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f5623z.m1228a(new UploadAmazonUtils.AbstractC6034c() { // from class: e.t.a.h.a.e.d
            @Override // p067e.p304t.p305a.p432i.p437k0.UploadAmazonUtils.AbstractC6034c
            /* renamed from: a */
            public final void mo1217a(HJProductContentEntity hJProductContentEntity) {
                ProductContentActivity.this.m17125e(hJProductContentEntity);
            }
        });
        this.f5608B.setOnLoadMoreListener(new C2226a());
        this.f5607A = new C2227b();
        this.f5614q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.e.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductContentActivity.this.m17141a(view);
            }
        });
        this.f5616s.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.e.c
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ProductContentActivity.this.m17134a(baseQuickAdapter, view, i);
            }
        });
        this.f5616s.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.a.e.e
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ProductContentActivity.this.m17130b(baseQuickAdapter, view, i);
            }
        });
        this.f5615r.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.e.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductContentActivity.this.m17133b(view);
            }
        });
    }

    /* renamed from: h0 */
    public final List<HJProductContentEntity> m17119h0() {
        ArrayList arrayList = new ArrayList();
        for (HJProductContentEntity hJProductContentEntity : this.f5616s.getData()) {
            if (hJProductContentEntity.isS3UploadSucBoolean() || hJProductContentEntity.isOnlineTranscodingSucBoolean()) {
                arrayList.add(hJProductContentEntity);
            }
        }
        return arrayList;
    }

    /* renamed from: i0 */
    public final void m17117i0() {
        this.f5608B = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.f5616s = new HJProductContentAdapter(R$layout.fq_hj_item_grid_product_content);
        ((SimpleItemAnimator) this.f5612o.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f5612o.setLayoutManager(new GridLayoutManager(this.f4601c, 3));
        this.f5612o.addItemDecoration(new MediaGridInset(3, ConvertUtils.m10356a(10.0f), true));
        this.f5612o.setAdapter(this.f5616s);
        this.f5616s.bindToRecyclerView(this.f5612o);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initData() {
        this.f5621x = getIntent().getStringExtra("name");
        this.f5609C = getIntent().getStringExtra("product_id");
        this.f5622y = getIntent().getBooleanExtra("modify_mode", false);
        this.f5619v = new ArrayList();
        this.f5619v.add(new HJProductContentEntity(true));
        m17114k(this.f5619v.size() - 1);
        this.f5623z = new UploadAmazonUtils(this);
        if (this.f5622y) {
            ((ProductContentPresenter) this.f4602d).m3629a(this.f4606h, this.f5609C, true);
        } else {
            this.f5608B.finishLoadMoreWithNoMoreData();
        }
        List<HJProductContentEntity> d = ProductEntityManage.m1257g().m1261d();
        this.f5620w.addAll(d);
        if (d.size() > 0) {
            this.f5619v.addAll(1, d);
        }
        d.clear();
        this.f5616s.setNewData(this.f5619v);
        ((ProductContentPresenter) this.f4602d).m3615j();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18416a(R$string.fq_hj_product_content, R$string.fq_hj_deal, new View.OnClickListener() { // from class: e.t.a.h.a.e.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductContentActivity.this.m17129c(view);
            }
        });
        this.f5611n = (TextView) findViewById(R$id.tv_product_name);
        this.f5612o = (RecyclerView) findViewById(R$id.rv_pic);
        this.f5613p = (RelativeLayout) findViewById(R$id.rl_all_select);
        this.f5614q = (ImageView) findViewById(R$id.iv_all_select);
        this.f5615r = (TextView) findViewById(R$id.tv_del_count);
        m17117i0();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IProductContentView
    /* renamed from: j */
    public void mo3066j() {
    }

    /* renamed from: j0 */
    public final void m17115j0() {
        UploadAmazonUtils oVar = this.f5623z;
        if (oVar != null) {
            oVar.m1231a();
        }
        ((ProductContentPresenter) this.f4602d).m3617i();
        ProductEntityManage.m1257g().m1262c(this.f5620w);
        ProductEntityManage.m1257g().m1266a(this.f5620w);
        setResult(-1);
        super.onBackPressed();
    }

    /* renamed from: k */
    public final void m17114k(int i) {
        this.f5611n.setText(getString(R$string.fq_hj_product_name_count, new Object[]{this.f5621x, Integer.valueOf(i)}));
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        if (i2 == -1 && i == 100) {
            Observable.m503a(ProductEntityManage.m1257g().m1258f()).m522a((Function) new C2231f()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m494b(new C2230e());
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f5616s.m17024a()) {
            SureCancelDialog.m14651a(null, getString(R$string.fq_hj_goOut), getString(R$string.fq_btn_confirm), getString(R$string.fq_btn_cancel), R$color.fq_text_black, new View$OnClickListenerC2228c(), new View$OnClickListenerC2229d(this)).show(getSupportFragmentManager());
        } else {
            m17115j0();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.support.p001v4.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f5610D = TransferNetworkLossHandler.m21429a(getApplicationContext());
        registerReceiver(this.f5610D, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.f5610D);
    }

    /* renamed from: c */
    public /* synthetic */ void m17129c(View view) {
        this.f5617t = !this.f5617t;
        m17122f(this.f5617t);
    }

    /* renamed from: d */
    public final void m17127d(HJProductContentEntity hJProductContentEntity) {
        this.f5623z.m1230a(hJProductContentEntity.s3TaskId);
        if (this.f5620w.contains(hJProductContentEntity)) {
            this.f5620w.remove(hJProductContentEntity);
        }
        if (this.f5622y && !TextUtils.isEmpty(hJProductContentEntity.f4635id)) {
            ProductEntityManage.m1257g().m1267a(hJProductContentEntity.f4635id);
        }
    }

    /* renamed from: e */
    public /* synthetic */ void m17125e(HJProductContentEntity hJProductContentEntity) {
        hJProductContentEntity.uploadStatus = 8;
        HJProductContentAdapter hJProductContentAdapter = this.f5616s;
        hJProductContentAdapter.notifyItemChanged(hJProductContentAdapter.getData().indexOf(hJProductContentEntity));
    }

    /* renamed from: f */
    public final void m17122f(boolean z) {
        int i;
        if (z) {
            this.f5619v.remove(0);
            this.f5616s.setNewData(this.f5619v);
            this.f5616s.m17023a(2);
            this.f5616s.m17020a(true);
            m18403c(getString(R$string.fq_hj_out_deal));
            i = this.f5619v.size();
            this.f5613p.setVisibility(0);
        } else {
            this.f5619v.add(0, new HJProductContentEntity(true));
            this.f5616s.setNewData(this.f5619v);
            this.f5616s.m17020a(false);
            m18403c(getString(R$string.fq_hj_deal));
            i = this.f5619v.size() - 1;
            this.f5614q.setImageResource(R$drawable.fq_hj_icon_manage_frame_gray);
            this.f5613p.setVisibility(8);
        }
        m17114k(i);
        this.f5618u.clear();
        this.f5615r.setText(getString(R$string.fq_hj_del_count, new Object[]{0}));
        this.f5616s.notifyDataSetChanged();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public ProductContentPresenter mo17085z() {
        return new ProductContentPresenter(this.f4601c, this);
    }

    /* renamed from: b */
    public /* synthetic */ void m17130b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HJProductContentEntity hJProductContentEntity;
        if (view.getId() == R$id.iv_del && (hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i)) != null) {
            if (hJProductContentEntity.isPreUpLoadFailBoolean() || hJProductContentEntity.isOnLineFileTranscodeFail() || hJProductContentEntity.isS3UpLoadFailBoolean()) {
                m17140a(hJProductContentEntity, i);
            } else {
                SureCancelDialog.m14653a((String) null, getString(R$string.fq_hj_del_product), getString(R$string.fq_btn_confirm), new p067e.p304t.p305a.p316h.p317a.p322e.ProductContentActivity(this, hJProductContentEntity, i)).show(getSupportFragmentManager());
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IProductContentView
    /* renamed from: c */
    public void mo3067c(List<HJProductContentEntity> list, boolean z, boolean z2) {
        this.f5619v.addAll(list);
        this.f5616s.notifyDataSetChanged();
        m17114k(this.f5619v.size() - 1);
        AppUtils.updateRefreshLayoutFinishStatus(this.f5608B, z, z2);
    }

    /* renamed from: a */
    public /* synthetic */ void m17141a(View view) {
        view.setSelected(!view.isSelected());
        this.f5614q.setImageResource(view.isSelected() ? R$drawable.fq_hj_icon_manage_selected : R$drawable.fq_hj_icon_manage_frame_gray);
        this.f5616s.m17023a(view.isSelected() ? 1 : 2);
        this.f5618u.clear();
        if (view.isSelected()) {
            this.f5618u.addAll(this.f5616s.getData());
        }
        this.f5615r.setText(getString(R$string.fq_hj_del_count, new Object[]{Integer.valueOf(this.f5618u.size())}));
        this.f5616s.m17021a(this.f5618u);
        this.f5616s.notifyDataSetChanged();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IProductContentView
    /* renamed from: c */
    public void mo3068c(HJProductContentEntity hJProductContentEntity) {
        HJProductContentAdapter hJProductContentAdapter = this.f5616s;
        hJProductContentAdapter.notifyItemChanged(hJProductContentAdapter.getData().indexOf(hJProductContentEntity));
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentActivity$b */
    /* loaded from: classes2.dex */
    public class C2227b implements TransferListener {
        public C2227b() {
        }

        @Override // p067e.p068a.p084r.p085a.p086a.TransferListener
        /* renamed from: a */
        public void mo10723a(int i, TransferState transferState) {
            HJProductContentEntity b = ProductContentActivity.this.f5623z.m1222b(i);
            if (b != null) {
                int i2 = C2232g.f5629a[transferState.ordinal()];
                if (i2 == 1) {
                    b.uploadStatus = 8;
                } else if (i2 != 2) {
                    if (i2 == 3) {
                        b.uploadStatus = 6;
                    }
                } else if (!b.hasUploadS3CompleteBoolean()) {
                    b.uploadStatus = 9;
                    b.hasUploadS3Complete = true;
                    ((ProductContentPresenter) ProductContentActivity.this.f4602d).m3626b(b);
                }
                ProductContentActivity.this.f5616s.notifyItemChanged(ProductContentActivity.this.f5616s.getData().indexOf(b));
            }
        }

        @Override // p067e.p068a.p084r.p085a.p086a.TransferListener
        /* renamed from: a */
        public void mo10724a(int i, long j, long j2) {
            double d = j;
            Double.isNaN(d);
            double d2 = j2;
            Double.isNaN(d2);
            int i2 = (int) ((d * 100.0d) / d2);
            HJProductContentEntity b = ProductContentActivity.this.f5623z.m1222b(i);
            if (b != null) {
                b.progress = i2;
                if (b.uploadStatus == 8) {
                    b.uploadStatus = 6;
                }
                ProductContentActivity.this.f5616s.notifyItemChanged(ProductContentActivity.this.f5616s.getData().indexOf(b));
            }
        }

        @Override // p067e.p068a.p084r.p085a.p086a.TransferListener
        /* renamed from: a */
        public void mo10722a(int i, Exception exc) {
            HJProductContentEntity b = ProductContentActivity.this.f5623z.m1222b(i);
            if (b != null) {
                b.uploadStatus = 8;
                ProductContentActivity.this.f5616s.notifyItemChanged(ProductContentActivity.this.f5616s.getData().indexOf(b));
            }
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m17133b(View view) {
        if (this.f5618u.size() != 0) {
            SureCancelDialog.m14655a(getString(R$string.fq_hj_del_product), new View$OnClickListenerC5113k(this)).show(getSupportFragmentManager());
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IProductContentView
    /* renamed from: b */
    public void mo3069b(HJProductContentEntity hJProductContentEntity) {
        hJProductContentEntity.isPreUpLoadSuc = false;
        hJProductContentEntity.uploadStatus = 5;
        HJProductContentAdapter hJProductContentAdapter = this.f5616s;
        hJProductContentAdapter.notifyItemChanged(hJProductContentAdapter.getData().indexOf(hJProductContentEntity));
    }

    /* renamed from: a */
    public /* synthetic */ void m17134a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i);
        if (this.f5617t) {
            this.f5616s.m17023a(0);
            if (hJProductContentEntity.isSelect()) {
                hJProductContentEntity.selectStatus = 0;
                this.f5618u.remove(hJProductContentEntity);
                this.f5614q.setSelected(false);
                this.f5614q.setImageResource(R$drawable.fq_hj_icon_manage_frame_gray);
            } else {
                hJProductContentEntity.selectStatus = 1;
                this.f5618u.add(hJProductContentEntity);
                if (this.f5618u.size() == this.f5616s.getData().size()) {
                    this.f5614q.setSelected(true);
                    this.f5614q.setImageResource(R$drawable.fq_hj_icon_manage_selected);
                }
            }
            this.f5616s.m17021a(this.f5618u);
            this.f5616s.notifyDataSetChanged();
            this.f5615r.setText(getString(R$string.fq_hj_del_count, new Object[]{Integer.valueOf(this.f5618u.size())}));
        } else if (i == 0) {
            startActivityForResult(new Intent(this.f4601c, ProductContentUploadActivity.class), 100);
        } else {
            switch (hJProductContentEntity.getUploadStatus()) {
                case 3:
                    hJProductContentEntity.uploadStatus = 4;
                    break;
                case 4:
                    if (!hJProductContentEntity.isPreUpLoadSucBoolean()) {
                        hJProductContentEntity.uploadStatus = 3;
                        break;
                    } else {
                        hJProductContentEntity.uploadStatus = 6;
                        this.f5623z.m1225a(UriUtils.m1579a(hJProductContentEntity.getUri()), hJProductContentEntity, this.f5607A);
                        break;
                    }
                case 5:
                    hJProductContentEntity.uploadStatus = 3;
                    ((ProductContentPresenter) this.f4602d).m3628a(hJProductContentEntity);
                    break;
                case 6:
                    hJProductContentEntity.uploadStatus = 7;
                    this.f5623z.m1220c(hJProductContentEntity.s3TaskId);
                    break;
                case 7:
                case 8:
                    hJProductContentEntity.uploadStatus = 6;
                    this.f5623z.m1229a(hJProductContentEntity.s3TaskId, this.f5607A);
                    break;
                case 9:
                case 11:
                    Intent intent = new Intent(this.f4601c, VodPreviewPlayerActivity.class);
                    intent.putExtra("hide_index", true);
                    List<HJProductContentEntity> h0 = m17119h0();
                    intent.putExtra("pos", h0.indexOf(hJProductContentEntity));
                    ProductEntityManage.m1257g().m1264b(h0);
                    startActivity(intent);
                    break;
                case 10:
                    m18393j(R$string.fq_hj_file_upload_retry_tips);
                    ((ProductContentPresenter) this.f4602d).m3626b(hJProductContentEntity);
                    break;
            }
            this.f5616s.notifyItemChanged(i);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IProductContentView
    /* renamed from: a */
    public void mo3070a(HJProductKeyEntity hJProductKeyEntity) {
        this.f5623z.m1223a(hJProductKeyEntity.accessKey, hJProductKeyEntity.secretKey, hJProductKeyEntity.endPoint);
        SPUtils.m10252a().m10239b(ConstantUtils.S3_KEY_EXPIRE, hJProductKeyEntity.expiration);
        SPUtils.m10252a().m10240b(ConstantUtils.S3_KEY_START_TIME, System.currentTimeMillis());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IProductContentView
    /* renamed from: a */
    public void mo3071a(HJProductContentEntity hJProductContentEntity, File file) {
        hJProductContentEntity.isPreUpLoadSuc = true;
        if (hJProductContentEntity.isFastUpload()) {
            hJProductContentEntity.uploadStatus = 9;
            hJProductContentEntity.hasUploadS3Complete = true;
            hJProductContentEntity.isUploadComplete = true;
            HJProductContentAdapter hJProductContentAdapter = this.f5616s;
            hJProductContentAdapter.notifyItemChanged(hJProductContentAdapter.getData().indexOf(hJProductContentEntity));
        } else if (!hJProductContentEntity.isPreUpLoadPauseBoolean()) {
            hJProductContentEntity.uploadStatus = 6;
            this.f5623z.m1225a(file, hJProductContentEntity, this.f5607A);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IProductContentView
    /* renamed from: a */
    public void mo3072a(HJProductContentEntity hJProductContentEntity) {
        HJProductContentAdapter hJProductContentAdapter = this.f5616s;
        hJProductContentAdapter.notifyItemChanged(hJProductContentAdapter.getData().indexOf(hJProductContentEntity));
    }

    /* renamed from: a */
    public final void m17140a(HJProductContentEntity hJProductContentEntity, int i) {
        m17127d(hJProductContentEntity);
        this.f5616s.remove(i);
        m17114k(this.f5619v.size() - 1);
    }
}
