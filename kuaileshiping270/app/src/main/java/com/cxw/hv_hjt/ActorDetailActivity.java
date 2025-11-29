package com.cxw.hv_hjt;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_hjt.adapter.ActorPicAdapter;
import com.cxw.hv_hjt.bean.ActorDetailEntity;
import com.cxw.hv_hjt.databinding.HjtActivityActorDetailBinding;
import com.cxw.hv_hjt.net.HjtViewModel;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1801qy;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2090yw;
import com.google.android.exoplayer2.util.C2122zs;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class ActorDetailActivity extends BaseActivity<HjtViewModel, HjtActivityActorDetailBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooO0O0.OooO0Oo);

    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ActorDetailEntity>> {

        /* renamed from: com.cxw.hv_hjt.ActorDetailActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2829OooO00o extends AbstractC1943uw implements AbstractC2015wv<ActorDetailEntity, C2122zs> {
            public C2829OooO00o() {
                super(1);
            }

            public final void OooO0O0(ActorDetailEntity actorDetailEntity) {
                C1907tw.OooO0o0(actorDetailEntity, "d");
                ActorDetailActivity.this.OooOOO0().OoooOoo(actorDetailEntity.getBgImgs());
                HjtActivityActorDetailBinding OooOO0O = ActorDetailActivity.OooOO0O(ActorDetailActivity.this);
                LinearLayout linearLayout = OooOO0O.OooO0Oo;
                C1907tw.OooO0Oo(linearLayout, DefaultDataSource.SCHEME_CONTENT);
                C1768q.OooO0oo(linearLayout);
                TextView textView = OooOO0O.OooO0O0;
                C1907tw.OooO0Oo(textView, "actorInfo");
                C2090yw ywVar = C2090yw.OooO00o;
                String string = ActorDetailActivity.this.getResources().getString(R$string.hjt_actor_info);
                C1907tw.OooO0Oo(string, "resources.getString(R.string.hjt_actor_info)");
                String cityName = actorDetailEntity.getCityName();
                StringBuilder sb = new StringBuilder();
                sb.append(actorDetailEntity.getPrice());
                sb.append('-');
                sb.append(actorDetailEntity.getNightPrice());
                String format = String.format(string, Arrays.copyOf(new Object[]{C1801qy.OoooO0(actorDetailEntity.getCreatedAt(), new String[]{"T"}, false, 0, 6, null).get(0), cityName + actorDetailEntity.getAddress(), Integer.valueOf(actorDetailEntity.getAge()), Integer.valueOf(actorDetailEntity.getHeightNum()), sb.toString(), actorDetailEntity.getServiceTags()}, 6));
                C1907tw.OooO0Oo(format, "java.lang.String.format(format, *args)");
                textView.setText(format);
                TextView textView2 = OooOO0O.OooO0OO;
                C1907tw.OooO0Oo(textView2, "contactInfo");
                textView2.setText(actorDetailEntity.getContactDtl());
                TextView textView3 = OooOO0O.OooO0o0;
                C1907tw.OooO0Oo(textView3, "des");
                textView3.setText(actorDetailEntity.getInfo());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ActorDetailEntity actorDetailEntity) {
                OooO0O0(actorDetailEntity);
                return C2122zs.OooO00o;
            }
        }

        /* loaded from: classes4.dex */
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
        public final void onChanged(AbstractC1948v0<ActorDetailEntity> v0Var) {
            ActorDetailActivity actorDetailActivity = ActorDetailActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(actorDetailActivity, v0Var, new C2829OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<ActorPicAdapter> {
        public static final OooO0O0 OooO0Oo = new OooO0O0();

        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ActorPicAdapter invoke() {
            return new ActorPicAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ HjtActivityActorDetailBinding OooOO0O(ActorDetailActivity actorDetailActivity) {
        return actorDetailActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0OO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        HjtViewModel OooO0o0 = OooO0o0();
        Integer num = (Integer) C2048xr.OooO0O0(getIntent(), "ActorId", null, 2, null);
        OooO0o0.OooO0o0(num != null ? num.intValue() : 0);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.OooOO0O(true);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo().OooO0o;
        C1907tw.OooO0Oo(recyclerView, "binding.rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this) { // from class: com.cxw.hv_hjt.ActorDetailActivity$initView$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        }, OooOOO0(), false, 4, null);
    }

    public final ActorPicAdapter OooOOO0() {
        return (ActorPicAdapter) this.OooO0oO.getValue();
    }
}
