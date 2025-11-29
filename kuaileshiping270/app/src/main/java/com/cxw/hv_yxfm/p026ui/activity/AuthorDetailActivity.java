package com.cxw.hv_yxfm.p026ui.activity;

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
import com.cxw.hv_yxfm.adapter.BaseRadioAdapter;
import com.cxw.hv_yxfm.bean.TypeListEntity;
import com.cxw.hv_yxfm.net.YxFmViewModel;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1332dr;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_yxfm.ui.activity.AuthorDetailActivity */
/* loaded from: classes7.dex */
public final class AuthorDetailActivity extends BaseActivity<YxFmViewModel, BaseTitleRvLayoutBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(OooOO0.OooO0Oo);
    public int OooO = 1;
    public boolean OooOO0 = true;
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(new OooO());

    /* renamed from: com.cxw.hv_yxfm.ui.activity.AuthorDetailActivity$OooO */
    /* loaded from: classes7.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(AuthorDetailActivity.this.getIntent(), "AuthorId", null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.activity.AuthorDetailActivity$OooO00o */
    /* loaded from: classes7.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends TypeListEntity>> {

        /* renamed from: com.cxw.hv_yxfm.ui.activity.AuthorDetailActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C2979OooO00o extends AbstractC1943uw implements AbstractC2015wv<TypeListEntity, C2122zs> {
            public C2979OooO00o() {
                super(1);
            }

            public final void OooO0O0(TypeListEntity typeListEntity) {
                C1907tw.OooO0o0(typeListEntity, "it");
                SmartRefreshLayout smartRefreshLayout = AuthorDetailActivity.OooOO0O(AuthorDetailActivity.this).OooO0o;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    AuthorDetailActivity.this.OooOOo0().OoooOoo(typeListEntity.getData());
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    AuthorDetailActivity.this.OooOOo0().OooO0Oo(typeListEntity.getData());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(TypeListEntity typeListEntity) {
                OooO0O0(typeListEntity);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<TypeListEntity> v0Var) {
            AuthorDetailActivity authorDetailActivity = AuthorDetailActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(authorDetailActivity, v0Var, new C2979OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.activity.AuthorDetailActivity$OooO0O0 */
    /* loaded from: classes7.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            AuthorDetailActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.activity.AuthorDetailActivity$OooO0OO */
    /* loaded from: classes7.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AuthorDetailActivity.this.OooO = 1;
            AuthorDetailActivity.this.OooOOo();
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.activity.AuthorDetailActivity$OooO0o */
    /* loaded from: classes7.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AuthorDetailActivity.this.OooO++;
            AuthorDetailActivity.this.OooOOo();
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.activity.AuthorDetailActivity$OooOO0 */
    /* loaded from: classes7.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<BaseRadioAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final BaseRadioAdapter invoke() {
            return new BaseRadioAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseTitleRvLayoutBinding OooOO0O(AuthorDetailActivity authorDetailActivity) {
        return authorDetailActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0Oo().observe(this, new OooO00o());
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
        textView.setText("主播详情");
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOOo0(), false, 4, null);
        OooO0Oo.OooO0o.Oooo0(new OooO0OO());
        OooO0Oo.OooO0o.Oooo00o(new OooO0o());
    }

    public final String OooOOOo() {
        return (String) this.OooOO0O.getValue();
    }

    public final void OooOOo() {
        this.OooO0oO.clear();
        this.OooO0oO.put(WebvttCueParser.TAG_VOICE, "radio_by_hostid");
        this.OooO0oO.put("hostid", OooOOOo());
        this.OooO0oO.put("page_size", 10);
        this.OooO0oO.put("page", Integer.valueOf(this.OooO));
        OooO0o0().OooO0o0("https://yuepmaa.space/radioAlbum/" + OooOOOo(), this.OooO0oO, -1, this.OooOO0);
    }

    public final BaseRadioAdapter OooOOo0() {
        return (BaseRadioAdapter) this.OooO0oo.getValue();
    }
}
