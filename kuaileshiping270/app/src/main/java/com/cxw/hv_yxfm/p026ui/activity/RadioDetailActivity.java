package com.cxw.hv_yxfm.p026ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_yxfm.adapter.RadioListAdapter;
import com.cxw.hv_yxfm.bean.RadioDetailEntity;
import com.cxw.hv_yxfm.databinding.YxfmActivityRadioDetailBinding;
import com.cxw.hv_yxfm.net.YxFmViewModel;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1440gs;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.o000Oo0;
import com.google.android.exoplayer2.util.oOO;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_yxfm.ui.activity.RadioDetailActivity */
/* loaded from: classes6.dex */
public final class RadioDetailActivity extends BaseActivity<YxFmViewModel, YxfmActivityRadioDetailBinding> {
    public RadioDetailEntity OooO;
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(OooO0o.OooO0Oo);

    /* renamed from: com.cxw.hv_yxfm.ui.activity.RadioDetailActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends RadioDetailEntity>> {

        /* renamed from: com.cxw.hv_yxfm.ui.activity.RadioDetailActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2980OooO00o extends AbstractC1943uw implements AbstractC2015wv<RadioDetailEntity, C2122zs> {
            public C2980OooO00o() {
                super(1);
            }

            public final void OooO0O0(RadioDetailEntity radioDetailEntity) {
                C1907tw.OooO0o0(radioDetailEntity, "T");
                RadioDetailActivity.this.OooO = radioDetailEntity;
                YxfmActivityRadioDetailBinding OooOO0O = RadioDetailActivity.OooOO0O(RadioDetailActivity.this);
                TextView textView = OooOO0O.OooO0oo;
                C1907tw.OooO0Oo(textView, "radioName");
                textView.setText(radioDetailEntity.getData().getName());
                TextView textView2 = OooOO0O.OooO0OO;
                C1907tw.OooO0Oo(textView2, "authorName");
                textView2.setText(radioDetailEntity.getData().getHost().getName());
                TextView textView3 = OooOO0O.OooO0o;
                C1907tw.OooO0Oo(textView3, "desc");
                textView3.setText(radioDetailEntity.getData().getDesc());
                Glide.with((FragmentActivity) RadioDetailActivity.this).load(radioDetailEntity.getData().getCover_img()).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new C1440gs(20, 60))).into(OooOO0O.OooO0oO);
                Glide.with((FragmentActivity) RadioDetailActivity.this).load(radioDetailEntity.getData().getCover_img()).into(OooOO0O.OooOO0);
                Glide.with((FragmentActivity) RadioDetailActivity.this).load(radioDetailEntity.getData().getHost().getImg()).into(OooOO0O.OooO0O0);
                RadioDetailActivity.this.OooOOOO().OoooOoo(radioDetailEntity.getData().getRadio_list());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(RadioDetailEntity radioDetailEntity) {
                OooO0O0(radioDetailEntity);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<RadioDetailEntity> v0Var) {
            RadioDetailActivity radioDetailActivity = RadioDetailActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(radioDetailActivity, v0Var, new C2980OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.activity.RadioDetailActivity$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 implements View.OnClickListener {
        public OooO0O0() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RadioDetailActivity.this.finish();
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.activity.RadioDetailActivity$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO implements oOO {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "<anonymous parameter 0>");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            RadioDetailActivity radioDetailActivity = RadioDetailActivity.this;
            C1795qs[] qsVarArr = {C1976vs.OooO00o("RadioInfo", RadioDetailActivity.OooOO0o(radioDetailActivity).getData().getRadio_list()), C1976vs.OooO00o("Pos", Integer.valueOf(i)), C1976vs.OooO00o("img", RadioDetailActivity.OooOO0o(RadioDetailActivity.this).getData().getCover_img())};
            Intent intent = new Intent(radioDetailActivity, PlayRadioActivity.class);
            C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
            radioDetailActivity.startActivity(intent);
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.activity.RadioDetailActivity$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<RadioListAdapter> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final RadioListAdapter invoke() {
            return new RadioListAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ YxfmActivityRadioDetailBinding OooOO0O(RadioDetailActivity radioDetailActivity) {
        return radioDetailActivity.OooO0Oo();
    }

    public static final /* synthetic */ RadioDetailEntity OooOO0o(RadioDetailActivity radioDetailActivity) {
        RadioDetailEntity radioDetailEntity = radioDetailActivity.OooO;
        if (radioDetailEntity != null) {
            return radioDetailEntity;
        }
        C1907tw.OooOo00("mRadioList");
        throw null;
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0OO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooOOOo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooO0Oo().OooO0Oo.setOnClickListener(new OooO0O0());
        OooOOOO().OooooOo(new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        YxfmActivityRadioDetailBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.o00O0O();
        oo000o.Oooo00o();
        OooO0Oo.OooO0o0.setPadding(0, o000Oo0.OooO0Oo(this), 0, 0);
        RecyclerView recyclerView = OooO0Oo.OooO;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOOOO(), false, 4, null);
    }

    public final RadioListAdapter OooOOOO() {
        return (RadioListAdapter) this.OooO0oo.getValue();
    }

    public final void OooOOOo() {
        String stringExtra = getIntent().getStringExtra("RadioId");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.OooO0oO.clear();
        this.OooO0oO.put(WebvttCueParser.TAG_VOICE, "radio_album_info");
        this.OooO0oO.put("album_id", stringExtra);
        this.OooO0oO.put("device_type", 1);
        OooO0o0().OooO0o0("https://yuepmaa.space/radioAlbum/" + stringExtra, this.OooO0oO, 4, true);
    }
}
