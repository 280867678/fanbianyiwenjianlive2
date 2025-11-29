package com.one.tomato.mvp.ui.topic.adapter;

import android.app.Activity;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.one.tomato.adapter.ImageGridAdapter;
import com.one.tomato.dialog.CommentActionDialog;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.TopicHomeBean;
import com.one.tomato.entity.VideoCommentList;
import com.one.tomato.entity.db.LevelBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.showimage.ImageShowActivity;
import com.one.tomato.mvp.ui.topic.TopicPublishUtils;
import com.one.tomato.mvp.ui.topic.view.TopicPublishActivity;
import com.one.tomato.thirdpart.emotion.EmotionUtil;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.UserPermissionUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.one.tomato.widget.NoScrollGridView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: TopicDetailCommentAdapter.kt */
/* loaded from: classes3.dex */
public final class TopicDetailCommentAdapter extends BaseRecyclerViewAdapter<VideoCommentList> {
    private CommentActionDialog commentActionDialog;
    private TopicHomeBean topicHomeBean;

    public TopicDetailCommentAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.item_topic_comment_list, recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:177:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:283:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void convert(BaseViewHolder baseViewHolder, VideoCommentList videoCommentList) {
        ArrayList<VideoCommentList> arrayList;
        Integer valueOf;
        int i;
        BaseViewHolder addOnClickListener;
        BaseViewHolder addOnClickListener2;
        int i2;
        String[] strArr;
        List list;
        boolean z;
        String secImageUrl;
        List<String> split;
        List list2;
        boolean z2;
        TextView textView;
        String str;
        String commentTime;
        String str2;
        super.convert(baseViewHolder, (BaseViewHolder) videoCommentList);
        ImageView imageView = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.iv_head) : null;
        TextView textView2 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_name) : null;
        ImageView imageView2 = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.iv_comment_level_nick) : null;
        LinearLayout linearLayout = baseViewHolder != null ? (LinearLayout) baseViewHolder.getView(R.id.ll_content_data) : null;
        ImageView imageView3 = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.iv_comment_vip) : null;
        if (baseViewHolder != null) {
            LinearLayout linearLayout2 = (LinearLayout) baseViewHolder.getView(R.id.ll_thumb);
        }
        ImageView imageView4 = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.iv_thumb) : null;
        TextView textView3 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_thumb_num) : null;
        if (baseViewHolder != null) {
            ImageView imageView5 = (ImageView) baseViewHolder.getView(R.id.iv_un_thumb);
        }
        if (baseViewHolder != null) {
            ImageView imageView6 = (ImageView) baseViewHolder.getView(R.id.iv_comment_more);
        }
        if (baseViewHolder != null) {
            TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_landlord);
        }
        TextView textView5 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_time) : null;
        TextView textView6 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_send_ing) : null;
        TextView textView7 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_send_fail) : null;
        TextView textView8 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_send_retry) : null;
        TextView textView9 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_content) : null;
        NoScrollGridView noScrollGridView = baseViewHolder != null ? (NoScrollGridView) baseViewHolder.getView(R.id.gridView) : null;
        TextView textView10 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_reply_more) : null;
        ImageView imageView7 = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.image_video_cove) : null;
        RelativeLayout relativeLayout = baseViewHolder != null ? (RelativeLayout) baseViewHolder.getView(R.id.relate_video) : null;
        TextView textView11 = textView9;
        if (baseViewHolder != null) {
            RelativeLayout relativeLayout2 = (RelativeLayout) baseViewHolder.getView(R.id.rl_time);
        }
        int memberId = DBUtil.getMemberId();
        if ((videoCommentList != null && memberId == videoCommentList.getMemberId()) || videoCommentList == null || videoCommentList.getIsVisibleSelf() != 1) {
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
                Unit unit = Unit.INSTANCE;
            }
            if (noScrollGridView != null) {
                noScrollGridView.setVisibility(8);
            }
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
            ImageLoaderUtil.loadHeadImage(this.mContext, imageView, new ImageBean(videoCommentList != null ? videoCommentList.getAvatar() : null));
            String str3 = "";
            if (textView2 != null) {
                if (videoCommentList == null || (str2 = videoCommentList.getName()) == null) {
                    str2 = str3;
                }
                textView2.setText(str2);
            }
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            if (textView5 != null) {
                if (!(videoCommentList == null || (commentTime = videoCommentList.getCommentTime()) == null)) {
                    str3 = commentTime;
                }
                textView5.setText(str3);
                Unit unit2 = Unit.INSTANCE;
            }
            UserPermissionUtil.getInstance().userLevelNickShow(imageView2, new LevelBean(videoCommentList != null ? videoCommentList.getCurrentLevelIndex() : 0));
            if (imageView4 != null) {
                imageView4.setSelected(videoCommentList != null && videoCommentList.getIsThumbsUp() == 1);
            }
            if (textView3 != null) {
                textView3.setText(String.valueOf(videoCommentList != null ? Integer.valueOf(videoCommentList.getGoodNum()) : null));
            }
            if ((videoCommentList != null ? videoCommentList.getVipType() : 0) > 0) {
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                    Unit unit3 = Unit.INSTANCE;
                }
            } else if (imageView3 != null) {
                imageView3.setVisibility(8);
                Unit unit4 = Unit.INSTANCE;
            }
            if (!TextUtils.isEmpty(videoCommentList != null ? videoCommentList.getContent() : null)) {
                if (videoCommentList != null) {
                    str = videoCommentList.getContent();
                    textView = textView11;
                } else {
                    textView = textView11;
                    str = null;
                }
                EmotionUtil.spannableEmoticonFilter(textView, str);
            }
            if (!TextUtils.isEmpty(videoCommentList != null ? videoCommentList.getSecImageUrl() : null)) {
                if (!(videoCommentList == null || (secImageUrl = videoCommentList.getSecImageUrl()) == null || (split = new Regex(";").split(secImageUrl, 0)) == null)) {
                    if (!split.isEmpty()) {
                        ListIterator<String> listIterator = split.listIterator(split.size());
                        while (listIterator.hasPrevious()) {
                            if (listIterator.previous().length() == 0) {
                                z2 = true;
                                continue;
                            } else {
                                z2 = false;
                                continue;
                            }
                            if (!z2) {
                                list2 = CollectionsKt___CollectionsKt.take(split, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                    }
                    list2 = CollectionsKt__CollectionsKt.emptyList();
                    if (list2 != null) {
                        Object[] array = list2.toArray(new String[0]);
                        if (array != null) {
                            String[] strArr2 = (String[]) array;
                            if (strArr2 != null) {
                                i2 = strArr2.length;
                                if (i2 > 0) {
                                    if (noScrollGridView != null) {
                                        noScrollGridView.setVisibility(0);
                                        Unit unit5 = Unit.INSTANCE;
                                    }
                                    final ArrayList arrayList2 = new ArrayList();
                                    if (videoCommentList != null) {
                                        if (!TextUtils.isEmpty(videoCommentList.getSecImageUrl())) {
                                            String secImageUrl2 = videoCommentList.getSecImageUrl();
                                            Intrinsics.checkExpressionValueIsNotNull(secImageUrl2, "itemData.getSecImageUrl()");
                                            List<String> split2 = new Regex(";").split(secImageUrl2, 0);
                                            if (!split2.isEmpty()) {
                                                ListIterator<String> listIterator2 = split2.listIterator(split2.size());
                                                while (listIterator2.hasPrevious()) {
                                                    if (listIterator2.previous().length() == 0) {
                                                        z = true;
                                                        continue;
                                                    } else {
                                                        z = false;
                                                        continue;
                                                    }
                                                    if (!z) {
                                                        list = CollectionsKt___CollectionsKt.take(split2, listIterator2.nextIndex() + 1);
                                                        break;
                                                    }
                                                }
                                            }
                                            list = CollectionsKt__CollectionsKt.emptyList();
                                            Object[] array2 = list.toArray(new String[0]);
                                            if (array2 != null) {
                                                strArr = (String[]) array2;
                                            } else {
                                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                                            }
                                        } else {
                                            strArr = new String[0];
                                        }
                                        for (String str4 : strArr) {
                                            ImageBean imageBean = new ImageBean();
                                            imageBean.setLocal(videoCommentList.isLocal());
                                            imageBean.setImage(str4);
                                            imageBean.setSecret(true);
                                            arrayList2.add(imageBean);
                                        }
                                        ImageGridAdapter imageGridAdapter = new ImageGridAdapter(this.mContext, arrayList2, R.layout.item_img_grid);
                                        if (noScrollGridView != null) {
                                            noScrollGridView.setAdapter((ListAdapter) imageGridAdapter);
                                            Unit unit6 = Unit.INSTANCE;
                                        }
                                        if (noScrollGridView != null) {
                                            noScrollGridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.one.tomato.mvp.ui.topic.adapter.TopicDetailCommentAdapter$convert$3
                                                @Override // android.widget.AdapterView.OnItemClickListener
                                                public final void onItemClick(AdapterView<?> adapterView, View view, int i3, long j) {
                                                    Context mContext;
                                                    ImageShowActivity.Companion companion = ImageShowActivity.Companion;
                                                    mContext = ((BaseQuickAdapter) TopicDetailCommentAdapter.this).mContext;
                                                    Intrinsics.checkExpressionValueIsNotNull(mContext, "mContext");
                                                    companion.startActivity(mContext, arrayList2, i3);
                                                }
                                            });
                                            Unit unit7 = Unit.INSTANCE;
                                        }
                                        arrayList = null;
                                        if (TextUtils.isEmpty(videoCommentList == null ? videoCommentList.getSecVideoCover() : arrayList)) {
                                            if (relativeLayout != null) {
                                                relativeLayout.setVisibility(0);
                                            }
                                            if (videoCommentList == null || !videoCommentList.isLocal()) {
                                                ImageLoaderUtil.loadRecyclerThumbImage(this.mContext, imageView7, new ImageBean(videoCommentList != null ? videoCommentList.getSecVideoCover() : arrayList));
                                            } else {
                                                ImageLoaderUtil.loadNormalLocalImage(this.mContext, imageView7, videoCommentList.getSecVideoCover(), ImageLoaderUtil.getDefaultImageOptions(imageView7));
                                            }
                                        } else if (relativeLayout != null) {
                                            relativeLayout.setVisibility(8);
                                        }
                                        valueOf = videoCommentList == null ? Integer.valueOf(videoCommentList.getSendStatus()) : arrayList;
                                        if (valueOf != 0 && valueOf.intValue() == 1) {
                                            if (textView6 != null) {
                                                i = 0;
                                                textView6.setVisibility(0);
                                                if (textView10 != null) {
                                                    textView10.setVisibility(i);
                                                    Unit unit8 = Unit.INSTANCE;
                                                }
                                                if (videoCommentList != null) {
                                                    arrayList = videoCommentList.getReplyList();
                                                }
                                                if (arrayList != null || videoCommentList.getReplyList().size() <= 0) {
                                                    if (textView10 != null) {
                                                        textView10.setText(R.string.video_comment_reply);
                                                        Unit unit9 = Unit.INSTANCE;
                                                    }
                                                } else if (textView10 != null) {
                                                    textView10.setText(AppUtil.getString(R.string.post_comment_reply_num, Integer.valueOf(videoCommentList.getReplyList().size())));
                                                    Unit unit10 = Unit.INSTANCE;
                                                }
                                                if (!(baseViewHolder == null || (addOnClickListener = baseViewHolder.addOnClickListener(R.id.iv_comment_more)) == null || (addOnClickListener2 = addOnClickListener.addOnClickListener(R.id.ll_thumb)) == null)) {
                                                    addOnClickListener2.addOnClickListener(R.id.tv_send_retry);
                                                    return;
                                                }
                                                return;
                                            }
                                            i = 0;
                                            if (textView10 != null) {
                                            }
                                            if (videoCommentList != null) {
                                            }
                                            if (arrayList != null) {
                                            }
                                            if (textView10 != null) {
                                            }
                                            if (baseViewHolder == null) {
                                                return;
                                            }
                                            return;
                                        }
                                        if (!((valueOf == 0 && valueOf.intValue() == 2) || valueOf == 0 || valueOf.intValue() != 3)) {
                                            i = 0;
                                            if (textView8 != null) {
                                                textView8.setVisibility(0);
                                            }
                                            if (textView7 != null) {
                                                textView7.setVisibility(0);
                                            }
                                            if (textView10 != null) {
                                            }
                                            if (videoCommentList != null) {
                                            }
                                            if (arrayList != null) {
                                            }
                                            if (textView10 != null) {
                                            }
                                            if (baseViewHolder == null) {
                                            }
                                        }
                                        i = 0;
                                        if (textView10 != null) {
                                        }
                                        if (videoCommentList != null) {
                                        }
                                        if (arrayList != null) {
                                        }
                                        if (textView10 != null) {
                                        }
                                        if (baseViewHolder == null) {
                                        }
                                    } else {
                                        Intrinsics.throwNpe();
                                        throw null;
                                    }
                                }
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                    }
                }
                i2 = 0;
                if (i2 > 0) {
                }
            }
            arrayList = null;
            if (noScrollGridView != null) {
                noScrollGridView.setVisibility(8);
                Unit unit11 = Unit.INSTANCE;
            }
            if (TextUtils.isEmpty(videoCommentList == null ? videoCommentList.getSecVideoCover() : arrayList)) {
            }
            if (videoCommentList == null) {
            }
            if (valueOf != 0) {
                if (textView6 != null) {
                }
                i = 0;
                if (textView10 != null) {
                }
                if (videoCommentList != null) {
                }
                if (arrayList != null) {
                }
                if (textView10 != null) {
                }
                if (baseViewHolder == null) {
                }
            }
            if (valueOf == 0) {
            }
            i = 0;
            if (textView8 != null) {
            }
            if (textView7 != null) {
            }
            if (textView10 != null) {
            }
            if (videoCommentList != null) {
            }
            if (arrayList != null) {
            }
            if (textView10 != null) {
            }
            if (baseViewHolder == null) {
            }
        } else if (linearLayout != null) {
            linearLayout.setVisibility(8);
            Unit unit12 = Unit.INSTANCE;
        }
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        super.onRecyclerItemChildClick(baseQuickAdapter, view, i);
        Integer num = null;
        Object item = baseQuickAdapter != null ? baseQuickAdapter.getItem(i) : null;
        if (item != null) {
            VideoCommentList videoCommentList = (VideoCommentList) item;
            if (view != null) {
                num = Integer.valueOf(view.getId());
            }
            if (num != null && num.intValue() == R.id.iv_comment_more) {
                showCommentActionDialog(i, videoCommentList);
            } else if (num != null && num.intValue() == R.id.ll_thumb) {
                if (videoCommentList.getMemberId() == DBUtil.getMemberId()) {
                    ToastUtil.showCenterToast((int) R.string.post_thump_for_self);
                    return;
                }
                int goodNum = videoCommentList.getGoodNum();
                int i2 = 0;
                if (videoCommentList.getIsThumbsUp() == 1) {
                    videoCommentList.setIsThumbsUp(0);
                    int i3 = goodNum - 1;
                    if (i3 > 0) {
                        i2 = i3;
                    }
                } else {
                    videoCommentList.setIsThumbsUp(1);
                    i2 = goodNum + 1;
                }
                videoCommentList.setGoodNum(i2);
                baseQuickAdapter.refreshNotifyItemChanged(i);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
                linkedHashMap.put("commentId", Integer.valueOf(videoCommentList.getId()));
                ApiImplService.Companion.getApiImplService().requestTopicCommentThumb(linkedHashMap).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<Object>() { // from class: com.one.tomato.mvp.ui.topic.adapter.TopicDetailCommentAdapter$onRecyclerItemChildClick$1
                    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
                    public void onResult(Object obj) {
                    }

                    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
                    public void onResultError(ResponseThrowable responseThrowable) {
                    }
                });
            } else if (num != null && num.intValue() == R.id.tv_send_retry) {
                TopicPublishActivity.Companion companion = TopicPublishActivity.Companion;
                Context context = this.mContext;
                if (context != null) {
                    companion.startActivity((Activity) context, TopicPublishUtils.INSTANCE.getPublishInfo());
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
            }
        } else {
            throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.VideoCommentList");
        }
    }

    private final void showCommentActionDialog(int i, final VideoCommentList videoCommentList) {
        if (this.commentActionDialog == null) {
            this.commentActionDialog = new CommentActionDialog(this.mContext);
        }
        CommentActionDialog commentActionDialog = this.commentActionDialog;
        if (commentActionDialog != null) {
            commentActionDialog.show();
        }
        CommentActionDialog commentActionDialog2 = this.commentActionDialog;
        if (commentActionDialog2 != null) {
            TopicHomeBean topicHomeBean = this.topicHomeBean;
            int createId = topicHomeBean != null ? topicHomeBean.getCreateId() : 0;
            TopicHomeBean topicHomeBean2 = this.topicHomeBean;
            commentActionDialog2.setCommentList(i, createId, topicHomeBean2 != null ? topicHomeBean2.getTopicId() : 0, videoCommentList.getId(), videoCommentList.getMemberId(), 2);
        }
        CommentActionDialog commentActionDialog3 = this.commentActionDialog;
        if (commentActionDialog3 != null) {
            commentActionDialog3.hideManger(false);
        }
        CommentActionDialog commentActionDialog4 = this.commentActionDialog;
        if (commentActionDialog4 != null) {
            commentActionDialog4.setCommentDeleteListener(new CommentActionDialog.CommentDeleteListener() { // from class: com.one.tomato.mvp.ui.topic.adapter.TopicDetailCommentAdapter$showCommentActionDialog$1
                @Override // com.one.tomato.dialog.CommentActionDialog.CommentDeleteListener
                public final void showCommentDeleteDialog(int i2, int i3, int i4, int i5) {
                    CommentActionDialog commentActionDialog5;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (DBUtil.getMemberId() == videoCommentList.getMemberId()) {
                        linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
                        linkedHashMap.put("type", Integer.valueOf(i5));
                        linkedHashMap.put("commentType", 1);
                        linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, Integer.valueOf(videoCommentList.getId()));
                        TopicDetailCommentAdapter.this.requestCommentDelete(linkedHashMap, i2);
                    }
                    commentActionDialog5 = TopicDetailCommentAdapter.this.commentActionDialog;
                    if (commentActionDialog5 != null) {
                        commentActionDialog5.dismiss();
                    }
                }
            });
        }
    }

    public final void requestCommentDelete(Map<String, Object> map, final int i) {
        Intrinsics.checkParameterIsNotNull(map, "map");
        ApiImplService.Companion.getApiImplService().delateTopicComment(map).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<Object>() { // from class: com.one.tomato.mvp.ui.topic.adapter.TopicDetailCommentAdapter$requestCommentDelete$1
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResult(Object obj) {
                TopicDetailCommentAdapter.this.remove(i);
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void postMessage(String str) {
                super.postMessage(str);
                ToastUtil.showCenterToast(str);
            }
        });
    }
}
