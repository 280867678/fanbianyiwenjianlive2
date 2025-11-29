package com.seven.movie.community.mvp.p073ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.delayclick.HOnClickListener;
import com.facebook.common.util.UriUtil;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.utils.GridLayoutDecoration;
import com.seven.movie.commonres.widget.EllipsizeTextView;
import com.seven.movie.commonres.widget.avatar.AvatarView;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.rep.CommunityTypeItem;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.bean.rep.TagDto;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.model.entity.rep.PostsMenuRep;
import com.seven.movie.community.mvp.p073ui.adapter.CommunityItemTagAdapter;
import com.seven.movie.community.mvp.p073ui.adapter.content.CommunityContentAdapter;
import com.seven.movie.community.mvp.p073ui.adapter.content.CommunityContentItemHelper;
import com.seven.movie.community.mvp.p073ui.adapter.content.MovieAdapterProvider;
import com.seven.movie.community.mvp.p073ui.widget.listener.BookMenuClickListener;
import com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001yB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u001aJ8\u0010E\u001a\u00020C2\u0006\u00104\u001a\u0002052\b\b\u0002\u0010F\u001a\u00020!2\b\b\u0002\u0010G\u001a\u00020!2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010H\u001a\u00020\u001aH\u0016J\u0018\u0010I\u001a\u00020C2\u0006\u0010J\u001a\u00020\u001a2\u0006\u00104\u001a\u000205H\u0002J\u0016\u0010K\u001a\u00020C2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001a0MH\u0002J\u0006\u0010N\u001a\u00020CJ\u0006\u0010O\u001a\u00020CJ\u0006\u0010P\u001a\u00020CJ\b\u0010Q\u001a\u00020\u001aH\u0002J\b\u0010R\u001a\u00020CH\u0002J0\u0010S\u001a\u00020C2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020!2\u0006\u0010W\u001a\u00020!2\u0006\u0010X\u001a\u00020!2\u0006\u0010Y\u001a\u00020!H\u0002J\u0010\u0010Z\u001a\u00020C2\u0006\u0010J\u001a\u00020\u001aH\u0002J\b\u0010[\u001a\u00020CH\u0002J\b\u0010\\\u001a\u00020CH\u0002J\u0010\u0010]\u001a\u00020C2\u0006\u0010F\u001a\u00020!H\u0014J\b\u0010^\u001a\u00020CH\u0016J\b\u0010_\u001a\u00020!H\u0002J\u0016\u0010`\u001a\u00020C2\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020dJ\"\u0010e\u001a\u00020C2\u0006\u0010f\u001a\u00020!2\u0006\u0010<\u001a\u00020=2\b\b\u0002\u0010g\u001a\u00020\u001aH\u0002J\u000e\u0010h\u001a\u00020C2\u0006\u0010i\u001a\u00020\bJ\u000e\u0010j\u001a\u00020C2\u0006\u0010k\u001a\u00020!J\u0018\u0010l\u001a\u00020C2\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020m\u0018\u00010MH\u0002J\u000e\u0010n\u001a\u00020C2\u0006\u0010o\u001a\u00020pJ'\u0010q\u001a\u00020C2\u0006\u0010r\u001a\u00020\u001a2\u0012\u0010s\u001a\n\u0012\u0006\b\u0001\u0012\u00020=0t\"\u00020=¢\u0006\u0002\u0010uJ\u0006\u0010G\u001a\u00020CJ\u0018\u0010v\u001a\u00020C2\u0006\u0010w\u001a\u00020x2\u0006\u0010W\u001a\u00020!H\u0002R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u00020!X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020!X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R\u001a\u0010(\u001a\u00020)X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010.\u001a\u00060/R\u00020\u0000X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u00104\u001a\u0004\u0018\u000105X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u000e\u0010:\u001a\u00020;X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010<\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006z"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "clickListener", "Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemClickListener;", "getClickListener", "()Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemClickListener;", "setClickListener", "(Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemClickListener;)V", "contentAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/content/CommunityContentAdapter;", "getContentAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/content/CommunityContentAdapter;", "setContentAdapter", "(Lcom/seven/movie/community/mvp/ui/adapter/content/CommunityContentAdapter;)V", "decoration", "Lcom/seven/movie/commonres/utils/GridLayoutDecoration;", "getDecoration", "()Lcom/seven/movie/commonres/utils/GridLayoutDecoration;", "setDecoration", "(Lcom/seven/movie/commonres/utils/GridLayoutDecoration;)V", "dp119", "", "getDp119", "()Ljava/lang/Integer;", "setDp119", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "isApplyMovie", "", "isDetail", "()Z", "setDetail", "(Z)V", "isEdit", "setEdit", "itemHelper", "Lcom/seven/movie/community/mvp/ui/adapter/content/CommunityContentItemHelper;", "getItemHelper", "()Lcom/seven/movie/community/mvp/ui/adapter/content/CommunityContentItemHelper;", "setItemHelper", "(Lcom/seven/movie/community/mvp/ui/adapter/content/CommunityContentItemHelper;)V", "layoutManager", "Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView$NoScrollGidLayoutManager;", "getLayoutManager", "()Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView$NoScrollGidLayoutManager;", "setLayoutManager", "(Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView$NoScrollGidLayoutManager;)V", "model", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "getModel", "()Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "setModel", "(Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;)V", "tagAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/CommunityItemTagAdapter;", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "addReward", "", "money", "bindData", "showUserInfo", "showAllMovie", "allNum", "bindImageData", "type", "bindOperaData", "list", "", "changeFellow", "changeLike", "detailOperation", "getImageType", "initContentAdapter", "initContentText", UriUtil.LOCAL_CONTENT_SCHEME, "", "isTop", "isLess", "isLineOne", "isVideo", "initImageType", "initListener", "initTagAdapter", "initUserInfo", "initView", "isDetailPage", "setBookMenu", "postsMenuRep", "Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "bookClickListener", "Lcom/seven/movie/community/mvp/ui/widget/listener/BookMenuClickListener;", "setGone", "boolean", "gone", "setItemClickListener", "itemClickListener", "setMovieClick", "canClick", "setTagData", "Lcom/seven/movie/commonservice/community/bean/rep/TagDto;", "setVideoViewInitCallback", "videoInitCallBack", "Lcom/seven/movie/community/mvp/ui/adapter/content/MovieAdapterProvider$VideoInitCallBack;", "setVisible", "visible", "views", "", "(I[Landroid/view/View;)V", "showCheckAll", "tv_content", "Lcom/seven/movie/commonres/widget/EllipsizeTextView;", "NoScrollGidLayoutManager", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.widget.CommunityItemView */
/* loaded from: classes11.dex */
public class CommunityItemView extends FrameLayout {
    private HashMap _$_findViewCache;
    @Nullable
    private CommunityItemClickListener clickListener;
    @NotNull
    public CommunityContentAdapter contentAdapter;
    @NotNull
    public GridLayoutDecoration decoration;
    @Nullable
    private Integer dp119;
    private boolean isApplyMovie;
    private boolean isDetail;
    private boolean isEdit;
    @NotNull
    public CommunityContentItemHelper itemHelper;
    @NotNull
    public NoScrollGidLayoutManager layoutManager;
    @Nullable
    private PageResponse model;
    private CommunityItemTagAdapter tagAdapter;
    @NotNull
    public View view;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunityItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dp119 = 0;
        initView();
    }

    public /* synthetic */ CommunityItemView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @NotNull
    public final View getView() {
        View view = this.view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        }
        return view;
    }

    public final void setView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.view = view;
    }

    @NotNull
    public final CommunityContentAdapter getContentAdapter() {
        CommunityContentAdapter communityContentAdapter = this.contentAdapter;
        if (communityContentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        }
        return communityContentAdapter;
    }

    public final void setContentAdapter(@NotNull CommunityContentAdapter communityContentAdapter) {
        Intrinsics.checkNotNullParameter(communityContentAdapter, "<set-?>");
        this.contentAdapter = communityContentAdapter;
    }

    @NotNull
    public final CommunityContentItemHelper getItemHelper() {
        CommunityContentItemHelper communityContentItemHelper = this.itemHelper;
        if (communityContentItemHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemHelper");
        }
        return communityContentItemHelper;
    }

    public final void setItemHelper(@NotNull CommunityContentItemHelper communityContentItemHelper) {
        Intrinsics.checkNotNullParameter(communityContentItemHelper, "<set-?>");
        this.itemHelper = communityContentItemHelper;
    }

    @NotNull
    public final GridLayoutDecoration getDecoration() {
        GridLayoutDecoration gridLayoutDecoration = this.decoration;
        if (gridLayoutDecoration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("decoration");
        }
        return gridLayoutDecoration;
    }

    public final void setDecoration(@NotNull GridLayoutDecoration gridLayoutDecoration) {
        Intrinsics.checkNotNullParameter(gridLayoutDecoration, "<set-?>");
        this.decoration = gridLayoutDecoration;
    }

    @Nullable
    public final CommunityItemClickListener getClickListener() {
        return this.clickListener;
    }

    protected final void setClickListener(@Nullable CommunityItemClickListener communityItemClickListener) {
        this.clickListener = communityItemClickListener;
    }

    public final boolean isDetail() {
        return this.isDetail;
    }

    protected final void setDetail(boolean z) {
        this.isDetail = z;
    }

    @NotNull
    public final NoScrollGidLayoutManager getLayoutManager() {
        NoScrollGidLayoutManager noScrollGidLayoutManager = this.layoutManager;
        if (noScrollGidLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
        }
        return noScrollGidLayoutManager;
    }

    public final void setLayoutManager(@NotNull NoScrollGidLayoutManager noScrollGidLayoutManager) {
        Intrinsics.checkNotNullParameter(noScrollGidLayoutManager, "<set-?>");
        this.layoutManager = noScrollGidLayoutManager;
    }

    @Nullable
    public final Integer getDp119() {
        return this.dp119;
    }

    public final void setDp119(@Nullable Integer num) {
        this.dp119 = num;
    }

    @Nullable
    public final PageResponse getModel() {
        return this.model;
    }

    public final void setModel(@Nullable PageResponse pageResponse) {
        this.model = pageResponse;
    }

    public final boolean isEdit() {
        return this.isEdit;
    }

    public final void setEdit(boolean z) {
        this.isEdit = z;
    }

    public void initView() {
        LayoutInflater.from(getContext()).inflate(C4334R.C4341layout.widget_community_item, (ViewGroup) this, true);
        initContentAdapter();
        initTagAdapter();
    }

    private final void initContentAdapter() {
        this.layoutManager = new NoScrollGidLayoutManager(getContext(), 12);
        RecyclerView rv_community_content = (RecyclerView) _$_findCachedViewById(C4334R.C4339id.rv_community_content);
        Intrinsics.checkNotNullExpressionValue(rv_community_content, "rv_community_content");
        NoScrollGidLayoutManager noScrollGidLayoutManager = this.layoutManager;
        if (noScrollGidLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
        }
        rv_community_content.setLayoutManager(noScrollGidLayoutManager);
        NoScrollGidLayoutManager noScrollGidLayoutManager2 = this.layoutManager;
        if (noScrollGidLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
        }
        this.contentAdapter = new CommunityContentAdapter(noScrollGidLayoutManager2);
        CommunityContentAdapter communityContentAdapter = this.contentAdapter;
        if (communityContentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        }
        communityContentAdapter.bindToRecyclerView((RecyclerView) _$_findCachedViewById(C4334R.C4339id.rv_community_content));
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 8.0f);
        this.dp119 = Integer.valueOf((int) ((DeviceUtils.getScreenWidth(getContext()) - DeviceUtils.dpToPixel(getContext(), 48.0f)) / 3));
        this.decoration = new GridLayoutDecoration(dpToPixel, 12, dpToPixel);
        GridLayoutDecoration gridLayoutDecoration = this.decoration;
        if (gridLayoutDecoration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("decoration");
        }
        if (gridLayoutDecoration != null) {
            RecyclerView rv_community_content2 = (RecyclerView) _$_findCachedViewById(C4334R.C4339id.rv_community_content);
            Intrinsics.checkNotNullExpressionValue(rv_community_content2, "rv_community_content");
            if (rv_community_content2.getItemDecorationCount() == 0) {
                ((RecyclerView) _$_findCachedViewById(C4334R.C4339id.rv_community_content)).addItemDecoration(gridLayoutDecoration);
            }
        }
    }

    private final void initTagAdapter() {
        RecyclerView rv_item_community_tag = (RecyclerView) _$_findCachedViewById(C4334R.C4339id.rv_item_community_tag);
        Intrinsics.checkNotNullExpressionValue(rv_item_community_tag, "rv_item_community_tag");
        rv_item_community_tag.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.tagAdapter = new CommunityItemTagAdapter();
        RecyclerView rv_item_community_tag2 = (RecyclerView) _$_findCachedViewById(C4334R.C4339id.rv_item_community_tag);
        Intrinsics.checkNotNullExpressionValue(rv_item_community_tag2, "rv_item_community_tag");
        CommunityItemTagAdapter communityItemTagAdapter = this.tagAdapter;
        if (communityItemTagAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
        }
        rv_item_community_tag2.setAdapter(communityItemTagAdapter);
    }

    private final void setTagData(List<TagDto> list) {
        RecyclerView rv_item_community_tag = (RecyclerView) _$_findCachedViewById(C4334R.C4339id.rv_item_community_tag);
        Intrinsics.checkNotNullExpressionValue(rv_item_community_tag, "rv_item_community_tag");
        int i = 0;
        if (list == null || list.isEmpty()) {
            i = 8;
        }
        rv_item_community_tag.setVisibility(i);
        CommunityItemTagAdapter communityItemTagAdapter = this.tagAdapter;
        if (communityItemTagAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
        }
        communityItemTagAdapter.setNewData(list);
    }

    private final boolean isDetailPage() {
        return this.isDetail;
    }

    public static /* synthetic */ void bindData$default(CommunityItemView communityItemView, PageResponse pageResponse, boolean z, boolean z2, boolean z3, int i, int i2, Object obj) {
        if (obj == null) {
            communityItemView.bindData(pageResponse, (i2 & 2) != 0 ? true : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? false : z3, (i2 & 16) != 0 ? 0 : i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindData");
    }

    public void bindData(@NotNull PageResponse model, boolean z, boolean z2, boolean z3, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
        this.isApplyMovie = z3;
        RoundTextView rtv_story_next = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_story_next);
        Intrinsics.checkNotNullExpressionValue(rtv_story_next, "rtv_story_next");
        int i2 = 8;
        rtv_story_next.setVisibility(8);
        RoundTextView rtv_story_menu = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_story_menu);
        Intrinsics.checkNotNullExpressionValue(rtv_story_menu, "rtv_story_menu");
        rtv_story_menu.setVisibility(8);
        RoundTextView tv_all_movie = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.tv_all_movie);
        Intrinsics.checkNotNullExpressionValue(tv_all_movie, "tv_all_movie");
        if (z2) {
            i2 = 0;
        }
        tv_all_movie.setVisibility(i2);
        if (z2) {
            RoundTextView tv_all_movie2 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.tv_all_movie);
            Intrinsics.checkNotNullExpressionValue(tv_all_movie2, "tv_all_movie");
            tv_all_movie2.setText("查看所有推片(" + i + ')');
        }
        initUserInfo(z);
        String postsLess = model.getPostsLess();
        if (postsLess == null) {
            postsLess = "";
        }
        initContentText(postsLess, model.getTopNum() > 0, model.getLessFlag() == 0, false, model.isVideo());
        int imageType = getImageType();
        initImageType(imageType);
        bindImageData(imageType, model);
        setTagData(model.getTagList());
        bindOperaData(model.getCommunityData());
        initListener();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void initUserInfo(boolean z) {
        PageResponse pageResponse;
        Drawable drawable;
        LinearLayout ll_community_user = (LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_community_user);
        Intrinsics.checkNotNullExpressionValue(ll_community_user, "ll_community_user");
        ll_community_user.setVisibility(z ? 0 : 8);
        ((AvatarView) _$_findCachedViewById(C4334R.C4339id.iv_avatar)).setUserType(0);
        setPadding(0, z ? 0 : (int) DeviceUtils.dpToPixel(getContext(), 12.0f), 0, 0);
        if (z && (pageResponse = this.model) != null) {
            UserInfo userVo = pageResponse.getUserVo();
            String str = null;
            if (userVo != null) {
                ((AvatarView) _$_findCachedViewById(C4334R.C4339id.iv_avatar)).setUserType(userVo.checkVip());
                AvatarView avatarView = (AvatarView) _$_findCachedViewById(C4334R.C4339id.iv_avatar);
                String avatarUrl = userVo.getAvatarUrl();
                if (avatarUrl == null) {
                    avatarUrl = "";
                }
                avatarView.setAvatarUrl(avatarUrl);
                TextView tv_user_name = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_user_name);
                Intrinsics.checkNotNullExpressionValue(tv_user_name, "tv_user_name");
                tv_user_name.setText(userVo.getNickName());
                boolean createFlag = userVo.getCreateFlag();
                ImageView iv_user_creator = (ImageView) _$_findCachedViewById(C4334R.C4339id.iv_user_creator);
                Intrinsics.checkNotNullExpressionValue(iv_user_creator, "iv_user_creator");
                setGone$default(this, createFlag, iv_user_creator, 0, 4, null);
                String gender = userVo.getGender();
                if (gender != null) {
                    int hashCode = gender.hashCode();
                    if (hashCode != 49) {
                        if (hashCode == 50 && gender.equals("2")) {
                            drawable = ContextCompat.getDrawable(getContext(), C4053R.mipmap.commu_info_female);
                        }
                    } else if (gender.equals("1")) {
                        drawable = ContextCompat.getDrawable(getContext(), C4053R.mipmap.commu_info_male);
                    }
                    Integer attestType = userVo.getAttestType();
                    boolean z2 = attestType != null && attestType.intValue() == 1;
                    RoundTextView rtv_attest_type_1 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_attest_type_1);
                    Intrinsics.checkNotNullExpressionValue(rtv_attest_type_1, "rtv_attest_type_1");
                    setGone$default(this, z2, rtv_attest_type_1, 0, 4, null);
                    Integer attestType2 = userVo.getAttestType();
                    boolean z3 = attestType2 != null && attestType2.intValue() == 2;
                    RoundTextView rtv_attest_type_2 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_attest_type_2);
                    Intrinsics.checkNotNullExpressionValue(rtv_attest_type_2, "rtv_attest_type_2");
                    setGone$default(this, z3, rtv_attest_type_2, 0, 4, null);
                    Integer attestType3 = userVo.getAttestType();
                    boolean z4 = attestType3 != null && attestType3.intValue() == 3;
                    RoundTextView rtv_attest_type_3 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_attest_type_3);
                    Intrinsics.checkNotNullExpressionValue(rtv_attest_type_3, "rtv_attest_type_3");
                    setGone$default(this, z4, rtv_attest_type_3, 0, 4, null);
                    SessionManager sessionManager = SessionManager.getDefault();
                    Intrinsics.checkNotNullExpressionValue(sessionManager, "SessionManager.getDefault()");
                    int userId = sessionManager.getUserId();
                    boolean z5 = !userVo.checkShowFellow() && userVo.checkSelf(userId);
                    RoundTextView rtv_user_fellow = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_user_fellow);
                    Intrinsics.checkNotNullExpressionValue(rtv_user_fellow, "rtv_user_fellow");
                    setGone$default(this, z5, rtv_user_fellow, 0, 4, null);
                    boolean checkSelf = userVo.checkSelf(userId);
                    RoundTextView rtv_user_message = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_user_message);
                    Intrinsics.checkNotNullExpressionValue(rtv_user_message, "rtv_user_message");
                    setGone$default(this, checkSelf, rtv_user_message, 0, 4, null);
                }
                drawable = null;
                Integer attestType4 = userVo.getAttestType();
                if (attestType4 != null) {
                    RoundTextView rtv_attest_type_12 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_attest_type_1);
                    Intrinsics.checkNotNullExpressionValue(rtv_attest_type_12, "rtv_attest_type_1");
                    setGone$default(this, z2, rtv_attest_type_12, 0, 4, null);
                    Integer attestType22 = userVo.getAttestType();
                    if (attestType22 != null) {
                        RoundTextView rtv_attest_type_22 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_attest_type_2);
                        Intrinsics.checkNotNullExpressionValue(rtv_attest_type_22, "rtv_attest_type_2");
                        setGone$default(this, z3, rtv_attest_type_22, 0, 4, null);
                        Integer attestType32 = userVo.getAttestType();
                        if (attestType32 != null) {
                            RoundTextView rtv_attest_type_32 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_attest_type_3);
                            Intrinsics.checkNotNullExpressionValue(rtv_attest_type_32, "rtv_attest_type_3");
                            setGone$default(this, z4, rtv_attest_type_32, 0, 4, null);
                            SessionManager sessionManager2 = SessionManager.getDefault();
                            Intrinsics.checkNotNullExpressionValue(sessionManager2, "SessionManager.getDefault()");
                            int userId2 = sessionManager2.getUserId();
                            if (!userVo.checkShowFellow()) {
                            }
                            RoundTextView rtv_user_fellow2 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_user_fellow);
                            Intrinsics.checkNotNullExpressionValue(rtv_user_fellow2, "rtv_user_fellow");
                            setGone$default(this, z5, rtv_user_fellow2, 0, 4, null);
                            boolean checkSelf2 = userVo.checkSelf(userId2);
                            RoundTextView rtv_user_message2 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_user_message);
                            Intrinsics.checkNotNullExpressionValue(rtv_user_message2, "rtv_user_message");
                            setGone$default(this, checkSelf2, rtv_user_message2, 0, 4, null);
                        }
                        RoundTextView rtv_attest_type_322 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_attest_type_3);
                        Intrinsics.checkNotNullExpressionValue(rtv_attest_type_322, "rtv_attest_type_3");
                        setGone$default(this, z4, rtv_attest_type_322, 0, 4, null);
                        SessionManager sessionManager22 = SessionManager.getDefault();
                        Intrinsics.checkNotNullExpressionValue(sessionManager22, "SessionManager.getDefault()");
                        int userId22 = sessionManager22.getUserId();
                        if (!userVo.checkShowFellow()) {
                        }
                        RoundTextView rtv_user_fellow22 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_user_fellow);
                        Intrinsics.checkNotNullExpressionValue(rtv_user_fellow22, "rtv_user_fellow");
                        setGone$default(this, z5, rtv_user_fellow22, 0, 4, null);
                        boolean checkSelf22 = userVo.checkSelf(userId22);
                        RoundTextView rtv_user_message22 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_user_message);
                        Intrinsics.checkNotNullExpressionValue(rtv_user_message22, "rtv_user_message");
                        setGone$default(this, checkSelf22, rtv_user_message22, 0, 4, null);
                    }
                    RoundTextView rtv_attest_type_222 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_attest_type_2);
                    Intrinsics.checkNotNullExpressionValue(rtv_attest_type_222, "rtv_attest_type_2");
                    setGone$default(this, z3, rtv_attest_type_222, 0, 4, null);
                    Integer attestType322 = userVo.getAttestType();
                    if (attestType322 != null) {
                    }
                    RoundTextView rtv_attest_type_3222 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_attest_type_3);
                    Intrinsics.checkNotNullExpressionValue(rtv_attest_type_3222, "rtv_attest_type_3");
                    setGone$default(this, z4, rtv_attest_type_3222, 0, 4, null);
                    SessionManager sessionManager222 = SessionManager.getDefault();
                    Intrinsics.checkNotNullExpressionValue(sessionManager222, "SessionManager.getDefault()");
                    int userId222 = sessionManager222.getUserId();
                    if (!userVo.checkShowFellow()) {
                    }
                    RoundTextView rtv_user_fellow222 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_user_fellow);
                    Intrinsics.checkNotNullExpressionValue(rtv_user_fellow222, "rtv_user_fellow");
                    setGone$default(this, z5, rtv_user_fellow222, 0, 4, null);
                    boolean checkSelf222 = userVo.checkSelf(userId222);
                    RoundTextView rtv_user_message222 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_user_message);
                    Intrinsics.checkNotNullExpressionValue(rtv_user_message222, "rtv_user_message");
                    setGone$default(this, checkSelf222, rtv_user_message222, 0, 4, null);
                }
                RoundTextView rtv_attest_type_122 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_attest_type_1);
                Intrinsics.checkNotNullExpressionValue(rtv_attest_type_122, "rtv_attest_type_1");
                setGone$default(this, z2, rtv_attest_type_122, 0, 4, null);
                Integer attestType222 = userVo.getAttestType();
                if (attestType222 != null) {
                }
                RoundTextView rtv_attest_type_2222 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_attest_type_2);
                Intrinsics.checkNotNullExpressionValue(rtv_attest_type_2222, "rtv_attest_type_2");
                setGone$default(this, z3, rtv_attest_type_2222, 0, 4, null);
                Integer attestType3222 = userVo.getAttestType();
                if (attestType3222 != null) {
                }
                RoundTextView rtv_attest_type_32222 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_attest_type_3);
                Intrinsics.checkNotNullExpressionValue(rtv_attest_type_32222, "rtv_attest_type_3");
                setGone$default(this, z4, rtv_attest_type_32222, 0, 4, null);
                SessionManager sessionManager2222 = SessionManager.getDefault();
                Intrinsics.checkNotNullExpressionValue(sessionManager2222, "SessionManager.getDefault()");
                int userId2222 = sessionManager2222.getUserId();
                if (!userVo.checkShowFellow()) {
                }
                RoundTextView rtv_user_fellow2222 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_user_fellow);
                Intrinsics.checkNotNullExpressionValue(rtv_user_fellow2222, "rtv_user_fellow");
                setGone$default(this, z5, rtv_user_fellow2222, 0, 4, null);
                boolean checkSelf2222 = userVo.checkSelf(userId2222);
                RoundTextView rtv_user_message2222 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_user_message);
                Intrinsics.checkNotNullExpressionValue(rtv_user_message2222, "rtv_user_message");
                setGone$default(this, checkSelf2222, rtv_user_message2222, 0, 4, null);
            } else {
                drawable = null;
            }
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_user_name)).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
            String postsAddr = pageResponse.getPostsAddr();
            if ((postsAddr != null ? postsAddr.length() : 0) > 5) {
                String postsAddr2 = pageResponse.getPostsAddr();
                if (postsAddr2 != null) {
                    if (postsAddr2 != null) {
                        str = postsAddr2.substring(0, 5);
                        Intrinsics.checkNotNullExpressionValue(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                }
                TextView tv_user_location = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_user_location);
                Intrinsics.checkNotNullExpressionValue(tv_user_location, "tv_user_location");
                tv_user_location.setText(str + "...");
            } else if (!TextUtils.isEmpty(pageResponse.getPostsAddr())) {
                TextView tv_user_location2 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_user_location);
                Intrinsics.checkNotNullExpressionValue(tv_user_location2, "tv_user_location");
                tv_user_location2.setText(pageResponse.getPostsAddr());
            } else {
                TextView tv_user_location3 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_user_location);
                Intrinsics.checkNotNullExpressionValue(tv_user_location3, "tv_user_location");
                tv_user_location3.setText("地球村");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x004b, code lost:
        if (r0.intValue() != 2) goto L_0x004e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
        if (r0.intValue() != 3) goto L_0x0058;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005f, code lost:
        if (r0.intValue() != 4) goto L_0x0062;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int getImageType() {
        List<String> imageList;
        PageResponse pageResponse = this.model;
        Integer num = null;
        Integer valueOf = pageResponse != null ? Integer.valueOf(pageResponse.getPostsMsgType()) : null;
        int i = 3;
        if (valueOf != null && valueOf.intValue() == 1) {
            PageResponse pageResponse2 = this.model;
            if (!(pageResponse2 == null || (imageList = pageResponse2.getImageList()) == null)) {
                num = Integer.valueOf(imageList.size());
            }
            if (num != null && num.intValue() == 1) {
                i = 0;
            } else {
                if (num != null && num.intValue() == 4) {
                    i = 2;
                }
                i = 1;
            }
        } else {
            if (valueOf != null) {
            }
            if (valueOf != null) {
            }
            if (valueOf != null) {
            }
            i = 1;
        }
        if (!this.isEdit || i != 0) {
            return i;
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void initImageType(int i) {
        int i2;
        int i3;
        TextView tv_community_title = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_community_title);
        Intrinsics.checkNotNullExpressionValue(tv_community_title, "tv_community_title");
        PageResponse pageResponse = this.model;
        String str = null;
        boolean z = true;
        if (pageResponse == null || pageResponse.getPostsType() != 1) {
            PageResponse pageResponse2 = this.model;
            String postsTitle = pageResponse2 != null ? pageResponse2.getPostsTitle() : null;
            if (!(postsTitle == null || postsTitle.length() == 0)) {
                z = false;
            }
            if (z) {
                i2 = 8;
                tv_community_title.setVisibility(i2);
                if (i != 2) {
                    Integer num = this.dp119;
                    Intrinsics.checkNotNull(num);
                    i3 = num.intValue();
                } else if (i == 3 && !isDetailPage()) {
                    Integer num2 = this.dp119;
                    Intrinsics.checkNotNull(num2);
                    i3 = num2.intValue();
                } else {
                    i3 = 0;
                }
                ((RecyclerView) _$_findCachedViewById(C4334R.C4339id.rv_community_content)).setPadding(0, 0, i3, 0);
            }
        }
        TextView tv_community_title2 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_community_title);
        Intrinsics.checkNotNullExpressionValue(tv_community_title2, "tv_community_title");
        PageResponse pageResponse3 = this.model;
        if (pageResponse3 != null) {
            str = pageResponse3.getPostsTitle();
        }
        tv_community_title2.setText(str);
        i2 = 0;
        tv_community_title.setVisibility(i2);
        if (i != 2) {
        }
        ((RecyclerView) _$_findCachedViewById(C4334R.C4339id.rv_community_content)).setPadding(0, 0, i3, 0);
    }

    private final void bindImageData(int i, PageResponse pageResponse) {
        this.itemHelper = new CommunityContentItemHelper();
        GridLayoutDecoration gridLayoutDecoration = this.decoration;
        if (gridLayoutDecoration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("decoration");
        }
        gridLayoutDecoration.reset();
        ArrayList arrayList = new ArrayList();
        if (i == 3) {
            CommunityContentItemHelper communityContentItemHelper = this.itemHelper;
            if (communityContentItemHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemHelper");
            }
            communityContentItemHelper.addItem(pageResponse, 3);
        } else if (!pageResponse.getImageList().isEmpty()) {
            for (String str : pageResponse.getImageList()) {
                String uuid = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(uuid, "UUID.randomUUID().toString()");
                arrayList.add(new CommunityTypeItem(uuid, str));
            }
            CommunityContentItemHelper communityContentItemHelper2 = this.itemHelper;
            if (communityContentItemHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemHelper");
            }
            communityContentItemHelper2.addList(arrayList, i);
            CommunityContentItemHelper communityContentItemHelper3 = this.itemHelper;
            if (communityContentItemHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemHelper");
            }
            arrayList.addAll(communityContentItemHelper3.getTypeItemLinkedList());
        }
        CommunityContentAdapter communityContentAdapter = this.contentAdapter;
        if (communityContentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        }
        CommunityContentItemHelper communityContentItemHelper4 = this.itemHelper;
        if (communityContentItemHelper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemHelper");
        }
        communityContentAdapter.setNewData(communityContentItemHelper4.getTypeItemLinkedList());
    }

    private final void bindOperaData(List<Integer> list) {
        if (list.size() == 4) {
            TextView tv_community_like = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_community_like);
            Intrinsics.checkNotNullExpressionValue(tv_community_like, "tv_community_like");
            tv_community_like.setText(RankDataHelper.INSTANCE.formatCount(list.get(0)));
            TextView tv_community_comment = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_community_comment);
            Intrinsics.checkNotNullExpressionValue(tv_community_comment, "tv_community_comment");
            tv_community_comment.setText(RankDataHelper.INSTANCE.formatCount(list.get(1)));
            TextView tv_community_share = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_community_share);
            Intrinsics.checkNotNullExpressionValue(tv_community_share, "tv_community_share");
            tv_community_share.setText(RankDataHelper.INSTANCE.formatCount(list.get(2)));
            int intValue = list.get(3).intValue() / 100;
            String formatCount = intValue == 0 ? "打赏" : RankDataHelper.INSTANCE.formatCount(Integer.valueOf(intValue));
            TextView tv_community_money = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_community_money);
            Intrinsics.checkNotNullExpressionValue(tv_community_money, "tv_community_money");
            tv_community_money.setText(formatCount);
        }
        changeLike();
    }

    public final void addReward(int i) {
        List<Integer> communityData;
        PageResponse pageResponse = this.model;
        if (pageResponse != null && (communityData = pageResponse.getCommunityData()) != null) {
            int intValue = (communityData.get(3).intValue() + i) / 100;
            String formatCount = intValue == 0 ? "打赏" : RankDataHelper.INSTANCE.formatCount(Integer.valueOf(intValue));
            TextView tv_community_money = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_community_money);
            Intrinsics.checkNotNullExpressionValue(tv_community_money, "tv_community_money");
            tv_community_money.setText(formatCount);
        }
    }

    public final void changeLike() {
        List<Integer> communityData;
        PageResponse pageResponse = this.model;
        Integer isLike = pageResponse != null ? pageResponse.isLike() : null;
        ((ImageView) _$_findCachedViewById(C4334R.C4339id.iv_community_like)).setImageResource((isLike != null && isLike.intValue() == 1) ? C4334R.mipmap.dtl_tool_like_sel : C4334R.mipmap.dtl_tool_like_nor);
        PageResponse pageResponse2 = this.model;
        if (pageResponse2 != null && (communityData = pageResponse2.getCommunityData()) != null) {
            TextView tv_community_like = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_community_like);
            Intrinsics.checkNotNullExpressionValue(tv_community_like, "tv_community_like");
            tv_community_like.setText(RankDataHelper.INSTANCE.formatCount(communityData.get(0)));
        }
    }

    public final void changeFellow() {
        boolean z;
        UserInfo userVo;
        UserInfo userVo2;
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "SessionManager.getDefault()");
        int userId = sessionManager.getUserId();
        PageResponse pageResponse = this.model;
        if ((pageResponse == null || (userVo2 = pageResponse.getUserVo()) == null) ? false : userVo2.checkShowFellow()) {
            PageResponse pageResponse2 = this.model;
            if ((pageResponse2 == null || (userVo = pageResponse2.getUserVo()) == null) ? false : userVo.checkSelf(userId)) {
                z = true;
                RoundTextView rtv_user_fellow = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_user_fellow);
                Intrinsics.checkNotNullExpressionValue(rtv_user_fellow, "rtv_user_fellow");
                setGone$default(this, z, rtv_user_fellow, 0, 4, null);
            }
        }
        z = false;
        RoundTextView rtv_user_fellow2 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_user_fellow);
        Intrinsics.checkNotNullExpressionValue(rtv_user_fellow2, "rtv_user_fellow");
        setGone$default(this, z, rtv_user_fellow2, 0, 4, null);
    }

    public final void initContentText(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        String str2;
        int indexOf$default;
        int indexOf$default2;
        int i;
        boolean z5 = z2 && !this.isApplyMovie && z4;
        if (z5) {
            str2 = str + " <完整影片>";
        } else {
            str2 = str;
        }
        SpannableString spannableString = new SpannableString(str2);
        if (z) {
            spannableString = new SpannableString("置顶  " + str2);
            if (z3) {
                i = C4053R.C4057drawable.img_community_top_1;
            } else {
                i = C4053R.C4057drawable.img_community_top;
            }
            Drawable drawable = ContextCompat.getDrawable(getContext(), i);
            Intrinsics.checkNotNull(drawable);
            Intrinsics.checkNotNullExpressionValue(drawable, "ContextCompat.getDrawable(context, res)!!");
            drawable.setBounds(0, 0, (int) DeviceUtils.dpToPixel(getContext(), 30.0f), (int) DeviceUtils.dpToPixel(getContext(), z3 ? 17.0f : 20.0f));
            spannableString.setSpan(new ImageSpan(drawable), 0, 2, 17);
        }
        if (z5) {
            ClickableSpan communityItemView$initContentText$1 = new ClickableSpan() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityItemView$initContentText$1
                @Override // android.text.style.ClickableSpan
                public void onClick(@NotNull View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    if (widget instanceof TextView) {
                        Context context = CommunityItemView.this.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        ((TextView) widget).setHighlightColor(context.getResources().getColor(17170445));
                    }
                    CommunityItemClickListener clickListener = CommunityItemView.this.getClickListener();
                    if (clickListener != null) {
                        clickListener.onDetailClick();
                    }
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(@NotNull TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.clearShadowLayer();
                    ds.setUnderlineText(false);
                }
            };
            indexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str2, "<完整影片>", 0, false, 6, (Object) null);
            if (z) {
                indexOf$default += 4;
            }
            spannableString.setSpan(communityItemView$initContentText$1, 0, indexOf$default, 34);
            ClickableSpan communityItemView$initContentText$2 = new ClickableSpan() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityItemView$initContentText$2
                @Override // android.text.style.ClickableSpan
                public void onClick(@NotNull View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    if (widget instanceof TextView) {
                        Context context = CommunityItemView.this.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        ((TextView) widget).setHighlightColor(context.getResources().getColor(17170445));
                    }
                    CommunityItemClickListener clickListener = CommunityItemView.this.getClickListener();
                    if (clickListener != null) {
                        clickListener.onPlayerDetail();
                    }
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(@NotNull TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.clearShadowLayer();
                    ds.setColor(ContextCompat.getColor(CommunityItemView.this.getContext(), C4334R.C4337color.color_theme1));
                }
            };
            indexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str2, "<完整影片>", 0, false, 6, (Object) null);
            if (z) {
                indexOf$default2 += 4;
            }
            int length = str2.length();
            if (z) {
                length += 4;
            }
            spannableString.setSpan(communityItemView$initContentText$2, indexOf$default2, length, 34);
            ((EllipsizeTextView) _$_findCachedViewById(C4334R.C4339id.tv_community_text)).setOnClickListener(CommunityItemView$initContentText$3.INSTANCE);
            EllipsizeTextView tv_community_text = (EllipsizeTextView) _$_findCachedViewById(C4334R.C4339id.tv_community_text);
            Intrinsics.checkNotNullExpressionValue(tv_community_text, "tv_community_text");
            tv_community_text.setText(spannableString);
            EllipsizeTextView tv_community_text2 = (EllipsizeTextView) _$_findCachedViewById(C4334R.C4339id.tv_community_text);
            Intrinsics.checkNotNullExpressionValue(tv_community_text2, "tv_community_text");
            tv_community_text2.setMovementMethod(LinkMovementMethod.getInstance());
        } else {
            if (z) {
                EllipsizeTextView tv_community_text3 = (EllipsizeTextView) _$_findCachedViewById(C4334R.C4339id.tv_community_text);
                Intrinsics.checkNotNullExpressionValue(tv_community_text3, "tv_community_text");
                tv_community_text3.setText(spannableString);
            } else {
                EllipsizeTextView tv_community_text4 = (EllipsizeTextView) _$_findCachedViewById(C4334R.C4339id.tv_community_text);
                Intrinsics.checkNotNullExpressionValue(tv_community_text4, "tv_community_text");
                tv_community_text4.setText(str);
            }
            ((EllipsizeTextView) _$_findCachedViewById(C4334R.C4339id.tv_community_text)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityItemView$initContentText$4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CommunityItemClickListener clickListener = CommunityItemView.this.getClickListener();
                    if (clickListener != null) {
                        clickListener.onDetailClick();
                    }
                }
            });
        }
        if (!z3) {
            EllipsizeTextView tv_community_text5 = (EllipsizeTextView) _$_findCachedViewById(C4334R.C4339id.tv_community_text);
            Intrinsics.checkNotNullExpressionValue(tv_community_text5, "tv_community_text");
            showCheckAll(tv_community_text5, z2);
        }
    }

    private final void showCheckAll(final EllipsizeTextView ellipsizeTextView, final boolean z) {
        ellipsizeTextView.postDelayed(new Runnable() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityItemView$showCheckAll$1
            @Override // java.lang.Runnable
            public final void run() {
                PageResponse model;
                Layout layout = ellipsizeTextView.getLayout();
                if (layout != null) {
                    int lineCount = layout.getLineCount();
                    int i = 0;
                    if (lineCount == 1 && (model = CommunityItemView.this.getModel()) != null) {
                        CommunityItemView communityItemView = CommunityItemView.this;
                        String postsLess = model.getPostsLess();
                        if (postsLess == null) {
                            postsLess = "";
                        }
                        communityItemView.initContentText(postsLess, (model != null ? Integer.valueOf(model.getTopNum()) : null).intValue() > 0, model.getLessFlag() == 0, true, model.isVideo());
                    }
                    if (lineCount > 0) {
                        if (ellipsizeTextView.isMaxlines()) {
                            TextView tv_community_text_all = (TextView) CommunityItemView.this._$_findCachedViewById(C4334R.C4339id.tv_community_text_all);
                            Intrinsics.checkNotNullExpressionValue(tv_community_text_all, "tv_community_text_all");
                            tv_community_text_all.setVisibility(0);
                        } else if (layout.getEllipsisCount(lineCount - 1) > 0) {
                            TextView tv_community_text_all2 = (TextView) CommunityItemView.this._$_findCachedViewById(C4334R.C4339id.tv_community_text_all);
                            Intrinsics.checkNotNullExpressionValue(tv_community_text_all2, "tv_community_text_all");
                            tv_community_text_all2.setVisibility(0);
                        } else {
                            TextView tv_community_text_all3 = (TextView) CommunityItemView.this._$_findCachedViewById(C4334R.C4339id.tv_community_text_all);
                            Intrinsics.checkNotNullExpressionValue(tv_community_text_all3, "tv_community_text_all");
                            tv_community_text_all3.setVisibility(8);
                            TextView tv_community_text_all4 = (TextView) CommunityItemView.this._$_findCachedViewById(C4334R.C4339id.tv_community_text_all);
                            Intrinsics.checkNotNullExpressionValue(tv_community_text_all4, "tv_community_text_all");
                            if (z) {
                                i = 8;
                            }
                            tv_community_text_all4.setVisibility(i);
                        }
                    }
                    if (CommunityItemView.this.isDetail()) {
                        TextView tv_community_text_all5 = (TextView) CommunityItemView.this._$_findCachedViewById(C4334R.C4339id.tv_community_text_all);
                        Intrinsics.checkNotNullExpressionValue(tv_community_text_all5, "tv_community_text_all");
                        tv_community_text_all5.setVisibility(8);
                    }
                    if (CommunityItemView.this.isEdit()) {
                        TextView tv_community_text_all6 = (TextView) CommunityItemView.this._$_findCachedViewById(C4334R.C4339id.tv_community_text_all);
                        Intrinsics.checkNotNullExpressionValue(tv_community_text_all6, "tv_community_text_all");
                        tv_community_text_all6.setVisibility(8);
                    }
                }
            }
        }, 50L);
    }

    public final void setBookMenu(@NotNull final PostsMenuRep postsMenuRep, @NotNull final BookMenuClickListener bookClickListener) {
        Intrinsics.checkNotNullParameter(postsMenuRep, "postsMenuRep");
        Intrinsics.checkNotNullParameter(bookClickListener, "bookClickListener");
        boolean z = true;
        int i = 0;
        boolean z2 = postsMenuRep.getCurrentSort() != 0;
        if (postsMenuRep.getCurrentSort() >= postsMenuRep.getMaxSort()) {
            z = false;
        }
        RoundTextView rtv_story_next = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_story_next);
        Intrinsics.checkNotNullExpressionValue(rtv_story_next, "rtv_story_next");
        rtv_story_next.setVisibility(z ? 0 : 8);
        RoundTextView rtv_story_menu = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_story_menu);
        Intrinsics.checkNotNullExpressionValue(rtv_story_menu, "rtv_story_menu");
        if (!z2) {
            i = 8;
        }
        rtv_story_menu.setVisibility(i);
        ((RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_story_next)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityItemView$setBookMenu$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                BookMenuClickListener.this.onNextClick(postsMenuRep);
            }
        });
        ((RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_story_menu)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityItemView$setBookMenu$2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                BookMenuClickListener.this.onMenuClick(postsMenuRep);
            }
        });
    }

    public final void detailOperation() {
        this.isDetail = true;
        EllipsizeTextView tv_community_text = (EllipsizeTextView) _$_findCachedViewById(C4334R.C4339id.tv_community_text);
        Intrinsics.checkNotNullExpressionValue(tv_community_text, "tv_community_text");
        tv_community_text.setMaxLines(Integer.MAX_VALUE);
        TextView tv_community_text_all = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_community_text_all);
        Intrinsics.checkNotNullExpressionValue(tv_community_text_all, "tv_community_text_all");
        tv_community_text_all.setVisibility(8);
    }

    public final void setVideoViewInitCallback(@NotNull MovieAdapterProvider.VideoInitCallBack videoInitCallBack) {
        Intrinsics.checkNotNullParameter(videoInitCallBack, "videoInitCallBack");
        CommunityContentAdapter communityContentAdapter = this.contentAdapter;
        if (communityContentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        }
        communityContentAdapter.setVideoCallBack(videoInitCallBack);
    }

    private final void initListener() {
        ((LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_community_item)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityItemView$initListener$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                CommunityItemClickListener clickListener = CommunityItemView.this.getClickListener();
                if (clickListener != null) {
                    clickListener.onDetailClick();
                }
            }
        });
        AvatarView avatarView = (AvatarView) _$_findCachedViewById(C4334R.C4339id.iv_avatar);
        if (avatarView != null) {
            avatarView.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityItemView$initListener$2
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    UserInfo userVo;
                    Bundle bundle = new Bundle();
                    PageResponse model = CommunityItemView.this.getModel();
                    if (model != null && (userVo = model.getUserVo()) != null) {
                        String avatarUrl = userVo.getAvatarUrl();
                        if (avatarUrl == null) {
                            avatarUrl = "";
                        }
                        Integer upUid = userVo.getUpUid();
                        int intValue = upUid != null ? upUid.intValue() : 0;
                        String nickName = userVo.getNickName();
                        if (nickName == null) {
                            nickName = "";
                        }
                        bundle.putParcelable(ApiConstant.DATA, new ShortAuthorRep(avatarUrl, intValue, nickName));
                        bundle.putInt("type", 1);
                        StartActivityUtils.upInfo(bundle);
                    }
                }
            });
        }
        RoundTextView roundTextView = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_user_fellow);
        if (roundTextView != null) {
            roundTextView.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityItemView$initListener$3
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    CommunityItemClickListener clickListener = CommunityItemView.this.getClickListener();
                    if (clickListener != null) {
                        clickListener.onFellowClick();
                    }
                }
            });
        }
        RoundTextView roundTextView2 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rtv_user_message);
        if (roundTextView2 != null) {
            roundTextView2.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityItemView$initListener$4
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    CommunityItemClickListener clickListener = CommunityItemView.this.getClickListener();
                    if (clickListener != null) {
                        clickListener.onMessageClick();
                    }
                }
            });
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_community_like);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityItemView$initListener$5
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    CommunityItemClickListener clickListener = CommunityItemView.this.getClickListener();
                    if (clickListener != null) {
                        clickListener.onLikeClick();
                    }
                }
            });
        }
        if (this.isDetail) {
            ((LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_community_comment)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityItemView$initListener$6
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    CommunityItemClickListener clickListener = CommunityItemView.this.getClickListener();
                    if (clickListener != null) {
                        clickListener.onCommentClick();
                    }
                }
            });
        }
        ((LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_community_share)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityItemView$initListener$7
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                CommunityItemClickListener clickListener = CommunityItemView.this.getClickListener();
                if (clickListener != null) {
                    clickListener.onShareClick();
                }
            }
        });
        ((LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_community_item_money)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityItemView$initListener$8
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                CommunityItemClickListener clickListener = CommunityItemView.this.getClickListener();
                if (clickListener != null) {
                    clickListener.onMoneyClick();
                }
            }
        });
        ((RoundTextView) _$_findCachedViewById(C4334R.C4339id.tv_all_movie)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityItemView$initListener$9
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                CommunityItemClickListener clickListener = CommunityItemView.this.getClickListener();
                if (clickListener != null) {
                    clickListener.onAllMovie();
                }
            }
        });
    }

    public final void setItemClickListener(@NotNull CommunityItemClickListener itemClickListener) {
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.clickListener = itemClickListener;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView$NoScrollGidLayoutManager;", "Landroidx/recyclerview/widget/GridLayoutManager;", "context", "Landroid/content/Context;", "spanCount", "", "(Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView;Landroid/content/Context;I)V", "canScrollHorizontally", "", "canScrollVertically", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.widget.CommunityItemView$NoScrollGidLayoutManager */
    /* loaded from: classes11.dex */
    public final class NoScrollGidLayoutManager extends GridLayoutManager {
        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean canScrollHorizontally() {
            return false;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean canScrollVertically() {
            return false;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoScrollGidLayoutManager(@Nullable Context context, int i) {
            super(context, i);
            CommunityItemView.this = r1;
        }
    }

    static /* synthetic */ void setGone$default(CommunityItemView communityItemView, boolean z, View view, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                i = 8;
            }
            communityItemView.setGone(z, view, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setGone");
    }

    private final void setGone(boolean z, View view, int i) {
        if (z) {
            i = 0;
        }
        view.setVisibility(i);
    }

    public final void setMovieClick(boolean z) {
        CommunityContentAdapter communityContentAdapter = this.contentAdapter;
        if (communityContentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        }
        communityContentAdapter.setMovieClick(z);
        CommunityContentAdapter communityContentAdapter2 = this.contentAdapter;
        if (communityContentAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        }
        communityContentAdapter2.setImageClick(z);
        CommunityContentAdapter communityContentAdapter3 = this.contentAdapter;
        if (communityContentAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        }
        communityContentAdapter3.setEdit(this.isEdit);
    }

    public final void showAllMovie() {
        TextView tv_community_text_all = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_community_text_all);
        Intrinsics.checkNotNullExpressionValue(tv_community_text_all, "tv_community_text_all");
        tv_community_text_all.setVisibility(8);
        RoundTextView tv_all_movie = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.tv_all_movie);
        Intrinsics.checkNotNullExpressionValue(tv_all_movie, "tv_all_movie");
        tv_all_movie.setVisibility(0);
    }

    public final void setVisible(int i, @NotNull View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            if (view != null) {
                view.setVisibility(i);
            }
        }
    }
}
