package com.seven.movie.community.mvp.p073ui.adapter;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HBOnItemClickListener;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.widget.avatar.AvatarView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.commonservice.content.bean.AppendVideoInfop;
import com.seven.movie.commonservice.content.bean.CommentQueryPagep;
import com.seven.movie.commonservice.content.bean.VideoListp;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.community.C4334R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 %2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001%B\u0017\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u0005¢\u0006\u0002\u0010\tJ\u001c\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0014J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\"\u0010\u0018\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0002J(\u0010\u001e\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020\u00072\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cJ\"\u0010 \u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0002J\u000e\u0010!\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\"\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0005J\u0012\u0010#\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u0017H\u0002R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/content/bean/CommentQueryPagep;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "showSelectBMovie", "", "upId", "", "(ZI)V", "()V", "bestId", "isEnd", "convert", "", "holder", "data", "convertLikeNum", "", "likeNum", "likeFlag", "convertUpUser", "Lcom/seven/movie/commonservice/svideo/bean/ShortAuthorRep;", "comment", "Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;", "initLongRecyclerView", "rvList", "Landroidx/recyclerview/widget/RecyclerView;", "datas", "", "Lcom/seven/movie/commonservice/content/bean/VideoListp;", "initRecyclerView", "status", "initShortRecyclerView", "setBestId", "setEnd", "toUpInfoPage", "upInfop", "Companion", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieAdapter */
/* loaded from: classes11.dex */
public final class CommunityApplyMovieAdapter extends HLWBaseAdapter<CommentQueryPagep, HLWBaseViewHolder> {
    public static final Companion Companion = new Companion(null);
    public static final int LONG_MOVIE = 1;
    public static final int SHORT_MOVIE = 2;
    private int bestId;
    private boolean isEnd;
    private boolean showSelectBMovie;
    private int upId;

    public CommunityApplyMovieAdapter() {
        super(C4334R.C4341layout.item_apply_movie);
        this.isEnd = true;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieAdapter$Companion;", "", "()V", "LONG_MOVIE", "", "SHORT_MOVIE", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieAdapter$Companion */
    /* loaded from: classes11.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public CommunityApplyMovieAdapter(boolean z, int i) {
        this();
        this.showSelectBMovie = z;
        this.upId = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable final CommentQueryPagep commentQueryPagep) {
        AppendVideoInfop appendix;
        List<VideoListp> shortList;
        List<VideoListp> longList;
        UserInfo userVo;
        String nickName;
        UserInfo userVo2;
        String str;
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        int userId = sessionManager.getUserId();
        BaseViewHolder baseViewHolder = null;
        AvatarView avatarView = hLWBaseViewHolder != null ? (AvatarView) hLWBaseViewHolder.getView(C4334R.C4339id.iv_item_avatar) : null;
        if (!(commentQueryPagep == null || (userVo2 = commentQueryPagep.getUserVo()) == null)) {
            if (avatarView != null) {
                if (userVo2 == null || (str = userVo2.getAvatarUrl()) == null) {
                    str = "";
                }
                avatarView.setAvatarUrl(str);
            }
            if (avatarView != null) {
                avatarView.setUserType((userVo2 != null ? Integer.valueOf(userVo2.checkVip()) : null).intValue());
            }
        }
        RecyclerView recyclerView = hLWBaseViewHolder != null ? (RecyclerView) hLWBaseViewHolder.getView(C4334R.C4339id.rv_list) : null;
        boolean likeFlag = commentQueryPagep != null ? commentQueryPagep.getLikeFlag() : false;
        String convertLikeNum = convertLikeNum(commentQueryPagep != null ? commentQueryPagep.getLikeNum() : 0, likeFlag);
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C4334R.C4339id.tv_item_is_like, convertLikeNum);
        }
        if (likeFlag) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setImageUrl(C4334R.C4339id.iv_item_is_like, C4334R.mipmap.iv_comment_like_red);
            }
            TextView textView = hLWBaseViewHolder != null ? (TextView) hLWBaseViewHolder.getView(C4334R.C4339id.tv_item_is_like) : null;
            Intrinsics.checkNotNull(textView);
            TextViewCompat.setTextAppearance(textView, C4334R.C4342style.text_red_10_regular);
        } else {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setImageUrl(C4334R.C4339id.iv_item_is_like, C4334R.mipmap.iv_comment_like_gray);
            }
            TextView textView2 = hLWBaseViewHolder != null ? (TextView) hLWBaseViewHolder.getView(C4334R.C4339id.tv_item_is_like) : null;
            Intrinsics.checkNotNull(textView2);
            TextViewCompat.setTextAppearance(textView2, C4334R.C4342style.text_cc_10_regular);
        }
        hLWBaseViewHolder.setOnClickListener(C4334R.C4339id.iv_item_avatar, new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieAdapter$convert$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommunityApplyMovieAdapter communityApplyMovieAdapter = CommunityApplyMovieAdapter.this;
                CommentQueryPagep commentQueryPagep2 = commentQueryPagep;
                communityApplyMovieAdapter.toUpInfoPage(commentQueryPagep2 != null ? commentQueryPagep2.getUserVo() : null);
            }
        });
        if (!(commentQueryPagep == null || (userVo = commentQueryPagep.getUserVo()) == null || (nickName = userVo.getNickName()) == null)) {
            hLWBaseViewHolder.setText(C4334R.C4339id.tv_name, nickName);
        }
        if (commentQueryPagep != null) {
            hLWBaseViewHolder.setText(C4334R.C4339id.tv_time, NumberUtils.getFriendlyTimeSpanByNow(commentQueryPagep.getGmtCreate()));
        }
        SessionManager sessionManager2 = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
        int userId2 = sessionManager2.getUserId();
        if (this.bestId != 0) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(C4334R.C4339id.iv_best_q, commentQueryPagep != null && commentQueryPagep.getId() == this.bestId);
            }
            if (commentQueryPagep == null || commentQueryPagep.getId() != this.bestId) {
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setGone(C4334R.C4339id.ll_item_del, commentQueryPagep != null && userId2 == commentQueryPagep.getUpId() && !this.isEnd);
                }
            } else if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(C4334R.C4339id.ll_item_del, false);
            }
        } else {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(C4334R.C4339id.iv_best_q, false);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(C4334R.C4339id.ll_item_del, commentQueryPagep != null && userId2 == commentQueryPagep.getUpId() && !this.isEnd);
            }
        }
        if (this.bestId == 0 && this.showSelectBMovie && userId == this.upId) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(C4334R.C4339id.tv_best, true);
            }
        } else if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(C4334R.C4339id.tv_best, false);
        }
        if (hLWBaseViewHolder != null) {
            baseViewHolder = hLWBaseViewHolder.addOnClickListener(C4334R.C4339id.ll_item_is_like);
        }
        baseViewHolder.addOnClickListener(C4334R.C4339id.ll_item_del).addOnClickListener(C4334R.C4339id.tv_best);
        if (commentQueryPagep != null && (appendix = commentQueryPagep.getAppendix()) != null) {
            if (appendix != null && (longList = appendix.getLongList()) != null && (!longList.isEmpty())) {
                initRecyclerView(recyclerView, 1, appendix.getLongList());
            } else if (appendix != null && (shortList = appendix.getShortList()) != null && (!shortList.isEmpty())) {
                initRecyclerView(recyclerView, 2, appendix.getShortList());
            }
        }
    }

    public final void initRecyclerView(@Nullable RecyclerView recyclerView, int i, @Nullable List<VideoListp> list) {
        if (i == 1) {
            initLongRecyclerView(recyclerView, list);
        } else if (i == 2) {
            initShortRecyclerView(recyclerView, list);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.seven.movie.community.mvp.ui.adapter.CommunityApplySMovieAdapter] */
    private final void initShortRecyclerView(RecyclerView recyclerView, List<VideoListp> list) {
        final Context context = this.mContext;
        LinearLayoutManager communityApplyMovieAdapter$initShortRecyclerView$linearLayoutManager$1 = new LinearLayoutManager(context, 0, false) { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieAdapter$initShortRecyclerView$linearLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        if (recyclerView != null) {
            recyclerView.setLayoutManager(communityApplyMovieAdapter$initShortRecyclerView$linearLayoutManager$1);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new CommunityApplySMovieAdapter();
        if (recyclerView != null) {
            recyclerView.setAdapter((CommunityApplySMovieAdapter) objectRef.element);
        }
        CommunityApplySMovieAdapter communityApplySMovieAdapter = (CommunityApplySMovieAdapter) objectRef.element;
        if (communityApplySMovieAdapter != null) {
            communityApplySMovieAdapter.setNewData(list);
        }
        CommunityApplySMovieAdapter communityApplySMovieAdapter2 = (CommunityApplySMovieAdapter) objectRef.element;
        if (communityApplySMovieAdapter2 != null) {
            communityApplySMovieAdapter2.setOnItemClickListener(new HBOnItemClickListener() { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieAdapter$initShortRecyclerView$1
                @Override // com.seven.movie.commonres.recyclerview.HBOnItemClickListener
                public void onMultiItemClick(@Nullable BaseQuickAdapter<?, ?> baseQuickAdapter, @Nullable View view, int i) {
                    List<VideoListp> data;
                    VideoListp videoListp;
                    Bundle bundle = new Bundle();
                    CommunityApplySMovieAdapter communityApplySMovieAdapter3 = (CommunityApplySMovieAdapter) Ref.ObjectRef.this.element;
                    bundle.putInt(ApiConstant.VIDEO_ID, (communityApplySMovieAdapter3 == null || (data = communityApplySMovieAdapter3.getData()) == null || (videoListp = data.get(i)) == null) ? 0 : videoListp.getVodId());
                    AppManager appManager = AppManager.getAppManager();
                    Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                    Utils.navigation(appManager.getTopActivity(), RouterHub.LVideo.LVIDEO_SINGLE_VIDEO_ACTIVITY, bundle);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.seven.movie.community.mvp.ui.adapter.CommunityApplylMovieAdapter, T] */
    private final void initLongRecyclerView(RecyclerView recyclerView, List<VideoListp> list) {
        final Context context = this.mContext;
        LinearLayoutManager communityApplyMovieAdapter$initLongRecyclerView$linearLayoutManager$1 = new LinearLayoutManager(context, 0, false) { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieAdapter$initLongRecyclerView$linearLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        if (recyclerView != null) {
            recyclerView.setLayoutManager(communityApplyMovieAdapter$initLongRecyclerView$linearLayoutManager$1);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new CommunityApplylMovieAdapter();
        if (recyclerView != null) {
            recyclerView.setAdapter((CommunityApplylMovieAdapter) objectRef.element);
        }
        CommunityApplylMovieAdapter communityApplylMovieAdapter = (CommunityApplylMovieAdapter) objectRef.element;
        if (communityApplylMovieAdapter != null) {
            communityApplylMovieAdapter.setNewData(list);
        }
        CommunityApplylMovieAdapter communityApplylMovieAdapter2 = (CommunityApplylMovieAdapter) objectRef.element;
        if (communityApplylMovieAdapter2 != null) {
            communityApplylMovieAdapter2.setOnItemClickListener(new HBOnItemClickListener() { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieAdapter$initLongRecyclerView$1
                @Override // com.seven.movie.commonres.recyclerview.HBOnItemClickListener
                public void onMultiItemClick(@Nullable BaseQuickAdapter<?, ?> baseQuickAdapter, @Nullable View view, int i) {
                    List<VideoListp> data;
                    VideoListp videoListp;
                    CommunityApplylMovieAdapter communityApplylMovieAdapter3 = (CommunityApplylMovieAdapter) Ref.ObjectRef.this.element;
                    StartActivityUtils.playerActivity((communityApplylMovieAdapter3 == null || (data = communityApplylMovieAdapter3.getData()) == null || (videoListp = data.get(i)) == null) ? 0 : videoListp.getVodId(), false, 0, 0);
                }
            });
        }
    }

    private final String convertLikeNum(int i, boolean z) {
        return (i != 0 || !z) ? i == 0 ? "点赞" : String.valueOf(i) : "1";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toUpInfoPage(UserInfo userInfo) {
        if (userInfo != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable(ApiConstant.DATA, convertUpUser(userInfo));
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            Utils.navigation(appManager.getTopActivity(), RouterHub.LVideo.LVIDEO_UPINFO_ACTIVITY, bundle);
        }
    }

    private final ShortAuthorRep convertUpUser(UserInfo userInfo) {
        String avatarUrl = userInfo.getAvatarUrl();
        Integer upUid = userInfo.getUpUid();
        return new ShortAuthorRep(avatarUrl, upUid != null ? upUid.intValue() : 0, userInfo.getNickName());
    }

    public final void setBestId(int i) {
        this.bestId = i;
    }

    public final void setEnd(boolean z) {
        this.isEnd = z;
    }
}
