package com.cxw.hv_mmmh.p018ui.activity;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_mmmh.databinding.MmmhActivityReadNovelBinding;
import com.cxw.hv_mmmh.net.MmMhViewModel;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;

/* renamed from: com.cxw.hv_mmmh.ui.activity.ReadNovelActivity */
/* loaded from: classes5.dex */
public final class ReadNovelActivity extends BaseActivity<MmMhViewModel, MmmhActivityReadNovelBinding> {

    /* renamed from: com.cxw.hv_mmmh.ui.activity.ReadNovelActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends String>> {

        /* renamed from: com.cxw.hv_mmmh.ui.activity.ReadNovelActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2920OooO00o extends AbstractC1943uw implements AbstractC2015wv<String, C2122zs> {
            public C2920OooO00o() {
                super(1);
            }

            public final void OooO0O0(String str) {
                C1907tw.OooO0o0(str, WebvttCueParser.TAG_VOICE);
                TextView textView = ReadNovelActivity.OooOO0O(ReadNovelActivity.this).OooO0O0;
                C1907tw.OooO0Oo(textView, "binding.content");
                textView.setText(str);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(String str) {
                OooO0O0(str);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mmmh.ui.activity.ReadNovelActivity$OooO00o$OooO0O0 */
        /* loaded from: classes5.dex */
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
        public final void onChanged(AbstractC1948v0<String> v0Var) {
            ReadNovelActivity readNovelActivity = ReadNovelActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(readNovelActivity, v0Var, new C2920OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    public static final /* synthetic */ MmmhActivityReadNovelBinding OooOO0O(ReadNovelActivity readNovelActivity) {
        return readNovelActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0OO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        MmMhViewModel OooO0o0 = OooO0o0();
        StringBuilder sb = new StringBuilder();
        sb.append("http://e.aisxdz.cn");
        String str = (String) C2048xr.OooO0O0(getIntent(), "Filepath", null, 2, null);
        if (str == null) {
            str = "";
        }
        sb.append(str);
        OooO0o0.OooOOoo(sb.toString());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.OooO0OO(Color.parseColor("#ffffff"));
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
    }
}
