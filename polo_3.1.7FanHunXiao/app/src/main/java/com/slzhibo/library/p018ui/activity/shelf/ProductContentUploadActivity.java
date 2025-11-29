package com.slzhibo.library.p018ui.activity.shelf;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.support.p004v7.widget.SimpleItemAnimator;
import android.support.p004v7.widget.helper.ItemTouchHelper;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.p018ui.activity.shelf.ProductContentUploadActivity;
import com.slzhibo.library.p018ui.adapter.HJProductVideoAdapter;
import com.slzhibo.library.p018ui.adapter.HJProductVideoSelectDragAdapter;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.widget.MediaGridInset;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.callback.ItemDragAndSwipeCallback;
import com.slzhibo.library.utils.adapter.listener.OnItemDragListener;
import com.slzhibo.library.utils.picker.ImageSet;
import com.slzhibo.library.utils.picker.MediaItemsDataSource;
import com.slzhibo.library.utils.picker.MimeType;
import java.util.ArrayList;
import java.util.List;
import p067e.p099b.p100a.p102b.ConvertUtils;
import p067e.p304t.p305a.p311e.BasePresenter;
import p067e.p304t.p305a.p432i.p437k0.ProductEntityManage;
import p067e.p304t.p305a.p432i.p440l0.PermissionX;
import p067e.p304t.p305a.p432i.p440l0.p441c.RequestCallback;
import p067e.p304t.p305a.p432i.p443m0.VideoPicker;
import p481f.p482a.Observable;
import p481f.p482a.p483a0.Consumer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;

/* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity */
/* loaded from: classes2.dex */
public class ProductContentUploadActivity extends BaseActivity {

    /* renamed from: n */
    public List<HJProductContentEntity> f5630n = new ArrayList();

    /* renamed from: o */
    public List<HJProductContentEntity> f5631o = new ArrayList();

    /* renamed from: p */
    public TextView f5632p;

    /* renamed from: q */
    public TextView f5633q;

    /* renamed from: r */
    public RecyclerView f5634r;

    /* renamed from: s */
    public HJProductVideoAdapter f5635s;

    /* renamed from: t */
    public HJProductVideoSelectDragAdapter f5636t;

    /* renamed from: u */
    public RecyclerView f5637u;

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2233a implements View.OnClickListener {
        public View$OnClickListenerC2233a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ProductContentUploadActivity.this.startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Video.Media.EXTERNAL_CONTENT_URI), 0);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity$b */
    /* loaded from: classes2.dex */
    public class C2234b implements OnItemDragListener {
        public C2234b() {
        }

        @Override // com.slzhibo.library.utils.adapter.listener.OnItemDragListener
        public void onItemDragEnd(RecyclerView.ViewHolder viewHolder, int i) {
            ProductContentUploadActivity.this.f5636t.notifyDataSetChanged();
            ProductContentUploadActivity.this.f5635s.notifyDataSetChanged();
        }

        @Override // com.slzhibo.library.utils.adapter.listener.OnItemDragListener
        public void onItemDragMoving(RecyclerView.ViewHolder viewHolder, int i, RecyclerView.ViewHolder viewHolder2, int i2) {
        }

        @Override // com.slzhibo.library.utils.adapter.listener.OnItemDragListener
        public void onItemDragStart(RecyclerView.ViewHolder viewHolder, int i) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity$c */
    /* loaded from: classes2.dex */
    public class C2235c implements RequestCallback {

        /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity$c$a */
        /* loaded from: classes2.dex */
        public class C2236a implements MediaItemsDataSource.AbstractC3225e {
            public C2236a() {
            }

            @Override // com.slzhibo.library.utils.picker.MediaItemsDataSource.AbstractC3225e
            /* renamed from: a */
            public void mo13096a(ArrayList<HJProductContentEntity> arrayList, ImageSet imageSet) {
                ProductContentUploadActivity.this.f5635s.setNewData(arrayList);
                ProductContentUploadActivity.this.f5631o.addAll(arrayList);
            }
        }

        public C2235c() {
        }

        @Override // p067e.p304t.p305a.p432i.p440l0.p441c.RequestCallback
        /* renamed from: a */
        public void mo1208a(boolean z, List<String> list, List<String> list2) {
            if (z) {
                VideoPicker.m1188a(ProductContentUploadActivity.this, MimeType.ofVideo(), new C2236a());
            } else {
                ProductContentUploadActivity.this.m18393j(R$string.fq_no_permission_write);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity$d */
    /* loaded from: classes2.dex */
    public class C2237d implements BaseQuickAdapter.OnItemClickListener {
        public C2237d() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            int i2;
            Intent intent = new Intent(ProductContentUploadActivity.this.f4601c, VodPreviewPlayerActivity.class);
            HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i);
            if (hJProductContentEntity.isSelect()) {
                ProductEntityManage.m1257g().m1264b(ProductContentUploadActivity.this.f5630n);
                i2 = ProductContentUploadActivity.this.f5630n.indexOf(hJProductContentEntity);
            } else {
                ProductEntityManage.m1257g().m1264b(ProductContentUploadActivity.this.f5631o);
                i2 = ProductContentUploadActivity.this.f5631o.indexOf(hJProductContentEntity);
                intent.putExtra("APPEND_MODE", true);
                intent.putExtra("START_INDEX", ProductContentUploadActivity.this.f5630n.size());
            }
            intent.putExtra("pos", i2);
            ProductContentUploadActivity.this.startActivityForResult(intent, 1);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity$e */
    /* loaded from: classes2.dex */
    public class C2238e implements BaseQuickAdapter.OnItemChildClickListener {
        public C2238e() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            if (view.getId() == R$id.tv_index) {
                HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i);
                if (hJProductContentEntity.selectStatus == 1) {
                    hJProductContentEntity.selectStatus = 0;
                    ProductContentUploadActivity.this.f5630n.remove(hJProductContentEntity);
                    ProductContentUploadActivity.this.f5631o.add(hJProductContentEntity);
                } else {
                    hJProductContentEntity.selectStatus = 1;
                    ProductContentUploadActivity.this.f5630n.add(hJProductContentEntity);
                    ProductContentUploadActivity.this.f5631o.remove(hJProductContentEntity);
                }
                ProductContentUploadActivity.this.f5635s.notifyDataSetChanged();
                ProductContentUploadActivity.this.m17100j0();
                ProductContentUploadActivity.this.f5636t.setNewData(ProductContentUploadActivity.this.f5630n);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity$f */
    /* loaded from: classes2.dex */
    public class C2239f implements BaseQuickAdapter.OnItemClickListener {
        public C2239f() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            ProductEntityManage.m1257g().m1264b(ProductContentUploadActivity.this.f5636t.getData());
            Intent intent = new Intent(ProductContentUploadActivity.this.f4601c, VodPreviewPlayerActivity.class);
            intent.putExtra("pos", i);
            ProductContentUploadActivity.this.startActivityForResult(intent, 1);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity$g */
    /* loaded from: classes2.dex */
    public class C2240g implements BaseQuickAdapter.OnItemChildClickListener {
        public C2240g() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            if (view.getId() == R$id.iv_del) {
                HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i);
                ProductContentUploadActivity.this.f5630n.remove(hJProductContentEntity);
                hJProductContentEntity.selectStatus = 0;
                ProductContentUploadActivity.this.f5635s.notifyDataSetChanged();
                ProductContentUploadActivity.this.f5636t.notifyItemRemoved(i);
                ProductContentUploadActivity.this.m17100j0();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity$h */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2241h implements View.OnClickListener {
        public View$OnClickListenerC2241h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ProductContentUploadActivity.this.f5630n.size() > 0) {
                ProductEntityManage.m1257g().m1260d(ProductContentUploadActivity.this.f5630n);
                ProductContentUploadActivity.this.setResult(-1);
                ProductContentUploadActivity.this.finish();
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_hj_activity_product_content_upload;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f5635s.setOnItemClickListener(new C2237d());
        this.f5635s.setOnItemChildClickListener(new C2238e());
        this.f5636t.setOnItemClickListener(new C2239f());
        this.f5636t.setOnItemChildClickListener(new C2240g());
        this.f5632p.setOnClickListener(new View$OnClickListenerC2241h());
    }

    /* renamed from: h0 */
    public final void m17102h0() {
        this.f5635s = new HJProductVideoAdapter(R$layout.fq_hj_item_grid_product_video);
        ((SimpleItemAnimator) this.f5634r.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f5635s.setHasStableIds(true);
        this.f5634r.setLayoutManager(new GridLayoutManager(this.f4601c, 3));
        this.f5634r.addItemDecoration(new MediaGridInset(3, ConvertUtils.m10356a(10.0f), true));
        this.f5634r.setAdapter(this.f5635s);
        this.f5634r.setHasFixedSize(true);
        this.f5635s.bindToRecyclerView(this.f5634r);
        this.f5635s.m17013a(this.f5630n);
        this.f5636t = new HJProductVideoSelectDragAdapter(R$layout.fq_hj_item_product_video_select, this.f5630n);
        ((SimpleItemAnimator) this.f5637u.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f5637u.setLayoutManager(new LinearLayoutManager(this.f4601c, 0, false));
        this.f5637u.setAdapter(this.f5636t);
        this.f5636t.bindToRecyclerView(this.f5637u);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemDragAndSwipeCallback(this.f5636t));
        itemTouchHelper.attachToRecyclerView(this.f5637u);
        this.f5636t.enableDragItem(itemTouchHelper);
        this.f5636t.setOnItemDragListener(new C2234b());
    }

    /* renamed from: i0 */
    public final void m17101i0() {
        PermissionX.m1212a(this).m1214a("android.permission.WRITE_EXTERNAL_STORAGE").m1203a(new C2235c());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initData() {
        this.f5632p.setText(getString(R$string.fq_hj_product_publish, new Object[]{String.valueOf(this.f5630n.size())}));
        m17101i0();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18414a(R$drawable.fq_ic_title_close, "", getString(R$string.fq_hj_doc), new View$OnClickListenerC2233a());
        this.f5632p = (TextView) findViewById(R$id.tv_publish);
        this.f5633q = (TextView) findViewById(R$id.tv_count_tips);
        this.f5634r = (RecyclerView) findViewById(R$id.rv_video);
        this.f5637u = (RecyclerView) findViewById(R$id.rv_select_list);
        m17102h0();
    }

    /* renamed from: j0 */
    public final void m17100j0() {
        int i = 0;
        this.f5632p.setEnabled(this.f5630n.size() > 0);
        this.f5632p.setText(getString(R$string.fq_hj_product_publish, new Object[]{String.valueOf(this.f5630n.size())}));
        this.f5637u.setVisibility(this.f5630n.size() > 0 ? 0 : 8);
        this.f5633q.setText(getString(R$string.fq_hj_publish_tip, new Object[]{String.valueOf(this.f5630n.size())}));
        TextView textView = this.f5633q;
        if (this.f5630n.size() <= 0) {
            i = 4;
        }
        textView.setVisibility(i);
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 0) {
            if (i2 == -1) {
                final Uri data = intent.getData();
                Observable.m503a(data).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m484c(new Function() { // from class: e.t.a.h.a.e.h
                    @Override // p481f.p482a.p483a0.Function
                    public final Object apply(Object obj) {
                        return ProductContentUploadActivity.this.m17111a((Uri) obj);
                    }
                }).m494b(new Consumer() { // from class: e.t.a.h.a.e.i
                    @Override // p481f.p482a.p483a0.Consumer
                    public final void accept(Object obj) {
                        ProductContentUploadActivity.this.m17110a(data, (HJProductContentEntity) obj);
                    }
                });
            }
        } else if (i == 1) {
            if (!intent.getBooleanExtra("APPEND_MODE", false)) {
                this.f5630n.clear();
            }
            this.f5630n.addAll(ProductEntityManage.m1257g().m1258f());
            this.f5631o.clear();
            this.f5631o.addAll(this.f5635s.getData());
            this.f5631o.removeAll(this.f5630n);
            ProductEntityManage.m1257g().m1268a();
            this.f5636t.setNewData(this.f5630n);
            this.f5636t.notifyDataSetChanged();
            this.f5635s.notifyDataSetChanged();
            m17100j0();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z */
    public BasePresenter mo17085z() {
        return null;
    }

    /* renamed from: a */
    public /* synthetic */ HJProductContentEntity m17111a(Uri uri) throws Exception {
        return VideoPicker.m1191a(getApplicationContext(), uri);
    }

    /* renamed from: a */
    public /* synthetic */ void m17110a(Uri uri, HJProductContentEntity hJProductContentEntity) throws Exception {
        if (hJProductContentEntity != null) {
            this.f5630n.clear();
            hJProductContentEntity.setUriPath(uri.toString());
            this.f5630n.add(hJProductContentEntity);
            ProductEntityManage.m1257g().m1260d(this.f5630n);
            setResult(-1);
            finish();
        }
    }
}
