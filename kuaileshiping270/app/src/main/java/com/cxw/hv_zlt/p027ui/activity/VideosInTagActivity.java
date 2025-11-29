package com.cxw.hv_zlt.p027ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.aliyun.utils.DeviceInfoUtils;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_zlt.databinding.ZltActivityVideosInTagBinding;
import com.cxw.hv_zlt.net.ZltViewModel;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_zlt.ui.activity.VideosInTagActivity */
/* loaded from: classes6.dex */
public final class VideosInTagActivity extends BaseActivity<ZltViewModel, ZltActivityVideosInTagBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooO0OO());
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(new OooO0O0());

    /* renamed from: com.cxw.hv_zlt.ui.activity.VideosInTagActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO00o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            VideosInTagActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.VideosInTagActivity$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooO0O0() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(VideosInTagActivity.this.getIntent(), "SelectType", null, 2, null);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(OooO0O0());
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.VideosInTagActivity$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(VideosInTagActivity.this.getIntent(), DeviceInfoUtils.UUID_PROP, null, 2, null);
            return str != null ? str : "";
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOO0O().observe(this, new VideosInTagActivity$createObserver$1(this));
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooOOOo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO00o(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo().OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
    }

    public final int OooOOO() {
        return ((Number) this.OooO.getValue()).intValue();
    }

    public final String OooOOOO() {
        return (String) this.OooO0oo.getValue();
    }

    public final void OooOOOo() {
        this.OooO0oO.clear();
        this.OooO0oO.put("select_type", Integer.valueOf(OooOOO()));
        this.OooO0oO.put("select_uuid", OooOOOO());
        OooO0o0().OooOoO(this.OooO0oO);
    }
}
