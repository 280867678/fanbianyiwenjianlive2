package com.hex.wanshiwu.v2.nidongde.avfan.search;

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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.donkingliang.labels.LabelsView;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.avfan.api.AVFApi;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFVideo;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFYuanChuangVideosResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFYuanChuangVideosResponseType;
import com.hex.wanshiwu.v2.nidongde.avfan.category.AVFVideoAdapter;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJHotWord;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJHotWordsResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJHotWordsResponseType;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJVideo;
import com.hex.wanshiwu.v2.nidongde.lsj.search.LSJSearchAdapter;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p189b.p193d.C1716f;
import p013c.p059c.p060a.p072g.p077c.p189b.p193d.C1717g;
import p013c.p059c.p060a.p072g.p077c.p189b.p193d.C1720j;
import p013c.p059c.p060a.p072g.p077c.p189b.p193d.C1722l;
import us.ljj.vip01.C5413R;

/* compiled from: AVFSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.search.AVFSearchFragment */
/* loaded from: classes2.dex */
public final class AVFSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29449ea = new Companion(null);

    /* renamed from: fa */
    public LSJSearchAdapter f29450fa;

    /* renamed from: ga */
    public AVFVideoAdapter f29451ga;

    /* renamed from: ha */
    public int f29452ha;

    /* renamed from: ja */
    public TextView f29454ja;
    @NotNull

    /* renamed from: ia */
    public String f29453ia = "";

    /* renamed from: ka */
    public int f29455ka = Platform.AVF.f31561ua;

    /* compiled from: AVFSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.search.AVFSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AVFSearchFragment m14103a(int i) {
            AVFSearchFragment aVFSearchFragment = new AVFSearchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            aVFSearchFragment.m38703m(bundle);
            return aVFSearchFragment;
        }
    }

    /* renamed from: d */
    public static final void m14104d(AVFSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14134Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.xj_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m14126Va();
        m14125Wa();
        m14127Ua();
        m14132Pa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        Bundle j = m38714j();
        if (j != null) {
            this.f29455ka = j.getInt("key_activity_param_1");
        }
    }

    /* renamed from: Na */
    public final void m14134Na() {
        int i;
        AVFApi a = AVFApi.f29312a.m14248a();
        if (a != null) {
            this.f29452ha++;
            if (this.f29452ha == 1) {
                i = 0;
            } else {
                AVFVideoAdapter aVFVideoAdapter = this.f29451ga;
                if (aVFVideoAdapter != null) {
                    i = ((AVFVideo) _Collections.m4183f((List<? extends Object>) aVFVideoAdapter.m31952j())).getVideoId();
                } else {
                    Intrinsics.m3918f("searchResultAdapter");
                    throw null;
                }
            }
            this.f29027ca.mo5602b(AVFApi.DefaultImpls.m14243a(a, 0, this.f29453ia, i, 1, (Object) null).m5665a(C1717g.f7755a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.b.d.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFSearchFragment.m14112a(AVFSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.b.d.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFSearchFragment.m14113a(AVFSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m14133Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f29452ha = 0;
        this.f29453ia = obj;
        m14134Na();
        m14128Ta();
        m14123Ya();
    }

    /* renamed from: Pa */
    public final void m14132Pa() {
        if (AVFApi.f29312a.m14248a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            AVFApi a = AVFApi.f29312a.m14248a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m14252b().m5665a(C1722l.f7760a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.b.d.k
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFSearchFragment.m14106b(AVFSearchFragment.this, (List) obj);
                }
            }, C1716f.f7754a));
        }
    }

    /* renamed from: Qa */
    public final View m14131Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f29454ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m14130Ra() {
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
    public final void m14129Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m14128Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m14127Ua() {
        RequestOptions requestOptions = this.f29455ka == Platform.AVF.f31561ua ? AppConst.AVFConfig.f28761i : AppConst.TJJConfig.f28920f;
        Intrinsics.m3926b(requestOptions, "if (platform == Platform.AVF.type) com.hex.wanshiwu.v2.config.AppConst.AVFConfig.AVF_IMAGE_LOAD_OPTIONS else com.hex.wanshiwu.v2.config.AppConst.TJJConfig.TJJ_IMAGE_LOAD_OPTIONS");
        this.f29451ga = new AVFVideoAdapter(this, R.layout.avf_video_item, requestOptions);
        AVFVideoAdapter aVFVideoAdapter = this.f29451ga;
        if (aVFVideoAdapter != null) {
            aVFVideoAdapter.m31943r().m31815c(true);
            AVFVideoAdapter aVFVideoAdapter2 = this.f29451ga;
            if (aVFVideoAdapter2 != null) {
                aVFVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.b.d.c
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        AVFSearchFragment.m14104d(AVFSearchFragment.this);
                    }
                });
                AVFVideoAdapter aVFVideoAdapter3 = this.f29451ga;
                if (aVFVideoAdapter3 != null) {
                    aVFVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.b.d.a
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            AVFSearchFragment.m14114a(AVFSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new LinearLayoutManager(m38810Ea()));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(6), (int) SizeUtil.m14510a(4), (int) SizeUtil.m14510a(4)));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    AVFVideoAdapter aVFVideoAdapter4 = this.f29451ga;
                    if (aVFVideoAdapter4 != null) {
                        recyclerView.setAdapter(aVFVideoAdapter4);
                        AVFVideoAdapter aVFVideoAdapter5 = this.f29451ga;
                        if (aVFVideoAdapter5 != null) {
                            aVFVideoAdapter5.m31983b(m14131Qa());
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
    public final void m14126Va() {
        this.f29450fa = new LSJSearchAdapter(this.f29455ka, this, R.layout.xj_index_item_header, R.layout.lsj_video_item);
        View R = m38794R();
        View view = null;
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.search_container))).setBackgroundResource(R.color.avf_bg);
        View R2 = m38794R();
        ((RelativeLayout) (R2 == null ? null : R2.findViewById(C5413R.C5417id.xj_search_container))).setBackgroundResource(R.color.avf_bg);
        View R3 = m38794R();
        ((EditText) (R3 == null ? null : R3.findViewById(C5413R.C5417id.search_input))).setBackgroundResource(R.drawable.lsg_shape_search_video);
        View R4 = m38794R();
        ((Button) (R4 == null ? null : R4.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.b.d.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AVFSearchFragment.m14117a(AVFSearchFragment.this, view2);
            }
        });
        View R5 = m38794R();
        ((EditText) (R5 == null ? null : R5.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.b.d.m
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return AVFSearchFragment.m14116a(AVFSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R6 = m38794R();
        if (R6 != null) {
            view = R6.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.avfan.search.AVFSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    AVFSearchFragment aVFSearchFragment = AVFSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        aVFSearchFragment.m14129Sa();
                        aVFSearchFragment.m14122Za();
                        aVFSearchFragment.m14130Ra();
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
    public final void m14125Wa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(8.0f), false, 0, 0, 14, null));
        View R3 = m38794R();
        RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian));
        LSJSearchAdapter lSJSearchAdapter = this.f29450fa;
        if (lSJSearchAdapter != null) {
            recyclerView.setAdapter(lSJSearchAdapter);
            LSJSearchAdapter lSJSearchAdapter2 = this.f29450fa;
            if (lSJSearchAdapter2 != null) {
                lSJSearchAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.b.d.e
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        AVFSearchFragment.m14107b(AVFSearchFragment.this, baseQuickAdapter, view, i);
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
    public final View m14124Xa() {
        String str = "没有找到与" + this.f29453ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f29453ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f29453ia.length() + a, 33);
        TextView textView = this.f29454ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f29454ja;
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
    public final void m14123Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m14122Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public static final void m14111a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "热词获取失败");
    }

    /* renamed from: b */
    public static final List m14109b(AVFEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LSJHotWordsResponse) it.deserialization(new LSJHotWordsResponseType())).getList();
    }

    /* renamed from: b */
    public static final void m14106b(AVFSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m14110a(it);
    }

    /* renamed from: a */
    public final void m14110a(List<LSJHotWord> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.setLabelBackgroundResource(R.drawable.xz_category_select_bg);
        labelsView.setBackgroundResource(R.color.avf_bg);
        labelsView.setLabelTextColor(m38807G().getColor(R.color.white));
        labelsView.m31649a(list, C1720j.f7758a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.b.d.i
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                AVFSearchFragment.m14115a(AVFSearchFragment.this, textView, obj, i);
            }
        });
        LSJSearchAdapter lSJSearchAdapter = this.f29450fa;
        if (lSJSearchAdapter != null) {
            Intrinsics.m3926b(view, "view");
            BaseQuickAdapter.m31977b(lSJSearchAdapter, view, 0, 0, 6, null);
            return;
        }
        Intrinsics.m3918f("searchTuiJianAdapter");
        throw null;
    }

    /* renamed from: b */
    public static final void m14107b(AVFSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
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
    public static final CharSequence m14120a(TextView textView, int i, LSJHotWord lSJHotWord) {
        return lSJHotWord.getHotTitle();
    }

    /* renamed from: a */
    public static final void m14115a(AVFSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText(((LSJHotWord) obj).getHotTitle());
            this$0.m14133Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJHotWord");
    }

    /* renamed from: a */
    public static final void m14114a(AVFSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        AVFVideo aVFVideo = obj instanceof AVFVideo ? (AVFVideo) obj : null;
        if (aVFVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(aVFVideo.getId(), aVFVideo.getTitle(), aVFVideo.getVideoImg(), aVFVideo.getPlayUrl(), Platform.AVF.f31562va, aVFVideo.getKw()), false, null);
        }
    }

    /* renamed from: a */
    public static final void m14117a(AVFSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m14116a(AVFSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m14130Ra();
        this$0.m14133Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m14119a(AVFEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((AVFYuanChuangVideosResponse) it.deserialization(new AVFYuanChuangVideosResponseType())).getList();
    }

    /* renamed from: a */
    public static final void m14112a(AVFSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        AVFVideoAdapter aVFVideoAdapter = this$0.f29451ga;
        if (aVFVideoAdapter != null) {
            aVFVideoAdapter.m31943r().m31810h();
            int i = this$0.f29452ha;
            Intrinsics.m3926b(it, "it");
            this$0.m14121a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m14113a(AVFSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        AVFVideoAdapter aVFVideoAdapter = this$0.f29451ga;
        if (aVFVideoAdapter != null) {
            aVFVideoAdapter.m31943r().m31810h();
            AVFVideoAdapter aVFVideoAdapter2 = this$0.f29451ga;
            if (aVFVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(aVFVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m14121a(int i, List<AVFVideo> list) {
        if (list.isEmpty()) {
            AVFVideoAdapter aVFVideoAdapter = this.f29451ga;
            if (aVFVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(aVFVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            AVFVideoAdapter aVFVideoAdapter2 = this.f29451ga;
            if (aVFVideoAdapter2 != null) {
                aVFVideoAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            AVFVideoAdapter aVFVideoAdapter3 = this.f29451ga;
            if (aVFVideoAdapter3 != null) {
                aVFVideoAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m14124Xa();
        }
    }
}
