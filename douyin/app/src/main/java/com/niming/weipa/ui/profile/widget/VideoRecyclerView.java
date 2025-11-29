package com.niming.weipa.ui.profile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.blankj.utilcode.util.t;
import com.google.android.gms.common.internal.c0;
import com.niming.baseadapter.a;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.profile.adapter.m;
import com.niming.weipa.ui.search.view.FinallySearchEmptyViewV2;
import com.niming.weipa.utils.j;
import com.niming.weipa.utils.v;
import com.niming.weipa.widget.f;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001.B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001e\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\b\b\u0002\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020%J\b\u0010&\u001a\u00020\u001dH\u0002J8\u0010'\u001a\u00020\u001d2\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020 0)j\b\u0012\u0004\u0012\u00020 `*2\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020 0)j\b\u0012\u0004\u0012\u00020 `*H\u0002J\u001e\u0010+\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\b\b\u0002\u0010!\u001a\u00020\"J\u0015\u0010\u0014\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007¢\u0006\u0002\b,J\u0006\u0010-\u001a\u00020\u001dR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006/"}, d2 = {"Lcom/niming/weipa/ui/profile/widget/VideoRecyclerView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;)V", "num", "onItemClickListener", "Lcom/niming/weipa/ui/profile/widget/VideoRecyclerView$OnItemClickListener;", "getOnItemClickListener", "()Lcom/niming/weipa/ui/profile/widget/VideoRecyclerView$OnItemClickListener;", "setOnItemClickListener", "(Lcom/niming/weipa/ui/profile/widget/VideoRecyclerView$OnItemClickListener;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "addAll", "", "dataList", "", "Lcom/niming/weipa/model/VideoInfo2;", "haveAd", "", "addOnScrollListener", c0.a.f5970a, "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "initRecyclerView", "optionData", "itemData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "replaceAll", "setOnItemClickListener1", "showEmptyView", "OnItemClickListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class VideoRecyclerView extends FrameLayout {
    @NotNull
    public m o0;
    @NotNull
    private RecyclerView p0;
    @Nullable
    private a q0;
    private int r0;
    private HashMap s0;

    /* compiled from: VideoRecyclerView.kt */
    /* loaded from: classes2.dex */
    public interface a {
        void a(int i, @NotNull List<? extends VideoInfo2> list);
    }

    /* compiled from: VideoRecyclerView.kt */
    /* loaded from: classes2.dex */
    public static final class b implements a.b {
        b() {
            VideoRecyclerView.this = r1;
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                ArrayList a2 = j.a(new VideoInfo2[0]);
                a2.addAll(VideoRecyclerView.this.getAdapter().getData());
                a onItemClickListener = VideoRecyclerView.this.getOnItemClickListener();
                if (onItemClickListener != null) {
                    onItemClickListener.a(i, a2);
                }
            }
        }
    }

    @JvmOverloads
    public VideoRecyclerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public VideoRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ VideoRecyclerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static /* synthetic */ void b(VideoRecyclerView videoRecyclerView, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        videoRecyclerView.b(list, z);
    }

    private final void c() {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.o0 = new m(context);
        RecyclerView recyclerView = this.p0;
        m mVar = this.o0;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(mVar);
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
        staggeredGridLayoutManager.a(0);
        this.p0.setLayoutManager(staggeredGridLayoutManager);
        f fVar = new f(t.a(8.0f));
        fVar.b(false);
        fVar.d(false);
        this.p0.addItemDecoration(fVar);
        m mVar2 = this.o0;
        if (mVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        mVar2.setOnItemClickListener(new b());
    }

    public View a(int i) {
        if (this.s0 == null) {
            this.s0 = new HashMap();
        }
        View view = (View) this.s0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.s0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.s0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void a(@NotNull RecyclerView.q listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.p0.addOnScrollListener(listener);
    }

    @NotNull
    public final m getAdapter() {
        m mVar = this.o0;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return mVar;
    }

    @Nullable
    public final a getOnItemClickListener() {
        return this.q0;
    }

    @NotNull
    public final RecyclerView getRecyclerView() {
        return this.p0;
    }

    public final void setAdapter(@NotNull m mVar) {
        Intrinsics.checkParameterIsNotNull(mVar, "<set-?>");
        this.o0 = mVar;
    }

    public final void setOnItemClickListener(@Nullable a aVar) {
        this.q0 = aVar;
    }

    @JvmName(name = "setOnItemClickListener1")
    public final void setOnItemClickListener1(@NotNull a onItemClickListener) {
        Intrinsics.checkParameterIsNotNull(onItemClickListener, "onItemClickListener");
        this.q0 = onItemClickListener;
    }

    public final void setRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "<set-?>");
        this.p0 = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.p0 = new RecyclerView(context);
        addView(this.p0);
        c();
    }

    public static /* synthetic */ void a(VideoRecyclerView videoRecyclerView, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        videoRecyclerView.a(list, z);
    }

    public final void b(@NotNull List<? extends VideoInfo2> dataList, boolean z) {
        Intrinsics.checkParameterIsNotNull(dataList, "dataList");
        m mVar = this.o0;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        if (mVar.hasHeaderView()) {
            m mVar2 = this.o0;
            if (mVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            mVar2.removeHeaderView();
        }
        if (z) {
            ArrayList<VideoInfo2> a2 = j.a(new VideoInfo2[0]);
            this.r0 = 0;
            a(a2, (ArrayList) dataList);
            m mVar3 = this.o0;
            if (mVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            mVar3.replaceAll(a2);
            return;
        }
        ArrayList arrayList = (ArrayList) dataList;
        m mVar4 = this.o0;
        if (mVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        mVar4.replaceAll(arrayList);
    }

    public final void a(@NotNull List<? extends VideoInfo2> dataList, boolean z) {
        Intrinsics.checkParameterIsNotNull(dataList, "dataList");
        m mVar = this.o0;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        if (mVar.hasHeaderView()) {
            m mVar2 = this.o0;
            if (mVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            mVar2.removeHeaderView();
        }
        if (z) {
            ArrayList<VideoInfo2> a2 = j.a(new VideoInfo2[0]);
            a(a2, (ArrayList) dataList);
            m mVar3 = this.o0;
            if (mVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            mVar3.addAll(a2);
            return;
        }
        ArrayList arrayList = (ArrayList) dataList;
        m mVar4 = this.o0;
        if (mVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        mVar4.addAll(arrayList);
    }

    private final void a(ArrayList<VideoInfo2> arrayList, ArrayList<VideoInfo2> arrayList2) {
        List<Ad2> e = v.f9338a.e();
        if (e == null || e.isEmpty()) {
            arrayList.addAll(arrayList2);
            return;
        }
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            this.r0++;
            if (this.r0 % v.f9338a.f() == 0) {
                VideoInfo2 videoInfo2 = new VideoInfo2();
                videoInfo2.setAd(true);
                if (v.f9338a.f() == e.size()) {
                    videoInfo2.setAd2(e.get((this.r0 / e.size()) % e.size()));
                } else {
                    videoInfo2.setAd2(e.get(this.r0 % e.size()));
                }
                videoInfo2.setType(VideoInfo2.AD_MODEL);
                arrayList.add(videoInfo2);
            }
            arrayList.add(arrayList2.get(i));
        }
    }

    public final void b() {
        m mVar = this.o0;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        if (mVar.hasHeaderView()) {
            m mVar2 = this.o0;
            if (mVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            mVar2.removeHeaderView();
        }
        m mVar3 = this.o0;
        if (mVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        mVar3.clear();
        FinallySearchEmptyViewV2 finallySearchEmptyViewV2 = new FinallySearchEmptyViewV2(getContext());
        m mVar4 = this.o0;
        if (mVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        mVar4.addHeaderView(finallySearchEmptyViewV2);
    }
}
