package com.cxw.hv_lsj.p014ui.activity;

import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.video.PropertyJZMediaExo;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_lsj.R$mipmap;
import com.cxw.hv_lsj.adapter.HomeVideoLabelAdapter;
import com.cxw.hv_lsj.bean.C1005T;
import com.cxw.hv_lsj.databinding.LsjActivityPlayVideoBinding;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1448h;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.flexbox.FlexboxLayoutManager;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.Arrays;

/* renamed from: com.cxw.hv_lsj.ui.activity.PlayVideoActivity$createObserver$1 */
/* loaded from: classes4.dex */
public final class PlayVideoActivity$createObserver$1<T> implements Observer<AbstractC1948v0<? extends C1005T>> {
    public final /* synthetic */ PlayVideoActivity OooO00o;

    /* renamed from: com.cxw.hv_lsj.ui.activity.PlayVideoActivity$createObserver$1$1 */
    /* loaded from: classes4.dex */
    public static final class C10081 extends AbstractC1943uw implements AbstractC2015wv<C1005T, C2122zs> {

        /* renamed from: com.cxw.hv_lsj.ui.activity.PlayVideoActivity$createObserver$1$1$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
            public final /* synthetic */ C1005T OooO0o0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(C1005T t) {
                super(1);
                this.OooO0o0 = t;
            }

            public final void OooO0O0(View view) {
                C1907tw.OooO0o0(view, "it");
                PlayVideoActivity playVideoActivity = PlayVideoActivity$createObserver$1.this.OooO00o;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("ActorId", Integer.valueOf(this.OooO0o0.getUserId())), C1976vs.OooO00o("NickName", this.OooO0o0.getNickName())};
                Intent intent = new Intent(playVideoActivity, ActorVodListActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                playVideoActivity.startActivity(intent);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
                OooO0O0(view);
                return C2122zs.OooO00o;
            }
        }

        public C10081() {
            super(1);
        }

        public final void OooO0O0(final C1005T t) {
            LsjActivityPlayVideoBinding OooO0Oo;
            HomeVideoLabelAdapter OooOOO0;
            HomeVideoLabelAdapter OooOOO02;
            LsjActivityPlayVideoBinding OooO0Oo2;
            C1907tw.OooO0o0(t, WebvttCueParser.TAG_VOICE);
            OooO0Oo = PlayVideoActivity$createObserver$1.this.OooO00o.OooO0Oo();
            TikTokPlayer tikTokPlayer = OooO0Oo.OooO0o0;
            tikTokPlayer.setUp("https://app.clapid.me/api/m3u8/decode/dynamic?path=" + t.getVideoUrl(), "", 0, PropertyJZMediaExo.class);
            OooO0Oo.OooO0o0.startButton.performClick();
            RequestManager with = Glide.with((FragmentActivity) PlayVideoActivity$createObserver$1.this.OooO00o);
            with.load("Lsj" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "LsjImgUrl", null, 2, null) + t.getCoverImg().get(0)).into(OooO0Oo.OooO0o0.posterImageView);
            final PlayVideoActivity playVideoActivity = PlayVideoActivity$createObserver$1.this.OooO00o;
            FlexboxLayoutManager playVideoActivity$createObserver$1$1$$special$$inlined$with$lambda$1 = new FlexboxLayoutManager(playVideoActivity, this, t) { // from class: com.cxw.hv_lsj.ui.activity.PlayVideoActivity$createObserver$1$1$$special$$inlined$with$lambda$1
                @Override // com.google.android.flexbox.FlexboxLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollVertically() {
                    return false;
                }
            };
            playVideoActivity$createObserver$1$1$$special$$inlined$with$lambda$1.setFlexDirection(0);
            playVideoActivity$createObserver$1$1$$special$$inlined$with$lambda$1.setFlexWrap(1);
            playVideoActivity$createObserver$1$1$$special$$inlined$with$lambda$1.setJustifyContent(0);
            RecyclerView recyclerView = OooO0Oo.OooO0Oo;
            C1907tw.OooO0Oo(recyclerView, "tagRv");
            OooOOO0 = PlayVideoActivity$createObserver$1.this.OooO00o.OooOOO0();
            CustomViewExtKt.OooO0Oo(recyclerView, playVideoActivity$createObserver$1$1$$special$$inlined$with$lambda$1, OooOOO0, false, 4, null);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(t) { // from class: com.cxw.hv_lsj.ui.activity.PlayVideoActivity$createObserver$1$1$$special$$inlined$with$lambda$2
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                    C1907tw.OooO0o0(rect, "outRect");
                    C1907tw.OooO0o0(view, "view");
                    C1907tw.OooO0o0(recyclerView2, "parent");
                    C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                    if (recyclerView2.getChildAdapterPosition(view) != 0) {
                        rect.left = C1448h.OooO00o(PlayVideoActivity$createObserver$1.this.OooO00o, 6);
                    }
                }
            });
            OooOOO02 = PlayVideoActivity$createObserver$1.this.OooO00o.OooOOO0();
            OooOOO02.OoooOoo(t.getTagTitles());
            TextView textView = OooO0Oo.OooO0o;
            C1907tw.OooO0Oo(textView, "vodTitle");
            textView.setText(t.getTitle());
            TextView textView2 = OooO0Oo.OooO0OO;
            C1907tw.OooO0Oo(textView2, "nickName");
            textView2.setText(t.getNickName());
            RequestManager with2 = Glide.with((FragmentActivity) PlayVideoActivity$createObserver$1.this.OooO00o);
            with2.load("Lsj" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "LsjImgUrl", null, 2, null) + t.getLogo()).apply((BaseRequestOptions<?>) new RequestOptions().placeholder(R$mipmap.lsj_ic_cir_app)).into(OooO0Oo.OooO0O0);
            OooO0Oo2 = PlayVideoActivity$createObserver$1.this.OooO00o.OooO0Oo();
            CircleImageView circleImageView = OooO0Oo2.OooO0O0;
            C1907tw.OooO0Oo(circleImageView, "binding.ci");
            C1768q.OooO0O0(circleImageView, 0L, new OooO00o(t), 1, null);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(C1005T t) {
            OooO0O0(t);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.PlayVideoActivity$createObserver$1$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
        public static final OooO00o OooO0Oo = new OooO00o();

        public OooO00o() {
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

    public PlayVideoActivity$createObserver$1(PlayVideoActivity playVideoActivity) {
        this.OooO00o = playVideoActivity;
    }

    /* renamed from: OooO00o */
    public final void onChanged(AbstractC1948v0<C1005T> v0Var) {
        PlayVideoActivity playVideoActivity = this.OooO00o;
        C1907tw.OooO0Oo(v0Var, "resultState");
        C1268c.OooO0OO(playVideoActivity, v0Var, new C10081(), OooO00o.OooO0Oo, null, 8, null);
    }
}
