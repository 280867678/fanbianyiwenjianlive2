package com.hex.wanshiwu.v2.nidongde.lsj.search;

import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.donkingliang.labels.LabelsView;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.lsj.api.LSJApi;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJHotSearchVideosResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJHotSearchVideosResponseType;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJHotWord;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJHotWordsResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJHotWordsResponseType;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJSearchVideosResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJSearchVideosResponseType;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJVideo;
import com.hex.wanshiwu.v2.nidongde.lsj.video.LSJVideosAdapter;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p253p.p258e.C2114b;
import p013c.p059c.p060a.p072g.p077c.p253p.p258e.C2118f;
import p013c.p059c.p060a.p072g.p077c.p253p.p258e.C2119g;
import p013c.p059c.p060a.p072g.p077c.p253p.p258e.C2121i;
import p013c.p059c.p060a.p072g.p077c.p253p.p258e.C2126n;
import p013c.p059c.p060a.p072g.p077c.p253p.p258e.C2127o;
import us.ljj.vip01.C5413R;

/* compiled from: LSJSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.search.LSJSearchFragment */
/* loaded from: classes2.dex */
public final class LSJSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30573ea = new Companion(null);

    /* renamed from: fa */
    public LSJSearchAdapter f30574fa;

    /* renamed from: ga */
    public LSJVideosAdapter f30575ga;

    /* renamed from: ha */
    public int f30576ha;

    /* renamed from: ja */
    public TextView f30578ja;
    @NotNull

    /* renamed from: ia */
    public String f30577ia = "";

    /* renamed from: ka */
    public int f30579ka = Platform.LSJ.f31561ua;

    /* compiled from: LSJSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.search.LSJSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LSJSearchFragment m12462a(int i) {
            LSJSearchFragment lSJSearchFragment = new LSJSearchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            lSJSearchFragment.m38703m(bundle);
            return lSJSearchFragment;
        }
    }

    /* renamed from: d */
    public static final void m12463d(LSJSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12497Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.xj_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m12489Va();
        m12488Wa();
        m12490Ua();
        m12495Pa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        Bundle j = m38714j();
        if (j != null) {
            this.f30579ka = j.getInt("key_activity_param_1");
        }
    }

    /* renamed from: Na */
    public final void m12497Na() {
        int i;
        LSJApi a = LSJApi.f30444a.m12592a();
        if (a != null) {
            this.f30576ha++;
            if (this.f30576ha == 1) {
                i = 0;
            } else {
                LSJVideosAdapter lSJVideosAdapter = this.f30575ga;
                if (lSJVideosAdapter != null) {
                    i = ((LSJVideo) _Collections.m4183f((List<? extends Object>) lSJVideosAdapter.m31952j())).getVideoId();
                } else {
                    Intrinsics.m3918f("searchResultAdapter");
                    throw null;
                }
            }
            this.f29027ca.mo5602b(LSJApi.DefaultImpls.m12586a(a, 0, this.f30577ia, i, 0, 9, null).m5665a(C2121i.f8203a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.p.e.m
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LSJSearchFragment.m12475a(LSJSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.p.e.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LSJSearchFragment.m12476a(LSJSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m12496Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f30576ha = 0;
        this.f30577ia = obj;
        m12497Na();
        m12491Ta();
        m12486Ya();
    }

    /* renamed from: Pa */
    public final void m12495Pa() {
        if (LSJApi.f30444a.m12592a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            LSJApi a = LSJApi.f30444a.m12592a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m12597b().m5665a(C2126n.f8208a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.p.e.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LSJSearchFragment.m12469b(LSJSearchFragment.this, (List) obj);
                }
            }, C2118f.f8200a));
            CompositeDisposable compositeDisposable2 = this.f29027ca;
            LSJApi a2 = LSJApi.f30444a.m12592a();
            Intrinsics.m3934a(a2);
            compositeDisposable2.mo5602b(a2.m12606a().m5665a(C2119g.f8201a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.p.e.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LSJSearchFragment.m12464c(LSJSearchFragment.this, (List) obj);
                }
            }, C2127o.f8209a));
        }
    }

    /* renamed from: Qa */
    public final View m12494Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f30578ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m12493Ra() {
        View R = m38794R();
        IBinder iBinder = null;
        Object systemService = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getContext().getSystemService("input_method");
        if (systemService != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            View currentFocus = m38814Ca().getCurrentFocus();
            if (currentFocus != null) {
                iBinder = currentFocus.getWindowToken();
            }
            inputMethodManager.hideSoftInputFromWindow(iBinder, 2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
    }

    /* renamed from: Sa */
    public final void m12492Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m12491Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m12490Ua() {
        this.f30575ga = new LSJVideosAdapter(this.f30579ka, this, R.layout.lsj_video_item);
        LSJVideosAdapter lSJVideosAdapter = this.f30575ga;
        if (lSJVideosAdapter != null) {
            lSJVideosAdapter.m31943r().m31815c(true);
            LSJVideosAdapter lSJVideosAdapter2 = this.f30575ga;
            if (lSJVideosAdapter2 != null) {
                lSJVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.p.e.l
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        LSJSearchFragment.m12463d(LSJSearchFragment.this);
                    }
                });
                LSJVideosAdapter lSJVideosAdapter3 = this.f30575ga;
                if (lSJVideosAdapter3 != null) {
                    lSJVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.p.e.h
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            LSJSearchFragment.m12477a(LSJSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), false, 0, 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    LSJVideosAdapter lSJVideosAdapter4 = this.f30575ga;
                    if (lSJVideosAdapter4 != null) {
                        recyclerView.setAdapter(lSJVideosAdapter4);
                        LSJVideosAdapter lSJVideosAdapter5 = this.f30575ga;
                        if (lSJVideosAdapter5 != null) {
                            lSJVideosAdapter5.m31983b(m12494Qa());
                        } else {
                            Intrinsics.m3918f("searchResultAdapter");
                            throw null;
                        }
                    } else {
                        Intrinsics.m3918f("searchResultAdapter");
                        throw null;
                    }
                } else {
                    Intrinsics.m3918f("searchResultAdapter");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            Intrinsics.m3918f("searchResultAdapter");
            throw null;
        }
    }

    /* renamed from: Va */
    public final void m12489Va() {
        this.f30574fa = new LSJSearchAdapter(this.f30579ka, this, R.layout.xj_index_item_header, R.layout.lsj_video_item);
        View R = m38794R();
        View view = null;
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.search_container))).setBackgroundResource(R.color.lsg_bg);
        View R2 = m38794R();
        ((RelativeLayout) (R2 == null ? null : R2.findViewById(C5413R.C5417id.xj_search_container))).setBackgroundResource(R.color.lsg_bg);
        View R3 = m38794R();
        ((EditText) (R3 == null ? null : R3.findViewById(C5413R.C5417id.search_input))).setBackgroundResource(R.drawable.lsg_shape_search_video);
        View R4 = m38794R();
        ((Button) (R4 == null ? null : R4.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.p.e.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LSJSearchFragment.m12480a(LSJSearchFragment.this, view2);
            }
        });
        View R5 = m38794R();
        ((EditText) (R5 == null ? null : R5.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.p.e.j
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return LSJSearchFragment.m12479a(LSJSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R6 = m38794R();
        if (R6 != null) {
            view = R6.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.lsj.search.LSJSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    LSJSearchFragment lSJSearchFragment = LSJSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        lSJSearchFragment.m12492Sa();
                        lSJSearchFragment.m12485Za();
                        lSJSearchFragment.m12493Ra();
                    }
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }
        });
    }

    /* renamed from: Wa */
    public final void m12488Wa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(8.0f), false, 0, 0, 14, null));
        View R3 = m38794R();
        RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian));
        LSJSearchAdapter lSJSearchAdapter = this.f30574fa;
        if (lSJSearchAdapter != null) {
            recyclerView.setAdapter(lSJSearchAdapter);
            LSJSearchAdapter lSJSearchAdapter2 = this.f30574fa;
            if (lSJSearchAdapter2 != null) {
                lSJSearchAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.p.e.a
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        LSJSearchFragment.m12470b(LSJSearchFragment.this, baseQuickAdapter, view, i);
                    }
                });
            } else {
                Intrinsics.m3918f("searchTuiJianAdapter");
                throw null;
            }
        } else {
            Intrinsics.m3918f("searchTuiJianAdapter");
            throw null;
        }
    }

    /* renamed from: Xa */
    public final View m12487Xa() {
        String str = "没有找到与" + this.f30577ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f30577ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f30577ia.length() + a, 33);
        TextView textView = this.f30578ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f30578ja;
            if (textView2 != null) {
                return textView2;
            }
            Intrinsics.m3918f("emptyViewContentUI");
            throw null;
        }
        Intrinsics.m3918f("emptyViewContentUI");
        throw null;
    }

    /* renamed from: Ya */
    public final void m12486Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m12485Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public static final void m12474a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "热词获取失败");
    }

    /* renamed from: b */
    public static final List m12472b(LSJEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LSJHotWordsResponse) it.deserialization(new LSJHotWordsResponseType())).getList();
    }

    /* renamed from: c */
    public static final List m12466c(LSJEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LSJHotSearchVideosResponse) it.deserialization(new LSJHotSearchVideosResponseType())).getData();
    }

    /* renamed from: b */
    public static final void m12469b(LSJSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m12473a(it);
    }

    /* renamed from: c */
    public static final void m12464c(LSJSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m12467b(it);
    }

    /* renamed from: a */
    public final void m12473a(List<LSJHotWord> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.setLabelBackgroundResource(R.drawable.xz_category_select_bg);
        labelsView.setBackgroundResource(R.color.lsg_bg);
        labelsView.setLabelTextColor(m38807G().getColor(R.color.white));
        labelsView.m31649a(list, C2114b.f8196a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.p.e.p
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                LSJSearchFragment.m12478a(LSJSearchFragment.this, textView, obj, i);
            }
        });
        LSJSearchAdapter lSJSearchAdapter = this.f30574fa;
        if (lSJSearchAdapter != null) {
            Intrinsics.m3926b(view, "view");
            BaseQuickAdapter.m31977b(lSJSearchAdapter, view, 0, 0, 6, null);
            return;
        }
        Intrinsics.m3918f("searchTuiJianAdapter");
        throw null;
    }

    /* renamed from: b */
    public static final void m12468b(Throwable th) {
        ToastUtils.m8718a((CharSequence) "热门搜索获取失败");
    }

    /* renamed from: b */
    public final void m12467b(List<LSJVideo> list) {
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new CommonIndexSectionModel(true, "热门推荐"));
            for (LSJVideo lSJVideo : list) {
                arrayList.add(new CommonIndexSectionModel(false, lSJVideo));
            }
            LSJSearchAdapter lSJSearchAdapter = this.f30574fa;
            if (lSJSearchAdapter != null) {
                lSJSearchAdapter.m31976b(arrayList);
            } else {
                Intrinsics.m3918f("searchTuiJianAdapter");
                throw null;
            }
        }
    }

    /* renamed from: b */
    public static final void m12470b(LSJSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            LSJVideo lSJVideo = c instanceof LSJVideo ? (LSJVideo) c : null;
            if (lSJVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(lSJVideo.getId(), lSJVideo.getTitle(), lSJVideo.getVideoImg(), lSJVideo.getPlayUrl(), Platform.LSJ.f31562va, lSJVideo.getKw()), false, null);
            }
        }
    }

    /* renamed from: a */
    public static final CharSequence m12483a(TextView textView, int i, LSJHotWord lSJHotWord) {
        return lSJHotWord.getHotTitle();
    }

    /* renamed from: a */
    public static final void m12478a(LSJSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText(((LSJHotWord) obj).getHotTitle());
            this$0.m12496Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJHotWord");
    }

    /* renamed from: a */
    public static final void m12477a(LSJSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        LSJVideo lSJVideo = obj instanceof LSJVideo ? (LSJVideo) obj : null;
        if (lSJVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(lSJVideo.getId(), lSJVideo.getTitle(), lSJVideo.getVideoImg(), lSJVideo.getPlayUrl(), Platform.LSJ.f31562va, lSJVideo.getKw()), false, null);
        }
    }

    /* renamed from: a */
    public static final void m12480a(LSJSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m12479a(LSJSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m12493Ra();
        this$0.m12496Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m12482a(LSJEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LSJSearchVideosResponse) it.deserialization(new LSJSearchVideosResponseType())).getList();
    }

    /* renamed from: a */
    public static final void m12475a(LSJSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        LSJVideosAdapter lSJVideosAdapter = this$0.f30575ga;
        if (lSJVideosAdapter != null) {
            lSJVideosAdapter.m31943r().m31810h();
            int i = this$0.f30576ha;
            Intrinsics.m3926b(it, "it");
            this$0.m12484a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m12476a(LSJSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        LSJVideosAdapter lSJVideosAdapter = this$0.f30575ga;
        if (lSJVideosAdapter != null) {
            lSJVideosAdapter.m31943r().m31810h();
            LSJVideosAdapter lSJVideosAdapter2 = this$0.f30575ga;
            if (lSJVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(lSJVideosAdapter2.m31943r(), false, 1, null);
                ToastUtils.m8718a((CharSequence) "无更多更数据");
                return;
            }
            Intrinsics.m3918f("searchResultAdapter");
            throw null;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public final void m12484a(int i, List<LSJVideo> list) {
        if (list.isEmpty()) {
            LSJVideosAdapter lSJVideosAdapter = this.f30575ga;
            if (lSJVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(lSJVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            LSJVideosAdapter lSJVideosAdapter2 = this.f30575ga;
            if (lSJVideosAdapter2 != null) {
                lSJVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            LSJVideosAdapter lSJVideosAdapter3 = this.f30575ga;
            if (lSJVideosAdapter3 != null) {
                lSJVideosAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m12487Xa();
        }
    }
}
