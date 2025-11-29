package com.one.tomato.mvp.p080ui.cinema.adapter;

import android.content.Context;
import android.support.p005v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.adapter.ImageGridAdapter;
import com.one.tomato.dialog.CommentActionDialog;
import com.one.tomato.entity.BaseResponse;
import com.one.tomato.entity.CommentList;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.cinema.view.CinemaDetailCommentFragment;
import com.one.tomato.mvp.p080ui.cinema.view.PostCommentReplyActivity;
import com.one.tomato.mvp.p080ui.showimage.ImageShowActivity;
import com.one.tomato.thirdpart.emotion.EmotionUtil;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.PostUtils;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.one.tomato.widget.NoScrollGridView;
import com.slzhibo.library.utils.ConstantUtils;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import p114io.reactivex.functions.Consumer;

/* renamed from: com.one.tomato.mvp.ui.cinema.adapter.PostDetailCommentAdapter */
public class PostDetailCommentAdapter extends BaseRecyclerViewAdapter<CommentList> {
    private CommentActionDialog commentActionDialog;
    private int curPosition = -1;
    private CinemaDetailCommentFragment fragment;
    private PostList intentPostList;

    public PostDetailCommentAdapter(Context context, RecyclerView recyclerView, PostList postList, CinemaDetailCommentFragment cinemaDetailCommentFragment) {
        super(context, R.layout.item_post_comment_list, recyclerView);
        this.fragment = cinemaDetailCommentFragment;
        this.intentPostList = postList;
    }

    public void setIntentPostList(PostList postList) {
        this.intentPostList = postList;
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, CommentList commentList) {
        int i;
        String[] split;
        super.convert(baseViewHolder, (Object) commentList);
        int indexOf = this.mData.indexOf(commentList);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_content_data);
        LinearLayout linearLayout2 = (LinearLayout) baseViewHolder.getView(R.id.ll_content);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_head);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_name);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_comment_level_nick);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_comment_vip);
        LinearLayout linearLayout3 = (LinearLayout) baseViewHolder.getView(R.id.ll_thumb);
        ImageView imageView4 = (ImageView) baseViewHolder.getView(R.id.iv_thumb);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_thumb_num);
        ImageView imageView5 = (ImageView) baseViewHolder.getView(R.id.iv_un_thumb);
        ImageView imageView6 = (ImageView) baseViewHolder.getView(R.id.iv_comment_more);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_landlord);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_time);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_send_ing);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.tv_send_fail);
        TextView textView7 = (TextView) baseViewHolder.getView(R.id.tv_send_retry);
        TextView textView8 = (TextView) baseViewHolder.getView(R.id.tv_send_delete);
        TextView textView9 = (TextView) baseViewHolder.getView(R.id.tv_content);
        NoScrollGridView noScrollGridView = (NoScrollGridView) baseViewHolder.getView(R.id.gridView);
        TextView textView10 = (TextView) baseViewHolder.getView(R.id.tv_reply_more);
        if (indexOf == 0 && commentList.getId() == 0) {
            linearLayout.setVisibility(8);
            return;
        }
        baseViewHolder.addOnClickListener(R.id.iv_head).addOnClickListener(R.id.tv_name).addOnClickListener(R.id.iv_thumb).addOnClickListener(R.id.iv_un_thumb).addOnClickListener(R.id.iv_comment_more).addOnClickListener(R.id.tv_reply_more).addOnClickListener(R.id.tv_send_retry).addOnClickListener(R.id.tv_send_delete).addOnClickListener(R.id.ll_content_data);
        baseViewHolder.addOnLongClickListener(R.id.ll_content_data);
        LogUtil.m2057d("yan6", "position" + indexOf);
        if (DBUtil.getMemberId() == commentList.getMemberId() || commentList.getIsVisibleSelf() != 1) {
            linearLayout.setVisibility(0);
            linearLayout2.setVisibility(0);
            if (commentList.getVipType() > 0) {
                imageView3.setVisibility(0);
            } else {
                imageView3.setVisibility(8);
            }
            ImageLoaderUtil.loadHeadImage(this.mContext, imageView, new ImageBean(commentList.getAvatar()));
            textView.setText(commentList.getMemberName());
            if (commentList.getIsThumbUp() == 1) {
                imageView4.setSelected(true);
                imageView5.setSelected(false);
                textView2.setTextColor(this.mContext.getResources().getColor(R.color.colorAccent));
            } else if (commentList.getIsThumbDown() == 1) {
                imageView4.setSelected(false);
                imageView5.setSelected(true);
                textView2.setTextColor(this.mContext.getResources().getColor(R.color.tip_color));
            } else {
                imageView4.setSelected(false);
                imageView5.setSelected(false);
                textView2.setTextColor(this.mContext.getResources().getColor(R.color.text_middle));
            }
            textView2.setText(FormatUtil.formatNumOverTenThousand((commentList.getGoodNum() - commentList.getPointOnNum()) + ""));
            if (commentList.getIsLouzhu() == 1) {
                textView3.setVisibility(0);
                if ("1".equals(commentList.getSex())) {
                    textView3.setBackgroundResource(R.drawable.shape_post_detail_landlord_man);
                } else {
                    textView3.setBackgroundResource(R.drawable.shape_post_detail_landlord_woman);
                }
                i = 8;
            } else {
                i = 8;
                textView3.setVisibility(8);
            }
            if (commentList.getSendStatus() == 1) {
                textView4.setVisibility(i);
                textView5.setVisibility(0);
                textView6.setVisibility(i);
                textView7.setVisibility(i);
                textView8.setVisibility(i);
            } else if (commentList.getSendStatus() == 2) {
                textView4.setVisibility(0);
                textView4.setText(R.string.post_comment_recent);
                textView5.setVisibility(i);
                textView6.setVisibility(i);
                textView7.setVisibility(i);
                textView8.setVisibility(i);
            } else if (commentList.getSendStatus() == 3 || commentList.getSendStatus() == 4) {
                textView4.setVisibility(8);
                textView5.setVisibility(8);
                textView6.setVisibility(0);
                textView7.setVisibility(0);
                textView8.setVisibility(0);
            } else {
                textView4.setVisibility(0);
                textView4.setText(commentList.getCommentTime());
                textView5.setVisibility(8);
                textView6.setVisibility(8);
                textView7.setVisibility(8);
                textView8.setVisibility(8);
            }
            if (!TextUtils.isEmpty(commentList.getContent())) {
                EmotionUtil.spannableEmoticonFilter(textView9, commentList.getContent());
            }
            if (TextUtils.isEmpty(commentList.getSecImageUrl()) || commentList.getSecImageUrl().split(";").length <= 0) {
                noScrollGridView.setVisibility(8);
            } else {
                noScrollGridView.setVisibility(0);
                final ArrayList arrayList = new ArrayList();
                for (String str : !TextUtils.isEmpty(commentList.getSecImageUrl()) ? commentList.getSecImageUrl().split(";") : new String[0]) {
                    ImageBean imageBean = new ImageBean();
                    imageBean.setImage(str);
                    imageBean.setSecret(true);
                    imageBean.setLocal(commentList.getSendStatus() > 0);
                    arrayList.add(imageBean);
                }
                noScrollGridView.setAdapter((ListAdapter) new ImageGridAdapter(this.mContext, arrayList, R.layout.item_img_grid));
                noScrollGridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    /* class com.one.tomato.mvp.p080ui.cinema.adapter.PostDetailCommentAdapter.C24121 */

                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                        ImageShowActivity.Companion.startActivity(((BaseQuickAdapter) PostDetailCommentAdapter.this).mContext, arrayList, i);
                    }
                });
            }
            textView10.setVisibility(0);
            if (commentList.getReplysVoList() == null || commentList.getReplysVoList().size() <= 0) {
                textView10.setText(R.string.video_comment_reply);
            } else {
                textView10.setText(AppUtil.getString(R.string.post_comment_reply_num, Integer.valueOf(commentList.getReplysVoList().size())));
            }
        } else {
            linearLayout.setVisibility(8);
        }
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.onRecyclerItemChildClick(baseQuickAdapter, view, i);
        this.curPosition = i;
        T t = this.mData.get(i);
        switch (view.getId()) {
            case R.id.iv_comment_more /*{ENCODED_INT: 2131297032}*/:
                if (t.getSendStatus() == 0 || t.getSendStatus() == 2) {
                    showCommentActionDialog(i, t);
                    return;
                }
                return;
            case R.id.iv_head /*{ENCODED_INT: 2131297094}*/:
            case R.id.tv_name /*{ENCODED_INT: 2131298772}*/:
            default:
                return;
            case R.id.iv_thumb /*{ENCODED_INT: 2131297251}*/:
            case R.id.iv_un_thumb /*{ENCODED_INT: 2131297260}*/:
                int id = view.getId();
                PostUtils postUtils = PostUtils.INSTANCE;
                if (AppUtil.isFastClick(id, ConstantUtils.MAX_ITEM_NUM)) {
                    ToastUtil.showCenterToast((int) R.string.post_fast_click_tip);
                    return;
                } else {
                    thumbComment(true, t);
                    return;
                }
            case R.id.ll_content_data /*{ENCODED_INT: 2131297372}*/:
            case R.id.tv_reply_more /*{ENCODED_INT: 2131298937}*/:
                if (t.getId() > 0 && this.intentPostList != null) {
                    PostCommentReplyActivity.startActivity(this.mContext, t.getId(), this.intentPostList.getMemberId());
                    return;
                }
                return;
            case R.id.tv_send_delete /*{ENCODED_INT: 2131298975}*/:
                callDeleteComment(i);
                return;
            case R.id.tv_send_retry /*{ENCODED_INT: 2131298980}*/:
                CinemaDetailCommentFragment cinemaDetailCommentFragment = this.fragment;
                if (cinemaDetailCommentFragment != null) {
                    cinemaDetailCommentFragment.sendRetryComment(t, i, null);
                    return;
                }
                return;
        }
    }

    private void callDeleteComment(int i) {
        if (i == 0 && getData().size() == 1) {
            setData(0, new CommentList(2, 0));
        } else {
            remove(i);
        }
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemChildLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.onRecyclerItemChildLongClick(baseQuickAdapter, view, i);
        T t = this.mData.get(i);
        if (view.getId() == R.id.ll_content_data) {
            if (t.getSendStatus() == 0 || t.getSendStatus() == 2) {
                showCommentActionDialog(i, t);
            }
        }
    }

    private void showCommentActionDialog(int i, final CommentList commentList) {
        if (this.intentPostList != null) {
            if (this.commentActionDialog == null) {
                this.commentActionDialog = new CommentActionDialog(this.mContext);
            }
            this.commentActionDialog.show();
            this.commentActionDialog.setCommentList(i, this.intentPostList.getMemberId(), commentList.getArticleId(), commentList.getId(), commentList.getMemberId(), 2);
            this.commentActionDialog.setCommentDeleteListener(new CommentActionDialog.CommentDeleteListener() {
                /* class com.one.tomato.mvp.p080ui.cinema.adapter.PostDetailCommentAdapter.C24132 */

                @Override // com.one.tomato.dialog.CommentActionDialog.CommentDeleteListener
                public void showCommentDeleteDialog(int i, int i2, int i3, int i4) {
                    if (DBUtil.getMemberId() == commentList.getMemberId()) {
                        PostDetailCommentAdapter postDetailCommentAdapter = PostDetailCommentAdapter.this;
                        postDetailCommentAdapter.requestCommentDelete("2", commentList.getId() + "", i);
                    } else {
                        PostDetailCommentAdapter postDetailCommentAdapter2 = PostDetailCommentAdapter.this;
                        postDetailCommentAdapter2.requestAuthorCommentDelete(i, postDetailCommentAdapter2.intentPostList.getId(), i3, i4);
                    }
                    PostDetailCommentAdapter.this.commentActionDialog.dismiss();
                }
            });
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void requestAuthorCommentDelete(final int i, int i2, int i3, int i4) {
        HashMap hashMap = new HashMap();
        hashMap.put("articleId", Integer.valueOf(i2));
        hashMap.put("type", Integer.valueOf(i4));
        hashMap.put("commentId", Integer.valueOf(i3));
        ApiImplService.Companion.getApiImplService().delateAuthComment(hashMap).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<Object>() {
            /* class com.one.tomato.mvp.p080ui.cinema.adapter.PostDetailCommentAdapter.C24143 */

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResult(Object obj) {
                PostDetailCommentAdapter.this.remove(i);
                if (PostDetailCommentAdapter.this.getData().isEmpty()) {
                    PostDetailCommentAdapter.this.addData(new CommentList(2));
                    PostDetailCommentAdapter.this.loadMoreEnd();
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void requestCommentDelete(String str, String str2, final int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
        hashMap.put("type", str);
        hashMap.put("businessId", str2);
        ApiImplService.Companion.getApiImplService().delateComment(hashMap).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<Object>() {
            /* class com.one.tomato.mvp.p080ui.cinema.adapter.PostDetailCommentAdapter.C24154 */

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResult(Object obj) {
                PostDetailCommentAdapter.this.remove(i);
                if (PostDetailCommentAdapter.this.getData().isEmpty()) {
                    PostDetailCommentAdapter.this.addData(new CommentList(2));
                    PostDetailCommentAdapter.this.loadMoreEnd();
                }
            }
        });
    }

    private void thumbComment(boolean z, CommentList commentList) {
        String str;
        if (commentList == null) {
            ToastUtil.showCenterToast(AppUtil.getString(R.string.post_data_exception_tip));
        } else if (commentList.getId() > 0) {
            if (DBUtil.getMemberId() == commentList.getMemberId()) {
                ToastUtil.showCenterToast(AppUtil.getString(R.string.post_thump_for_self));
                return;
            }
            if (z) {
                if (commentList.getIsThumbUp() == 1 && commentList.getIsThumbDown() == 0) {
                    commentList.setGoodNum(commentList.getGoodNum() - 1);
                    commentList.setIsThumbUp(0);
                    commentList.setIsThumbDown(0);
                } else if (commentList.getIsThumbUp() == 0 && commentList.getIsThumbDown() == 0) {
                    commentList.setGoodNum(commentList.getGoodNum() + 1);
                    commentList.setIsThumbUp(1);
                    commentList.setIsThumbDown(0);
                } else if (commentList.getIsThumbUp() == 0 && commentList.getIsThumbDown() == 1) {
                    commentList.setGoodNum(commentList.getGoodNum() + 1);
                    commentList.setIsThumbUp(1);
                    commentList.setIsThumbDown(0);
                    commentList.setPointOnNum(commentList.getPointOnNum() - 1);
                }
                str = "/app/acticleComments/isFaver";
            } else {
                if (commentList.getIsThumbDown() == 1 && commentList.getIsThumbUp() == 0) {
                    commentList.setIsThumbUp(0);
                    commentList.setIsThumbDown(0);
                    commentList.setPointOnNum(commentList.getPointOnNum() - 1);
                } else if (commentList.getIsThumbDown() == 0 && commentList.getIsThumbUp() == 0) {
                    commentList.setIsThumbUp(0);
                    commentList.setIsThumbDown(1);
                    commentList.setPointOnNum(commentList.getPointOnNum() + 1);
                } else if (commentList.getIsThumbDown() == 0 && commentList.getIsThumbUp() == 1) {
                    commentList.setGoodNum(commentList.getGoodNum() - 1);
                    commentList.setIsThumbUp(0);
                    commentList.setIsThumbDown(1);
                    commentList.setPointOnNum(commentList.getPointOnNum() + 1);
                }
                str = "/app/acticleComments/isPointOn";
            }
            refreshNotifyItemChanged(getCurPosition());
            ApiImplService.Companion.getApiImplService().postCommentTumb(str, DBUtil.getMemberId(), commentList.getId()).compose(RxUtils.schedulersTransformer()).subscribe(new Consumer<BaseResponse<Object>>(this) {
                /* class com.one.tomato.mvp.p080ui.cinema.adapter.PostDetailCommentAdapter.C24165 */

                public void accept(BaseResponse<Object> baseResponse) throws Exception {
                }
            });
        }
    }

    public int getCurPosition() {
        return this.curPosition;
    }
}
