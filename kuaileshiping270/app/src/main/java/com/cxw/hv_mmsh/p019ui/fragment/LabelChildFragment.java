package com.cxw.hv_mmsh.p019ui.fragment;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mmsh.adapter.VideoThumbAdapter;
import com.cxw.hv_mmsh.bean.Video;
import com.cxw.hv_mmsh.bean.VideosEntity;
import com.cxw.hv_mmsh.net.MmSpViewModel;
import com.cxw.hv_mmsh.p019ui.activity.TikTokActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1439gr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.u50;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.cxw.hv_mmsh.ui.fragment.LabelChildFragment */
/* loaded from: classes5.dex */
public final class LabelChildFragment extends BaseFragment<MmSpViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOOo = new OooO00o(null);
    public int OooO;
    public int OooOO0;
    public int OooOOO0;
    public String OooOO0O = "";
    public final Map<String, Object> OooOO0o = new LinkedHashMap();
    public final AbstractC1615ls OooOOO = C1687ns.OooO0O0(OooO0o.OooO0Oo);
    public final ArrayList<Integer> OooOOOO = new ArrayList<>();

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.LabelChildFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO implements oOO {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            LabelChildFragment labelChildFragment = LabelChildFragment.this;
            C1795qs[] qsVarArr = {C1976vs.OooO00o("Videos", baseQuickAdapter.OooOOoo()), C1976vs.OooO00o("PageIndex", Integer.valueOf(i))};
            FragmentActivity activity = labelChildFragment.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, TikTokActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                activity.startActivity(intent);
            }
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.LabelChildFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final LabelChildFragment OooO00o(int i, int i2, int i3, String str) {
            C1907tw.OooO0o0(str, "labelName");
            LabelChildFragment labelChildFragment = new LabelChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            bundle.putInt("Type", i2);
            bundle.putInt("ChoiceId", i3);
            bundle.putString("LabelName", str);
            C2122zs zsVar = C2122zs.OooO00o;
            labelChildFragment.setArguments(bundle);
            return labelChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.LabelChildFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends VideosEntity>> {

        /* renamed from: com.cxw.hv_mmsh.ui.fragment.LabelChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideosEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideosEntity videosEntity) {
                C1907tw.OooO0o0(videosEntity, WebvttCueParser.TAG_VOICE);
                for (Video video : videosEntity.getVideo()) {
                    LabelChildFragment.this.OooOOOO.add(Integer.valueOf(video.getVideoId()));
                }
                SmartRefreshLayout smartRefreshLayout = LabelChildFragment.OooOOo0(LabelChildFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    VideoThumbAdapter OooOo0 = LabelChildFragment.this.OooOo0();
                    List<Video> video2 = videosEntity.getVideo();
                    ArrayList arrayList = new ArrayList();
                    for (T t : video2) {
                        if (!((Video) t).isAd()) {
                            arrayList.add(t);
                        }
                    }
                    OooOo0.OoooOoo(arrayList);
                } else if (videosEntity.getVideo().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    VideoThumbAdapter OooOo02 = LabelChildFragment.this.OooOo0();
                    List<Video> video3 = videosEntity.getVideo();
                    ArrayList arrayList2 = new ArrayList();
                    for (T t2 : video3) {
                        if (!((Video) t2).isAd()) {
                            arrayList2.add(t2);
                        }
                    }
                    OooOo02.OooO0Oo(arrayList2);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideosEntity videosEntity) {
                OooO0O0(videosEntity);
                return C2122zs.OooO00o;
            }
        }

        public OooO0O0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<VideosEntity> v0Var) {
            LabelChildFragment labelChildFragment = LabelChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(labelChildFragment, v0Var, new OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.LabelChildFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements AbstractC1439gr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            LabelChildFragment.this.OooOOOO.clear();
            LabelChildFragment.this.OooOo0O();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            LabelChildFragment.this.OooOo0O();
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.LabelChildFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<VideoThumbAdapter> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideoThumbAdapter invoke() {
            return new VideoThumbAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(LabelChildFragment labelChildFragment) {
        return labelChildFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOOoo().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 3), OooOo0(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_mmsh.ui.fragment.LabelChildFragment$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                rect.top = C1257bp.OooO0O0(2);
                rect.right = C1257bp.OooO0O0(1);
                rect.left = C1257bp.OooO0O0(1);
            }
        });
        OooO0oO.OooO0OO.Oooo0O0(new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0().OooooOo(new OooO());
    }

    public final VideoThumbAdapter OooOo0() {
        return (VideoThumbAdapter) this.OooOOO.getValue();
    }

    public final void OooOo0O() {
        this.OooOO0o.clear();
        int i = this.OooOO0;
        if (i == 1) {
            this.OooOO0o.put("choiceSort", 0);
            this.OooOO0o.put("hotspotId", 1);
            this.OooOO0o.put("hotspotSort", Integer.valueOf(this.OooO + 1));
        } else if (i == 2) {
            this.OooOO0o.put("choiceSort", 0);
            this.OooOO0o.put("hotspotId", 2);
            this.OooOO0o.put("hotspotSort", Integer.valueOf(this.OooO + 1));
        } else if (i != 3) {
            this.OooOO0o.put("choiceSort", Integer.valueOf(this.OooO + 1));
            this.OooOO0o.put("hotspotId", 0);
            this.OooOO0o.put("hotspotSort", 0);
            this.OooOO0o.put("tagTitle", this.OooOO0O);
        } else {
            this.OooOO0o.put("choiceSort", Integer.valueOf(this.OooO + 1));
            this.OooOO0o.put("hotspotId", 0);
            this.OooOO0o.put("hotspotSort", 0);
        }
        this.OooOO0o.put("choiceId", Integer.valueOf(this.OooOOO0));
        this.OooOO0o.put("pageSize", 30);
        this.OooOO0o.put("videoIds", this.OooOOOO);
        this.OooOO0o.put("videoType", 1);
        String OooOo0o = OooOo0o();
        a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json"), C1623m.OooO00o(this.OooOO0o));
        C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …am.toJson()\n            )");
        OooO().OooOOO(OooOo0o, OooO0OO2);
    }

    public final String OooOo0o() {
        int i = this.OooOO0;
        return (i == 1 || i == 2) ? "queryVideoByHotspot" : i != 3 ? "queryVideoByTag" : "queryVideoByChoice";
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        int i = 0;
        this.OooO = arguments != null ? arguments.getInt("PageIndex") : 0;
        Bundle arguments2 = getArguments();
        this.OooOOO0 = arguments2 != null ? arguments2.getInt("ChoiceId") : 0;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (str = arguments3.getString("LabelName")) == null) {
            str = "";
        }
        this.OooOO0O = str;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            i = arguments4.getInt("Type");
        }
        this.OooOO0 = i;
    }
}
