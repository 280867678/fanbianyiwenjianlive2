package com.hex.wanshiwu.v2.nidongde.lutube.search;

import android.content.res.ColorStateList;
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
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import com.hex.wanshiwu.v2.nidongde.lutube.api.LTApi;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTCommonVideosResponse;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTResponse;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTVideoModel;
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTPlatformUtil;
import com.hex.wanshiwu.v2.nidongde.lutube.video.LTVideosAdapter;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p260q.p264d.C2177c;
import p013c.p059c.p060a.p072g.p077c.p260q.p264d.C2184j;
import us.ljj.vip01.C5413R;

/* compiled from: LTSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.search.LTSearchFragment */
/* loaded from: classes2.dex */
public final class LTSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30762ea = new Companion(null);

    /* renamed from: fa */
    public LTSearchAdapter f30763fa;

    /* renamed from: ga */
    public LTVideosAdapter f30764ga;

    /* renamed from: ha */
    public int f30765ha;

    /* renamed from: ja */
    public TextView f30767ja;

    /* renamed from: ka */
    public int f30768ka;

    /* renamed from: ma */
    public TextView f30770ma;

    /* renamed from: na */
    public EditText f30771na;
    @NotNull

    /* renamed from: ia */
    public String f30766ia = "";

    /* renamed from: la */
    public boolean f30769la = true;

    /* compiled from: LTSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.search.LTSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LTSearchFragment m12249a(int i) {
            LTSearchFragment lTSearchFragment = new LTSearchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            lTSearchFragment.m38703m(bundle);
            return lTSearchFragment;
        }
    }

    /* renamed from: d */
    public static final void m12250d(LTSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12277Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.lt_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        if (!this.f30769la) {
            View R = m38794R();
            ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.lt_search_root_container))).setBackgroundResource(R.color.nana_common_bg);
        }
        m12269Va();
        m12268Wa();
        m12270Ua();
        m12275Pa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        this.f30768ka = m38812Da().getInt("key_activity_param_platform");
        this.f30769la = LTPlatformUtil.m12243a(this.f30768ka);
    }

    /* renamed from: Na */
    public final void m12277Na() {
        LTApi a = LTApi.f30612a.m12406a();
        if (a != null) {
            this.f30765ha++;
            this.f29027ca.mo5602b(a.m12416a(LutubeHandler.f29618a.m13767j(), LutubeHandler.f29618a.m13775c(this.f30766ia, this.f30765ha)).m5687b(C2177c.f8268a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.q.d.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LTSearchFragment.m12257a(LTSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.q.d.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LTSearchFragment.m12258a(LTSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m12276Oa() {
        EditText editText = this.f30771na;
        if (editText != null) {
            String obj = editText.getText().toString();
            if (obj.length() < 2) {
                ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
                return;
            }
            this.f30765ha = 0;
            this.f30766ia = obj;
            m12277Na();
            m12271Ta();
            m12266Ya();
            return;
        }
        Intrinsics.m3918f("search_input");
        throw null;
    }

    /* renamed from: Pa */
    public final void m12275Pa() {
        if (LTApi.f30612a.m12406a() != null) {
            String f = LutubeHandler.f29618a.m13771f();
            CompositeDisposable compositeDisposable = this.f29027ca;
            LTApi a = LTApi.f30612a.m12406a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m12413d(LutubeHandler.f29618a.m13767j(), f).m5687b(C2184j.f8275a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5701a(new Consumer() { // from class: c.c.a.g.c.q.d.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LTSearchFragment.m12252b(LTSearchFragment.this, (List) obj);
                }
            }));
        }
    }

    /* renamed from: Qa */
    public final View m12274Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f30767ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m12273Ra() {
        EditText editText = this.f30771na;
        IBinder iBinder = null;
        if (editText != null) {
            Object systemService = editText.getContext().getSystemService("input_method");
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
        Intrinsics.m3918f("search_input");
        throw null;
    }

    /* renamed from: Sa */
    public final void m12272Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m12271Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m12270Ua() {
        this.f30764ga = new LTVideosAdapter(this, this.f30769la, LutubeHandler.f29618a.m13764m() == Platform.LuTubeAv ? R.layout.lt_av_video_item : R.layout.lt_gc_video_item);
        LTVideosAdapter lTVideosAdapter = this.f30764ga;
        if (lTVideosAdapter != null) {
            lTVideosAdapter.m31943r().m31815c(true);
            LTVideosAdapter lTVideosAdapter2 = this.f30764ga;
            if (lTVideosAdapter2 != null) {
                lTVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.q.d.g
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        LTSearchFragment.m12250d(LTSearchFragment.this);
                    }
                });
                LTVideosAdapter lTVideosAdapter3 = this.f30764ga;
                if (lTVideosAdapter3 != null) {
                    lTVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.q.d.b
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            LTSearchFragment.m12259a(LTSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), true, (int) SizeUtil.m14510a(8), 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    LTVideosAdapter lTVideosAdapter4 = this.f30764ga;
                    if (lTVideosAdapter4 != null) {
                        recyclerView.setAdapter(lTVideosAdapter4);
                        LTVideosAdapter lTVideosAdapter5 = this.f30764ga;
                        if (lTVideosAdapter5 != null) {
                            lTVideosAdapter5.m31983b(m12274Qa());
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
    public final void m12269Va() {
        View R = m38794R();
        View findViewById = R == null ? null : R.findViewById(C5413R.C5417id.lt_search_container);
        View findViewById2 = findViewById.findViewById(R.id.cancel_btn);
        Intrinsics.m3926b(findViewById2, "searchContainer.findViewById(R.id.cancel_btn)");
        this.f30770ma = (TextView) findViewById2;
        View findViewById3 = findViewById.findViewById(R.id.search_input);
        Intrinsics.m3926b(findViewById3, "searchContainer.findViewById(R.id.search_input)");
        this.f30771na = (EditText) findViewById3;
        if (!this.f30769la) {
            findViewById.setBackgroundResource(R.color.nana_action_bar_bg);
            EditText editText = (EditText) findViewById.findViewById(R.id.search_input);
            editText.setBackground(ContextCompat.m40140c(editText.getContext(), R.drawable.nana_shape_search_video));
            editText.setHintTextColor(ResUtil.m8910a(R.color.nana_normal_text_color));
            ImageView imageView = (ImageView) findViewById.findViewById(R.id.search_left_icon);
            imageView.setImageTintList(ColorStateList.valueOf(imageView.getResources().getColor(R.color.nana_normal_text_color)));
            TextView textView = this.f30770ma;
            if (textView != null) {
                textView.setTextColor(ResUtil.m8910a(R.color.white));
                EditText editText2 = this.f30771na;
                if (editText2 != null) {
                    editText2.setHintTextColor(ResUtil.m8910a(R.color.white));
                    EditText editText3 = this.f30771na;
                    if (editText3 != null) {
                        editText3.setTextColor(ResUtil.m8910a(R.color.white));
                    } else {
                        Intrinsics.m3918f("search_input");
                        throw null;
                    }
                } else {
                    Intrinsics.m3918f("search_input");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("cancel_btn");
                throw null;
            }
        }
        TextView textView2 = this.f30770ma;
        if (textView2 != null) {
            textView2.setVisibility(0);
            TextView textView3 = this.f30770ma;
            if (textView3 != null) {
                textView3.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.q.d.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LTSearchFragment.m12261a(LTSearchFragment.this, view);
                    }
                });
                EditText editText4 = this.f30771na;
                if (editText4 != null) {
                    editText4.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.q.d.e
                        @Override // android.widget.TextView.OnEditorActionListener
                        public final boolean onEditorAction(TextView textView4, int i, KeyEvent keyEvent) {
                            return LTSearchFragment.m12260a(LTSearchFragment.this, textView4, i, keyEvent);
                        }
                    });
                    EditText editText5 = this.f30771na;
                    if (editText5 != null) {
                        editText5.addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.lutube.search.LTSearchFragment$initSearchContainer$5
                            @Override // android.text.TextWatcher
                            public void afterTextChanged(@Nullable Editable editable) {
                                if (editable != null) {
                                    LTSearchFragment lTSearchFragment = LTSearchFragment.this;
                                    if (editable.toString().length() == 0) {
                                        lTSearchFragment.m12272Sa();
                                        lTSearchFragment.m12265Za();
                                        lTSearchFragment.m12273Ra();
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
                    } else {
                        Intrinsics.m3918f("search_input");
                        throw null;
                    }
                } else {
                    Intrinsics.m3918f("search_input");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("cancel_btn");
                throw null;
            }
        } else {
            Intrinsics.m3918f("cancel_btn");
            throw null;
        }
    }

    /* renamed from: Wa */
    public final void m12268Wa() {
        this.f30763fa = new LTSearchAdapter(this, this.f30769la, R.layout.xj_index_item_header, R.layout.lt_av_video_item);
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian));
        LTSearchAdapter lTSearchAdapter = this.f30763fa;
        if (lTSearchAdapter != null) {
            recyclerView.setAdapter(lTSearchAdapter);
            LTSearchAdapter lTSearchAdapter2 = this.f30763fa;
            if (lTSearchAdapter2 != null) {
                lTSearchAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.q.d.i
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        LTSearchFragment.m12253b(LTSearchFragment.this, baseQuickAdapter, view, i);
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
    public final View m12267Xa() {
        String str = "没有找到与" + this.f30766ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f30766ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f30766ia.length() + a, 33);
        TextView textView = this.f30767ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f30767ja;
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
    public final void m12266Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m12265Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: b */
    public static final List m12255b(LTResponse it) {
        Intrinsics.m3923c(it, "it");
        List<LTVideoModel> videos = ((LTCommonVideosResponse) it.getResponse()).getVideos();
        ArrayList arrayList = new ArrayList();
        for (Object obj : videos) {
            if (!((LTVideoModel) obj).getMain_tag().contains("VIP")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m12256a(List<LTVideoModel> list) {
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new CommonIndexSectionModel(true, "热门推荐"));
            for (LTVideoModel lTVideoModel : list) {
                arrayList.add(new CommonIndexSectionModel(false, lTVideoModel));
            }
            LTSearchAdapter lTSearchAdapter = this.f30763fa;
            if (lTSearchAdapter != null) {
                lTSearchAdapter.m31976b(arrayList);
            } else {
                Intrinsics.m3918f("searchTuiJianAdapter");
                throw null;
            }
        }
    }

    /* renamed from: b */
    public static final void m12252b(LTSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m12256a(it);
    }

    /* renamed from: b */
    public static final void m12253b(LTSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            LTVideoModel lTVideoModel = c instanceof LTVideoModel ? (LTVideoModel) c : null;
            if (lTVideoModel != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(lTVideoModel.getVideo_id(), lTVideoModel.getVideo_title(), lTVideoModel.getCover(), "", Platform.LuTubeAv.f31562va, ""), false, null);
            }
        }
    }

    /* renamed from: a */
    public static final void m12259a(LTSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        LTVideoModel lTVideoModel = obj instanceof LTVideoModel ? (LTVideoModel) obj : null;
        if (lTVideoModel != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(lTVideoModel.getVideo_id(), lTVideoModel.getVideo_title(), lTVideoModel.getCover(), "", Platform.LuTubeAv.f31562va, ""), false, null);
        }
    }

    /* renamed from: a */
    public static final void m12261a(LTSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m12260a(LTSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m12273Ra();
        this$0.m12276Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m12263a(LTResponse it) {
        Intrinsics.m3923c(it, "it");
        List<LTVideoModel> videos = ((LTCommonVideosResponse) it.getResponse()).getVideos();
        ArrayList arrayList = new ArrayList();
        for (Object obj : videos) {
            if (!((LTVideoModel) obj).getMain_tag().contains("VIP")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m12257a(LTSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        LTVideosAdapter lTVideosAdapter = this$0.f30764ga;
        if (lTVideosAdapter != null) {
            lTVideosAdapter.m31943r().m31810h();
            int i = this$0.f30765ha;
            Intrinsics.m3926b(it, "it");
            this$0.m12264a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m12258a(LTSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        LTVideosAdapter lTVideosAdapter = this$0.f30764ga;
        if (lTVideosAdapter != null) {
            lTVideosAdapter.m31943r().m31810h();
            LTVideosAdapter lTVideosAdapter2 = this$0.f30764ga;
            if (lTVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(lTVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m12264a(int i, List<LTVideoModel> list) {
        if (list.isEmpty()) {
            LTVideosAdapter lTVideosAdapter = this.f30764ga;
            if (lTVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(lTVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            LTVideosAdapter lTVideosAdapter2 = this.f30764ga;
            if (lTVideosAdapter2 != null) {
                lTVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            LTVideosAdapter lTVideosAdapter3 = this.f30764ga;
            if (lTVideosAdapter3 != null) {
                lTVideosAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m12267Xa();
        }
    }
}
