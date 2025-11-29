package com.cxw.hv_hhlz.p011ui.activity;

import android.os.Bundle;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_hhlz.bean.NovelContentEntity;
import com.cxw.hv_hhlz.databinding.HhlzActivityReadNovelBinding;
import com.cxw.hv_hhlz.net.HhLzViewModel;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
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
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_hhlz.ui.activity.ReadNovelActivity */
/* loaded from: classes4.dex */
public final class ReadNovelActivity extends BaseActivity<HhLzViewModel, HhlzActivityReadNovelBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();

    /* renamed from: com.cxw.hv_hhlz.ui.activity.ReadNovelActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends NovelContentEntity>> {

        /* renamed from: com.cxw.hv_hhlz.ui.activity.ReadNovelActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2826OooO00o extends AbstractC1943uw implements AbstractC2015wv<NovelContentEntity, C2122zs> {
            public C2826OooO00o() {
                super(1);
            }

            public final void OooO0O0(NovelContentEntity novelContentEntity) {
                C1907tw.OooO0o0(novelContentEntity, DefaultDataSource.SCHEME_CONTENT);
                TextView textView = ReadNovelActivity.OooOO0O(ReadNovelActivity.this).OooO0O0;
                C1907tw.OooO0Oo(textView, "binding.chapter");
                textView.setText(novelContentEntity.getChapter_title());
                TextView textView2 = ReadNovelActivity.OooOO0O(ReadNovelActivity.this).OooO0OO;
                C1907tw.OooO0Oo(textView2, "binding.content");
                textView2.setText(novelContentEntity.getContent());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(NovelContentEntity novelContentEntity) {
                OooO0O0(novelContentEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_hhlz.ui.activity.ReadNovelActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<NovelContentEntity> v0Var) {
            ReadNovelActivity readNovelActivity = ReadNovelActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(readNovelActivity, v0Var, new C2826OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    public static final /* synthetic */ HhlzActivityReadNovelBinding OooOO0O(ReadNovelActivity readNovelActivity) {
        return readNovelActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOOOo().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo().OooO0O0);
        oo000o.Oooo00o();
        OooOO0o();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
    }

    public final void OooOO0o() {
        this.OooO0oO.clear();
        Map<String, Object> map = this.OooO0oO;
        Object OooO0O0 = C2048xr.OooO0O0(getIntent(), "chapterId", null, 2, null);
        Object obj = "";
        if (OooO0O0 == null) {
            OooO0O0 = obj;
        }
        map.put("chapter_id", OooO0O0);
        Map<String, Object> map2 = this.OooO0oO;
        Object OooO0O02 = C2048xr.OooO0O0(getIntent(), "BookId", null, 2, null);
        if (OooO0O02 != null) {
            obj = OooO0O02;
        }
        map2.put("book_id", obj);
        OooO0o0().OooOOO0(this.OooO0oO);
    }
}
