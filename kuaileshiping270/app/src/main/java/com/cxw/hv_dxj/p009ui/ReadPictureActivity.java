package com.cxw.hv_dxj.p009ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_dxj.adapter.PictureAdapter;
import com.cxw.hv_dxj.bean.PicturesEntity;
import com.cxw.hv_dxj.databinding.DxjActivityReadPictureBinding;
import com.cxw.hv_dxj.net.DxjViewModel;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;

/* renamed from: com.cxw.hv_dxj.ui.ReadPictureActivity */
/* loaded from: classes3.dex */
public final class ReadPictureActivity extends BaseActivity<DxjViewModel, DxjActivityReadPictureBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooO0OO.OooO0Oo);

    /* renamed from: com.cxw.hv_dxj.ui.ReadPictureActivity$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends PicturesEntity>> {

        /* renamed from: com.cxw.hv_dxj.ui.ReadPictureActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C2808OooO00o extends AbstractC1943uw implements AbstractC2015wv<PicturesEntity, C2122zs> {
            public C2808OooO00o() {
                super(1);
            }

            public final void OooO0O0(PicturesEntity picturesEntity) {
                C1907tw.OooO0o0(picturesEntity, TtmlNode.TAG_P);
                ReadPictureActivity.this.OooOO0o().OoooOoo(picturesEntity);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(PicturesEntity picturesEntity) {
                OooO0O0(picturesEntity);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<PicturesEntity> v0Var) {
            ReadPictureActivity readPictureActivity = ReadPictureActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(readPictureActivity, v0Var, new C2808OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_dxj.ui.ReadPictureActivity$OooO0O0 */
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

    /* renamed from: com.cxw.hv_dxj.ui.ReadPictureActivity$OooO0OO */
    /* loaded from: classes3.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<PictureAdapter> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final PictureAdapter invoke() {
            return new PictureAdapter(0, 1, null);
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0oO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        DxjViewModel OooO0o0 = OooO0o0();
        Integer num = (Integer) C2048xr.OooO0O0(getIntent(), "PicId", null, 2, null);
        OooO0o0.OooO0Oo(num != null ? num.intValue() : 0);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.o00O0O();
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo().OooO0OO;
        C1907tw.OooO0Oo(recyclerView, "binding.rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOO0o(), false, 4, null);
    }

    public final PictureAdapter OooOO0o() {
        return (PictureAdapter) this.OooO0oO.getValue();
    }
}
