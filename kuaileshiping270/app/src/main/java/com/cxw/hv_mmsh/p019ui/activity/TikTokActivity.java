package com.cxw.hv_mmsh.p019ui.activity;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.ViewPagerLayoutManager;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_mmsh.R$id;
import com.cxw.hv_mmsh.adapter.TikTokAdapter;
import com.cxw.hv_mmsh.bean.Video;
import com.cxw.hv_mmsh.databinding.MmspTikTokLayoutBinding;
import com.cxw.hv_mmsh.net.MmSpViewModel;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1732p;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.o0000OO0;
import com.google.android.exoplayer2.util.o000O00;
import java.util.ArrayList;

/* renamed from: com.cxw.hv_mmsh.ui.activity.TikTokActivity */
/* loaded from: classes5.dex */
public final class TikTokActivity extends BaseActivity<MmSpViewModel, MmspTikTokLayoutBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooO0O0.OooO0Oo);
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooO0OO());
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(new OooO0o());

    /* renamed from: com.cxw.hv_mmsh.ui.activity.TikTokActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o implements AbstractC1732p {
        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO00o(int i, boolean z) {
            TikTokActivity.this.OooOOOo(i);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO0O0(boolean z, int i) {
            o000O00 o000o00;
            View Oooo0O0 = TikTokActivity.this.OooOOO0().Oooo0O0(i, R$id.tik_tok);
            if (Oooo0O0 != null && (o000o00 = o000O00.CURRENT_JZVD) != null) {
                if (Oooo0O0 != null) {
                    o0000OO0 o0000oo0 = ((TikTokPlayer) Oooo0O0).jzDataSource;
                    o0000OO0 o0000oo02 = o000o00.jzDataSource;
                    C1907tw.OooO0Oo(o0000oo02, "Jzvd.CURRENT_JZVD.jzDataSource");
                    if (o0000oo0.OooO0O0(o0000oo02.OooO0Oo())) {
                        o000O00.releaseAllVideos();
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.cxw.comment.video.TikTokPlayer");
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO0OO() {
            TikTokActivity.this.OooOOOo(0);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.TikTokActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<TikTokAdapter> {
        public static final OooO0O0 OooO0Oo = new OooO0O0();

        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final TikTokAdapter invoke() {
            return new TikTokAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.TikTokActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<ArrayList<Video>> {
        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ArrayList<Video> invoke() {
            return TikTokActivity.this.getIntent().getParcelableArrayListExtra("Videos");
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.TikTokActivity$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooO0o() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(TikTokActivity.this.getIntent(), "PageIndex", null, 2, null);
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

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        MmspTikTokLayoutBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.o00O0O();
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        ViewPagerLayoutManager viewPagerLayoutManager = new ViewPagerLayoutManager(this, 1);
        viewPagerLayoutManager.OooO0Oo(new OooO00o());
        C2122zs zsVar = C2122zs.OooO00o;
        CustomViewExtKt.OooO0Oo(recyclerView, viewPagerLayoutManager, OooOOO0(), false, 4, null);
        OooOOO0().OoooOoo(OooOOO());
        OooO0Oo.OooO0O0.scrollToPosition(OooOOOO());
    }

    public final ArrayList<Video> OooOOO() {
        return (ArrayList) this.OooO0oo.getValue();
    }

    public final TikTokAdapter OooOOO0() {
        return (TikTokAdapter) this.OooO0oO.getValue();
    }

    public final int OooOOOO() {
        return ((Number) this.OooO.getValue()).intValue();
    }

    public final void OooOOOo(int i) {
        View Oooo0O0 = OooOOO0().Oooo0O0(i, R$id.tik_tok);
        if (Oooo0O0 != null && o000O00.CURRENT_JZVD == null) {
            if (Oooo0O0 != null) {
                ((TikTokPlayer) Oooo0O0).startVideoAfterPreloading();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.comment.video.TikTokPlayer");
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        o000O00.releaseAllVideos();
    }
}
