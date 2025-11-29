package com.cxw.hv_lsj.p014ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_lsj.adapter.ReadImageAdapter;
import com.cxw.hv_lsj.bean.ReadImageEntity;
import com.cxw.hv_lsj.databinding.LsjActivityReadImageBinding;
import com.cxw.hv_lsj.net.LsjViewModel;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2090yw;
import com.google.android.exoplayer2.util.C2122zs;
import java.util.Arrays;

/* renamed from: com.cxw.hv_lsj.ui.activity.ReadImageActivity */
/* loaded from: classes4.dex */
public final class ReadImageActivity extends BaseActivity<LsjViewModel, LsjActivityReadImageBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooO0OO.OooO0Oo);
    public int OooO0oo;

    /* renamed from: com.cxw.hv_lsj.ui.activity.ReadImageActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ReadImageEntity>> {

        /* renamed from: com.cxw.hv_lsj.ui.activity.ReadImageActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2858OooO00o extends AbstractC1943uw implements AbstractC2015wv<ReadImageEntity, C2122zs> {
            public C2858OooO00o() {
                super(1);
            }

            public final void OooO0O0(ReadImageEntity readImageEntity) {
                C1907tw.OooO0o0(readImageEntity, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
                ReadImageActivity.this.OooO0oo = readImageEntity.getData().size();
                ReadImageActivity.this.OooOOO().OoooOoo(readImageEntity.getData());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ReadImageEntity readImageEntity) {
                OooO0O0(readImageEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lsj.ui.activity.ReadImageActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<ReadImageEntity> v0Var) {
            ReadImageActivity readImageActivity = ReadImageActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(readImageActivity, v0Var, new C2858OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.ReadImageActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ReadImageActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.ReadImageActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<ReadImageAdapter> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ReadImageAdapter invoke() {
            return new ReadImageAdapter(0, 1, null);
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().Oooo00o().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        LsjViewModel OooO0o0 = OooO0o0();
        Integer num = (Integer) C2048xr.OooO0O0(getIntent(), "PortrayId", null, 2, null);
        OooO0o0.OooOoO0(num != null ? num.intValue() : 0);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        final LsjActivityReadImageBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooo00o();
        TextView textView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(textView, "name");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "Name", null, 2, null));
        ViewPager2 viewPager2 = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        viewPager2.setAdapter(OooOOO());
        OooO0Oo.OooO0o.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.cxw.hv_lsj.ui.activity.ReadImageActivity$initView$$inlined$with$lambda$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i) {
                int i2;
                super.onPageSelected(i);
                TextView textView2 = LsjActivityReadImageBinding.this.OooO0Oo;
                C1907tw.OooO0Oo(textView2, "index");
                C2090yw ywVar = C2090yw.OooO00o;
                i2 = this.OooO0oo;
                String format = String.format("%s/%s", Arrays.copyOf(new Object[]{Integer.valueOf(i + 1), Integer.valueOf(i2)}, 2));
                C1907tw.OooO0Oo(format, "java.lang.String.format(format, *args)");
                textView2.setText(format);
            }
        });
    }

    public final ReadImageAdapter OooOOO() {
        return (ReadImageAdapter) this.OooO0oO.getValue();
    }
}
