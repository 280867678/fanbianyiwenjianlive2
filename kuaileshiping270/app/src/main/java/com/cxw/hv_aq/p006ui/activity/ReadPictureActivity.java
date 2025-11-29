package com.cxw.hv_aq.p006ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_aq.adapter.ReadPictureAdapter;
import com.cxw.hv_aq.bean.ReadPicAndNovelEntity;
import com.cxw.hv_aq.databinding.AqActivityReadPictureBinding;
import com.cxw.hv_aq.net.AqViewModel;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.u50;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_aq.ui.activity.ReadPictureActivity */
/* loaded from: classes3.dex */
public final class ReadPictureActivity extends BaseActivity<AqViewModel, AqActivityReadPictureBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(OooO0OO.OooO0Oo);

    /* renamed from: com.cxw.hv_aq.ui.activity.ReadPictureActivity$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ReadPicAndNovelEntity>> {

        /* renamed from: com.cxw.hv_aq.ui.activity.ReadPictureActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C2788OooO00o extends AbstractC1943uw implements AbstractC2015wv<ReadPicAndNovelEntity, C2122zs> {
            public C2788OooO00o() {
                super(1);
            }

            public final void OooO0O0(ReadPicAndNovelEntity readPicAndNovelEntity) {
                C1907tw.OooO0o0(readPicAndNovelEntity, "d");
                ReadPictureActivity.this.OooOO0o().OoooOoo(readPicAndNovelEntity.getPic());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ReadPicAndNovelEntity readPicAndNovelEntity) {
                OooO0O0(readPicAndNovelEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_aq.ui.activity.ReadPictureActivity$OooO00o$OooO0O0 */
        /* loaded from: classes3.dex */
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
        public final void onChanged(AbstractC1948v0<ReadPicAndNovelEntity> v0Var) {
            ReadPictureActivity readPictureActivity = ReadPictureActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(readPictureActivity, v0Var, new C2788OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.activity.ReadPictureActivity$OooO0O0 */
    /* loaded from: classes3.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ReadPictureActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.activity.ReadPictureActivity$OooO0OO */
    /* loaded from: classes3.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<ReadPictureAdapter> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ReadPictureAdapter invoke() {
            return new ReadPictureAdapter(0, 1, null);
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOOO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooOOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        AqActivityReadPictureBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOO0o(), false, 4, null);
    }

    public final ReadPictureAdapter OooOO0o() {
        return (ReadPictureAdapter) this.OooO0oo.getValue();
    }

    public final void OooOOO0() {
        this.OooO0oO.clear();
        Map<String, Object> map = this.OooO0oO;
        int OooO0O02 = C2048xr.OooO0O0(getIntent(), "id", null, 2, null);
        if (OooO0O02 == null) {
            OooO0O02 = 0;
        }
        map.put("id", OooO0O02);
        a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json"), C1623m.OooO00o(this.OooO0oO));
        C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …am.toJson()\n            )");
        OooO0o0().OooO0o0(OooO0OO2);
    }
}
