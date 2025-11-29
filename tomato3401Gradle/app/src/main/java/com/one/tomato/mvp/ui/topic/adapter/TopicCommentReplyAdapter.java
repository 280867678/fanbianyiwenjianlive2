package com.one.tomato.mvp.ui.topic.adapter;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.VideoCommentList;
import com.one.tomato.entity.db.LevelBean;
import com.one.tomato.mvp.ui.mine.view.NewMyHomePageActivity;
import com.one.tomato.mvp.ui.topic.ReplyCommentCallBack;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.UserPermissionUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TopicCommentReplyAdapter.kt */
/* loaded from: classes3.dex */
public final class TopicCommentReplyAdapter extends BaseRecyclerViewAdapter<VideoCommentList> {
    private ReplyCommentCallBack callBack;
    private VideoCommentList videoComment;

    public TopicCommentReplyAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.item_topic_reply_comment_list, recyclerView);
    }

    public final void setLouZhuVideoComment(VideoCommentList videoCommentList) {
        this.videoComment = videoCommentList;
    }

    public final void setCallBack(ReplyCommentCallBack replyCommentCallBack) {
        this.callBack = replyCommentCallBack;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0304  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void convert(BaseViewHolder baseViewHolder, VideoCommentList videoCommentList) {
        ImageView imageView;
        ImageView imageView2;
        ReplyCommentCallBack replyCommentCallBack;
        String str;
        String str2;
        String str3;
        BaseViewHolder addOnClickListener;
        BaseViewHolder addOnClickListener2;
        BaseViewHolder addOnClickListener3;
        BaseViewHolder addOnClickListener4;
        BaseViewHolder addOnClickListener5;
        String createTime;
        Function2<VideoCommentList, TextView, Unit> setReply;
        super.convert(baseViewHolder, (BaseViewHolder) videoCommentList);
        LinearLayout linearLayout = baseViewHolder != null ? (LinearLayout) baseViewHolder.getView(R.id.ll_content_data) : null;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = baseViewHolder != null ? (LinearLayout) baseViewHolder.getView(R.id.ll_content) : null;
        ImageView imageView3 = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.iv_head) : null;
        TextView textView = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_name) : null;
        ImageView imageView4 = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.iv_comment_level_nick) : null;
        ImageView imageView5 = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.iv_comment_vip) : null;
        if (baseViewHolder != null) {
            LinearLayout linearLayout3 = (LinearLayout) baseViewHolder.getView(R.id.ll_thumb);
        }
        if (baseViewHolder != null) {
            TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_landlord);
        }
        TextView textView3 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_time) : null;
        TextView textView4 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_send_ing) : null;
        TextView textView5 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_send_fail) : null;
        TextView textView6 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_send_retry) : null;
        TextView textView7 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_send_delete) : null;
        TextView textView8 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_content) : null;
        TextView textView9 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_reply_other) : null;
        if (videoCommentList != null) {
            imageView = imageView5;
            if (videoCommentList.getIsVisibleSelf() == 1 && DBUtil.getMemberId() != videoCommentList.getMemberId()) {
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                    return;
                }
                return;
            }
        } else {
            imageView = imageView5;
        }
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        if (linearLayout != null) {
            Context mContext = this.mContext;
            Intrinsics.checkExpressionValueIsNotNull(mContext, "mContext");
            linearLayout.setBackgroundColor(mContext.getResources().getColor(R.color.app_bg_grey));
        }
        if (!TextUtils.isEmpty(videoCommentList != null ? videoCommentList.getFromContent() : null)) {
            if (!TextUtils.isEmpty(videoCommentList != null ? videoCommentList.getToMemberName() : null)) {
                Integer valueOf = videoCommentList != null ? Integer.valueOf(videoCommentList.getToMemberId()) : null;
                VideoCommentList videoCommentList2 = this.videoComment;
                if (!Intrinsics.areEqual(valueOf, videoCommentList2 != null ? Integer.valueOf(videoCommentList2.getMemberId()) : null)) {
                    if (textView9 != null) {
                        textView9.setVisibility(0);
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(videoCommentList != null ? videoCommentList.getToMemberName() : null);
                    sb.append(": ");
                    sb.append(videoCommentList != null ? videoCommentList.getFromContent() : null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb.toString());
                    imageView2 = imageView4;
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R.color.color_5B92E1)), 0, Intrinsics.stringPlus(videoCommentList != null ? videoCommentList.getToMemberName() : null, ":").length(), 18);
                    if (textView9 != null) {
                        textView9.setText(spannableStringBuilder);
                    }
                    replyCommentCallBack = this.callBack;
                    if (!(replyCommentCallBack == null || (setReply = replyCommentCallBack.getSetReply()) == null)) {
                        setReply.invoke(videoCommentList, textView8);
                    }
                    str = "";
                    if (videoCommentList != null || (str2 = videoCommentList.getAvatar()) == null) {
                        str2 = str;
                    }
                    if (videoCommentList != null || (str3 = videoCommentList.getName()) == null) {
                        str3 = str;
                    }
                    int currentLevelIndex = videoCommentList == null ? videoCommentList.getCurrentLevelIndex() : 0;
                    int vipType = videoCommentList == null ? videoCommentList.getVipType() : 0;
                    if (!(videoCommentList == null || (createTime = videoCommentList.getCreateTime()) == null)) {
                        str = createTime;
                    }
                    if (videoCommentList == null) {
                        if (videoCommentList.getSendStatus() == 1) {
                            if (textView3 != null) {
                                textView3.setVisibility(8);
                            }
                            if (textView4 != null) {
                                textView4.setVisibility(0);
                            }
                            if (textView5 != null) {
                                textView5.setVisibility(8);
                            }
                            if (textView6 != null) {
                                textView6.setVisibility(8);
                            }
                            if (textView7 != null) {
                                textView7.setVisibility(8);
                            }
                        } else if (videoCommentList.getSendStatus() == 2) {
                            if (textView3 != null) {
                                textView3.setVisibility(0);
                            }
                            if (textView3 != null) {
                                textView3.setText(AppUtil.getString(R.string.post_comment_recent));
                            }
                            if (textView4 != null) {
                                textView4.setVisibility(8);
                            }
                            if (textView5 != null) {
                                textView5.setVisibility(8);
                            }
                            if (textView6 != null) {
                                textView6.setVisibility(8);
                            }
                            if (textView7 != null) {
                                textView7.setVisibility(8);
                            }
                        } else if (videoCommentList.getSendStatus() == 3 || videoCommentList.getSendStatus() == 4) {
                            if (textView3 != null) {
                                textView3.setVisibility(8);
                            }
                            if (textView4 != null) {
                                textView4.setVisibility(8);
                            }
                            if (textView5 != null) {
                                textView5.setVisibility(0);
                            }
                            if (textView6 != null) {
                                textView6.setVisibility(0);
                            }
                            if (textView7 != null) {
                                textView7.setVisibility(0);
                            }
                        } else {
                            if (textView3 != null) {
                                textView3.setVisibility(0);
                            }
                            if (textView3 != null) {
                                textView3.setText(str);
                            }
                            if (textView4 != null) {
                                textView4.setVisibility(8);
                            }
                            if (textView5 != null) {
                                textView5.setVisibility(8);
                            }
                            if (textView6 != null) {
                                textView6.setVisibility(8);
                            }
                            if (textView7 != null) {
                                textView7.setVisibility(8);
                            }
                        }
                        ImageLoaderUtil.loadHeadImage(this.mContext, imageView3, new ImageBean(str2));
                        if (textView != null) {
                            textView.setText(str3);
                        }
                        UserPermissionUtil.getInstance().userLevelNickShow(imageView2, new LevelBean(currentLevelIndex));
                        if (vipType <= 0) {
                            ImageView imageView6 = imageView;
                            if (imageView6 != null) {
                                imageView6.setVisibility(8);
                            }
                        } else if (imageView != null) {
                            imageView.setVisibility(0);
                        }
                        if (baseViewHolder != null && (addOnClickListener = baseViewHolder.addOnClickListener(R.id.iv_head)) != null && (addOnClickListener2 = addOnClickListener.addOnClickListener(R.id.tv_name)) != null && (addOnClickListener3 = addOnClickListener2.addOnClickListener(R.id.tv_content)) != null && (addOnClickListener4 = addOnClickListener3.addOnClickListener(R.id.tv_send_retry)) != null && (addOnClickListener5 = addOnClickListener4.addOnClickListener(R.id.tv_send_delete)) != null) {
                            addOnClickListener5.addOnClickListener(R.id.ll_thumb);
                            return;
                        }
                        return;
                    }
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        }
        imageView2 = imageView4;
        if (textView9 != null) {
            textView9.setVisibility(8);
        }
        replyCommentCallBack = this.callBack;
        if (replyCommentCallBack == null) {
            setReply.invoke(videoCommentList, textView8);
        }
        str = "";
        if (videoCommentList != null) {
        }
        str2 = str;
        if (videoCommentList != null) {
        }
        str3 = str;
        if (videoCommentList == null) {
        }
        if (videoCommentList == null) {
        }
        if (videoCommentList == null) {
            str = createTime;
        }
        if (videoCommentList == null) {
        }
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemChildClick(BaseQuickAdapter<?, ?> adapter, View view, int i) {
        Function2<Integer, VideoCommentList, Unit> onItemContentClick;
        Function2<VideoCommentList, Integer, Unit> sendRetryCommentReply;
        Intrinsics.checkParameterIsNotNull(adapter, "adapter");
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.onRecyclerItemChildClick(adapter, view, i);
        VideoCommentList itemData = (VideoCommentList) this.mData.get(i);
        switch (view.getId()) {
            case R.id.ll_thumb /* 2131297776 */:
                if (itemData.getMemberId() == DBUtil.getMemberId()) {
                    ToastUtil.showCenterToast((int) R.string.post_thump_for_self);
                    return;
                }
                return;
            case R.id.tv_content /* 2131298972 */:
                ReplyCommentCallBack replyCommentCallBack = this.callBack;
                if (replyCommentCallBack != null && (onItemContentClick = replyCommentCallBack.getOnItemContentClick()) != null) {
                    onItemContentClick.invoke(Integer.valueOf(i), itemData);
                    return;
                }
                return;
            case R.id.tv_name /* 2131299353 */:
                NewMyHomePageActivity.Companion companion = NewMyHomePageActivity.Companion;
                Context mContext = this.mContext;
                Intrinsics.checkExpressionValueIsNotNull(mContext, "mContext");
                Intrinsics.checkExpressionValueIsNotNull(itemData, "itemData");
                companion.startActivity(mContext, itemData.getMemberId());
                return;
            case R.id.tv_send_delete /* 2131299570 */:
                remove(i);
                return;
            case R.id.tv_send_retry /* 2131299575 */:
                ReplyCommentCallBack replyCommentCallBack2 = this.callBack;
                if (replyCommentCallBack2 != null && (sendRetryCommentReply = replyCommentCallBack2.getSendRetryCommentReply()) != null) {
                    sendRetryCommentReply.invoke(itemData, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                return;
        }
    }
}
