package com.seven.movie.community.mvp.ui.adapter;

import android.os.Bundle;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.widget.avatar.AvatarView;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.commonservice.content.bean.CommentQueryPagep;
import com.seven.movie.commonservice.content.bean.VideoListp;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.community.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 %2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001%B\u0017\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u0005¢\u0006\u0002\u0010\tJ\u001c\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0014J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\"\u0010\u0018\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0002J(\u0010\u001e\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020\u00072\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cJ\"\u0010 \u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0002J\u000e\u0010!\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\"\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0005J\u0012\u0010#\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u0017H\u0002R\u000e\u0010\n\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/content/bean/CommentQueryPagep;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "showSelectBMovie", "", "upId", "", "(ZI)V", "()V", "bestId", "isEnd", "convert", "", "holder", "data", "convertLikeNum", "", "likeNum", "likeFlag", "convertUpUser", "Lcom/seven/movie/commonservice/svideo/bean/ShortAuthorRep;", "comment", "Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;", "initLongRecyclerView", "rvList", "Landroidx/recyclerview/widget/RecyclerView;", "datas", "", "Lcom/seven/movie/commonservice/content/bean/VideoListp;", "initRecyclerView", "status", "initShortRecyclerView", "setBestId", "setEnd", "toUpInfoPage", "upInfop", "Companion", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieAdapter extends HLWBaseAdapter<CommentQueryPagep, HLWBaseViewHolder> {
    public static final CommunityApplyMovieAdapter$Companion Companion = new CommunityApplyMovieAdapter$Companion(null);
    public static final int LONG_MOVIE = 1;
    public static final int SHORT_MOVIE = 2;
    private int bestId;
    private boolean isEnd;
    private boolean showSelectBMovie;
    private int upId;

    public CommunityApplyMovieAdapter() {
        super(R.layout.item_apply_movie);
        this.isEnd = true;
    }

    public CommunityApplyMovieAdapter(boolean z, int i) {
        this();
        this.showSelectBMovie = z;
        this.upId = i;
    }

    protected void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable CommentQueryPagep commentQueryPagep) {
        ISessionUser iSessionUser = SessionManager.getDefault();
        String str = "MMKVSessionManager.getDefault()";
        Intrinsics.checkNotNullExpressionValue(iSessionUser, str);
        int userId = iSessionUser.getUserId();
        BaseViewHolder baseViewHolder = null;
        AvatarView avatarView = hLWBaseViewHolder != null ? (AvatarView) hLWBaseViewHolder.getView(R.id.iv_item_avatar) : null;
        if (commentQueryPagep != null) {
            UserInfo userVo = commentQueryPagep.getUserVo();
            if (userVo != null) {
                if (avatarView != null) {
                    String avatarUrl;
                    if (userVo != null) {
                        avatarUrl = userVo.getAvatarUrl();
                        if (avatarUrl != null) {
                            avatarView.setAvatarUrl(avatarUrl);
                        }
                    }
                    avatarUrl = "";
                    avatarView.setAvatarUrl(avatarUrl);
                }
                if (avatarView != null) {
                    avatarView.setUserType((userVo != null ? Integer.valueOf(userVo.checkVip()) : null).intValue());
                }
            }
        }
        RecyclerView recyclerView = hLWBaseViewHolder != null ? (RecyclerView) hLWBaseViewHolder.getView(R.id.rv_list) : null;
        boolean likeFlag = commentQueryPagep != null ? commentQueryPagep.getLikeFlag() : false;
        CharSequence convertLikeNum = convertLikeNum(commentQueryPagep != null ? commentQueryPagep.getLikeNum() : 0, likeFlag);
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(R.id.tv_item_is_like, convertLikeNum);
        }
        TextView textView;
        if (likeFlag) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setImageUrl(R.id.iv_item_is_like, R.mipmap.iv_comment_like_red);
            }
            textView = hLWBaseViewHolder != null ? (TextView) hLWBaseViewHolder.getView(R.id.tv_item_is_like) : null;
            Intrinsics.checkNotNull(textView);
            TextViewCompat.setTextAppearance(textView, R.style.text_red_10_regular);
        } else {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setImageUrl(R.id.iv_item_is_like, R.mipmap.iv_comment_like_gray);
            }
            textView = hLWBaseViewHolder != null ? (TextView) hLWBaseViewHolder.getView(R.id.tv_item_is_like) : null;
            Intrinsics.checkNotNull(textView);
            TextViewCompat.setTextAppearance(textView, R.style.text_cc_10_regular);
        }
        hLWBaseViewHolder.setOnClickListener(R.id.iv_item_avatar, new CommunityApplyMovieAdapter$convert$2(this, commentQueryPagep));
        if (commentQueryPagep != null) {
            UserInfo userVo2 = commentQueryPagep.getUserVo();
            if (userVo2 != null) {
                CharSequence nickName = userVo2.getNickName();
                if (nickName != null) {
                    hLWBaseViewHolder.setText(R.id.tv_name, nickName);
                }
            }
        }
        if (commentQueryPagep != null) {
            hLWBaseViewHolder.setText(R.id.tv_time, NumberUtils.getFriendlyTimeSpanByNow(commentQueryPagep.getGmtCreate()));
        }
        ISessionUser iSessionUser2 = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser2, str);
        int userId2 = iSessionUser2.getUserId();
        int i;
        boolean z;
        if (this.bestId != 0) {
            if (hLWBaseViewHolder != null) {
                i = R.id.iv_best_q;
                boolean z2 = commentQueryPagep != null && commentQueryPagep.getId() == this.bestId;
                hLWBaseViewHolder.setGone(i, z2);
            }
            if (commentQueryPagep == null || commentQueryPagep.getId() != this.bestId) {
                if (hLWBaseViewHolder != null) {
                    i = R.id.ll_item_del;
                    z = (commentQueryPagep == null || userId2 != commentQueryPagep.getUpId() || this.isEnd) ? false : true;
                    hLWBaseViewHolder.setGone(i, z);
                }
            } else if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(R.id.ll_item_del, false);
            }
        } else {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(R.id.iv_best_q, false);
            }
            if (hLWBaseViewHolder != null) {
                i = R.id.ll_item_del;
                z = (commentQueryPagep == null || userId2 != commentQueryPagep.getUpId() || this.isEnd) ? false : true;
                hLWBaseViewHolder.setGone(i, z);
            }
        }
        if (this.bestId == 0 && this.showSelectBMovie && userId == this.upId) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(R.id.tv_best, true);
            }
        } else if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(R.id.tv_best, false);
        }
        if (hLWBaseViewHolder != null) {
            baseViewHolder = hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_item_is_like});
        }
        baseViewHolder.addOnClickListener(new int[]{R.id.ll_item_del}).addOnClickListener(new int[]{R.id.tv_best});
        if (commentQueryPagep != null) {
            hLWBaseViewHolder = commentQueryPagep.getAppendix();
            if (hLWBaseViewHolder != null) {
                if (hLWBaseViewHolder != null) {
                    commentQueryPagep = hLWBaseViewHolder.getLongList();
                    if (commentQueryPagep != null && (commentQueryPagep.isEmpty() ^ 1) == 1) {
                        initRecyclerView(recyclerView, 1, hLWBaseViewHolder.getLongList());
                        return;
                    }
                }
                if (hLWBaseViewHolder != null) {
                    commentQueryPagep = hLWBaseViewHolder.getShortList();
                    if (commentQueryPagep != null && (commentQueryPagep.isEmpty() ^ 1) == 1) {
                        initRecyclerView(recyclerView, 2, hLWBaseViewHolder.getShortList());
                    }
                }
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

    private final void initShortRecyclerView(RecyclerView recyclerView, List<VideoListp> list) {
        LayoutManager communityApplyMovieAdapter$initShortRecyclerView$linearLayoutManager$1 = new CommunityApplyMovieAdapter$initShortRecyclerView$linearLayoutManager$1(this, this.mContext, 0, false);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(communityApplyMovieAdapter$initShortRecyclerView$linearLayoutManager$1);
        }
        ObjectRef objectRef = new ObjectRef();
        objectRef.element = new CommunityApplySMovieAdapter();
        if (recyclerView != null) {
            recyclerView.setAdapter((CommunityApplySMovieAdapter) objectRef.element);
        }
        CommunityApplySMovieAdapter communityApplySMovieAdapter = (CommunityApplySMovieAdapter) objectRef.element;
        if (communityApplySMovieAdapter != null) {
            communityApplySMovieAdapter.setNewData(list);
        }
        communityApplySMovieAdapter = (CommunityApplySMovieAdapter) objectRef.element;
        if (communityApplySMovieAdapter != null) {
            communityApplySMovieAdapter.setOnItemClickListener(new CommunityApplyMovieAdapter$initShortRecyclerView$1(objectRef));
        }
    }

    private final void initLongRecyclerView(RecyclerView recyclerView, List<VideoListp> list) {
        LayoutManager communityApplyMovieAdapter$initLongRecyclerView$linearLayoutManager$1 = new CommunityApplyMovieAdapter$initLongRecyclerView$linearLayoutManager$1(this, this.mContext, 0, false);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(communityApplyMovieAdapter$initLongRecyclerView$linearLayoutManager$1);
        }
        ObjectRef objectRef = new ObjectRef();
        objectRef.element = new CommunityApplylMovieAdapter();
        if (recyclerView != null) {
            recyclerView.setAdapter((CommunityApplylMovieAdapter) objectRef.element);
        }
        CommunityApplylMovieAdapter communityApplylMovieAdapter = (CommunityApplylMovieAdapter) objectRef.element;
        if (communityApplylMovieAdapter != null) {
            communityApplylMovieAdapter.setNewData(list);
        }
        communityApplylMovieAdapter = (CommunityApplylMovieAdapter) objectRef.element;
        if (communityApplylMovieAdapter != null) {
            communityApplylMovieAdapter.setOnItemClickListener(new CommunityApplyMovieAdapter$initLongRecyclerView$1(objectRef));
        }
    }

    private final String convertLikeNum(int i, boolean z) {
        if (i == 0 && z) {
            return "1";
        }
        return i == 0 ? "点赞" : String.valueOf(i);
    }

    private final void toUpInfoPage(UserInfo userInfo) {
        if (userInfo != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable(ApiConstant.DATA, convertUpUser(userInfo));
            userInfo = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(userInfo, "AppManager.getAppManager()");
            Utils.navigation(userInfo.getTopActivity(), LVideo.LVIDEO_UPINFO_ACTIVITY, bundle);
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
