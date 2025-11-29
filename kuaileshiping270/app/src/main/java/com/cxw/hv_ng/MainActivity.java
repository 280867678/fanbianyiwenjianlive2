package com.cxw.hv_ng;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.ViewPagerLayoutManager;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_ng.databinding.GvActivityMainBinding;
import com.didi.drouter.annotation.Router;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1732p;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1546jt;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.DialogC1196a;
import com.google.android.exoplayer2.util.o0000OO0;
import com.google.android.exoplayer2.util.o000O00;
import com.google.android.exoplayer2.util.oo00;

@Router(path = "/OnlineGirl/MainActivity")
/* loaded from: classes5.dex */
public final class MainActivity extends BaseActivity<BaseViewModel, GvActivityMainBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooO0OO.OooO0Oo);
    public DialogC1196a OooO0oo;

    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {

        /* renamed from: com.cxw.hv_ng.MainActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class View$OnClickListenerC2941OooO00o implements View.OnClickListener {
            public View$OnClickListenerC2941OooO00o() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1450h1.OooO0O0.OooO0o0("Line", "https://hzwdd.cn/all/xjj/video.php");
                DialogC1196a aVar = MainActivity.this.OooO0oo;
                if (aVar != null) {
                    aVar.dismiss();
                }
                MainActivity.this.OooOOOO().notifyDataSetChanged();
            }
        }

        /* loaded from: classes5.dex */
        public static final class OooO0O0 implements View.OnClickListener {
            public OooO0O0() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1450h1.OooO0O0.OooO0o0("Line", "https://api.diskgirl.com/video/dy/jp2.php");
                DialogC1196a aVar = MainActivity.this.OooO0oo;
                if (aVar != null) {
                    aVar.dismiss();
                }
                MainActivity.this.OooOOOO().notifyDataSetChanged();
            }
        }

        /* loaded from: classes5.dex */
        public static final class OooO0OO implements View.OnClickListener {
            public OooO0OO() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1450h1.OooO0O0.OooO0o0("Line", "https://api.diskgirl.com/video");
                DialogC1196a aVar = MainActivity.this.OooO0oo;
                if (aVar != null) {
                    aVar.dismiss();
                }
                MainActivity.this.OooOOOO().notifyDataSetChanged();
            }
        }

        /* loaded from: classes5.dex */
        public static final class OooO0o implements View.OnClickListener {
            public OooO0o() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1450h1.OooO0O0.OooO0o0("Line", "https://api.diskgirl.com/video/tik.php");
                DialogC1196a aVar = MainActivity.this.OooO0oo;
                if (aVar != null) {
                    aVar.dismiss();
                }
                MainActivity.this.OooOOOO().notifyDataSetChanged();
            }
        }

        public OooO00o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            MainActivity mainActivity = MainActivity.this;
            DialogC1196a.OooO00o oooO00o = new DialogC1196a.OooO00o(mainActivity, 0, 2, null);
            oooO00o.OooO0o0(R$layout.gv_change_dialog_layout);
            oooO00o.OooO0OO();
            oooO00o.OooO0O0(true);
            oooO00o.OooO0o(R$id.line1, new View$OnClickListenerC2941OooO00o());
            oooO00o.OooO0o(R$id.line2, new OooO0O0());
            oooO00o.OooO0o(R$id.line3, new OooO0OO());
            oooO00o.OooO0o(R$id.line4, new OooO0o());
            mainActivity.OooO0oo = oooO00o.OooO0oo();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements AbstractC1732p {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO00o(int i, boolean z) {
            MainActivity.this.OooOOOo(i);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO0O0(boolean z, int i) {
            o000O00 o000o00;
            View Oooo0O0 = MainActivity.this.OooOOOO().Oooo0O0(i, R$id.player);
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
            MainActivity.this.OooOOOo(0);
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<GirlVideoAdapter> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final GirlVideoAdapter invoke() {
            return new GirlVideoAdapter(0, 1, null);
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        oo00.OooO0O0(oo00.OooO00o, this, null, null, null, 14, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    @SuppressLint({"NotifyDataSetChanged"})
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.change");
        C1768q.OooO0O0(imageView, 0L, new OooO00o(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1450h1.OooO0O0.OooO0o0("Line", "https://hzwdd.cn/all/xjj/video.php");
        GvActivityMainBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0O0);
        oo000o.o00Oo0();
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0OO;
        C1907tw.OooO0Oo(recyclerView, "rv");
        ViewPagerLayoutManager viewPagerLayoutManager = new ViewPagerLayoutManager(this, 1);
        viewPagerLayoutManager.OooO0Oo(new OooO0O0());
        C2122zs zsVar = C2122zs.OooO00o;
        CustomViewExtKt.OooO0Oo(recyclerView, viewPagerLayoutManager, OooOOOO(), false, 4, null);
        OooOOOO().OoooOoo(C1546jt.OooO0Oo("", "", ""));
    }

    public final GirlVideoAdapter OooOOOO() {
        return (GirlVideoAdapter) this.OooO0oO.getValue();
    }

    public final void OooOOOo(int i) {
        View Oooo0O0 = OooOOOO().Oooo0O0(i, R$id.player);
        if (Oooo0O0 != null && o000O00.CURRENT_JZVD == null) {
            if (Oooo0O0 != null) {
                ((TikTokPlayer) Oooo0O0).startVideoAfterPreloading();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.comment.video.TikTokPlayer");
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!o000O00.backPress()) {
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        o000O00.releaseAllVideos();
    }
}
