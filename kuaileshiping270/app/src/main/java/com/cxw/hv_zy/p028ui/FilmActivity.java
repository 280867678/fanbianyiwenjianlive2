package com.cxw.hv_zy.p028ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BaseTitleRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_zy.R$id;
import com.cxw.hv_zy.adapter.FilmAdapter;
import com.cxw.hv_zy.bean.VideosEntity;
import com.cxw.hv_zy.net.ZYViewModel;
import com.google.android.exoplayer2.util.AbstractC1332dr;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.o0000OO0;
import com.google.android.exoplayer2.util.o000O00;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* renamed from: com.cxw.hv_zy.ui.FilmActivity */
/* loaded from: classes6.dex */
public final class FilmActivity extends BaseActivity<ZYViewModel, BaseTitleRvLayoutBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooO.OooO0Oo);

    /* renamed from: com.cxw.hv_zy.ui.FilmActivity$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<FilmAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final FilmAdapter invoke() {
            return new FilmAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.FilmActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends VideosEntity>> {

        /* renamed from: com.cxw.hv_zy.ui.FilmActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2999OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideosEntity, C2122zs> {
            public C2999OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideosEntity videosEntity) {
                C1907tw.OooO0o0(videosEntity, "h");
                SmartRefreshLayout smartRefreshLayout = FilmActivity.OooOO0O(FilmActivity.this).OooO0o;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    FilmActivity.this.OooOOO0().OoooOoo(videosEntity.getData());
                } else if (videosEntity.getData().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    FilmActivity.this.OooOOO0().OooO0Oo(videosEntity.getData());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideosEntity videosEntity) {
                OooO0O0(videosEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zy.ui.FilmActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<VideosEntity> v0Var) {
            FilmActivity filmActivity = FilmActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(filmActivity, v0Var, new C2999OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.FilmActivity$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            FilmActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.FilmActivity$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO implements AbstractC1332dr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            FilmActivity.this.OooO0o0().OooOO0O();
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.FilmActivity$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            FilmActivity.this.OooO0o0().OooOO0O();
        }
    }

    public static final /* synthetic */ BaseTitleRvLayoutBinding OooOO0O(FilmActivity filmActivity) {
        return filmActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        BaseTitleRvLayoutBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText("小视频");
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOOO0(), false, 4, null);
        recyclerView.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: com.cxw.hv_zy.ui.FilmActivity$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewAttachedToWindow(View view) {
                C1907tw.OooO0o0(view, "view");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewDetachedFromWindow(View view) {
                o000O00 o000o00;
                C1907tw.OooO0o0(view, "view");
                View findViewById = view.findViewById(R$id.video);
                C1907tw.OooO0Oo(findViewById, "view.findViewById(R.id.video)");
                o000O00 o000o002 = (o000O00) findViewById;
                o000O00 o000o003 = o000O00.CURRENT_JZVD;
                if (o000o003 != null) {
                    o0000OO0 o0000oo0 = o000o002.jzDataSource;
                    o0000OO0 o0000oo02 = o000o003.jzDataSource;
                    C1907tw.OooO0Oo(o0000oo02, "Jzvd.CURRENT_JZVD.jzDataSource");
                    if (o0000oo0.OooO0O0(o0000oo02.OooO0Oo()) && (o000o00 = o000O00.CURRENT_JZVD) != null && o000o00.screen != 1) {
                        o000O00.releaseAllVideos();
                    }
                }
            }
        });
        OooO0Oo.OooO0o.Oooo00o(new OooO0OO());
        OooO0Oo.OooO0o.Oooo0(new OooO0o());
    }

    public final FilmAdapter OooOOO0() {
        return (FilmAdapter) this.OooO0oO.getValue();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        o000O00.releaseAllVideos();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        o000O00.goOnPlayOnPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        o000O00.goOnPlayOnResume();
    }
}
