package com.one.tomato.ui.messge.adapter;

import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.base.BaseActivity;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.post.view.NewPostDetailViewPagerActivity;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.thirdpart.roundimage.RoundedImageView;
import com.one.tomato.ui.messge.bean.PostReviewBean;
import com.one.tomato.ui.messge.ui.PostReviewMessageActivity;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.tencent.smtt.sdk.TbsListener;
import com.tomatolive.library.utils.ConstantUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class PostReviewMessageAdapter extends BaseRecyclerViewAdapter<PostReviewBean.DataBean> {
    private PostReviewMessageActivity activity;
    private int type;
    private int[] drawable = {R.drawable.icon_post_review_sucess, R.drawable.icon_post_review_faile};
    private ArrayList<Integer> msgTypePass = new ArrayList<>();
    private ArrayList<Integer> msgTypeNO = new ArrayList<>();

    public PostReviewMessageAdapter(PostReviewMessageActivity postReviewMessageActivity, int i, RecyclerView recyclerView, RefreshLayout refreshLayout) {
        super(postReviewMessageActivity, i, recyclerView);
        this.activity = postReviewMessageActivity;
        addMsgType();
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    private void addMsgType() {
        this.msgTypePass.add(101);
        this.msgTypePass.add(103);
        this.msgTypePass.add(Integer.valueOf((int) TbsListener.ErrorCode.APK_INVALID));
        this.msgTypePass.add(Integer.valueOf((int) TbsListener.ErrorCode.APK_VERSION_ERROR));
        this.msgTypePass.add(901);
        this.msgTypePass.add(903);
        this.msgTypePass.add(906);
        this.msgTypePass.add(907);
        this.msgTypePass.add(1001);
        this.msgTypePass.add(1002);
        this.msgTypePass.add(1005);
        this.msgTypePass.add(Integer.valueOf((int) TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE));
        this.msgTypeNO.add(102);
        this.msgTypeNO.add(104);
        this.msgTypeNO.add(Integer.valueOf((int) TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM));
        this.msgTypeNO.add(Integer.valueOf((int) TbsListener.ErrorCode.APK_PATH_ERROR));
        this.msgTypeNO.add(Integer.valueOf((int) TbsListener.ErrorCode.UNZIP_DIR_ERROR));
        this.msgTypeNO.add(Integer.valueOf((int) TbsListener.ErrorCode.UNZIP_IO_ERROR));
        this.msgTypeNO.add(Integer.valueOf((int) TbsListener.ErrorCode.UNZIP_OTHER_ERROR));
        this.msgTypeNO.add(Integer.valueOf((int) TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM));
        this.msgTypeNO.add(902);
        this.msgTypeNO.add(904);
        this.msgTypeNO.add(905);
        this.msgTypeNO.add(1003);
        this.msgTypeNO.add(1005);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:73:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0366  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void convert(BaseViewHolder baseViewHolder, final PostReviewBean.DataBean dataBean) {
        TextView textView;
        LinearLayout linearLayout;
        SpannableString spannableString;
        int i;
        LinearLayout linearLayout2;
        TextView textView2;
        SpannableString spannableString2;
        super.convert(baseViewHolder, (BaseViewHolder) dataBean);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.text_title);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.text_reason);
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.relate);
        RoundedImageView roundedImageView = (RoundedImageView) baseViewHolder.getView(R.id.image_head);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.image_show_video);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.text_weigui_tishi);
        RelativeLayout relativeLayout2 = (RelativeLayout) baseViewHolder.getView(R.id.relate_content);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.text_content_duanwen);
        LinearLayout linearLayout3 = (LinearLayout) baseViewHolder.getView(R.id.liner_weigui);
        TextView textView7 = (TextView) baseViewHolder.getView(R.id.text_apply);
        textView4.setVisibility(8);
        linearLayout3.setVisibility(8);
        textView7.setVisibility(8);
        relativeLayout2.setVisibility(8);
        relativeLayout.setVisibility(8);
        roundedImageView.setVisibility(8);
        imageView.setVisibility(8);
        textView6.setVisibility(8);
        int msgType = dataBean.getMsgType();
        int articleType = dataBean.getArticleType();
        ((TextView) baseViewHolder.getView(R.id.text_create_time)).setText(dataBean.getCreateTime());
        String msgTitle = dataBean.getMsgTitle();
        String replaceMsgTitle = dataBean.getReplaceMsgTitle();
        String str = "";
        if (this.msgTypePass.contains(Integer.valueOf(msgType))) {
            linearLayout = linearLayout3;
            Drawable drawable = this.mContext.getResources().getDrawable(this.drawable[0]);
            textView = textView6;
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            textView3.setCompoundDrawables(drawable, null, null, null);
            if (TextUtils.isEmpty(replaceMsgTitle) || !msgTitle.contains("{{replace}}")) {
                spannableString2 = null;
            } else {
                msgTitle = msgTitle.replace("{{replace}}", str);
                int length = msgTitle.length();
                String str2 = msgTitle + ConstantUtils.PLACEHOLDER_STR_ONE + replaceMsgTitle;
                SpannableString spannableString3 = new SpannableString(str2);
                spannableString3.setSpan(new ForegroundColorSpan(this.mContext.getResources().getColor(R.color.color_4DB84E)), length, str2.length(), 34);
                spannableString2 = spannableString3;
            }
            spannableString = spannableString2;
        } else {
            textView = textView6;
            linearLayout = linearLayout3;
            if (this.msgTypeNO.contains(Integer.valueOf(msgType))) {
                Drawable drawable2 = this.mContext.getResources().getDrawable(this.drawable[1]);
                drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
                spannableString = null;
                textView3.setCompoundDrawables(drawable2, null, null, null);
                if (!TextUtils.isEmpty(replaceMsgTitle) && msgTitle.contains("{{replace}}")) {
                    msgTitle = msgTitle.replace("{{replace}}", str);
                    int length2 = msgTitle.length();
                    String str3 = msgTitle + ConstantUtils.PLACEHOLDER_STR_ONE + replaceMsgTitle;
                    spannableString = new SpannableString(str3);
                    spannableString.setSpan(new ForegroundColorSpan(this.mContext.getResources().getColor(R.color.red_ff5252)), length2, str3.length(), 34);
                }
            } else {
                spannableString = null;
            }
        }
        if (spannableString != null) {
            textView3.setText(spannableString);
        } else {
            textView3.setText(msgTitle);
        }
        if (dataBean.getComplaintFlag() == 1) {
            textView7.setVisibility(0);
            textView7.setBackground(ContextCompat.getDrawable(this.mContext, R.drawable.common_shape_solid_corner5_coloraccent));
            textView7.setText(AppUtil.getString(R.string.post_review_apply));
        } else if (dataBean.getComplaintFlag() == 2) {
            textView7.setVisibility(0);
            textView7.setBackground(ContextCompat.getDrawable(this.mContext, R.drawable.common_shape_solid_corner5_disable));
            textView7.setText(AppUtil.getString(R.string.post_review_applyed));
        }
        textView7.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.ui.messge.adapter.PostReviewMessageAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PostReviewMessageAdapter.this.complain(dataBean);
            }
        });
        if (getType() == 1) {
            relativeLayout2.setVisibility(0);
            relativeLayout.setVisibility(0);
            roundedImageView.setVisibility(0);
            TextView textView8 = textView;
            textView8.setVisibility(0);
            textView8.setText(dataBean.getArticleDes());
        } else {
            TextView textView9 = textView;
            if (getType() == 2) {
                if (msgType == 203) {
                    linearLayout2 = linearLayout;
                    linearLayout2.setVisibility(0);
                    relativeLayout2.setVisibility(0);
                    relativeLayout.setVisibility(0);
                    roundedImageView.setVisibility(0);
                    textView9.setVisibility(0);
                    textView2 = textView5;
                    textView2.setText(TextUtils.isEmpty(dataBean.getMsgContent()) ? str : dataBean.getMsgContent());
                    textView9.setText(TextUtils.isEmpty(dataBean.getArticleDes()) ? str : dataBean.getArticleDes());
                } else {
                    textView2 = textView5;
                    linearLayout2 = linearLayout;
                }
                if (msgType == 204) {
                    linearLayout2.setVisibility(0);
                    String msgContent = dataBean.getMsgContent();
                    String replaceMsgContent = dataBean.getReplaceMsgContent();
                    if (TextUtils.isEmpty(msgContent) || TextUtils.isEmpty(replaceMsgContent) || !msgContent.contains("{{replace}}")) {
                        textView2.setText(msgContent);
                    } else {
                        int indexOf = msgContent.indexOf("{");
                        int length3 = replaceMsgContent.length();
                        SpannableString spannableString4 = new SpannableString(msgContent.replace("{{replace}}", replaceMsgContent));
                        spannableString4.setSpan(new ForegroundColorSpan(this.mContext.getResources().getColor(R.color.red_ff5252)), indexOf, length3 + indexOf, 34);
                        textView2.setText(spannableString4);
                    }
                }
                if (msgType == 206) {
                    linearLayout2.setVisibility(0);
                    if (!TextUtils.isEmpty(dataBean.getMsgContent())) {
                        str = dataBean.getMsgContent();
                    }
                    textView2.setText(str);
                }
                if (msgType == 205 || msgType == 207 || msgType == 208) {
                    linearLayout2.setVisibility(8);
                    i = 0;
                    relativeLayout2.setVisibility(0);
                    relativeLayout.setVisibility(0);
                    roundedImageView.setVisibility(0);
                    textView9.setVisibility(0);
                    textView9.setText(dataBean.getArticleDes());
                    if (!TextUtils.isEmpty(dataBean.getMsgContent())) {
                        linearLayout2.setVisibility(0);
                        textView2.setText(dataBean.getMsgContent());
                    }
                    if (msgType != 304) {
                        if (!TextUtils.isEmpty(dataBean.getMsgContent())) {
                            textView4.setVisibility(i);
                            textView4.setText(dataBean.getMsgContent());
                        }
                    } else if (!TextUtils.isEmpty(dataBean.getMsgReason())) {
                        textView4.setVisibility(i);
                        textView4.setText(dataBean.getMsgReason());
                    }
                    if (articleType == 1) {
                        if (articleType != 2) {
                            if (articleType == 3) {
                                roundedImageView.setImageResource(R.drawable.icon_post_review_duanwe);
                                return;
                            } else if (articleType != 4) {
                                return;
                            }
                        }
                        imageView.setVisibility(0);
                        ImageLoaderUtil.loadRecyclerThumbImage(this.mContext, roundedImageView, new ImageBean(dataBean.getArticleCover()));
                        return;
                    }
                    ImageLoaderUtil.loadRecyclerThumbImage(this.mContext, roundedImageView, new ImageBean(dataBean.getArticleCover()));
                    return;
                }
            }
        }
        i = 0;
        if (msgType != 304) {
        }
        if (articleType == 1) {
        }
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.onRecyclerItemClick(baseQuickAdapter, view, i);
        PostReviewBean.DataBean dataBean = getData().get(i);
        boolean z = dataBean.getMsgType() == 102 || dataBean.getMsgType() == 104;
        if (dataBean.getArticleId() != 0) {
            NewPostDetailViewPagerActivity.Companion.startActivity(this.mContext, dataBean.getArticleId(), false, z, true);
        }
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onEmptyRefresh(int i) {
        this.activity.refresh();
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onLoadMore() {
        this.activity.loadMore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void complain(final PostReviewBean.DataBean dataBean) {
        ApiImplService.Companion.getApiImplService().applyComplain(DBUtil.getMemberId(), dataBean.getArticleId()).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new Consumer<Disposable>() { // from class: com.one.tomato.ui.messge.adapter.PostReviewMessageAdapter.3
            public void accept(Disposable disposable) throws Exception {
                if (((BaseQuickAdapter) PostReviewMessageAdapter.this).mContext instanceof BaseActivity) {
                    ((BaseActivity) ((BaseQuickAdapter) PostReviewMessageAdapter.this).mContext).showWaitingDialog();
                }
                if (((BaseQuickAdapter) PostReviewMessageAdapter.this).mContext instanceof MvpBaseActivity) {
                    ((MvpBaseActivity) ((BaseQuickAdapter) PostReviewMessageAdapter.this).mContext).showWaitingDialog();
                }
            }
        }).subscribe(new ApiDisposableObserver<Object>() { // from class: com.one.tomato.ui.messge.adapter.PostReviewMessageAdapter.2
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResult(Object obj) {
                if (((BaseQuickAdapter) PostReviewMessageAdapter.this).mContext instanceof BaseActivity) {
                    ((BaseActivity) ((BaseQuickAdapter) PostReviewMessageAdapter.this).mContext).hideWaitingDialog();
                }
                if (((BaseQuickAdapter) PostReviewMessageAdapter.this).mContext instanceof MvpBaseActivity) {
                    ((MvpBaseActivity) ((BaseQuickAdapter) PostReviewMessageAdapter.this).mContext).hideWaitingDialog();
                }
                dataBean.setComplaintFlag(2);
                PostReviewMessageAdapter.this.refreshNotifyItemChanged(((BaseQuickAdapter) PostReviewMessageAdapter.this).mData.indexOf(dataBean));
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                if (((BaseQuickAdapter) PostReviewMessageAdapter.this).mContext instanceof BaseActivity) {
                    ((BaseActivity) ((BaseQuickAdapter) PostReviewMessageAdapter.this).mContext).hideWaitingDialog();
                }
                if (((BaseQuickAdapter) PostReviewMessageAdapter.this).mContext instanceof MvpBaseActivity) {
                    ((MvpBaseActivity) ((BaseQuickAdapter) PostReviewMessageAdapter.this).mContext).hideWaitingDialog();
                }
            }
        });
    }
}
