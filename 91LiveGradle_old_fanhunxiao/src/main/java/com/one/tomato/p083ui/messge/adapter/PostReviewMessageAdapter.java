package com.one.tomato.p083ui.messge.adapter;

import android.graphics.drawable.Drawable;
import android.support.p005v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.p083ui.messge.bean.PostReviewBean;
import com.one.tomato.p083ui.messge.p084ui.PostReviewMessageActivity;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.thirdpart.roundimage.RoundedImageView;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener;
import com.totfq.liverr.R;
import java.util.ArrayList;

/* renamed from: com.one.tomato.ui.messge.adapter.PostReviewMessageAdapter */
public class PostReviewMessageAdapter extends BaseRecyclerViewAdapter<PostReviewBean.DataBean> {
    private PostReviewMessageActivity activity;
    private int[] drawable = {R.drawable.icon_post_review_sucess, R.drawable.icon_post_review_faile};
    private ArrayList<Integer> msgTypeNO = new ArrayList<>();
    private ArrayList<Integer> msgTypePass = new ArrayList<>();
    private int type;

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

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0190  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0194  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x019f  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x01b5  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x02ae  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x02c5  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x02e0  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x02fb  */
    public void convert(BaseViewHolder baseViewHolder, PostReviewBean.DataBean dataBean) {
        LinearLayout linearLayout;
        TextView textView;
        SpannableString spannableString;
        int i;
        TextView textView2;
        LinearLayout linearLayout2;
        super.convert(baseViewHolder, (Object) dataBean);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.text_title);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.text_reason);
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.relate);
        RoundedImageView roundedImageView = (RoundedImageView) baseViewHolder.getView(R.id.image_head);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.image_show_video);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.text_weigui_tishi);
        RelativeLayout relativeLayout2 = (RelativeLayout) baseViewHolder.getView(R.id.relate_content);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.text_content_duanwen);
        LinearLayout linearLayout3 = (LinearLayout) baseViewHolder.getView(R.id.liner_weigui);
        textView4.setVisibility(8);
        linearLayout3.setVisibility(8);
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
            textView = textView5;
            Drawable drawable2 = this.mContext.getResources().getDrawable(this.drawable[0]);
            linearLayout = linearLayout3;
            drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
            textView3.setCompoundDrawables(drawable2, null, null, null);
            if (!TextUtils.isEmpty(replaceMsgTitle) && msgTitle.contains("{{replace}}")) {
                msgTitle = msgTitle.replace("{{replace}}", str);
                int length = msgTitle.length();
                String str2 = msgTitle + ConstantUtils.PLACEHOLDER_STR_ONE + replaceMsgTitle;
                SpannableString spannableString2 = new SpannableString(str2);
                spannableString2.setSpan(new ForegroundColorSpan(this.mContext.getResources().getColor(R.color.color_4DB84E)), length, str2.length(), 34);
                spannableString = spannableString2;
                if (spannableString != null) {
                    textView3.setText(spannableString);
                } else {
                    textView3.setText(msgTitle);
                }
                if (getType() == 1) {
                    relativeLayout2.setVisibility(0);
                    relativeLayout.setVisibility(0);
                    roundedImageView.setVisibility(0);
                    textView6.setVisibility(0);
                    textView6.setText(dataBean.getArticleDes());
                } else if (getType() == 2) {
                    if (msgType == 203) {
                        linearLayout2 = linearLayout;
                        linearLayout2.setVisibility(0);
                        relativeLayout2.setVisibility(0);
                        relativeLayout.setVisibility(0);
                        roundedImageView.setVisibility(0);
                        textView6.setVisibility(0);
                        textView2 = textView;
                        textView2.setText(TextUtils.isEmpty(dataBean.getMsgContent()) ? str : dataBean.getMsgContent());
                        textView6.setText(TextUtils.isEmpty(dataBean.getArticleDes()) ? str : dataBean.getArticleDes());
                    } else {
                        textView2 = textView;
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
                            int length2 = replaceMsgContent.length();
                            SpannableString spannableString3 = new SpannableString(msgContent.replace("{{replace}}", replaceMsgContent));
                            spannableString3.setSpan(new ForegroundColorSpan(this.mContext.getResources().getColor(R.color.colorAccent)), indexOf, length2 + indexOf, 34);
                            textView2.setText(spannableString3);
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
                        textView6.setVisibility(0);
                        textView6.setText(dataBean.getArticleDes());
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
                        if (articleType != 1) {
                            ImageLoaderUtil.loadRecyclerThumbImage(this.mContext, roundedImageView, new ImageBean(dataBean.getArticleCover()));
                            return;
                        } else if (articleType == 2 || articleType == 4) {
                            imageView.setVisibility(0);
                            ImageLoaderUtil.loadRecyclerThumbImage(this.mContext, roundedImageView, new ImageBean(dataBean.getArticleCover()));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                i = 0;
                if (msgType != 304) {
                }
                if (articleType != 1) {
                }
            }
        } else {
            linearLayout = linearLayout3;
            textView = textView5;
            if (this.msgTypeNO.contains(Integer.valueOf(msgType))) {
                Drawable drawable3 = this.mContext.getResources().getDrawable(this.drawable[1]);
                drawable3.setBounds(0, 0, drawable3.getMinimumWidth(), drawable3.getMinimumHeight());
                spannableString = null;
                textView3.setCompoundDrawables(drawable3, null, null, null);
                if (!TextUtils.isEmpty(replaceMsgTitle) && msgTitle.contains("{{replace}}")) {
                    msgTitle = msgTitle.replace("{{replace}}", str);
                    int length3 = msgTitle.length();
                    String str3 = msgTitle + ConstantUtils.PLACEHOLDER_STR_ONE + replaceMsgTitle;
                    SpannableString spannableString4 = new SpannableString(str3);
                    spannableString4.setSpan(new ForegroundColorSpan(this.mContext.getResources().getColor(R.color.colorAccent)), length3, str3.length(), 34);
                    spannableString = spannableString4;
                }
                if (spannableString != null) {
                }
                if (getType() == 1) {
                }
                i = 0;
                if (msgType != 304) {
                }
                if (articleType != 1) {
                }
            }
        }
        spannableString = null;
        if (spannableString != null) {
        }
        if (getType() == 1) {
        }
        i = 0;
        if (msgType != 304) {
        }
        if (articleType != 1) {
        }
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.onRecyclerItemClick(baseQuickAdapter, view, i);
        PostReviewBean.DataBean dataBean = (PostReviewBean.DataBean) getData().get(i);
        if (dataBean.getMsgType() != 102) {
            dataBean.getMsgType();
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
}
