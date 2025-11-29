package com.one.tomato.mvp.p080ui.cinema.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.one.tomato.dialog.ImageVerifyDialog;
import com.one.tomato.entity.CommentList;
import com.one.tomato.entity.PostList;
import com.one.tomato.entity.p079db.LoginInfo;
import com.one.tomato.entity.p079db.UserInfo;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.cinema.adapter.PostDetailCommentAdapter;
import com.one.tomato.thirdpart.emotion.PostKeyboard;
import com.one.tomato.utils.AppSecretUtil;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.CommentCheckUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.ToastUtil;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.slzhibo.library.http.RequestParams;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxFragment;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailCommentFragment */
/* compiled from: CinemaDetailCommentFragment.kt */
public final class CinemaDetailCommentFragment extends MvpBaseRecyclerViewFragment<IBaseView, MvpBasePresenter<IBaseView>, PostDetailCommentAdapter, CommentList> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private EditText et_input;
    private ImageVerifyDialog imageVerifyDialog;
    private PostList itemData;
    private int postId;
    private PostKeyboard post_keyboard;
    private boolean replySending;
    private int tempCommentId;
    private String timeSortType = "DESC";

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment, com.one.tomato.mvp.base.view.MvpBaseFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public int createLayoutID() {
        return R.layout.cinema_detail_comment_fragment;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    @Override // android.support.p002v4.app.Fragment, com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment, com.one.tomato.mvp.base.view.MvpBaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void onEmptyRefresh(View view, int i) {
        Intrinsics.checkParameterIsNotNull(view, "view");
    }

    public static final /* synthetic */ PostDetailCommentAdapter access$getAdapter$p(CinemaDetailCommentFragment cinemaDetailCommentFragment) {
        return (PostDetailCommentAdapter) cinemaDetailCommentFragment.getAdapter();
    }

    /* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailCommentFragment$Companion */
    /* compiled from: CinemaDetailCommentFragment.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CinemaDetailCommentFragment getInstance(int i) {
            CinemaDetailCommentFragment cinemaDetailCommentFragment = new CinemaDetailCommentFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(DatabaseFieldConfigLoader.FIELD_NAME_ID, i);
            cinemaDetailCommentFragment.setArguments(bundle);
            return cinemaDetailCommentFragment;
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void refresh() {
        setPageNo(1);
        setRequest();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void loadMore() {
        setRequest();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment, com.one.tomato.mvp.base.view.MvpBaseFragment
    public void initView() {
        super.initView();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public PostDetailCommentAdapter createAdapter() {
        return new PostDetailCommentAdapter(getMContext(), getRecyclerView(), this.itemData, this);
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void inintData() {
        Bundle arguments = getArguments();
        this.postId = arguments != null ? arguments.getInt(DatabaseFieldConfigLoader.FIELD_NAME_ID) : 0;
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        SmartRefreshLayout refreshLayout = getRefreshLayout();
        if (refreshLayout != null) {
            refreshLayout.autoRefresh();
        }
    }

    public final void setPostData(PostList postList) {
        this.itemData = postList;
        PostDetailCommentAdapter postDetailCommentAdapter = (PostDetailCommentAdapter) getAdapter();
        if (postDetailCommentAdapter != null) {
            postDetailCommentAdapter.setIntentPostList(postList);
        }
    }

    public final void sendComment(EditText editText, PostKeyboard postKeyboard) {
        Editable editable;
        this.et_input = editText;
        this.post_keyboard = postKeyboard;
        PostKeyboard postKeyboard2 = this.post_keyboard;
        if (postKeyboard2 != null) {
            postKeyboard2.reset();
        }
        LoginInfo loginInfo = DBUtil.getLoginInfo();
        Intrinsics.checkExpressionValueIsNotNull(loginInfo, "DBUtil.getLoginInfo()");
        if (loginInfo.isLogin()) {
            if (this.itemData == null) {
                ToastUtil.showCenterToast((int) R.string.post_data_exception_tip);
                return;
            }
            if (editText != null) {
                editable = editText.getText();
            } else {
                editable = null;
            }
            String valueOf = String.valueOf(editable);
            int length = valueOf.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = valueOf.charAt(!z ? i : length) <= ' ';
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            String obj = valueOf.subSequence(i, length + 1).toString();
            if (CommentCheckUtil.isValid(editText, obj)) {
                buildTempComment();
                sendFirstComment(obj, "");
            }
        }
    }

    private final void sendFirstComment(String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PostList postList = this.itemData;
        Integer num = null;
        linkedHashMap.put("articleId", postList != null ? Integer.valueOf(postList.getId()) : null);
        linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
        linkedHashMap.put("content", AppSecretUtil.decodeResponse(str));
        linkedHashMap.put("type", "1");
        if (!TextUtils.isEmpty(str2)) {
            linkedHashMap.put("imageUrl", str2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("新的帖子詳情頁評論請求的帖子ID ---------");
        PostList postList2 = this.itemData;
        if (postList2 != null) {
            num = Integer.valueOf(postList2.getId());
        }
        sb.append(num);
        LogUtil.m2057d("yan2", sb.toString());
        requestSendComment(linkedHashMap);
    }

    private final void buildTempComment() {
        if (this.itemData == null) {
            ToastUtil.showCenterToast((int) R.string.post_data_exception_tip);
            return;
        }
        CommentList commentList = new CommentList();
        int i = 1;
        commentList.setSendStatus(1);
        EditText editText = this.et_input;
        String valueOf = String.valueOf(editText != null ? editText.getText() : null);
        int length = valueOf.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = valueOf.charAt(!z ? i2 : length) <= ' ';
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        commentList.setContent(valueOf.subSequence(i2, length + 1).toString());
        this.tempCommentId--;
        commentList.setId(this.tempCommentId);
        UserInfo userInfo = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo, "DBUtil.getUserInfo()");
        commentList.setMemberName(userInfo.getName());
        UserInfo userInfo2 = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "DBUtil.getUserInfo()");
        commentList.setMemberId(userInfo2.getMemberId());
        commentList.setStatus("0");
        UserInfo userInfo3 = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo3, "DBUtil.getUserInfo()");
        commentList.setAvatar(userInfo3.getAvatar());
        commentList.setIsThumbUp(0);
        commentList.setGoodNum(0);
        int memberId = DBUtil.getMemberId();
        PostList postList = this.itemData;
        commentList.setIsLouzhu((postList == null || memberId != postList.getMemberId()) ? 0 : 1);
        UserInfo userInfo4 = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo4, "DBUtil.getUserInfo()");
        commentList.setSex(userInfo4.getSex());
        commentList.setCommentTime(AppUtil.getString(R.string.post_comment_recent));
        PostDetailCommentAdapter postDetailCommentAdapter = (PostDetailCommentAdapter) getAdapter();
        if (postDetailCommentAdapter != null) {
            postDetailCommentAdapter.addData(0, commentList);
        }
        AppUtil.recyclerViewScroll(getRecyclerView(), 0, 0, 100);
        EditText editText2 = this.et_input;
        if (editText2 != null) {
            editText2.setText("");
        }
        PostKeyboard postKeyboard = this.post_keyboard;
        if (postKeyboard != null) {
            postKeyboard.reset();
        }
        PostList postList2 = this.itemData;
        if (postList2 != null) {
            if (postList2 != null) {
                i = postList2.getCommentTimes();
            }
            postList2.setCommentTimes(i);
        }
        updateCommentNum();
    }

    /* access modifiers changed from: private */
    public final void handlerSendCommentError(int i) {
        PostDetailCommentAdapter postDetailCommentAdapter;
        PostDetailCommentAdapter postDetailCommentAdapter2 = (PostDetailCommentAdapter) getAdapter();
        CommentList commentList = postDetailCommentAdapter2 != null ? (CommentList) postDetailCommentAdapter2.getItem(0) : null;
        if (commentList != null) {
            commentList.setSendStatus(4);
        }
        if (!(commentList == null || (postDetailCommentAdapter = (PostDetailCommentAdapter) getAdapter()) == null)) {
            postDetailCommentAdapter.setData(0, commentList);
        }
        PostList postList = this.itemData;
        if (postList != null) {
            postList.setCommentTimes(postList != null ? postList.getCommentTimes() : -1);
        }
        updateCommentNum();
        if (i == -5) {
            showImageVerifyDialog(commentList, 0);
        }
    }

    /* access modifiers changed from: private */
    public final void handlerSendCommentSucss(CommentList commentList) {
        ToastUtil.showCenterToast((int) R.string.post_comment_send_success);
        PostDetailCommentAdapter postDetailCommentAdapter = (PostDetailCommentAdapter) getAdapter();
        CommentList commentList2 = postDetailCommentAdapter != null ? (CommentList) postDetailCommentAdapter.getItem(0) : null;
        if (commentList2 != null) {
            commentList2.setSendStatus(2);
        }
        if (commentList2 != null) {
            commentList2.setId(commentList != null ? commentList.getId() : -1);
        }
        PostDetailCommentAdapter postDetailCommentAdapter2 = (PostDetailCommentAdapter) getAdapter();
        if (postDetailCommentAdapter2 != null) {
            postDetailCommentAdapter2.notifyDataSetChanged();
        }
    }

    public final void updateCommentNum() {
        PostList postList;
        PostList postList2 = this.itemData;
        if ((postList2 != null ? postList2.getCommentTimes() : 0) < 0 && (postList = this.itemData) != null) {
            postList.setCommentTimes(0);
        }
    }

    private final void showImageVerifyDialog(CommentList commentList, int i) {
        ImageVerifyDialog imageVerifyDialog2 = this.imageVerifyDialog;
        if (imageVerifyDialog2 == null) {
            this.imageVerifyDialog = new ImageVerifyDialog(getContext(), AppUtil.getString(R.string.post_comment_img_verify));
        } else if (imageVerifyDialog2 != null) {
            imageVerifyDialog2.show();
        }
        ImageVerifyDialog imageVerifyDialog3 = this.imageVerifyDialog;
        if (imageVerifyDialog3 != null) {
            imageVerifyDialog3.getVerifyImage();
        }
        ImageVerifyDialog imageVerifyDialog4 = this.imageVerifyDialog;
        if (imageVerifyDialog4 != null) {
            imageVerifyDialog4.setImageVerifyConfirmListener(new CinemaDetailCommentFragment$showImageVerifyDialog$1(this, commentList, i));
        }
    }

    public final void sendRetryComment(CommentList commentList, int i, String str) {
        Intrinsics.checkParameterIsNotNull(commentList, "itemData");
        PostList postList = this.itemData;
        sendRetryComment(commentList, i, str, postList != null ? postList.getId() : 0);
    }

    private final void sendRetryComment(CommentList commentList, int i, String str, int i2) {
        List data;
        PostKeyboard postKeyboard = this.post_keyboard;
        if (postKeyboard != null) {
            postKeyboard.reset();
        }
        if (commentList.getSendStatus() != 3 && commentList.getSendStatus() == 4) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("articleId", Integer.valueOf(i2));
            linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
            linkedHashMap.put("content", AppSecretUtil.decodeResponse(commentList.getContent()));
            linkedHashMap.put("type", "1");
            if (!TextUtils.isEmpty(commentList.getUploadUrl())) {
                linkedHashMap.put("imageUrl", commentList.getUploadUrl());
            }
            linkedHashMap.put("verifyCode", str);
            ApiImplService.Companion.getApiImplService().sendReplyComment(linkedHashMap).compose(RxUtils.bindToLifecycler((RxFragment) this)).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new CinemaDetailCommentFragment$sendRetryComment$1(this)).subscribe(new CinemaDetailCommentFragment$sendRetryComment$2(this, i));
            commentList.setSendStatus(1);
            PostDetailCommentAdapter postDetailCommentAdapter = (PostDetailCommentAdapter) getAdapter();
            if (postDetailCommentAdapter == null || (data = postDetailCommentAdapter.getData()) == null || data.size() != 0) {
                PostDetailCommentAdapter postDetailCommentAdapter2 = (PostDetailCommentAdapter) getAdapter();
                if (postDetailCommentAdapter2 != null) {
                    postDetailCommentAdapter2.setData(i, commentList);
                    return;
                }
                return;
            }
            PostDetailCommentAdapter postDetailCommentAdapter3 = (PostDetailCommentAdapter) getAdapter();
            if (postDetailCommentAdapter3 != null) {
                postDetailCommentAdapter3.addData(0, commentList);
            }
        }
    }

    private final void requestSendComment(Map<String, Object> map) {
        ApiImplService.Companion.getApiImplService().sendComment(map).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new CinemaDetailCommentFragment$requestSendComment$1(this)).subscribe(new CinemaDetailCommentFragment$requestSendComment$2(this));
    }

    /* access modifiers changed from: private */
    public final void handlerReplyCommentError(ResponseThrowable responseThrowable, int i) {
        dismissDialog();
        PostDetailCommentAdapter postDetailCommentAdapter = (PostDetailCommentAdapter) getAdapter();
        CommentList commentList = postDetailCommentAdapter != null ? (CommentList) postDetailCommentAdapter.getItem(i) : null;
        if (commentList != null) {
            commentList.setSendStatus(4);
        }
        PostDetailCommentAdapter postDetailCommentAdapter2 = (PostDetailCommentAdapter) getAdapter();
        if (postDetailCommentAdapter2 != null) {
            postDetailCommentAdapter2.notifyDataSetChanged();
        }
        if (responseThrowable != null && responseThrowable.code == -5) {
            showImageVerifyDialog(commentList, i);
        }
    }

    /* access modifiers changed from: private */
    public final void handlerReplyComment(CommentList commentList, int i) {
        dismissDialog();
        ToastUtil.showCenterToast((int) R.string.post_comment_send_success);
        PostDetailCommentAdapter postDetailCommentAdapter = (PostDetailCommentAdapter) getAdapter();
        CommentList commentList2 = postDetailCommentAdapter != null ? (CommentList) postDetailCommentAdapter.getItem(i) : null;
        if (commentList2 != null) {
            commentList2.setSendStatus(2);
        }
        if (commentList2 != null) {
            commentList2.setId(commentList != null ? commentList.getId() : 0);
        }
        PostDetailCommentAdapter postDetailCommentAdapter2 = (PostDetailCommentAdapter) getAdapter();
        if (postDetailCommentAdapter2 != null) {
            postDetailCommentAdapter2.notifyDataSetChanged();
        }
        PostList postList = this.itemData;
        if (postList != null) {
            postList.setCommentTimes(postList != null ? postList.getCommentTimes() : 1);
        }
        updateCommentNum();
    }

    private final void setRequest() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PostList postList = this.itemData;
        Integer num = null;
        if (!TextUtils.isEmpty(String.valueOf(postList != null ? Integer.valueOf(postList.getId()) : null))) {
            linkedHashMap.put("articleId", Integer.valueOf(this.postId));
            linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
            linkedHashMap.put("timeSort", this.timeSortType);
            linkedHashMap.put("pageNo", Integer.valueOf(getPageNo()));
            linkedHashMap.put(RequestParams.PAGE_SIZE, Integer.valueOf(getPageSize()));
            requestCommentList(linkedHashMap);
            StringBuilder sb = new StringBuilder();
            sb.append("新的帖子詳情頁評論請求的帖子ID ---------");
            PostList postList2 = this.itemData;
            if (postList2 != null) {
                num = Integer.valueOf(postList2.getId());
            }
            sb.append(num);
            LogUtil.m2057d("yan2", sb.toString());
        }
    }

    private final void requestCommentList(Map<String, Object> map) {
        ApiImplService.Companion.getApiImplService().getPostCommentList(map).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxFragment) this)).subscribe(new CinemaDetailCommentFragment$requestCommentList$1(this));
    }
}
