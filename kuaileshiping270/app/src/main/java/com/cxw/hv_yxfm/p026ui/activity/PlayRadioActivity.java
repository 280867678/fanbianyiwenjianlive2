package com.cxw.hv_yxfm.p026ui.activity;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.Key;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.databinding.ActivityPlayRadioLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_yxfm.R$drawable;
import com.cxw.hv_yxfm.R$id;
import com.cxw.hv_yxfm.R$layout;
import com.cxw.hv_yxfm.adapter.RadioListAdapter;
import com.cxw.hv_yxfm.bean.RadioDetailEntity;
import com.google.android.exoplayer2.util.AbstractC1455h6;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1401fo;
import com.google.android.exoplayer2.util.C1440gs;
import com.google.android.exoplayer2.util.C1489i6;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2058y0;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.DialogC1196a;
import com.google.android.exoplayer2.util.o000Oo0;
import com.google.android.exoplayer2.util.oOO;
import java.util.ArrayList;

/* renamed from: com.cxw.hv_yxfm.ui.activity.PlayRadioActivity */
/* loaded from: classes6.dex */
public final class PlayRadioActivity extends BaseActivity<BaseViewModel, ActivityPlayRadioLayoutBinding> {
    public DialogC1196a OooO0oO;
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooO0O0());
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(new OooOO0O());
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooO00o());
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(OooOOO0.OooO0Oo);
    public final OooOO0 OooOO0o = new OooOO0();

    /* renamed from: com.cxw.hv_yxfm.ui.activity.PlayRadioActivity$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO implements SeekBar.OnSeekBarChangeListener {
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            C1907tw.OooO0o0(seekBar, "seekBar");
            if (z) {
                C1489i6.OooOO0o.OooO00o().OooOOOO(i);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            C1907tw.OooO0o0(seekBar, "seekBar");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            C1907tw.OooO0o0(seekBar, "seekBar");
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.activity.PlayRadioActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooO00o() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(PlayRadioActivity.this.getIntent(), "Pos", null, 2, null);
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

    /* renamed from: com.cxw.hv_yxfm.ui.activity.PlayRadioActivity$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(PlayRadioActivity.this.getIntent(), "img", null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.activity.PlayRadioActivity$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            int id = view.getId();
            if (id == R$id.ivList) {
                PlayRadioActivity.OooOO0o(PlayRadioActivity.this).show();
            } else if (id == R$id.ivPlay) {
                if (C1489i6.OooOO0o.OooO00o().OooO0o()) {
                    C1489i6.OooOO0o.OooO00o().OooO();
                } else {
                    C1489i6.OooOO0o.OooO00o().OooOO0();
                }
            } else if (id == R$id.ivNext) {
                C1489i6.OooOO0o.OooO00o().OooO0oO();
            } else if (id == R$id.ivLast) {
                C1489i6.OooOO0o.OooO00o().OooOO0o();
            } else if (id == R$id.finish) {
                PlayRadioActivity.this.finish();
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.activity.PlayRadioActivity$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o implements oOO {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "<anonymous parameter 0>");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            C1489i6.OooOO0o.OooO00o().OooOO0O(i);
            PlayRadioActivity.OooOO0o(PlayRadioActivity.this).dismiss();
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.activity.PlayRadioActivity$OooOO0 */
    /* loaded from: classes6.dex */
    public static final class OooOO0 implements AbstractC1455h6 {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1455h6
        public void OooO00o(RadioDetailEntity.C1033T.Radio radio) {
            C1907tw.OooO0o0(radio, "info");
            TextView textView = PlayRadioActivity.OooOO0O(PlayRadioActivity.this).OooOO0O;
            C1907tw.OooO0Oo(textView, "binding.musicInfo");
            textView.setText(radio.getName());
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1455h6
        public void OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1455h6
        public void OooO0OO(long j, long j2) {
            ActivityPlayRadioLayoutBinding OooOO0O = PlayRadioActivity.OooOO0O(PlayRadioActivity.this);
            SeekBar seekBar = OooOO0O.OooOO0o;
            C1907tw.OooO0Oo(seekBar, "seekBar");
            seekBar.setMax((int) j2);
            SeekBar seekBar2 = OooOO0O.OooOO0o;
            C1907tw.OooO0Oo(seekBar2, "seekBar");
            seekBar2.setProgress((int) j);
            TextView textView = OooOO0O.OooO0Oo;
            C1907tw.OooO0Oo(textView, "currentTime");
            textView.setText(o000Oo0.OooOOO(j));
            TextView textView2 = OooOO0O.OooO0O0;
            C1907tw.OooO0Oo(textView2, "allTime");
            textView2.setText(o000Oo0.OooOOO(j2));
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1455h6
        public void OooO0Oo() {
            PlayRadioActivity.OooOO0O(PlayRadioActivity.this).OooOO0.setImageResource(R$drawable.ic_player_playing);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1455h6
        public void onPause() {
            PlayRadioActivity.OooOO0O(PlayRadioActivity.this).OooOO0.setImageResource(R$drawable.ic_player_paused);
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.activity.PlayRadioActivity$OooOO0O */
    /* loaded from: classes6.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<ArrayList<RadioDetailEntity.C1033T.Radio>> {
        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ArrayList<RadioDetailEntity.C1033T.Radio> invoke() {
            ArrayList<RadioDetailEntity.C1033T.Radio> parcelableArrayListExtra = PlayRadioActivity.this.getIntent().getParcelableArrayListExtra("RadioInfo");
            return parcelableArrayListExtra != null ? parcelableArrayListExtra : new ArrayList<>();
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.activity.PlayRadioActivity$OooOOO0 */
    /* loaded from: classes6.dex */
    public static final class OooOOO0 extends AbstractC1943uw implements AbstractC1618lv<RadioListAdapter> {
        public static final OooOOO0 OooO0Oo = new OooOOO0();

        public OooOOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final RadioListAdapter invoke() {
            return new RadioListAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ ActivityPlayRadioLayoutBinding OooOO0O(PlayRadioActivity playRadioActivity) {
        return playRadioActivity.OooO0Oo();
    }

    public static final /* synthetic */ DialogC1196a OooOO0o(PlayRadioActivity playRadioActivity) {
        DialogC1196a aVar = playRadioActivity.OooO0oO;
        if (aVar != null) {
            return aVar;
        }
        C1907tw.OooOo00("mRadioInfoListDialog");
        throw null;
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        C2058y0 y0Var = C2058y0.OooO00o;
        C1401fo.OooO0O0("currentSpeed", Float.class).OooO0O0(this, new Observer<T>() { // from class: com.cxw.hv_yxfm.ui.activity.PlayRadioActivity$initData$$inlined$observe$1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                C1489i6.OooOO0o.OooO00o().OooOOoo(((Number) t).floatValue());
            }
        });
        C2058y0 y0Var2 = C2058y0.OooO00o;
        C1401fo.OooO0O0("currentStatus", Integer.class).OooO0O0(this, new Observer<T>() { // from class: com.cxw.hv_yxfm.ui.activity.PlayRadioActivity$initData$$inlined$observe$2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                C1489i6.OooOO0o.OooO00o().OooOOOo(((Number) t).intValue());
            }
        });
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        C1768q.OooO0oO(new View[]{OooO0Oo().OooO0oO, OooO0Oo().OooO0o0, OooO0Oo().OooO, OooO0Oo().OooO0o, OooO0Oo().OooOO0}, 0L, new OooO0OO(), 2, null);
        OooOOo0().OooooOo(new OooO0o());
        OooO0Oo().OooOO0o.setOnSeekBarChangeListener(new OooO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        OooOOO0();
        Glide.with((FragmentActivity) this).load(OooOOOO()).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new C1440gs(20, 60))).into(OooO0Oo().OooOOOO);
        Glide.with((FragmentActivity) this).load(OooOOOO()).into(OooO0Oo().OooOOO);
        TextView textView = OooO0Oo().OooOO0O;
        C1907tw.OooO0Oo(textView, "binding.musicInfo");
        textView.setText(OooOOOo().get(0).getName());
        C1489i6.OooOO0o.OooO00o().OooOOo0(this.OooOO0o);
        C1489i6.OooOO0o.OooO00o().OooOOo(OooOOOo(), OooOOO());
        C1489i6.OooOO0o.OooO00o().OooOOOO(32000L);
        C1489i6.OooOO0o.OooO00o().OooOO0();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo().OooO0OO);
        oo000o.o00O0O();
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(OooO0Oo().OooOOO, Key.ROTATION, 0.0f, 360.0f);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(27500L);
        ofFloat.setRepeatCount(-1);
        ofFloat.start();
    }

    public final int OooOOO() {
        return ((Number) this.OooOO0.getValue()).intValue();
    }

    public final void OooOOO0() {
        DialogC1196a.OooO00o oooO00o = new DialogC1196a.OooO00o(this, 0, 2, null);
        oooO00o.OooO0o0(R$layout.base_radio_info_list_dialog_layout);
        oooO00o.OooO0OO();
        oooO00o.OooO0O0(true);
        DialogC1196a OooO00o2 = oooO00o.OooO00o();
        this.OooO0oO = OooO00o2;
        if (OooO00o2 != null) {
            RecyclerView recyclerView = (RecyclerView) OooO00o2.OooO0O0(R$id.radio_rv);
            if (recyclerView != null) {
                CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOOo0(), false, 4, null);
            }
            OooOOo0().OoooOoo(OooOOOo());
            return;
        }
        C1907tw.OooOo00("mRadioInfoListDialog");
        throw null;
    }

    public final String OooOOOO() {
        return (String) this.OooO0oo.getValue();
    }

    public final ArrayList<RadioDetailEntity.C1033T.Radio> OooOOOo() {
        return (ArrayList) this.OooO.getValue();
    }

    public final RadioListAdapter OooOOo0() {
        return (RadioListAdapter) this.OooOO0O.getValue();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C1489i6.OooOO0o.OooO00o().OooO0oo();
        super.onDestroy();
    }
}
