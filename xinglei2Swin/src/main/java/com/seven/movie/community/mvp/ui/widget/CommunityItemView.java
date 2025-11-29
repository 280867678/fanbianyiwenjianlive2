package com.seven.movie.community.mvp.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$drawable;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonres.utils.GridLayoutDecoration;
import com.seven.movie.commonres.widget.EllipsizeTextView;
import com.seven.movie.commonres.widget.avatar.AvatarView;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.rep.CommunityTypeItem;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.bean.rep.TagDto;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.model.entity.rep.PostsMenuRep;
import com.seven.movie.community.mvp.ui.adapter.CommunityItemTagAdapter;
import com.seven.movie.community.mvp.ui.adapter.content.CommunityContentAdapter;
import com.seven.movie.community.mvp.ui.adapter.content.CommunityContentItemHelper;
import com.seven.movie.community.mvp.ui.adapter.content.MovieAdapterProvider$VideoInitCallBack;
import com.seven.movie.community.mvp.ui.widget.listener.BookMenuClickListener;
import com.seven.movie.community.mvp.ui.widget.listener.CommunityItemClickListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001yB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u001aJ8\u0010E\u001a\u00020C2\u0006\u00104\u001a\u0002052\b\b\u0002\u0010F\u001a\u00020!2\b\b\u0002\u0010G\u001a\u00020!2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010H\u001a\u00020\u001aH\u0016J\u0018\u0010I\u001a\u00020C2\u0006\u0010J\u001a\u00020\u001a2\u0006\u00104\u001a\u000205H\u0002J\u0016\u0010K\u001a\u00020C2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001a0MH\u0002J\u0006\u0010N\u001a\u00020CJ\u0006\u0010O\u001a\u00020CJ\u0006\u0010P\u001a\u00020CJ\b\u0010Q\u001a\u00020\u001aH\u0002J\b\u0010R\u001a\u00020CH\u0002J0\u0010S\u001a\u00020C2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020!2\u0006\u0010W\u001a\u00020!2\u0006\u0010X\u001a\u00020!2\u0006\u0010Y\u001a\u00020!H\u0002J\u0010\u0010Z\u001a\u00020C2\u0006\u0010J\u001a\u00020\u001aH\u0002J\b\u0010[\u001a\u00020CH\u0002J\b\u0010\\\u001a\u00020CH\u0002J\u0010\u0010]\u001a\u00020C2\u0006\u0010F\u001a\u00020!H\u0014J\b\u0010^\u001a\u00020CH\u0016J\b\u0010_\u001a\u00020!H\u0002J\u0016\u0010`\u001a\u00020C2\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020dJ\"\u0010e\u001a\u00020C2\u0006\u0010f\u001a\u00020!2\u0006\u0010<\u001a\u00020=2\b\b\u0002\u0010g\u001a\u00020\u001aH\u0002J\u000e\u0010h\u001a\u00020C2\u0006\u0010i\u001a\u00020\bJ\u000e\u0010j\u001a\u00020C2\u0006\u0010k\u001a\u00020!J\u0018\u0010l\u001a\u00020C2\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020m\u0018\u00010MH\u0002J\u000e\u0010n\u001a\u00020C2\u0006\u0010o\u001a\u00020pJ'\u0010q\u001a\u00020C2\u0006\u0010r\u001a\u00020\u001a2\u0012\u0010s\u001a\n\u0012\u0006\b\u0001\u0012\u00020=0t\"\u00020=¢\u0006\u0002\u0010uJ\u0006\u0010G\u001a\u00020CJ\u0018\u0010v\u001a\u00020C2\u0006\u0010w\u001a\u00020x2\u0006\u0010W\u001a\u00020!H\u0002R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010 \u001a\u00020!X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u00020!X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020!X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R\u001a\u0010(\u001a\u00020)X.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010.\u001a\u00060/R\u00020\u0000X.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u00104\u001a\u0004\u0018\u000105X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u000e\u0010:\u001a\u00020;X.¢\u0006\u0002\n\u0000R\u001a\u0010<\u001a\u00020=X.¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006z"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "clickListener", "Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemClickListener;", "getClickListener", "()Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemClickListener;", "setClickListener", "(Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemClickListener;)V", "contentAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/content/CommunityContentAdapter;", "getContentAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/content/CommunityContentAdapter;", "setContentAdapter", "(Lcom/seven/movie/community/mvp/ui/adapter/content/CommunityContentAdapter;)V", "decoration", "Lcom/seven/movie/commonres/utils/GridLayoutDecoration;", "getDecoration", "()Lcom/seven/movie/commonres/utils/GridLayoutDecoration;", "setDecoration", "(Lcom/seven/movie/commonres/utils/GridLayoutDecoration;)V", "dp119", "", "getDp119", "()Ljava/lang/Integer;", "setDp119", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "isApplyMovie", "", "isDetail", "()Z", "setDetail", "(Z)V", "isEdit", "setEdit", "itemHelper", "Lcom/seven/movie/community/mvp/ui/adapter/content/CommunityContentItemHelper;", "getItemHelper", "()Lcom/seven/movie/community/mvp/ui/adapter/content/CommunityContentItemHelper;", "setItemHelper", "(Lcom/seven/movie/community/mvp/ui/adapter/content/CommunityContentItemHelper;)V", "layoutManager", "Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView$NoScrollGidLayoutManager;", "getLayoutManager", "()Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView$NoScrollGidLayoutManager;", "setLayoutManager", "(Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView$NoScrollGidLayoutManager;)V", "model", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "getModel", "()Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "setModel", "(Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;)V", "tagAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/CommunityItemTagAdapter;", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "addReward", "", "money", "bindData", "showUserInfo", "showAllMovie", "allNum", "bindImageData", "type", "bindOperaData", "list", "", "changeFellow", "changeLike", "detailOperation", "getImageType", "initContentAdapter", "initContentText", "content", "", "isTop", "isLess", "isLineOne", "isVideo", "initImageType", "initListener", "initTagAdapter", "initUserInfo", "initView", "isDetailPage", "setBookMenu", "postsMenuRep", "Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "bookClickListener", "Lcom/seven/movie/community/mvp/ui/widget/listener/BookMenuClickListener;", "setGone", "boolean", "gone", "setItemClickListener", "itemClickListener", "setMovieClick", "canClick", "setTagData", "Lcom/seven/movie/commonservice/community/bean/rep/TagDto;", "setVideoViewInitCallback", "videoInitCallBack", "Lcom/seven/movie/community/mvp/ui/adapter/content/MovieAdapterProvider$VideoInitCallBack;", "setVisible", "visible", "views", "", "(I[Landroid/view/View;)V", "showCheckAll", "tv_content", "Lcom/seven/movie/commonres/widget/EllipsizeTextView;", "NoScrollGidLayoutManager", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
    public CommunityItemView$NoScrollGidLayoutManager layoutManager;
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public CommunityItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        this.dp119 = Integer.valueOf(null);
        initView();
    }

    public /* synthetic */ CommunityItemView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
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
    protected final CommunityItemClickListener getClickListener() {
        return this.clickListener;
    }

    protected final void setClickListener(@Nullable CommunityItemClickListener communityItemClickListener) {
        this.clickListener = communityItemClickListener;
    }

    protected final boolean isDetail() {
        return this.isDetail;
    }

    protected final void setDetail(boolean z) {
        this.isDetail = z;
    }

    @NotNull
    public final CommunityItemView$NoScrollGidLayoutManager getLayoutManager() {
        CommunityItemView$NoScrollGidLayoutManager communityItemView$NoScrollGidLayoutManager = this.layoutManager;
        if (communityItemView$NoScrollGidLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
        }
        return communityItemView$NoScrollGidLayoutManager;
    }

    public final void setLayoutManager(@NotNull CommunityItemView$NoScrollGidLayoutManager communityItemView$NoScrollGidLayoutManager) {
        Intrinsics.checkNotNullParameter(communityItemView$NoScrollGidLayoutManager, "<set-?>");
        this.layoutManager = communityItemView$NoScrollGidLayoutManager;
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

    protected final boolean isEdit() {
        return this.isEdit;
    }

    protected final void setEdit(boolean z) {
        this.isEdit = z;
    }

    public void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.widget_community_item, this, true);
        initContentAdapter();
        initTagAdapter();
    }

    private final void initContentAdapter() {
        this.layoutManager = new CommunityItemView$NoScrollGidLayoutManager(this, getContext(), 12);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_community_content);
        String str = "rv_community_content";
        Intrinsics.checkNotNullExpressionValue(recyclerView, str);
        LayoutManager layoutManager = this.layoutManager;
        String str2 = "layoutManager";
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
        }
        recyclerView.setLayoutManager(layoutManager);
        layoutManager = this.layoutManager;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
        }
        this.contentAdapter = new CommunityContentAdapter(layoutManager);
        BaseQuickAdapter baseQuickAdapter = this.contentAdapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        }
        baseQuickAdapter.bindToRecyclerView((RecyclerView) _$_findCachedViewById(R.id.rv_community_content));
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 8.0f);
        this.dp119 = Integer.valueOf((int) ((DeviceUtils.getScreenWidth(getContext()) - DeviceUtils.dpToPixel(getContext(), 48.0f)) / ((float) 3)));
        this.decoration = new GridLayoutDecoration(dpToPixel, 12, dpToPixel);
        ItemDecoration itemDecoration = this.decoration;
        if (itemDecoration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("decoration");
        }
        if (itemDecoration != null) {
            RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.rv_community_content);
            Intrinsics.checkNotNullExpressionValue(recyclerView2, str);
            if (recyclerView2.getItemDecorationCount() == 0) {
                ((RecyclerView) _$_findCachedViewById(R.id.rv_community_content)).addItemDecoration(itemDecoration);
            }
        }
    }

    private final void initTagAdapter() {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_item_community_tag);
        String str = "rv_item_community_tag";
        Intrinsics.checkNotNullExpressionValue(recyclerView, str);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.tagAdapter = new CommunityItemTagAdapter();
        recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_item_community_tag);
        Intrinsics.checkNotNullExpressionValue(recyclerView, str);
        Adapter adapter = this.tagAdapter;
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
        }
        recyclerView.setAdapter(adapter);
    }

    private final void setTagData(List<TagDto> list) {
        Object obj;
        BaseQuickAdapter baseQuickAdapter;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_item_community_tag);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rv_item_community_tag");
        int i = 0;
        if (list != null) {
            if (!list.isEmpty()) {
                obj = null;
                if (obj != null) {
                    i = 8;
                }
                recyclerView.setVisibility(i);
                baseQuickAdapter = this.tagAdapter;
                if (baseQuickAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
                }
                baseQuickAdapter.setNewData(list);
            }
        }
        obj = 1;
        if (obj != null) {
            i = 8;
        }
        recyclerView.setVisibility(i);
        baseQuickAdapter = this.tagAdapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
        }
        baseQuickAdapter.setNewData(list);
    }

    private final boolean isDetailPage() {
        return this.isDetail;
    }

    public static /* synthetic */ void bindData$default(CommunityItemView communityItemView, PageResponse pageResponse, boolean z, boolean z2, boolean z3, int i, int i2, Object obj) {
        if (obj == null) {
            communityItemView.bindData(pageResponse, (i2 & 2) != null ? true : z, i2 & 4 ? false : z2, i2 & 8 ? false : z3, i2 & 16 ? 0 : i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindData");
    }

    public void bindData(@NotNull PageResponse pageResponse, boolean z, boolean z2, boolean z3, int i) {
        Intrinsics.checkNotNullParameter(pageResponse, "model");
        this.model = pageResponse;
        this.isApplyMovie = z3;
        RoundTextView roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_story_next);
        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_story_next");
        int i2 = 8;
        roundTextView.setVisibility(8);
        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_story_menu);
        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_story_menu");
        roundTextView.setVisibility(8);
        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.tv_all_movie);
        String str = "tv_all_movie";
        Intrinsics.checkNotNullExpressionValue(roundTextView, str);
        if (z2) {
            i2 = 0;
        }
        roundTextView.setVisibility(i2);
        if (z2) {
            RoundTextView roundTextView2 = (RoundTextView) _$_findCachedViewById(R.id.tv_all_movie);
            Intrinsics.checkNotNullExpressionValue(roundTextView2, str);
            z3 = new StringBuilder();
            z3.append("查看所有推片(");
            z3.append(i);
            z3.append(41);
            roundTextView2.setText(z3.toString());
        }
        initUserInfo(z);
        z = pageResponse.getPostsLess();
        if (!z) {
            z = "";
        }
        initContentText(z, pageResponse.getTopNum() <= false, !pageResponse.getLessFlag(), false, pageResponse.isVideo());
        z = getImageType();
        initImageType(z);
        bindImageData(z, pageResponse);
        setTagData(pageResponse.getTagList());
        bindOperaData(pageResponse.getCommunityData());
        initListener();
    }

    protected void initUserInfo(boolean z) {
        int i;
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_community_user);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_community_user");
        linearLayout.setVisibility(z ? 0 : 8);
        ((AvatarView) _$_findCachedViewById(R.id.iv_avatar)).setUserType(0);
        if (z) {
            i = 0;
        } else {
            i = (int) DeviceUtils.dpToPixel(getContext(), 12.0f);
        }
        setPadding(0, i, 0, 0);
        if (z) {
            PageResponse pageResponse = this.model;
            if (pageResponse != null) {
                TextView textView;
                String gender;
                Drawable drawable;
                UserInfo userVo = pageResponse.getUserVo();
                String str = null;
                if (userVo != null) {
                    Integer attestType;
                    RoundTextView roundTextView;
                    ISessionUser iSessionUser;
                    int userId;
                    ((AvatarView) _$_findCachedViewById(R.id.iv_avatar)).setUserType(userVo.checkVip());
                    AvatarView avatarView = (AvatarView) _$_findCachedViewById(R.id.iv_avatar);
                    String avatarUrl = userVo.getAvatarUrl();
                    if (avatarUrl == null) {
                        avatarUrl = "";
                    }
                    avatarView.setAvatarUrl(avatarUrl);
                    textView = (TextView) _$_findCachedViewById(R.id.tv_user_name);
                    Intrinsics.checkNotNullExpressionValue(textView, "tv_user_name");
                    textView.setText(userVo.getNickName());
                    boolean createFlag = userVo.getCreateFlag();
                    ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_user_creator);
                    Intrinsics.checkNotNullExpressionValue(imageView, "iv_user_creator");
                    setGone$default(this, createFlag, imageView, 0, 4, null);
                    gender = userVo.getGender();
                    if (gender != null) {
                        Drawable drawable2;
                        int hashCode = gender.hashCode();
                        if (hashCode != 49) {
                            if (hashCode == 50) {
                                if (gender.equals("2")) {
                                    drawable2 = ContextCompat.getDrawable(getContext(), R$mipmap.commu_info_female);
                                }
                            }
                        } else if (gender.equals("1")) {
                            drawable2 = ContextCompat.getDrawable(getContext(), R$mipmap.commu_info_male);
                        }
                        drawable = drawable2;
                        attestType = userVo.getAttestType();
                        if (attestType == null) {
                            if (attestType.intValue() == 1) {
                                createFlag = true;
                                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_1);
                                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_1");
                                setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                attestType = userVo.getAttestType();
                                if (attestType != null) {
                                    if (attestType.intValue() == 2) {
                                        createFlag = true;
                                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_2);
                                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_2");
                                        setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                        attestType = userVo.getAttestType();
                                        if (attestType != null) {
                                            if (attestType.intValue() == 3) {
                                                createFlag = true;
                                                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_3);
                                                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_3");
                                                setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                                iSessionUser = SessionManager.getDefault();
                                                Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
                                                userId = iSessionUser.getUserId();
                                                createFlag = userVo.checkShowFellow() && userVo.checkSelf(userId);
                                                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                                                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                                                setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                                createFlag = userVo.checkSelf(userId);
                                                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
                                                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_message");
                                                setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                            }
                                        }
                                        createFlag = false;
                                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_3);
                                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_3");
                                        setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                        iSessionUser = SessionManager.getDefault();
                                        Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
                                        userId = iSessionUser.getUserId();
                                        if (!userVo.checkShowFellow()) {
                                        }
                                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                                        setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                        createFlag = userVo.checkSelf(userId);
                                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
                                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_message");
                                        setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                    }
                                }
                                createFlag = false;
                                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_2);
                                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_2");
                                setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                attestType = userVo.getAttestType();
                                if (attestType != null) {
                                    if (attestType.intValue() == 3) {
                                        createFlag = true;
                                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_3);
                                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_3");
                                        setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                        iSessionUser = SessionManager.getDefault();
                                        Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
                                        userId = iSessionUser.getUserId();
                                        if (userVo.checkShowFellow()) {
                                        }
                                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                                        setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                        createFlag = userVo.checkSelf(userId);
                                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
                                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_message");
                                        setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                    }
                                }
                                createFlag = false;
                                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_3);
                                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_3");
                                setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                iSessionUser = SessionManager.getDefault();
                                Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
                                userId = iSessionUser.getUserId();
                                if (userVo.checkShowFellow()) {
                                }
                                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                                setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                createFlag = userVo.checkSelf(userId);
                                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
                                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_message");
                                setGone$default(this, createFlag, roundTextView, 0, 4, null);
                            }
                        }
                        createFlag = false;
                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_1);
                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_1");
                        setGone$default(this, createFlag, roundTextView, 0, 4, null);
                        attestType = userVo.getAttestType();
                        if (attestType != null) {
                            if (attestType.intValue() == 2) {
                                createFlag = true;
                                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_2);
                                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_2");
                                setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                attestType = userVo.getAttestType();
                                if (attestType != null) {
                                    if (attestType.intValue() == 3) {
                                        createFlag = true;
                                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_3);
                                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_3");
                                        setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                        iSessionUser = SessionManager.getDefault();
                                        Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
                                        userId = iSessionUser.getUserId();
                                        if (userVo.checkShowFellow()) {
                                        }
                                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                                        setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                        createFlag = userVo.checkSelf(userId);
                                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
                                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_message");
                                        setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                    }
                                }
                                createFlag = false;
                                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_3);
                                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_3");
                                setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                iSessionUser = SessionManager.getDefault();
                                Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
                                userId = iSessionUser.getUserId();
                                if (userVo.checkShowFellow()) {
                                }
                                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                                setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                createFlag = userVo.checkSelf(userId);
                                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
                                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_message");
                                setGone$default(this, createFlag, roundTextView, 0, 4, null);
                            }
                        }
                        createFlag = false;
                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_2);
                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_2");
                        setGone$default(this, createFlag, roundTextView, 0, 4, null);
                        attestType = userVo.getAttestType();
                        if (attestType != null) {
                            if (attestType.intValue() == 3) {
                                createFlag = true;
                                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_3);
                                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_3");
                                setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                iSessionUser = SessionManager.getDefault();
                                Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
                                userId = iSessionUser.getUserId();
                                if (userVo.checkShowFellow()) {
                                }
                                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                                setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                createFlag = userVo.checkSelf(userId);
                                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
                                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_message");
                                setGone$default(this, createFlag, roundTextView, 0, 4, null);
                            }
                        }
                        createFlag = false;
                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_3);
                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_3");
                        setGone$default(this, createFlag, roundTextView, 0, 4, null);
                        iSessionUser = SessionManager.getDefault();
                        Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
                        userId = iSessionUser.getUserId();
                        if (userVo.checkShowFellow()) {
                        }
                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                        setGone$default(this, createFlag, roundTextView, 0, 4, null);
                        createFlag = userVo.checkSelf(userId);
                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_message");
                        setGone$default(this, createFlag, roundTextView, 0, 4, null);
                    }
                    drawable = null;
                    attestType = userVo.getAttestType();
                    if (attestType == null) {
                        if (attestType.intValue() == 1) {
                            createFlag = true;
                            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_1);
                            Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_1");
                            setGone$default(this, createFlag, roundTextView, 0, 4, null);
                            attestType = userVo.getAttestType();
                            if (attestType != null) {
                                if (attestType.intValue() == 2) {
                                    createFlag = true;
                                    roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_2);
                                    Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_2");
                                    setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                    attestType = userVo.getAttestType();
                                    if (attestType != null) {
                                        if (attestType.intValue() == 3) {
                                            createFlag = true;
                                            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_3);
                                            Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_3");
                                            setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                            iSessionUser = SessionManager.getDefault();
                                            Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
                                            userId = iSessionUser.getUserId();
                                            if (userVo.checkShowFellow()) {
                                            }
                                            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                                            Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                                            setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                            createFlag = userVo.checkSelf(userId);
                                            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
                                            Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_message");
                                            setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                        }
                                    }
                                    createFlag = false;
                                    roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_3);
                                    Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_3");
                                    setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                    iSessionUser = SessionManager.getDefault();
                                    Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
                                    userId = iSessionUser.getUserId();
                                    if (userVo.checkShowFellow()) {
                                    }
                                    roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                                    Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                                    setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                    createFlag = userVo.checkSelf(userId);
                                    roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
                                    Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_message");
                                    setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                }
                            }
                            createFlag = false;
                            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_2);
                            Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_2");
                            setGone$default(this, createFlag, roundTextView, 0, 4, null);
                            attestType = userVo.getAttestType();
                            if (attestType != null) {
                                if (attestType.intValue() == 3) {
                                    createFlag = true;
                                    roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_3);
                                    Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_3");
                                    setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                    iSessionUser = SessionManager.getDefault();
                                    Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
                                    userId = iSessionUser.getUserId();
                                    if (userVo.checkShowFellow()) {
                                    }
                                    roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                                    Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                                    setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                    createFlag = userVo.checkSelf(userId);
                                    roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
                                    Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_message");
                                    setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                }
                            }
                            createFlag = false;
                            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_3);
                            Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_3");
                            setGone$default(this, createFlag, roundTextView, 0, 4, null);
                            iSessionUser = SessionManager.getDefault();
                            Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
                            userId = iSessionUser.getUserId();
                            if (userVo.checkShowFellow()) {
                            }
                            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                            Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                            setGone$default(this, createFlag, roundTextView, 0, 4, null);
                            createFlag = userVo.checkSelf(userId);
                            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
                            Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_message");
                            setGone$default(this, createFlag, roundTextView, 0, 4, null);
                        }
                    }
                    createFlag = false;
                    roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_1);
                    Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_1");
                    setGone$default(this, createFlag, roundTextView, 0, 4, null);
                    attestType = userVo.getAttestType();
                    if (attestType != null) {
                        if (attestType.intValue() == 2) {
                            createFlag = true;
                            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_2);
                            Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_2");
                            setGone$default(this, createFlag, roundTextView, 0, 4, null);
                            attestType = userVo.getAttestType();
                            if (attestType != null) {
                                if (attestType.intValue() == 3) {
                                    createFlag = true;
                                    roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_3);
                                    Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_3");
                                    setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                    iSessionUser = SessionManager.getDefault();
                                    Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
                                    userId = iSessionUser.getUserId();
                                    if (userVo.checkShowFellow()) {
                                    }
                                    roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                                    Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                                    setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                    createFlag = userVo.checkSelf(userId);
                                    roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
                                    Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_message");
                                    setGone$default(this, createFlag, roundTextView, 0, 4, null);
                                }
                            }
                            createFlag = false;
                            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_3);
                            Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_3");
                            setGone$default(this, createFlag, roundTextView, 0, 4, null);
                            iSessionUser = SessionManager.getDefault();
                            Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
                            userId = iSessionUser.getUserId();
                            if (userVo.checkShowFellow()) {
                            }
                            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                            Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                            setGone$default(this, createFlag, roundTextView, 0, 4, null);
                            createFlag = userVo.checkSelf(userId);
                            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
                            Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_message");
                            setGone$default(this, createFlag, roundTextView, 0, 4, null);
                        }
                    }
                    createFlag = false;
                    roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_2);
                    Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_2");
                    setGone$default(this, createFlag, roundTextView, 0, 4, null);
                    attestType = userVo.getAttestType();
                    if (attestType != null) {
                        if (attestType.intValue() == 3) {
                            createFlag = true;
                            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_3);
                            Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_3");
                            setGone$default(this, createFlag, roundTextView, 0, 4, null);
                            iSessionUser = SessionManager.getDefault();
                            Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
                            userId = iSessionUser.getUserId();
                            if (userVo.checkShowFellow()) {
                            }
                            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                            Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                            setGone$default(this, createFlag, roundTextView, 0, 4, null);
                            createFlag = userVo.checkSelf(userId);
                            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
                            Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_message");
                            setGone$default(this, createFlag, roundTextView, 0, 4, null);
                        }
                    }
                    createFlag = false;
                    roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_attest_type_3);
                    Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_attest_type_3");
                    setGone$default(this, createFlag, roundTextView, 0, 4, null);
                    iSessionUser = SessionManager.getDefault();
                    Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
                    userId = iSessionUser.getUserId();
                    if (userVo.checkShowFellow()) {
                    }
                    roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                    Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                    setGone$default(this, createFlag, roundTextView, 0, 4, null);
                    createFlag = userVo.checkSelf(userId);
                    roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
                    Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_message");
                    setGone$default(this, createFlag, roundTextView, 0, 4, null);
                } else {
                    drawable = null;
                }
                ((TextView) _$_findCachedViewById(R.id.tv_user_name)).setCompoundDrawablesWithIntrinsicBounds(null, null, drawable, null);
                gender = pageResponse.getPostsAddr();
                String str2 = "tv_user_location";
                if ((gender != null ? gender.length() : 0) > 5) {
                    gender = pageResponse.getPostsAddr();
                    if (gender != null) {
                        if (gender != null) {
                            str = gender.substring(0, 5);
                            Intrinsics.checkNotNullExpressionValue(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                    }
                    textView = (TextView) _$_findCachedViewById(R.id.tv_user_location);
                    Intrinsics.checkNotNullExpressionValue(textView, str2);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append("...");
                    textView.setText(stringBuilder.toString());
                } else if (TextUtils.isEmpty(pageResponse.getPostsAddr())) {
                    textView = (TextView) _$_findCachedViewById(R.id.tv_user_location);
                    Intrinsics.checkNotNullExpressionValue(textView, str2);
                    textView.setText("地球村");
                } else {
                    textView = (TextView) _$_findCachedViewById(R.id.tv_user_location);
                    Intrinsics.checkNotNullExpressionValue(textView, str2);
                    textView.setText(pageResponse.getPostsAddr());
                }
            }
        }
    }

    private final int getImageType() {
        PageResponse pageResponse = this.model;
        Integer num = null;
        Integer valueOf = pageResponse != null ? Integer.valueOf(pageResponse.getPostsMsgType()) : null;
        int i = 3;
        if (valueOf != null) {
            if (valueOf.intValue() == 1) {
                pageResponse = this.model;
                if (pageResponse != null) {
                    List imageList = pageResponse.getImageList();
                    if (imageList != null) {
                        num = Integer.valueOf(imageList.size());
                    }
                }
                if (num != null) {
                    if (num.intValue() == 1) {
                        i = 0;
                        return (this.isEdit || i != 0) ? i : 1;
                    }
                }
                if (num != null) {
                    if (num.intValue() == 4) {
                        i = 2;
                        if (this.isEdit) {
                            return i;
                        }
                    }
                }
                i = 1;
                if (this.isEdit) {
                    return i;
                }
            }
        }
        if (valueOf != null) {
            if (valueOf.intValue() == 2) {
                if (this.isEdit) {
                    return i;
                }
            }
        }
        if (valueOf != null) {
            if (valueOf.intValue() == 3) {
                if (this.isEdit) {
                    return i;
                }
            }
        }
        if (valueOf != null) {
            if (valueOf.intValue() == 4) {
                if (this.isEdit) {
                    return i;
                }
            }
        }
        i = 1;
        if (this.isEdit) {
            return i;
        }
    }

    private final void initImageType(int i) {
        int i2;
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_community_title);
        String str = "tv_community_title";
        Intrinsics.checkNotNullExpressionValue(textView, str);
        PageResponse pageResponse = this.model;
        CharSequence charSequence = null;
        Object obj = 1;
        if (pageResponse == null || pageResponse.getPostsType() != 1) {
            pageResponse = this.model;
            CharSequence postsTitle = pageResponse != null ? pageResponse.getPostsTitle() : null;
            if (postsTitle != null) {
                if (postsTitle.length() != 0) {
                    obj = null;
                }
            }
            if (obj != null) {
                i2 = 8;
                textView.setVisibility(i2);
                if (i != 2) {
                    i = this.dp119;
                    Intrinsics.checkNotNull(i);
                    i = i.intValue();
                } else if (i == 3 && isDetailPage() == 0) {
                    i = this.dp119;
                    Intrinsics.checkNotNull(i);
                    i = i.intValue();
                } else {
                    i = 0;
                }
                ((RecyclerView) _$_findCachedViewById(R.id.rv_community_content)).setPadding(0, 0, i, 0);
            }
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_community_title);
        Intrinsics.checkNotNullExpressionValue(textView2, str);
        PageResponse pageResponse2 = this.model;
        if (pageResponse2 != null) {
            charSequence = pageResponse2.getPostsTitle();
        }
        textView2.setText(charSequence);
        i2 = 0;
        textView.setVisibility(i2);
        if (i != 2) {
            i = this.dp119;
            Intrinsics.checkNotNull(i);
            i = i.intValue();
        } else {
            if (i == 3) {
                i = this.dp119;
                Intrinsics.checkNotNull(i);
                i = i.intValue();
            }
            i = 0;
        }
        ((RecyclerView) _$_findCachedViewById(R.id.rv_community_content)).setPadding(0, 0, i, 0);
    }

    private final void bindImageData(int i, PageResponse pageResponse) {
        this.itemHelper = new CommunityContentItemHelper();
        GridLayoutDecoration gridLayoutDecoration = this.decoration;
        if (gridLayoutDecoration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("decoration");
        }
        gridLayoutDecoration.reset();
        Object arrayList = new ArrayList();
        String str = "itemHelper";
        if (i == 3) {
            i = this.itemHelper;
            if (i == 0) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
            }
            i.addItem(pageResponse, 3);
        } else if ((pageResponse.getImageList().isEmpty() ^ 1) != 0) {
            for (String str2 : pageResponse.getImageList()) {
                String uuid = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(uuid, "UUID.randomUUID().toString()");
                arrayList.add(new CommunityTypeItem(uuid, str2));
            }
            pageResponse = this.itemHelper;
            if (pageResponse == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
            }
            pageResponse.addList(arrayList, i);
            i = this.itemHelper;
            if (i == 0) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
            }
            arrayList.addAll(i.getTypeItemLinkedList());
        }
        i = this.contentAdapter;
        if (i == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        }
        pageResponse = this.itemHelper;
        if (pageResponse == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        i.setNewData(pageResponse.getTypeItemLinkedList());
    }

    private final void bindOperaData(List<Integer> list) {
        if (list.size() == 4) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_community_like);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_community_like");
            textView.setText(RankDataHelper.INSTANCE.formatCount((Integer) list.get(0)));
            textView = (TextView) _$_findCachedViewById(R.id.tv_community_comment);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_community_comment");
            textView.setText(RankDataHelper.INSTANCE.formatCount((Integer) list.get(1)));
            textView = (TextView) _$_findCachedViewById(R.id.tv_community_share);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_community_share");
            textView.setText(RankDataHelper.INSTANCE.formatCount((Integer) list.get(2)));
            list = ((Number) list.get(3)).intValue() / 100;
            list = list == null ? "打赏" : RankDataHelper.INSTANCE.formatCount(Integer.valueOf(list));
            textView = (TextView) _$_findCachedViewById(R.id.tv_community_money);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_community_money");
            textView.setText(list);
        }
        changeLike();
    }

    public final void addReward(int i) {
        PageResponse pageResponse = this.model;
        if (pageResponse != null) {
            List communityData = pageResponse.getCommunityData();
            if (communityData != null) {
                int intValue = (((Number) communityData.get(3)).intValue() + i) / 100;
                i = intValue == 0 ? "打赏" : RankDataHelper.INSTANCE.formatCount(Integer.valueOf(intValue));
                TextView textView = (TextView) _$_findCachedViewById(R.id.tv_community_money);
                Intrinsics.checkNotNullExpressionValue(textView, "tv_community_money");
                textView.setText(i);
            }
        }
    }

    public final void changeLike() {
        int i;
        List communityData;
        PageResponse pageResponse = this.model;
        Integer isLike = pageResponse != null ? pageResponse.isLike() : null;
        if (isLike != null) {
            if (isLike.intValue() == 1) {
                i = R.mipmap.dtl_tool_like_sel;
                ((ImageView) _$_findCachedViewById(R.id.iv_community_like)).setImageResource(i);
                pageResponse = this.model;
                if (pageResponse != null) {
                    communityData = pageResponse.getCommunityData();
                    if (communityData != null) {
                        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_community_like);
                        Intrinsics.checkNotNullExpressionValue(textView, "tv_community_like");
                        textView.setText(RankDataHelper.INSTANCE.formatCount((Integer) communityData.get(0)));
                    }
                }
            }
        }
        i = R.mipmap.dtl_tool_like_nor;
        ((ImageView) _$_findCachedViewById(R.id.iv_community_like)).setImageResource(i);
        pageResponse = this.model;
        if (pageResponse != null) {
            communityData = pageResponse.getCommunityData();
            if (communityData != null) {
                TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_community_like);
                Intrinsics.checkNotNullExpressionValue(textView2, "tv_community_like");
                textView2.setText(RankDataHelper.INSTANCE.formatCount((Integer) communityData.get(0)));
            }
        }
    }

    public final void changeFellow() {
        UserInfo userVo;
        boolean checkShowFellow;
        boolean checkSelf;
        boolean z;
        RoundTextView roundTextView;
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
        int userId = iSessionUser.getUserId();
        PageResponse pageResponse = this.model;
        if (pageResponse != null) {
            userVo = pageResponse.getUserVo();
            if (userVo != null) {
                checkShowFellow = userVo.checkShowFellow();
                if (checkShowFellow) {
                    pageResponse = this.model;
                    if (pageResponse != null) {
                        userVo = pageResponse.getUserVo();
                        if (userVo != null) {
                            checkSelf = userVo.checkSelf(userId);
                            if (checkSelf) {
                                z = true;
                                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                                setGone$default(this, z, roundTextView, 0, 4, null);
                            }
                        }
                    }
                    checkSelf = false;
                    if (checkSelf) {
                        z = true;
                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                        setGone$default(this, z, roundTextView, 0, 4, null);
                    }
                }
                z = false;
                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                setGone$default(this, z, roundTextView, 0, 4, null);
            }
        }
        checkShowFellow = false;
        if (checkShowFellow) {
            pageResponse = this.model;
            if (pageResponse != null) {
                userVo = pageResponse.getUserVo();
                if (userVo != null) {
                    checkSelf = userVo.checkSelf(userId);
                    if (checkSelf) {
                        z = true;
                        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                        setGone$default(this, z, roundTextView, 0, 4, null);
                    }
                }
            }
            checkSelf = false;
            if (checkSelf) {
                z = true;
                roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
                Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
                setGone$default(this, z, roundTextView, 0, 4, null);
            }
        }
        z = false;
        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_user_fellow");
        setGone$default(this, z, roundTextView, 0, 4, null);
    }

    private final void initContentText(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        String stringBuilder;
        EllipsizeTextView ellipsizeTextView;
        String str2 = str;
        boolean z5 = z2;
        Object obj = (z5 && !this.isApplyMovie && z4) ? 1 : null;
        if (obj != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str2);
            stringBuilder2.append(" <完整影片>");
            stringBuilder = stringBuilder2.toString();
        } else {
            stringBuilder = str2;
        }
        CharSequence spannableString = new SpannableString(stringBuilder);
        if (z) {
            int i;
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("置顶  ");
            stringBuilder3.append(stringBuilder);
            spannableString = new SpannableString(stringBuilder3.toString());
            if (z3) {
                i = R$drawable.img_community_top_1;
            } else {
                i = R$drawable.img_community_top;
            }
            Drawable drawable = ContextCompat.getDrawable(getContext(), i);
            Intrinsics.checkNotNull(drawable);
            Intrinsics.checkNotNullExpressionValue(drawable, "ContextCompat.getDrawable(context, res)!!");
            drawable.setBounds(0, 0, (int) DeviceUtils.dpToPixel(getContext(), 30.0f), (int) DeviceUtils.dpToPixel(getContext(), z3 ? 17.0f : 20.0f));
            spannableString.setSpan(new ImageSpan(drawable), 0, 2, 17);
        }
        CharSequence charSequence = spannableString;
        String str3 = "tv_community_text";
        if (obj != null) {
            CommunityItemView$initContentText$1 communityItemView$initContentText$1 = new CommunityItemView$initContentText$1(this);
            int indexOf$default = StringsKt.indexOf$default(stringBuilder, "<完整影片>", 0, false, 6, null);
            if (z) {
                indexOf$default += 4;
            }
            charSequence.setSpan(communityItemView$initContentText$1, 0, indexOf$default, 34);
            CommunityItemView$initContentText$2 communityItemView$initContentText$2 = new CommunityItemView$initContentText$2(this);
            int indexOf$default2 = StringsKt.indexOf$default(stringBuilder, "<完整影片>", 0, false, 6, null);
            if (z) {
                indexOf$default2 += 4;
            }
            indexOf$default = stringBuilder.length();
            if (z) {
                indexOf$default += 4;
            }
            charSequence.setSpan(communityItemView$initContentText$2, indexOf$default2, indexOf$default, 34);
            ((EllipsizeTextView) _$_findCachedViewById(R.id.tv_community_text)).setOnClickListener(CommunityItemView$initContentText$3.INSTANCE);
            ellipsizeTextView = (EllipsizeTextView) _$_findCachedViewById(R.id.tv_community_text);
            Intrinsics.checkNotNullExpressionValue(ellipsizeTextView, str3);
            ellipsizeTextView.setText(charSequence);
            ellipsizeTextView = (EllipsizeTextView) _$_findCachedViewById(R.id.tv_community_text);
            Intrinsics.checkNotNullExpressionValue(ellipsizeTextView, str3);
            ellipsizeTextView.setMovementMethod(LinkMovementMethod.getInstance());
        } else {
            if (z) {
                ellipsizeTextView = (EllipsizeTextView) _$_findCachedViewById(R.id.tv_community_text);
                Intrinsics.checkNotNullExpressionValue(ellipsizeTextView, str3);
                ellipsizeTextView.setText(charSequence);
            } else {
                EllipsizeTextView ellipsizeTextView2 = (EllipsizeTextView) _$_findCachedViewById(R.id.tv_community_text);
                Intrinsics.checkNotNullExpressionValue(ellipsizeTextView2, str3);
                ellipsizeTextView2.setText(str2);
            }
            ((EllipsizeTextView) _$_findCachedViewById(R.id.tv_community_text)).setOnClickListener(new CommunityItemView$initContentText$4(this));
        }
        if (!z3) {
            ellipsizeTextView = (EllipsizeTextView) _$_findCachedViewById(R.id.tv_community_text);
            Intrinsics.checkNotNullExpressionValue(ellipsizeTextView, str3);
            showCheckAll(ellipsizeTextView, z5);
        }
    }

    private final void showCheckAll(EllipsizeTextView ellipsizeTextView, boolean z) {
        ellipsizeTextView.post(new CommunityItemView$showCheckAll$1(this, ellipsizeTextView, z));
    }

    public final void setBookMenu(@NotNull PostsMenuRep postsMenuRep, @NotNull BookMenuClickListener bookMenuClickListener) {
        Intrinsics.checkNotNullParameter(postsMenuRep, "postsMenuRep");
        Intrinsics.checkNotNullParameter(bookMenuClickListener, "bookClickListener");
        Object obj = 1;
        int i = 0;
        Object obj2 = postsMenuRep.getCurrentSort() != 0 ? 1 : null;
        if (postsMenuRep.getCurrentSort() >= postsMenuRep.getMaxSort()) {
            obj = null;
        }
        RoundTextView roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_story_next);
        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtv_story_next");
        roundTextView.setVisibility(obj != null ? 0 : 8);
        RoundTextView roundTextView2 = (RoundTextView) _$_findCachedViewById(R.id.rtv_story_menu);
        Intrinsics.checkNotNullExpressionValue(roundTextView2, "rtv_story_menu");
        if (obj2 == null) {
            i = 8;
        }
        roundTextView2.setVisibility(i);
        ((RoundTextView) _$_findCachedViewById(R.id.rtv_story_next)).setOnClickListener(new CommunityItemView$setBookMenu$1(bookMenuClickListener, postsMenuRep));
        ((RoundTextView) _$_findCachedViewById(R.id.rtv_story_menu)).setOnClickListener(new CommunityItemView$setBookMenu$2(bookMenuClickListener, postsMenuRep));
    }

    public final void detailOperation() {
        this.isDetail = true;
        EllipsizeTextView ellipsizeTextView = (EllipsizeTextView) _$_findCachedViewById(R.id.tv_community_text);
        Intrinsics.checkNotNullExpressionValue(ellipsizeTextView, "tv_community_text");
        ellipsizeTextView.setMaxLines(Integer.MAX_VALUE);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_community_text_all);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_community_text_all");
        textView.setVisibility(8);
    }

    public final void setVideoViewInitCallback(@NotNull MovieAdapterProvider$VideoInitCallBack movieAdapterProvider$VideoInitCallBack) {
        Intrinsics.checkNotNullParameter(movieAdapterProvider$VideoInitCallBack, "videoInitCallBack");
        CommunityContentAdapter communityContentAdapter = this.contentAdapter;
        if (communityContentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        }
        communityContentAdapter.setVideoCallBack(movieAdapterProvider$VideoInitCallBack);
    }

    private final void initListener() {
        ((LinearLayout) _$_findCachedViewById(R.id.ll_community_item)).setOnClickListener(new CommunityItemView$initListener$1(this));
        AvatarView avatarView = (AvatarView) _$_findCachedViewById(R.id.iv_avatar);
        if (avatarView != null) {
            avatarView.setOnClickListener(new CommunityItemView$initListener$2(this));
        }
        RoundTextView roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_fellow);
        if (roundTextView != null) {
            roundTextView.setOnClickListener(new CommunityItemView$initListener$3(this));
        }
        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtv_user_message);
        if (roundTextView != null) {
            roundTextView.setOnClickListener(new CommunityItemView$initListener$4(this));
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_community_like);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new CommunityItemView$initListener$5(this));
        }
        if (this.isDetail) {
            ((LinearLayout) _$_findCachedViewById(R.id.ll_community_comment)).setOnClickListener(new CommunityItemView$initListener$6(this));
        }
        ((LinearLayout) _$_findCachedViewById(R.id.ll_community_share)).setOnClickListener(new CommunityItemView$initListener$7(this));
        ((LinearLayout) _$_findCachedViewById(R.id.ll_community_item_money)).setOnClickListener(new CommunityItemView$initListener$8(this));
        ((RoundTextView) _$_findCachedViewById(R.id.tv_all_movie)).setOnClickListener(new CommunityItemView$initListener$9(this));
    }

    public final void setItemClickListener(@NotNull CommunityItemClickListener communityItemClickListener) {
        Intrinsics.checkNotNullParameter(communityItemClickListener, "itemClickListener");
        this.clickListener = communityItemClickListener;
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
        String str = "contentAdapter";
        if (communityContentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        communityContentAdapter.setMovieClick(z);
        communityContentAdapter = this.contentAdapter;
        if (communityContentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        communityContentAdapter.setImageClick(z);
        z = this.contentAdapter;
        if (!z) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        z.setEdit(this.isEdit);
    }

    public final void showAllMovie() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_community_text_all);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_community_text_all");
        textView.setVisibility(8);
        RoundTextView roundTextView = (RoundTextView) _$_findCachedViewById(R.id.tv_all_movie);
        Intrinsics.checkNotNullExpressionValue(roundTextView, "tv_all_movie");
        roundTextView.setVisibility(0);
    }

    public final void setVisible(int i, @NotNull View... viewArr) {
        Intrinsics.checkNotNullParameter(viewArr, "views");
        for (View view : viewArr) {
            if (view != null) {
                view.setVisibility(i);
            }
        }
    }
}
