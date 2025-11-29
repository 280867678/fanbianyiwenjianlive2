package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.blankj.utilcode.util.ConvertUtils;
import com.google.android.gms.common.internal.C3158ac;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.p291a.C5132b;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.profile.adapter.ProfileLikeOrUnLockAdapter;
import com.niming.weipa.p298ui.search.view.FinallySearchEmptyViewV2;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.MyAppUtil;
import com.niming.weipa.widget.SpaceViewItemLine;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VideoRecyclerView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001,B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0014\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fJ\u000e\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020#J\b\u0010$\u001a\u00020\u001dH\u0002J8\u0010%\u001a\u00020\u001d2\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020 0'j\b\u0012\u0004\u0012\u00020 `(2\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020 0'j\b\u0012\u0004\u0012\u00020 `(H\u0002J\u0014\u0010)\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fJ\u0015\u0010\u0014\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007¢\u0006\u0002\b*J\u0006\u0010+\u001a\u00020\u001dR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006-"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/VideoRecyclerView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;)V", "num", "onItemClickListener", "Lcom/niming/weipa/ui/profile/widget/VideoRecyclerView$OnItemClickListener;", "getOnItemClickListener", "()Lcom/niming/weipa/ui/profile/widget/VideoRecyclerView$OnItemClickListener;", "setOnItemClickListener", "(Lcom/niming/weipa/ui/profile/widget/VideoRecyclerView$OnItemClickListener;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "addAll", "", "dataList", "", "Lcom/niming/weipa/model/VideoInfo2;", "addOnScrollListener", C3158ac.AbstractC3159a.f21455a, "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "initRecyclerView", "optionData", "itemData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "replaceAll", "setOnItemClickListener1", "showEmptyView", "OnItemClickListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.VideoRecyclerView */
/* loaded from: classes2.dex */
public final class VideoRecyclerView extends FrameLayout {
    @NotNull

    /* renamed from: a */
    public ProfileLikeOrUnLockAdapter f31601a;
    @NotNull

    /* renamed from: b */
    private RecyclerView f31602b;
    @Nullable

    /* renamed from: c */
    private AbstractC6149a f31603c;

    /* renamed from: d */
    private int f31604d;

    /* renamed from: e */
    private HashMap f31605e;

    /* compiled from: VideoRecyclerView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/VideoRecyclerView$OnItemClickListener;", "", "onItemClickListener", "", "position", "", "videoDatas", "", "Lcom/niming/weipa/model/VideoInfo2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.VideoRecyclerView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6149a {
        /* renamed from: a */
        void mo7294a(int i, @NotNull List<? extends VideoInfo2> list);
    }

    @JvmOverloads
    public VideoRecyclerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public VideoRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* renamed from: a */
    public View m7921a(int i) {
        if (this.f31605e == null) {
            this.f31605e = new HashMap();
        }
        View view = (View) this.f31605e.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31605e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m7917b() {
        HashMap hashMap = this.f31605e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @JvmOverloads
    public /* synthetic */ VideoRecyclerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f31602b = new RecyclerView(context);
        addView(this.f31602b);
        m7915c();
    }

    @NotNull
    public final ProfileLikeOrUnLockAdapter getAdapter() {
        ProfileLikeOrUnLockAdapter mVar = this.f31601a;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return mVar;
    }

    public final void setAdapter(@NotNull ProfileLikeOrUnLockAdapter mVar) {
        Intrinsics.checkParameterIsNotNull(mVar, "<set-?>");
        this.f31601a = mVar;
    }

    @NotNull
    public final RecyclerView getRecyclerView() {
        return this.f31602b;
    }

    public final void setRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "<set-?>");
        this.f31602b = recyclerView;
    }

    /* renamed from: c */
    private final void m7915c() {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.f31601a = new ProfileLikeOrUnLockAdapter(context);
        RecyclerView recyclerView = this.f31602b;
        ProfileLikeOrUnLockAdapter mVar = this.f31601a;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(mVar);
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
        staggeredGridLayoutManager.m36583c(0);
        this.f31602b.setLayoutManager(staggeredGridLayoutManager);
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(8.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        this.f31602b.addItemDecoration(fVar);
        ProfileLikeOrUnLockAdapter mVar2 = this.f31601a;
        if (mVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        mVar2.setOnItemClickListener(new C6150b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoRecyclerView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.VideoRecyclerView$b */
    /* loaded from: classes2.dex */
    public static final class C6150b implements BaseAdapter.AbstractC5107a {
        C6150b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                ArrayList a = CommonExt.m6539a(new VideoInfo2[0]);
                a.addAll(VideoRecyclerView.this.getAdapter().getData());
                AbstractC6149a onItemClickListener = VideoRecyclerView.this.getOnItemClickListener();
                if (onItemClickListener != null) {
                    onItemClickListener.mo7294a(i, a);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m7920a(@NotNull RecyclerView.AbstractC0946j listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.f31602b.addOnScrollListener(listener);
    }

    @Nullable
    public final AbstractC6149a getOnItemClickListener() {
        return this.f31603c;
    }

    public final void setOnItemClickListener(@Nullable AbstractC6149a aVar) {
        this.f31603c = aVar;
    }

    @JvmName(name = "setOnItemClickListener1")
    public final void setOnItemClickListener1(@NotNull AbstractC6149a onItemClickListener) {
        Intrinsics.checkParameterIsNotNull(onItemClickListener, "onItemClickListener");
        this.f31603c = onItemClickListener;
    }

    /* renamed from: a */
    public final void m7918a(@NotNull List<? extends VideoInfo2> dataList) {
        Intrinsics.checkParameterIsNotNull(dataList, "dataList");
        ProfileLikeOrUnLockAdapter mVar = this.f31601a;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        if (mVar.hasHeaderView()) {
            ProfileLikeOrUnLockAdapter mVar2 = this.f31601a;
            if (mVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            mVar2.removeHeaderView();
        }
        ArrayList<VideoInfo2> a = CommonExt.m6539a(new VideoInfo2[0]);
        m7919a(a, (ArrayList) dataList);
        ProfileLikeOrUnLockAdapter mVar3 = this.f31601a;
        if (mVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        mVar3.addAll(a);
    }

    /* renamed from: b */
    public final void m7916b(@NotNull List<? extends VideoInfo2> dataList) {
        Intrinsics.checkParameterIsNotNull(dataList, "dataList");
        ProfileLikeOrUnLockAdapter mVar = this.f31601a;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        if (mVar.hasHeaderView()) {
            ProfileLikeOrUnLockAdapter mVar2 = this.f31601a;
            if (mVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            mVar2.removeHeaderView();
        }
        ArrayList<VideoInfo2> a = CommonExt.m6539a(new VideoInfo2[0]);
        this.f31604d = 0;
        m7919a(a, (ArrayList) dataList);
        ProfileLikeOrUnLockAdapter mVar3 = this.f31601a;
        if (mVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        mVar3.replaceAll(a);
    }

    /* renamed from: a */
    public final void m7922a() {
        ProfileLikeOrUnLockAdapter mVar = this.f31601a;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        if (mVar.hasHeaderView()) {
            ProfileLikeOrUnLockAdapter mVar2 = this.f31601a;
            if (mVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            mVar2.removeHeaderView();
        }
        ProfileLikeOrUnLockAdapter mVar3 = this.f31601a;
        if (mVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        mVar3.clear();
        FinallySearchEmptyViewV2 finallySearchEmptyViewV2 = new FinallySearchEmptyViewV2(getContext());
        ProfileLikeOrUnLockAdapter mVar4 = this.f31601a;
        if (mVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        mVar4.addHeaderView(finallySearchEmptyViewV2);
    }

    /* renamed from: a */
    private final void m7919a(ArrayList<VideoInfo2> arrayList, ArrayList<VideoInfo2> arrayList2) {
        List<Ad2> d = MyAppUtil.f32702a.m6429d();
        if (d == null || d.isEmpty()) {
            arrayList.addAll(arrayList2);
            return;
        }
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            this.f31604d++;
            if (this.f31604d % MyAppUtil.f32702a.m6433b() == 0) {
                VideoInfo2 videoInfo2 = new VideoInfo2();
                videoInfo2.setAd(true);
                videoInfo2.setAd2(d.get(this.f31604d % d.size()));
                videoInfo2.setType(VideoInfo2.AD_MODEL);
                arrayList2.add(i, videoInfo2);
            }
            arrayList.add(arrayList2.get(i));
        }
    }
}
