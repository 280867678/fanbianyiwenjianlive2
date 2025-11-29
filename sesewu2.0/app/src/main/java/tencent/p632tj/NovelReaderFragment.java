package tencent.p632tj;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.bifan.txtreaderlib.main.TxtReaderView;
import com.github.ybq.android.spinkit.SpinKitView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p542qm.EnumC4689a;
import tencent.p605sn.XJUtil;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;
import tencent.p707w1.TxtMsg;
import tencent.p738x1.ILoadListener;
import tencent.p738x1.IPageChangeListener;
import tencent.p769y1.TxtConfig;
import tencent.p769y1.TxtReaderBaseView;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.tj.d */
/* loaded from: classes.dex */
public final class NovelReaderFragment extends BaseNiDongDeFragment implements INovelReaderUI {

    /* renamed from: l0 */
    public static final /* synthetic */ int f20825l0 = 0;

    /* renamed from: i0 */
    public int f20827i0;

    /* renamed from: k0 */
    public INovelReaderPresenter f20829k0;

    /* renamed from: h0 */
    public Map<Integer, View> f20826h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public String f20828j0 = "";

    /* compiled from: NovelReaderFragment.kt */
    /* renamed from: tencent.tj.d$a */
    /* loaded from: classes.dex */
    public static final class C5511a implements ILoadListener {
        @Override // tencent.p738x1.ILoadListener
        /* renamed from: a */
        public void mo802a(TxtMsg lVar) {
        }

        @Override // tencent.p738x1.ILoadListener
        /* renamed from: b */
        public void mo1640b() {
        }

        @Override // tencent.p738x1.ILoadListener
        /* renamed from: c */
        public void mo801c(String str) {
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_novel_reader;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((TxtReaderView) m3299e1(R.id.novel_view)).setTextSize(70);
        ((TxtReaderView) m3299e1(R.id.novel_view)).setTextBold(true);
        ((TxtReaderView) m3299e1(R.id.novel_view)).m12070I(XJUtil.m3453y(R.color.novel_reader_bg), Color.parseColor("#adbac7"));
        ((TxtReaderView) m3299e1(R.id.novel_view)).m12071H();
        TxtConfig.m769a(m946M0(), 400);
        ((TxtReaderView) m3299e1(R.id.novel_view)).setPageChangeListener(new IPageChangeListener() { // from class: tencent.tj.a
            @Override // tencent.p738x1.IPageChangeListener
            /* renamed from: a */
            public final void mo1639a(float f) {
                String str;
                NovelReaderFragment dVar = NovelReaderFragment.this;
                int i = NovelReaderFragment.f20825l0;
                C5964j.m2153e(dVar, "this$0");
                float f2 = f * ((float) IjkMediaCodecInfo.RANK_MAX);
                if (!Float.isNaN(f2)) {
                    int round = Math.round(f2);
                    if (round == 1000) {
                        str = "100%";
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append(round / 10.0d);
                        sb.append('%');
                        str = sb.toString();
                    }
                    ((TextView) dVar.m3299e1(R.id.novel_read_progress)).setText(str);
                    return;
                }
                throw new IllegalArgumentException("Cannot round NaN value.");
            }
        });
        INovelReaderPresenter bVar = this.f20829k0;
        if (bVar != null) {
            String str = this.f20828j0;
            CompositeDisposable aVar = this.f9200e0;
            C5964j.m2154d(aVar, "disposables");
            bVar.mo3015c(str, aVar, this);
            INovelReaderPresenter bVar2 = this.f20829k0;
            if (bVar2 != null) {
                bVar2.mo3017a();
            } else {
                C5964j.m2147k("novelReaderPresenter");
                throw null;
            }
        } else {
            C5964j.m2147k("novelReaderPresenter");
            throw null;
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f20826h0.clear();
    }

    @Override // tencent.p632tj.INovelReaderUI
    /* renamed from: d */
    public void mo3300d() {
        AnimatorSetCompat.m2317s0("获取数据失败");
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f20827i0 = bundle.getInt("key_activity_param_1");
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f20828j0 = string;
        }
        String str = EnumC4689a.m4489b(this.f20827i0).serviceName;
        C5964j.m2154d(str, "of(platform).serviceName");
        Class<?> cls = Class.forName(str);
        C5964j.m2154d(cls, "forName(serviceName)");
        Object newInstance = cls.newInstance();
        Objects.requireNonNull(newInstance, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.novel_reader.INovelReaderPresenter");
        this.f20829k0 = (INovelReaderPresenter) newInstance;
    }

    /* renamed from: e1 */
    public View m3299e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20826h0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.f25994P;
        if (view2 == null || (findViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // tencent.p632tj.INovelReaderUI
    /* renamed from: j */
    public void mo3298j(String str) {
        C5964j.m2153e(str, "novelFilePath");
        ((SpinKitView) m3299e1(R.id.loading_view)).setVisibility(8);
        TxtReaderView txtReaderView = (TxtReaderView) m3299e1(R.id.novel_view);
        txtReaderView.post(new TxtReaderBaseView(txtReaderView, str, new C5511a()));
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        INovelReaderPresenter bVar = this.f20829k0;
        if (bVar != null) {
            bVar.mo3016b();
            ((TxtReaderView) m3299e1(R.id.novel_view)).getTxtReaderContext().m767a();
            super.mo39l0();
            this.f20826h0.clear();
            return;
        }
        C5964j.m2147k("novelReaderPresenter");
        throw null;
    }
}
