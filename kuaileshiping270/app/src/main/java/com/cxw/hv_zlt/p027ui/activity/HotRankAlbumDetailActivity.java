package com.cxw.hv_zlt.p027ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.versionedparcelable.ParcelUtils;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.GridSectionAverageGapItemDecoration;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.cxw.hv_zlt.adapter.HotRankAlbumDetailVodSectionAdapter;
import com.cxw.hv_zlt.bean.HotRankAlbumDetailEntity;
import com.cxw.hv_zlt.bean.HotRankAlbumSection;
import com.cxw.hv_zlt.bean.Vod;
import com.cxw.hv_zlt.databinding.ZltActivityHotRankAlbumDetailBinding;
import com.cxw.hv_zlt.net.ZltViewModel;
import com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex;
import com.google.android.exoplayer2.util.AbstractC1332dr;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_zlt.ui.activity.HotRankAlbumDetailActivity */
/* loaded from: classes6.dex */
public final class HotRankAlbumDetailActivity extends BaseActivity<ZltViewModel, ZltActivityHotRankAlbumDetailBinding> {
    public int OooO0oO = 1;
    public final ArrayList<HotRankAlbumSection> OooO0oo = new ArrayList<>();
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(new OooOO0());
    public final Map<String, Object> OooOO0 = new LinkedHashMap();

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankAlbumDetailActivity$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO implements AbstractC1332dr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            HotRankAlbumDetailActivity.this.OooO0oO++;
            HotRankAlbumDetailActivity.this.OooOOo();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankAlbumDetailActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends HotRankAlbumDetailEntity>> {

        /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankAlbumDetailActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2982OooO00o extends AbstractC1943uw implements AbstractC2015wv<HotRankAlbumDetailEntity, C2122zs> {
            public C2982OooO00o() {
                super(1);
            }

            public final void OooO0O0(HotRankAlbumDetailEntity hotRankAlbumDetailEntity) {
                C1907tw.OooO0o0(hotRankAlbumDetailEntity, ParcelUtils.INNER_BUNDLE_KEY);
                if (HotRankAlbumDetailActivity.this.OooOOo0().OooOo() == 0) {
                    LayoutInflater layoutInflater = HotRankAlbumDetailActivity.this.getLayoutInflater();
                    int i = R$layout.zlt_hot_rank_album_detail_header_layout;
                    RecyclerView recyclerView = HotRankAlbumDetailActivity.OooOO0O(HotRankAlbumDetailActivity.this).OooO0Oo;
                    C1907tw.OooO0Oo(recyclerView, "binding.rv");
                    ViewParent parent = recyclerView.getParent();
                    if (parent != null) {
                        View inflate = layoutInflater.inflate(i, (ViewGroup) parent, false);
                        HotRankAlbumDetailVodSectionAdapter OooOOo0 = HotRankAlbumDetailActivity.this.OooOOo0();
                        C1907tw.OooO0Oo(inflate, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
                        BaseQuickAdapter.OoooOoO(OooOOo0, inflate, 0, 0, 6, null);
                        Glide.with((FragmentActivity) HotRankAlbumDetailActivity.this).load(hotRankAlbumDetailEntity.getAlbumInfo().getThumb()).into((ImageView) inflate.findViewById(R$id.thumb));
                        View findViewById = inflate.findViewById(R$id.album_name);
                        C1907tw.OooO0Oo(findViewById, "header.findViewById<TextView>(R.id.album_name)");
                        ((TextView) findViewById).setText(hotRankAlbumDetailEntity.getAlbumInfo().getTitle());
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                    }
                }
                for (HotRankAlbumDetailEntity.Subjectlist subjectlist : hotRankAlbumDetailEntity.getSubjectlist()) {
                    HotRankAlbumDetailActivity.this.OooO0oo.add(new HotRankAlbumSection(subjectlist.getId(), subjectlist.getTitle(), null, null, null, 28, null));
                    for (Vod vod : subjectlist.getVideolist()) {
                        HotRankAlbumDetailActivity.this.OooO0oo.add(new HotRankAlbumSection(0, null, vod.getTitle(), vod.getVideo_uuid(), vod.getImg().get(0).getImg(), 3, null));
                    }
                }
                SmartRefreshLayout smartRefreshLayout = HotRankAlbumDetailActivity.OooOO0O(HotRankAlbumDetailActivity.this).OooO0o0;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    HotRankAlbumDetailActivity.this.OooOOo0().OoooOoo(HotRankAlbumDetailActivity.this.OooO0oo);
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    HotRankAlbumDetailActivity.this.OooOOo0().OooO0Oo(HotRankAlbumDetailActivity.this.OooO0oo);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(HotRankAlbumDetailEntity hotRankAlbumDetailEntity) {
                OooO0O0(hotRankAlbumDetailEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankAlbumDetailActivity$OooO00o$OooO0O0 */
        /* loaded from: classes6.dex */
        public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final OooO0O0 OooO0Oo = new OooO0O0();

            public OooO0O0() {
                super(1);
            }

            public final void OooO0O0(C2057y yVar) {
                C1907tw.OooO0o0(yVar, "it");
                C1387f8.OooO0o(yVar.OooO00o(), new Object[0]);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C2057y yVar) {
                OooO0O0(yVar);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<HotRankAlbumDetailEntity> v0Var) {
            HotRankAlbumDetailActivity hotRankAlbumDetailActivity = HotRankAlbumDetailActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(hotRankAlbumDetailActivity, v0Var, new C2982OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankAlbumDetailActivity$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            HotRankAlbumDetailActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankAlbumDetailActivity$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO implements oOO {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                HotRankAlbumDetailActivity hotRankAlbumDetailActivity = HotRankAlbumDetailActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VideoId", ((HotRankAlbumSection) item).getVodUuid())};
                Intent intent = new Intent(hotRankAlbumDetailActivity, PlayShortVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                hotRankAlbumDetailActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zlt.bean.HotRankAlbumSection");
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankAlbumDetailActivity$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            HotRankAlbumDetailActivity.this.OooO0oO = 1;
            HotRankAlbumDetailActivity.this.OooOOo();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankAlbumDetailActivity$OooOO0 */
    /* loaded from: classes6.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<HotRankAlbumDetailVodSectionAdapter> {
        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HotRankAlbumDetailVodSectionAdapter invoke() {
            return new HotRankAlbumDetailVodSectionAdapter(R$layout.zlt_hot_rank_album_detail_item_base_section_title_layout, R$layout.zlt_hot_rank_album_detail_item_base_section_content_layout, HotRankAlbumDetailActivity.this.OooO0oo);
        }
    }

    public static final /* synthetic */ ZltActivityHotRankAlbumDetailBinding OooOO0O(HotRankAlbumDetailActivity hotRankAlbumDetailActivity) {
        return hotRankAlbumDetailActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0O0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o0.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
        OooOOo0().OooooOo(new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        ZltActivityHotRankAlbumDetailBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), OooOOo0(), false, 4, null);
        recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(C1257bp.OooO0O0(2), 0.0f, 0.0f, 0.0f));
        OooO0Oo.OooO0o0.Oooo0(new OooO0o());
        OooO0Oo.OooO0o0.Oooo00o(new OooO());
    }

    public final void OooOOo() {
        this.OooOO0.clear();
        this.OooOO0.put("page", Integer.valueOf(this.OooO0oO));
        this.OooOO0.put(CacheFileMetadataIndex.COLUMN_LENGTH, 10);
        this.OooOO0.put("albumId", 1);
        OooO0o0().OooOoo0(this.OooOO0);
    }

    public final HotRankAlbumDetailVodSectionAdapter OooOOo0() {
        return (HotRankAlbumDetailVodSectionAdapter) this.OooO.getValue();
    }
}
