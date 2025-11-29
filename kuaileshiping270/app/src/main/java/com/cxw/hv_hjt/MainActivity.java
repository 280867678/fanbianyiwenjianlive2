package com.cxw.hv_hjt;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_hjt.databinding.HjtActivityMainBinding;
import com.cxw.hv_hjt.net.HjtViewModel;
import com.didi.drouter.annotation.Router;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2095z0;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.u50;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

@Router(path = "/Hjt/MainActivity")
/* loaded from: classes4.dex */
public final class MainActivity extends BaseActivity<HjtViewModel, HjtActivityMainBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public final String[] OooO0oo = {"北京", "天津", "上海", "重庆", "成都", "武汉", "长沙", "深圳", "南京", "杭州", "合肥", "福州", "南昌", "太原", "石家庄", "郑州", "沈阳", "长春", "哈尔滨", "济南", "海口", "贵阳", "昆明", "西安", "兰州", "西宁", "呼和浩特", "南宁", "拉萨", "银川", "乌鲁木齐"};

    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO00o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            MainActivity mainActivity = MainActivity.this;
            Intent intent = new Intent(mainActivity, SearchActivity.class);
            C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(new C1795qs[0], 0));
            mainActivity.startActivity(intent);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0oO().observe(this, new MainActivity$createObserver$1(this));
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        this.OooO0oO.clear();
        this.OooO0oO.put("deviceId", C1450h1.OooO0Oo(C1450h1.OooO0O0, "OAID", null, 2, null));
        this.OooO0oO.put("code", "");
        this.OooO0oO.put(TtmlNode.TAG_DIV, "c");
        a60 OooO0OO = a60.OooO0OO(u50.OooO0Oo("application/json"), C1623m.OooO00o(this.OooO0oO));
        C1907tw.OooO0Oo(OooO0OO, "RequestBody.create(\n    …am.toJson()\n            )");
        OooO0o0().OooO0o(OooO0OO);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0OO;
        C1907tw.OooO0Oo(imageView, "binding.search");
        C1768q.OooO0O0(imageView, 0L, new OooO00o(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo().OooO0O0);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C2095z0.OooO0Oo.OooO00o().OooO0OO().clear();
        super.onDestroy();
    }
}
