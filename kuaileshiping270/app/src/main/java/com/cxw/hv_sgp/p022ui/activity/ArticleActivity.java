package com.cxw.hv_sgp.p022ui.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bumptech.glide.Glide;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.video.JZMediaExo;
import com.cxw.comment.video.PlayVideo;
import com.cxw.hv_sgp.bean.ArticleEntity;
import com.cxw.hv_sgp.databinding.SgpActivityArticleBinding;
import com.cxw.hv_sgp.net.SgpViewModel;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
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
import com.google.android.exoplayer2.util.C2090yw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.o000O00;
import com.tencent.smtt.sdk.WebSettings;
import com.tencent.smtt.sdk.WebView;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.cxw.hv_sgp.ui.activity.ArticleActivity */
/* loaded from: classes5.dex */
public final class ArticleActivity extends BaseActivity<SgpViewModel, SgpActivityArticleBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooO0o());

    /* renamed from: com.cxw.hv_sgp.ui.activity.ArticleActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ArticleEntity>> {

        /* renamed from: com.cxw.hv_sgp.ui.activity.ArticleActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2950OooO00o extends AbstractC1943uw implements AbstractC2015wv<ArticleEntity, C2122zs> {

            /* renamed from: com.cxw.hv_sgp.ui.activity.ArticleActivity$OooO00o$OooO00o$OooO00o  reason: collision with other inner class name */
            /* loaded from: classes5.dex */
            public static final class C2951OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
                public final /* synthetic */ ArticleEntity OooO0o0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C2951OooO00o(ArticleEntity articleEntity) {
                    super(1);
                    this.OooO0o0 = articleEntity;
                }

                public final void OooO0O0(View view) {
                    C1907tw.OooO0o0(view, "it");
                    ArticleActivity articleActivity = ArticleActivity.this;
                    C1795qs[] qsVarArr = new C1795qs[2];
                    qsVarArr[0] = C1976vs.OooO00o("AnchorId", Integer.valueOf(articleActivity.OooOOO0() == 1 ? this.OooO0o0.getAnchors().get(0).getAnchors_id() : this.OooO0o0.getColumnist().get(0).getColumnist_id()));
                    qsVarArr[1] = C1976vs.OooO00o("AnchorName", ArticleActivity.this.OooOOO0() == 1 ? this.OooO0o0.getAnchors().get(0).getAnchors_name() : this.OooO0o0.getColumnist().get(0).getColumnist_name());
                    Intent intent = new Intent(articleActivity, AnchorDetailActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    articleActivity.startActivity(intent);
                }

                @Override // com.google.android.exoplayer2.util.AbstractC2015wv
                public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
                    OooO0O0(view);
                    return C2122zs.OooO00o;
                }
            }

            public C2950OooO00o() {
                super(1);
            }

            public final void OooO0O0(ArticleEntity articleEntity) {
                C1907tw.OooO0o0(articleEntity, "h");
                SgpActivityArticleBinding OooOO0O = ArticleActivity.OooOO0O(ArticleActivity.this);
                NestedScrollView nestedScrollView = OooOO0O.OooO0oO;
                C1907tw.OooO0Oo(nestedScrollView, "nsv");
                C1768q.OooO0oo(nestedScrollView);
                TextView textView = OooOO0O.OooO0oo;
                C1907tw.OooO0Oo(textView, "title");
                textView.setText(articleEntity.getTitle());
                TextView textView2 = OooOO0O.OooO0o;
                C1907tw.OooO0Oo(textView2, "des");
                C2090yw ywVar = C2090yw.OooO00o;
                String format = String.format("第%s期%s", Arrays.copyOf(new Object[]{Integer.valueOf(articleEntity.getDate_number()), articleEntity.getShow_time()}, 2));
                C1907tw.OooO0Oo(format, "java.lang.String.format(format, *args)");
                textView2.setText(format);
                TextView textView3 = OooOO0O.OooO0O0;
                C1907tw.OooO0Oo(textView3, "authorName");
                textView3.setText(ArticleActivity.this.OooOOO0() == 1 ? articleEntity.getAnchors().get(0).getAnchors_name() : articleEntity.getColumnist().get(0).getColumnist_name());
                Glide.with((FragmentActivity) ArticleActivity.this).load(ArticleActivity.this.OooOOO0() == 1 ? articleEntity.getAnchors().get(0).getAnchors_img() : articleEntity.getColumnist().get(0).getColumnist_img()).into(OooOO0O.OooO0o0);
                CircleImageView circleImageView = OooOO0O.OooO0o0;
                C1907tw.OooO0Oo(circleImageView, "ci");
                C1768q.OooO0O0(circleImageView, 0L, new C2951OooO00o(articleEntity), 1, null);
                if (ArticleActivity.this.OooOOO0() == 1) {
                    PlayVideo playVideo = OooOO0O.OooO;
                    C1907tw.OooO0Oo(playVideo, "video");
                    C1768q.OooO0oo(playVideo);
                    OooOO0O.OooO.setUp(articleEntity.getDetail().get(1).getUrl(), "", 0, JZMediaExo.class);
                    Glide.with((FragmentActivity) ArticleActivity.this).load(articleEntity.getDetail().get(1).getImg_url()).into(OooOO0O.OooO.posterImageView);
                }
                WebView webView = OooOO0O.OooOO0;
                int OooOOO0 = ArticleActivity.this.OooOOO0();
                List<ArticleEntity.Detail> detail = articleEntity.getDetail();
                webView.loadDataWithBaseURL(null, (OooOOO0 == 1 ? detail.get(2) : detail.get(0)).getContent(), "text/html", "utf-8", null);
                WebView webView2 = OooOO0O.OooOO0;
                C1907tw.OooO0Oo(webView2, "web");
                WebSettings settings = webView2.getSettings();
                C1907tw.OooO0Oo(settings, "web.settings");
                settings.setJavaScriptEnabled(true);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ArticleEntity articleEntity) {
                OooO0O0(articleEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_sgp.ui.activity.ArticleActivity$OooO00o$OooO0O0 */
        /* loaded from: classes5.dex */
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
        public final void onChanged(AbstractC1948v0<ArticleEntity> v0Var) {
            ArticleActivity articleActivity = ArticleActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(articleActivity, v0Var, new C2950OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.activity.ArticleActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ArticleActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.activity.ArticleActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.activity.ArticleActivity$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooO0o() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(ArticleActivity.this.getIntent(), "LType", null, 2, null);
            if (num != null) {
                return num.intValue();
            }
            return 1;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(OooO0O0());
        }
    }

    public static final /* synthetic */ SgpActivityArticleBinding OooOO0O(ArticleActivity articleActivity) {
        return articleActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    @SuppressLint({"SetJavaScriptEnabled"})
    public void OooO00o() {
        OooO0o0().OooO0oO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooOOO();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0OO;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
        CircleImageView circleImageView = OooO0Oo().OooO0o0;
        C1907tw.OooO0Oo(circleImageView, "binding.ci");
        C1768q.OooO0O0(circleImageView, 0L, OooO0OO.OooO0Oo, 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo().OooO0Oo);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
    }

    public final void OooOOO() {
        this.OooO0oO.clear();
        Map<String, Object> map = this.OooO0oO;
        int OooO0O02 = C2048xr.OooO0O0(getIntent(), "Id", null, 2, null);
        if (OooO0O02 == null) {
            OooO0O02 = 0;
        }
        map.put("library_id", OooO0O02);
        this.OooO0oO.put("ltype", Integer.valueOf(OooOOO0()));
        OooO0o0().OooOOo(this.OooO0oO);
    }

    public final int OooOOO0() {
        return ((Number) this.OooO0oo.getValue()).intValue();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!o000O00.backPress()) {
            super.onBackPressed();
        }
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
