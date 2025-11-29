package com.seven.movie.comment.view.adapter;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.jess.arms.integration.AppManager;
import com.seven.movie.comment.C3932R;
import com.seven.movie.comment.view.entity.CommentChildItem;
import com.seven.movie.comment.view.entity.CommentExtends;
import com.seven.movie.comment.view.entity.CommentItem;
import com.seven.movie.commonres.loading.BallLoadingView;
import com.seven.movie.commonres.recyclerview.HLWBaseMultiItemAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.widget.avatar.AvatarView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.comment.bean.PQueryComment;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00192\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0019B\u0017\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0002J\u001c\u0010\u000b\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0002J\u001c\u0010\f\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0002J\u001c\u0010\r\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0014J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002¨\u0006\u001a"}, m104d2 = {"Lcom/seven/movie/comment/view/adapter/ExpandableCommentAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseMultiItemAdapter;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "data", "", "(Ljava/util/List;)V", "bindCommentChildView", "", "holder", "multiItem", "bindCommentExtendsView", "bindCommentView", "convert", "convertLikeNum", "", "likeNum", "", "likeFlag", "", "convertUpUser", "Lcom/seven/movie/commonservice/svideo/bean/ShortAuthorRep;", "comment", "Lcom/seven/movie/commonservice/comment/bean/PQueryComment;", "toUpInfoPage", "Companion", "module_comment_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class ExpandableCommentAdapter extends HLWBaseMultiItemAdapter<MultiItemEntity, HLWBaseViewHolder> {
    public static final Companion Companion = new Companion(null);
    public static final int TYPE_CHILD_CONTENT = 2;
    public static final int TYPE_MAIN_CONTENT = 0;
    public static final int TYPE_MAIN_CONTENT_EXTENDS = 1;

    public ExpandableCommentAdapter(@Nullable List<? extends MultiItemEntity> list) {
        super(list);
        addItemType(0, C3932R.C3939layout.item_video_comment);
        addItemType(1, C3932R.C3939layout.item_video_comment_extends);
        addItemType(2, C3932R.C3939layout.item_video_child_comment);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/comment/view/adapter/ExpandableCommentAdapter$Companion;", "", "()V", "TYPE_CHILD_CONTENT", "", "TYPE_MAIN_CONTENT", "TYPE_MAIN_CONTENT_EXTENDS", "module_comment_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable MultiItemEntity multiItemEntity) {
        Integer valueOf = multiItemEntity != null ? Integer.valueOf(multiItemEntity.getItemType()) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            bindCommentView(hLWBaseViewHolder, multiItemEntity);
        } else if (valueOf != null && valueOf.intValue() == 1) {
            bindCommentExtendsView(hLWBaseViewHolder, multiItemEntity);
        } else if (valueOf != null && valueOf.intValue() == 2) {
            bindCommentChildView(hLWBaseViewHolder, multiItemEntity);
        }
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [T, com.seven.movie.commonservice.comment.bean.PQueryComment] */
    private final void bindCommentView(HLWBaseViewHolder hLWBaseViewHolder, MultiItemEntity multiItemEntity) {
        String str;
        int i = 0;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(C3932R.C3937id.ll_item_comment_content);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(C3932R.C3937id.ll_item_comment_report);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(C3932R.C3937id.ll_item_comment_is_like);
        }
        if (multiItemEntity != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = ((CommentItem) multiItemEntity).getComment();
            TextView textView = null;
            AvatarView avatarView = hLWBaseViewHolder != null ? (AvatarView) hLWBaseViewHolder.getView(C3932R.C3937id.iv_item_comment_avatar) : null;
            if (avatarView != null) {
                PQueryComment pQueryComment = (PQueryComment) objectRef.element;
                if (pQueryComment == null || (str = pQueryComment.getAvatarUrl()) == null) {
                    str = "";
                }
                avatarView.setAvatarUrl(str);
            }
            if (avatarView != null) {
                PQueryComment pQueryComment2 = (PQueryComment) objectRef.element;
                if (pQueryComment2 != null) {
                    i = pQueryComment2.getUserType();
                }
                avatarView.setUserType(i);
            }
            if (hLWBaseViewHolder != null) {
                int i2 = C3932R.C3937id.tv_item_comment_author;
                PQueryComment pQueryComment3 = (PQueryComment) objectRef.element;
                hLWBaseViewHolder.setText(i2, pQueryComment3 != null ? pQueryComment3.getNickName() : null);
            }
            if (hLWBaseViewHolder != null) {
                int i3 = C3932R.C3937id.tv_item_comment_content;
                PQueryComment pQueryComment4 = (PQueryComment) objectRef.element;
                hLWBaseViewHolder.setText(i3, pQueryComment4 != null ? pQueryComment4.getContent() : null);
            }
            if (hLWBaseViewHolder != null) {
                int i4 = C3932R.C3937id.tv_item_comment_time;
                PQueryComment pQueryComment5 = (PQueryComment) objectRef.element;
                hLWBaseViewHolder.setText(i4, pQueryComment5 != null ? NumberUtils.getFriendlyTimeSpanByNow(pQueryComment5.getCreateTime()) : null);
            }
            PQueryComment pQueryComment6 = (PQueryComment) objectRef.element;
            Integer valueOf = pQueryComment6 != null ? Integer.valueOf(pQueryComment6.getLikeNum()) : null;
            Intrinsics.checkNotNull(valueOf);
            int intValue = valueOf.intValue();
            PQueryComment pQueryComment7 = (PQueryComment) objectRef.element;
            Boolean valueOf2 = pQueryComment7 != null ? Boolean.valueOf(pQueryComment7.getLikeFlag()) : null;
            Intrinsics.checkNotNull(valueOf2);
            String convertLikeNum = convertLikeNum(intValue, valueOf2.booleanValue());
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setText(C3932R.C3937id.tv_item_comment_is_like, convertLikeNum);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(C3932R.C3937id.tv_item_comment_sign, ((PQueryComment) objectRef.element).isSelf());
            }
            if (((PQueryComment) objectRef.element).isUp() || ((PQueryComment) objectRef.element).isDeletePermission()) {
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setImageUrl(C3932R.C3937id.iv_item_comment_ctl, C3932R.mipmap.iv_comment_del);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setText(C3932R.C3937id.tv_item_comment_ctl, "删除");
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setTag(C3932R.C3937id.ll_item_comment_report, "delete");
                }
            } else {
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setImageUrl(C3932R.C3937id.iv_item_comment_ctl, C3932R.mipmap.iv_comment_report);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setText(C3932R.C3937id.tv_item_comment_ctl, "举报");
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setTag(C3932R.C3937id.ll_item_comment_report, "report");
                }
            }
            PQueryComment pQueryComment8 = (PQueryComment) objectRef.element;
            Boolean valueOf3 = pQueryComment8 != null ? Boolean.valueOf(pQueryComment8.getLikeFlag()) : null;
            Intrinsics.checkNotNull(valueOf3);
            if (valueOf3.booleanValue()) {
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setImageUrl(C3932R.C3937id.iv_item_comment_is_like, C3932R.mipmap.iv_comment_like_red);
                }
                if (hLWBaseViewHolder != null) {
                    textView = (TextView) hLWBaseViewHolder.getView(C3932R.C3937id.tv_item_comment_is_like);
                }
                Intrinsics.checkNotNull(textView);
                TextViewCompat.setTextAppearance(textView, C3932R.C3940style.text_red_10_regular);
            } else {
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setImageUrl(C3932R.C3937id.iv_item_comment_is_like, C3932R.mipmap.iv_comment_like_gray);
                }
                if (hLWBaseViewHolder != null) {
                    textView = (TextView) hLWBaseViewHolder.getView(C3932R.C3937id.tv_item_comment_is_like);
                }
                Intrinsics.checkNotNull(textView);
                TextViewCompat.setTextAppearance(textView, C3932R.C3940style.text_cc_10_regular);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setOnClickListener(C3932R.C3937id.iv_item_comment_avatar, new View.OnClickListener() { // from class: com.seven.movie.comment.view.adapter.ExpandableCommentAdapter$bindCommentView$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ExpandableCommentAdapter.this.toUpInfoPage((PQueryComment) objectRef.element);
                    }
                });
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentItem");
    }

    private final void bindCommentExtendsView(HLWBaseViewHolder hLWBaseViewHolder, MultiItemEntity multiItemEntity) {
        BallLoadingView ballLoadingView;
        BallLoadingView ballLoadingView2;
        BallLoadingView ballLoadingView3;
        if (multiItemEntity != null) {
            CommentExtends commentExtends = (CommentExtends) multiItemEntity;
            int loadingCommentStatus = commentExtends.getLoadingCommentStatus();
            if (loadingCommentStatus == 0) {
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setVisible(C3932R.C3937id.ll_item_comment_reply_extends, true);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setVisible(C3932R.C3937id.lv_comment_loading_ball, false);
                }
                if (!(hLWBaseViewHolder == null || (ballLoadingView = (BallLoadingView) hLWBaseViewHolder.getView(C3932R.C3937id.lv_comment_loading_ball)) == null)) {
                    ballLoadingView.stop();
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.addOnClickListener(C3932R.C3937id.ll_item_comment_reply_extends);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setText(C3932R.C3937id.tv_video_comment_extends_desc, commentExtends.extendsStatusDesc());
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setImageUrl(C3932R.C3937id.iv_video_comment_extends_sign, commentExtends.extendsStatusSign());
                }
            } else if (loadingCommentStatus == 1) {
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setVisible(C3932R.C3937id.ll_item_comment_reply_extends, false);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setVisible(C3932R.C3937id.lv_comment_loading_ball, true);
                }
                if (hLWBaseViewHolder != null && (ballLoadingView2 = (BallLoadingView) hLWBaseViewHolder.getView(C3932R.C3937id.lv_comment_loading_ball)) != null) {
                    ballLoadingView2.start();
                }
            } else if (loadingCommentStatus == 2) {
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setVisible(C3932R.C3937id.ll_item_comment_reply_extends, true);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setVisible(C3932R.C3937id.lv_comment_loading_ball, false);
                }
                if (!(hLWBaseViewHolder == null || (ballLoadingView3 = (BallLoadingView) hLWBaseViewHolder.getView(C3932R.C3937id.lv_comment_loading_ball)) == null)) {
                    ballLoadingView3.stop();
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.addOnClickListener(C3932R.C3937id.ll_item_comment_reply_extends);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setText(C3932R.C3937id.tv_video_comment_extends_desc, commentExtends.extendsStatusDesc());
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setImageUrl(C3932R.C3937id.iv_video_comment_extends_sign, commentExtends.extendsStatusSign());
                }
            }
        } else {
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentExtends");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0173  */
    /* JADX WARN: Type inference failed for: r7v3, types: [T, com.seven.movie.commonservice.comment.bean.PQueryComment] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void bindCommentChildView(HLWBaseViewHolder hLWBaseViewHolder, MultiItemEntity multiItemEntity) {
        boolean z;
        PQueryComment pQueryComment;
        Boolean valueOf;
        PQueryComment pQueryComment2;
        boolean isBlank;
        String str;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(C3932R.C3937id.ll_item_comment_child_content);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(C3932R.C3937id.ll_item_comment_child_report);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(C3932R.C3937id.ll_item_comment_child_is_like);
        }
        if (multiItemEntity != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = ((CommentChildItem) multiItemEntity).getComment();
            if (hLWBaseViewHolder != null) {
                int i = C3932R.C3937id.iv_item_comment_child_avatar;
                PQueryComment pQueryComment3 = (PQueryComment) objectRef.element;
                if (pQueryComment3 == null || (str = pQueryComment3.getAvatarUrl()) == null) {
                    str = "";
                }
                hLWBaseViewHolder.setImageUrl(i, str, C3932R.mipmap.my_profile_nor, true);
            }
            TextView textView = null;
            if (hLWBaseViewHolder != null) {
                int i2 = C3932R.C3937id.tv_item_comment_child_author;
                PQueryComment pQueryComment4 = (PQueryComment) objectRef.element;
                hLWBaseViewHolder.setText(i2, pQueryComment4 != null ? pQueryComment4.getNickName() : null);
            }
            PQueryComment pQueryComment5 = (PQueryComment) objectRef.element;
            String toNickName = pQueryComment5 != null ? pQueryComment5.getToNickName() : null;
            if (toNickName != null) {
                isBlank = StringsKt__StringsJVMKt.isBlank(toNickName);
                if (!isBlank) {
                    z = false;
                    if (!z) {
                        if (hLWBaseViewHolder != null) {
                            hLWBaseViewHolder.setVisible(C3932R.C3937id.iv_item_comment_child_author_sign, false);
                        }
                        if (hLWBaseViewHolder != null) {
                            hLWBaseViewHolder.setVisible(C3932R.C3937id.tv_item_comment_child_to_author, false);
                        }
                    } else {
                        if (hLWBaseViewHolder != null) {
                            hLWBaseViewHolder.setVisible(C3932R.C3937id.iv_item_comment_child_author_sign, true);
                        }
                        if (hLWBaseViewHolder != null) {
                            hLWBaseViewHolder.setVisible(C3932R.C3937id.tv_item_comment_child_to_author, true);
                        }
                        if (hLWBaseViewHolder != null) {
                            int i3 = C3932R.C3937id.tv_item_comment_child_to_author;
                            PQueryComment pQueryComment6 = (PQueryComment) objectRef.element;
                            hLWBaseViewHolder.setText(i3, pQueryComment6 != null ? pQueryComment6.getToNickName() : null);
                        }
                    }
                    pQueryComment = (PQueryComment) objectRef.element;
                    if (!(pQueryComment == null && pQueryComment.isUp()) && ((pQueryComment2 = (PQueryComment) objectRef.element) == null || !pQueryComment2.isDeletePermission())) {
                        if (hLWBaseViewHolder != null) {
                            hLWBaseViewHolder.setImageUrl(C3932R.C3937id.iv_item_comment_child_ctl, C3932R.mipmap.iv_comment_report);
                        }
                        if (hLWBaseViewHolder != null) {
                            hLWBaseViewHolder.setText(C3932R.C3937id.tv_item_comment_child_ctl, "举报");
                        }
                        if (hLWBaseViewHolder != null) {
                            hLWBaseViewHolder.setTag(C3932R.C3937id.ll_item_comment_child_report, "report");
                        }
                    } else {
                        if (hLWBaseViewHolder != null) {
                            hLWBaseViewHolder.setImageUrl(C3932R.C3937id.iv_item_comment_child_ctl, C3932R.mipmap.iv_comment_del);
                        }
                        if (hLWBaseViewHolder != null) {
                            hLWBaseViewHolder.setText(C3932R.C3937id.tv_item_comment_child_ctl, "删除");
                        }
                        if (hLWBaseViewHolder != null) {
                            hLWBaseViewHolder.setTag(C3932R.C3937id.ll_item_comment_child_report, "delete");
                        }
                    }
                    if (hLWBaseViewHolder != null) {
                        int i4 = C3932R.C3937id.tv_item_comment_child_content;
                        PQueryComment pQueryComment7 = (PQueryComment) objectRef.element;
                        hLWBaseViewHolder.setText(i4, pQueryComment7 != null ? pQueryComment7.getContent() : null);
                    }
                    if (hLWBaseViewHolder != null) {
                        int i5 = C3932R.C3937id.tv_item_comment_child_time;
                        PQueryComment pQueryComment8 = (PQueryComment) objectRef.element;
                        hLWBaseViewHolder.setText(i5, pQueryComment8 != null ? NumberUtils.getFriendlyTimeSpanByNow(pQueryComment8.getCreateTime()) : null);
                    }
                    PQueryComment pQueryComment9 = (PQueryComment) objectRef.element;
                    Integer valueOf2 = pQueryComment9 == null ? Integer.valueOf(pQueryComment9.getLikeNum()) : null;
                    Intrinsics.checkNotNull(valueOf2);
                    int intValue = valueOf2.intValue();
                    PQueryComment pQueryComment10 = (PQueryComment) objectRef.element;
                    Boolean valueOf3 = pQueryComment10 == null ? Boolean.valueOf(pQueryComment10.getLikeFlag()) : null;
                    Intrinsics.checkNotNull(valueOf3);
                    String convertLikeNum = convertLikeNum(intValue, valueOf3.booleanValue());
                    if (hLWBaseViewHolder != null) {
                        hLWBaseViewHolder.setText(C3932R.C3937id.tv_item_comment_child_is_like, convertLikeNum);
                    }
                    PQueryComment pQueryComment11 = (PQueryComment) objectRef.element;
                    valueOf = pQueryComment11 == null ? Boolean.valueOf(pQueryComment11.getLikeFlag()) : null;
                    Intrinsics.checkNotNull(valueOf);
                    if (!valueOf.booleanValue()) {
                        if (hLWBaseViewHolder != null) {
                            hLWBaseViewHolder.setImageUrl(C3932R.C3937id.iv_item_comment_child_is_like, C3932R.mipmap.iv_comment_like_red);
                        }
                        if (hLWBaseViewHolder != null) {
                            textView = (TextView) hLWBaseViewHolder.getView(C3932R.C3937id.tv_item_comment_child_is_like);
                        }
                        Intrinsics.checkNotNull(textView);
                        TextViewCompat.setTextAppearance(textView, C3932R.C3940style.text_red_10_regular);
                    } else {
                        if (hLWBaseViewHolder != null) {
                            hLWBaseViewHolder.setImageUrl(C3932R.C3937id.iv_item_comment_child_is_like, C3932R.mipmap.iv_comment_like_gray);
                        }
                        if (hLWBaseViewHolder != null) {
                            textView = (TextView) hLWBaseViewHolder.getView(C3932R.C3937id.tv_item_comment_child_is_like);
                        }
                        Intrinsics.checkNotNull(textView);
                        TextViewCompat.setTextAppearance(textView, C3932R.C3940style.text_cc_10_regular);
                    }
                    if (hLWBaseViewHolder == null) {
                        hLWBaseViewHolder.setOnClickListener(C3932R.C3937id.iv_item_comment_child_avatar, new View.OnClickListener() { // from class: com.seven.movie.comment.view.adapter.ExpandableCommentAdapter$bindCommentChildView$2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ExpandableCommentAdapter.this.toUpInfoPage((PQueryComment) objectRef.element);
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            z = true;
            if (!z) {
            }
            pQueryComment = (PQueryComment) objectRef.element;
            if (pQueryComment == null) {
            }
            if (hLWBaseViewHolder != null) {
            }
            if (hLWBaseViewHolder != null) {
            }
            if (hLWBaseViewHolder != null) {
            }
            if (hLWBaseViewHolder != null) {
            }
            if (hLWBaseViewHolder != null) {
            }
            PQueryComment pQueryComment92 = (PQueryComment) objectRef.element;
            if (pQueryComment92 == null) {
            }
            Intrinsics.checkNotNull(valueOf2);
            int intValue2 = valueOf2.intValue();
            PQueryComment pQueryComment102 = (PQueryComment) objectRef.element;
            if (pQueryComment102 == null) {
            }
            Intrinsics.checkNotNull(valueOf3);
            String convertLikeNum2 = convertLikeNum(intValue2, valueOf3.booleanValue());
            if (hLWBaseViewHolder != null) {
            }
            PQueryComment pQueryComment112 = (PQueryComment) objectRef.element;
            if (pQueryComment112 == null) {
            }
            Intrinsics.checkNotNull(valueOf);
            if (!valueOf.booleanValue()) {
            }
            if (hLWBaseViewHolder == null) {
            }
        } else {
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentChildItem");
        }
    }

    private final String convertLikeNum(int i, boolean z) {
        return (i != 0 || !z) ? i == 0 ? "点赞" : String.valueOf(i) : "1";
    }

    private final ShortAuthorRep convertUpUser(PQueryComment pQueryComment) {
        return new ShortAuthorRep(pQueryComment.getAvatarUrl(), pQueryComment.getUserId(), pQueryComment.getNickName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toUpInfoPage(PQueryComment pQueryComment) {
        ShortAuthorRep convertUpUser = convertUpUser(pQueryComment);
        Bundle bundle = new Bundle();
        bundle.putParcelable(ApiConstant.DATA, convertUpUser);
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Utils.navigation(appManager.getTopActivity(), RouterHub.LVideo.LVIDEO_UPINFO_ACTIVITY, bundle);
    }
}
