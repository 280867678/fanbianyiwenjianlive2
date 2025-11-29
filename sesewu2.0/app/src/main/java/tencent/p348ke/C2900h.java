package tencent.p348ke;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.comic_reader.p008ui.ComicOnlyReceiveTouchEventRecyclerView;
import com.qq.ssw.v2.nidongde.comic_reader.p008ui.ComicPreCacheLayoutManager;
import com.qq.ssw6.R;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p379le.ComicChapterAdapter;
import tencent.p379le.ComicContentAdapter;
import tencent.p410me.ComicChapter;
import tencent.p410me.ComicContentInfo;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.ViewPropertyAnimatorCompat;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;

/* compiled from: ComicReaderFragment.kt */
/* renamed from: tencent.ke.h */
/* loaded from: classes.dex */
public final class C2900h extends BaseNiDongDeFragment implements IComicReaderUI {

    /* renamed from: o0 */
    public static final /* synthetic */ int f12802o0 = 0;

    /* renamed from: i0 */
    public int f12804i0;

    /* renamed from: k0 */
    public IComicReaderPresenter f12806k0;

    /* renamed from: l0 */
    public ComicContentAdapter f12807l0;

    /* renamed from: m0 */
    public ComicChapterAdapter f12808m0;

    /* renamed from: n0 */
    public boolean f12809n0;

    /* renamed from: h0 */
    public Map<Integer, View> f12803h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public String f12805j0 = "";

    public C2900h() {
        SPRepo.m1193e();
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_comic_reader;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f12808m0 = new ComicChapterAdapter(this, R.layout.comic_chapter_item);
        RecyclerView recyclerView = (RecyclerView) m7365e1(R.id.comic_directory);
        recyclerView.setLayoutManager(new GridLayoutManager(m946M0(), 2));
        recyclerView.addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(15.0f), false, 0, 0, 14));
        ComicChapterAdapter aVar = this.f12808m0;
        if (aVar != null) {
            recyclerView.setAdapter(aVar);
            ComicChapterAdapter aVar2 = this.f12808m0;
            if (aVar2 != null) {
                aVar2.f8760i = new AbstractC2229c() { // from class: tencent.ke.a
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                        C2900h hVar = C2900h.this;
                        int i2 = C2900h.f12802o0;
                        C5964j.m2153e(hVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i);
                        ComicChapter aVar3 = obj instanceof ComicChapter ? (ComicChapter) obj : null;
                        if (aVar3 != null) {
                            IComicReaderPresenter iVar = hVar.f12806k0;
                            if (iVar != null) {
                                iVar.mo6730d(aVar3.f13749b);
                                hVar.m7364f1();
                                return;
                            }
                            C5964j.m2147k("comicReaderPresenter");
                            throw null;
                        }
                    }
                };
                ((ComicOnlyReceiveTouchEventRecyclerView) m7365e1(R.id.comic_content)).setITouchCallBack(new C2896c(this));
                ((ComicOnlyReceiveTouchEventRecyclerView) m7365e1(R.id.comic_content)).addOnScrollListener(new ComicReaderFragment(this));
                this.f12807l0 = new ComicContentAdapter(this, R.layout.comic_content_item);
                ComicOnlyReceiveTouchEventRecyclerView comicOnlyReceiveTouchEventRecyclerView = (ComicOnlyReceiveTouchEventRecyclerView) m7365e1(R.id.comic_content);
                comicOnlyReceiveTouchEventRecyclerView.setLayoutManager(new ComicPreCacheLayoutManager(m946M0()));
                ComicContentAdapter bVar = this.f12807l0;
                if (bVar != null) {
                    comicOnlyReceiveTouchEventRecyclerView.setAdapter(bVar);
                    ComicContentAdapter bVar2 = this.f12807l0;
                    if (bVar2 != null) {
                        LoadMoreModule i = bVar2.m8741i();
                        Objects.requireNonNull(i);
                        i.f5117h = 3;
                        ComicContentAdapter bVar3 = this.f12807l0;
                        if (bVar3 != null) {
                            LoadMoreModule i2 = bVar3.m8741i();
                            i2.f5110a = new OnLoadMoreListener() { // from class: tencent.ke.e
                                @Override // tencent.p244h3.OnLoadMoreListener
                                /* renamed from: a */
                                public final void mo82a() {
                                    C2900h hVar = C2900h.this;
                                    int i3 = C2900h.f12802o0;
                                    C5964j.m2153e(hVar, "this$0");
                                    if (!hVar.f12809n0) {
                                        IComicReaderPresenter iVar = hVar.f12806k0;
                                        if (iVar != null) {
                                            iVar.mo6728f();
                                        } else {
                                            C5964j.m2147k("comicReaderPresenter");
                                            throw null;
                                        }
                                    }
                                }
                            };
                            i2.m9960i(true);
                            ((ImageView) m7365e1(R.id.comic_directory_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ke.b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    C2900h hVar = C2900h.this;
                                    int i3 = C2900h.f12802o0;
                                    C5964j.m2153e(hVar, "this$0");
                                    ViewPropertyAnimatorCompat b = ViewCompat.m6537b((RecyclerView) hVar.m7365e1(R.id.comic_directory));
                                    b.m6501g(0.0f);
                                    b.m6505c(300L);
                                }
                            });
                            ((RecyclerView) m7365e1(R.id.comic_directory)).post(new Runnable() { // from class: tencent.ke.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C2900h hVar = C2900h.this;
                                    int i3 = C2900h.f12802o0;
                                    C5964j.m2153e(hVar, "this$0");
                                    ViewPropertyAnimatorCompat b = ViewCompat.m6537b((RecyclerView) hVar.m7365e1(R.id.comic_directory));
                                    b.m6501g(((RecyclerView) hVar.m7365e1(R.id.comic_directory)).getWidth());
                                    b.m6505c(0L);
                                }
                            });
                            ((RecyclerView) m7365e1(R.id.comic_directory)).postDelayed(new Runnable() { // from class: tencent.ke.d
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C2900h hVar = C2900h.this;
                                    int i3 = C2900h.f12802o0;
                                    C5964j.m2153e(hVar, "this$0");
                                    ((RecyclerView) hVar.m7365e1(R.id.comic_directory)).setVisibility(0);
                                }
                            }, 500L);
                            IComicReaderPresenter iVar = this.f12806k0;
                            if (iVar != null) {
                                String str = this.f12805j0;
                                CompositeDisposable aVar3 = this.f9200e0;
                                C5964j.m2154d(aVar3, "disposables");
                                iVar.mo6731c(str, aVar3, this);
                                Log.d("ComicReaderFragment", C5964j.m2149i("init Data isLoading ", Boolean.valueOf(this.f12809n0)));
                                this.f12809n0 = true;
                                IComicReaderPresenter iVar2 = this.f12806k0;
                                if (iVar2 != null) {
                                    iVar2.mo6733a();
                                    IComicReaderPresenter iVar3 = this.f12806k0;
                                    if (iVar3 != null) {
                                        iVar3.mo6729e();
                                    } else {
                                        C5964j.m2147k("comicReaderPresenter");
                                        throw null;
                                    }
                                } else {
                                    C5964j.m2147k("comicReaderPresenter");
                                    throw null;
                                }
                            } else {
                                C5964j.m2147k("comicReaderPresenter");
                                throw null;
                            }
                        } else {
                            C5964j.m2147k("comicContentAdapter");
                            throw null;
                        }
                    } else {
                        C5964j.m2147k("comicContentAdapter");
                        throw null;
                    }
                } else {
                    C5964j.m2147k("comicContentAdapter");
                    throw null;
                }
            } else {
                C5964j.m2147k("comicChapterAdapter");
                throw null;
            }
        } else {
            C5964j.m2147k("comicChapterAdapter");
            throw null;
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f12803h0.clear();
    }

    @Override // tencent.p348ke.IComicReaderUI
    /* renamed from: d */
    public void mo7361d() {
        AnimatorSetCompat.m2317s0("获取数据失败");
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f12804i0 = bundle.getInt("key_activity_param_1");
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f12805j0 = string;
        }
        String str = EnumC4689a.m4489b(this.f12804i0).serviceName;
        C5964j.m2154d(str, "of(platform).serviceName");
        Class<?> cls = Class.forName(str);
        C5964j.m2154d(cls, "forName(serviceName)");
        Object newInstance = cls.newInstance();
        Objects.requireNonNull(newInstance, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.comic_reader.IComicReaderPresenter");
        this.f12806k0 = (IComicReaderPresenter) newInstance;
    }

    /* renamed from: e1 */
    public View m7365e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f12803h0;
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

    @Override // tencent.p348ke.IComicReaderUI
    /* renamed from: f */
    public void mo7360f() {
        ComicContentAdapter bVar = this.f12807l0;
        if (bVar != null) {
            bVar.m8741i().m9963f();
            ComicContentAdapter bVar2 = this.f12807l0;
            if (bVar2 != null) {
                LoadMoreModule.m9962g(bVar2.m8741i(), false, 1, null);
            } else {
                C5964j.m2147k("comicContentAdapter");
                throw null;
            }
        } else {
            C5964j.m2147k("comicContentAdapter");
            throw null;
        }
    }

    /* renamed from: f1 */
    public final void m7364f1() {
        Log.d("ComicReaderFragment", "hide dirctory ui");
        ViewPropertyAnimatorCompat b = ViewCompat.m6537b((RecyclerView) m7365e1(R.id.comic_directory));
        b.m6501g(((RecyclerView) m7365e1(R.id.comic_directory)).getWidth());
        b.m6505c(300L);
    }

    /* renamed from: g1 */
    public final void m7363g1() {
        this.f12809n0 = false;
        ComicContentAdapter bVar = this.f12807l0;
        if (bVar != null) {
            bVar.m8741i().m9963f();
        } else {
            C5964j.m2147k("comicContentAdapter");
            throw null;
        }
    }

    /* renamed from: h1 */
    public final void m7362h1(ComicContentInfo bVar) {
        String U = m931U(R.string.current_set_number);
        C5964j.m2154d(U, "getString(R.string.current_set_number)");
        String format = String.format(U, Arrays.copyOf(new Object[]{outline.m3654L(outline.m3650P((char) 31532), bVar.f13752c, (char) 35805), Integer.valueOf(bVar.f13750a), Integer.valueOf(bVar.f13753d)}, 3));
        C5964j.m2154d(format, "format(format, *args)");
        ((TextView) m7365e1(R.id.comic_content_tip)).setText(format);
    }

    @Override // tencent.p348ke.IComicReaderUI
    /* renamed from: k */
    public void mo7359k(List<ComicContentInfo> list) {
        C5964j.m2153e(list, "comicData");
        Log.d("ComicReaderFragment", "resetData");
        ComicContentAdapter bVar = this.f12807l0;
        if (bVar != null) {
            bVar.m8735r(list);
            m7363g1();
            m7362h1(list.get(0));
            return;
        }
        C5964j.m2147k("comicContentAdapter");
        throw null;
    }

    @Override // tencent.p348ke.IComicReaderUI
    /* renamed from: l */
    public void mo7358l(List<ComicChapter> list) {
        C5964j.m2153e(list, "chapters");
        ((ImageView) m7365e1(R.id.comic_directory_btn)).setVisibility(0);
        ComicChapterAdapter aVar = this.f12808m0;
        if (aVar != null) {
            aVar.m8735r(list);
        } else {
            C5964j.m2147k("comicChapterAdapter");
            throw null;
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        IComicReaderPresenter iVar = this.f12806k0;
        if (iVar != null) {
            iVar.mo6732b();
            super.mo39l0();
            this.f12803h0.clear();
            return;
        }
        C5964j.m2147k("comicReaderPresenter");
        throw null;
    }

    @Override // tencent.p348ke.IComicReaderUI
    /* renamed from: p */
    public void mo7357p(List<ComicContentInfo> list) {
        C5964j.m2153e(list, "comicData");
        Log.d("ComicReaderFragment", "appendData");
        ComicContentAdapter bVar = this.f12807l0;
        if (bVar != null) {
            bVar.m8747b(list);
            m7363g1();
            return;
        }
        C5964j.m2147k("comicContentAdapter");
        throw null;
    }
}
