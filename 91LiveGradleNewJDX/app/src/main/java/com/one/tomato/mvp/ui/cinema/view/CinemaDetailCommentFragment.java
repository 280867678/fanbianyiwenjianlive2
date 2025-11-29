package com.one.tomato.mvp.ui.cinema.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.one.tomato.dialog.ImageVerifyDialog;
import com.one.tomato.entity.BaseResponse;
import com.one.tomato.entity.CommentList;
import com.one.tomato.entity.PostList;
import com.one.tomato.entity.db.LoginInfo;
import com.one.tomato.entity.db.UserInfo;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.cinema.adapter.PostDetailCommentAdapter;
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
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CinemaDetailCommentFragment.kt */
/* loaded from: classes3.dex */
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

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment, com.one.tomato.mvp.base.view.MvpBaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void onEmptyRefresh(View view, int i) {
        Intrinsics.checkParameterIsNotNull(view, "view");
    }

    /* compiled from: CinemaDetailCommentFragment.kt */
    /* loaded from: classes3.dex */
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void refresh() {
        setPageNo(1);
        setRequest();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void loadMore() {
        setRequest();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment, com.one.tomato.mvp.base.view.MvpBaseFragment
    public void initView() {
        super.initView();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public PostDetailCommentAdapter createAdapter() {
        return new PostDetailCommentAdapter(getMContext(), getRecyclerView(), this.itemData, this);
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void inintData() {
        Bundle arguments = getArguments();
        this.postId = arguments != null ? arguments.getInt(DatabaseFieldConfigLoader.FIELD_NAME_ID) : 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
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
        PostDetailCommentAdapter adapter = getAdapter();
        if (adapter != null) {
            adapter.setIntentPostList(postList);
        }
    }

    public final void sendComment(EditText editText, PostKeyboard postKeyboard) {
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
            String valueOf = String.valueOf(editText != null ? editText.getText() : null);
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
        LogUtil.d("yan2", sb.toString());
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
        PostDetailCommentAdapter adapter = getAdapter();
        if (adapter != null) {
            adapter.addData(0, (int) commentList);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlerSendCommentError(int i) {
        PostDetailCommentAdapter adapter;
        PostDetailCommentAdapter adapter2 = getAdapter();
        CommentList item = adapter2 != null ? adapter2.getItem(0) : null;
        if (item != null) {
            item.setSendStatus(4);
        }
        if (!(item == null || (adapter = getAdapter()) == null)) {
            adapter.setData(0, item);
        }
        PostList postList = this.itemData;
        if (postList != null) {
            postList.setCommentTimes(postList != null ? postList.getCommentTimes() : -1);
        }
        updateCommentNum();
        if (i == -5) {
            showImageVerifyDialog(item, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlerSendCommentSucss(CommentList commentList) {
        ToastUtil.showCenterToast((int) R.string.post_comment_send_success);
        PostDetailCommentAdapter adapter = getAdapter();
        CommentList item = adapter != null ? adapter.getItem(0) : null;
        if (item != null) {
            item.setSendStatus(2);
        }
        if (item != null) {
            item.setId(commentList != null ? commentList.getId() : -1);
        }
        PostDetailCommentAdapter adapter2 = getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
    }

    public final void updateCommentNum() {
        PostList postList;
        PostList postList2 = this.itemData;
        if ((postList2 != null ? postList2.getCommentTimes() : 0) < 0 && (postList = this.itemData) != null) {
            postList.setCommentTimes(0);
        }
    }

    private final void showImageVerifyDialog(final CommentList commentList, final int i) {
        ImageVerifyDialog imageVerifyDialog = this.imageVerifyDialog;
        if (imageVerifyDialog == null) {
            this.imageVerifyDialog = new ImageVerifyDialog(getContext(), AppUtil.getString(R.string.post_comment_img_verify));
        } else if (imageVerifyDialog != null) {
            imageVerifyDialog.show();
        }
        ImageVerifyDialog imageVerifyDialog2 = this.imageVerifyDialog;
        if (imageVerifyDialog2 != null) {
            imageVerifyDialog2.getVerifyImage();
        }
        ImageVerifyDialog imageVerifyDialog3 = this.imageVerifyDialog;
        if (imageVerifyDialog3 != null) {
            imageVerifyDialog3.setImageVerifyConfirmListener(new ImageVerifyDialog.ImageVerifyConfirmListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailCommentFragment$showImageVerifyDialog$1
                @Override // com.one.tomato.dialog.ImageVerifyDialog.ImageVerifyConfirmListener
                public final void imageVerifyConfirm(String str) {
                    CommentList commentList2 = commentList;
                    if (commentList2 != null) {
                        CinemaDetailCommentFragment.this.sendRetryComment(commentList2, i, str);
                    }
                }
            });
        }
    }

    public final void sendRetryComment(CommentList itemData, int i, String str) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        PostList postList = this.itemData;
        sendRetryComment(itemData, i, str, postList != null ? postList.getId() : 0);
    }

    private final void sendRetryComment(CommentList commentList, final int i, String str, int i2) {
        List<CommentList> data;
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
            ApiImplService.Companion.getApiImplService().sendReplyComment(linkedHashMap).compose(RxUtils.bindToLifecycler((RxFragment) this)).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new Consumer<Disposable>() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailCommentFragment$sendRetryComment$1
                public final void accept(Disposable disposable) {
                    CinemaDetailCommentFragment.this.showDialog();
                }
            }).subscribe(new ApiDisposableObserver<CommentList>() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailCommentFragment$sendRetryComment$2
                public void onResult(CommentList commentList2) {
                    CinemaDetailCommentFragment.this.dismissDialog();
                    CinemaDetailCommentFragment.this.handlerReplyComment(commentList2, i);
                    CinemaDetailCommentFragment.this.replySending = false;
                }

                @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
                public void onResultError(ResponseThrowable responseThrowable) {
                    CinemaDetailCommentFragment.this.dismissDialog();
                    CinemaDetailCommentFragment.this.handlerReplyCommentError(responseThrowable, i);
                    CinemaDetailCommentFragment.this.replySending = false;
                }
            });
            commentList.setSendStatus(1);
            PostDetailCommentAdapter adapter = getAdapter();
            if (adapter == null || (data = adapter.getData()) == null || data.size() != 0) {
                PostDetailCommentAdapter adapter2 = getAdapter();
                if (adapter2 != null) {
                    adapter2.setData(i, commentList);
                    return;
                }
                return;
            }
            PostDetailCommentAdapter adapter3 = getAdapter();
            if (adapter3 != null) {
                adapter3.addData(0, (int) commentList);
            }
        }
    }

    private final void requestSendComment(Map<String, Object> map) {
        ApiImplService.Companion.getApiImplService().sendComment(map).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new Consumer<Disposable>() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailCommentFragment$requestSendComment$1
            public final void accept(Disposable disposable) {
                CinemaDetailCommentFragment.this.showDialog();
            }
        }).subscribe(new Consumer<BaseResponse<CommentList>>() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailCommentFragment$requestSendComment$2
            public final void accept(BaseResponse<CommentList> baseResponse) {
                CinemaDetailCommentFragment.this.hideWaitingDialog();
                if (baseResponse instanceof BaseResponse) {
                    if (baseResponse.getCode() != 0 || baseResponse.getData() == null) {
                        ToastUtil.showCenterToast(baseResponse.getMessage());
                        CinemaDetailCommentFragment.this.handlerSendCommentError(baseResponse.getCode());
                        return;
                    }
                    CinemaDetailCommentFragment.this.handlerSendCommentSucss(baseResponse.getData());
                } else if (baseResponse instanceof ResponseThrowable) {
                    CinemaDetailCommentFragment.this.handlerSendCommentError(((ResponseThrowable) baseResponse).code);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlerReplyCommentError(ResponseThrowable responseThrowable, int i) {
        dismissDialog();
        PostDetailCommentAdapter adapter = getAdapter();
        CommentList item = adapter != null ? adapter.getItem(i) : null;
        if (item != null) {
            item.setSendStatus(4);
        }
        PostDetailCommentAdapter adapter2 = getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
        if (responseThrowable != null && responseThrowable.code == -5) {
            showImageVerifyDialog(item, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlerReplyComment(CommentList commentList, int i) {
        dismissDialog();
        ToastUtil.showCenterToast((int) R.string.post_comment_send_success);
        PostDetailCommentAdapter adapter = getAdapter();
        CommentList item = adapter != null ? adapter.getItem(i) : null;
        if (item != null) {
            item.setSendStatus(2);
        }
        if (item != null) {
            item.setId(commentList != null ? commentList.getId() : 0);
        }
        PostDetailCommentAdapter adapter2 = getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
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
            LogUtil.d("yan2", sb.toString());
        }
    }

    private final void requestCommentList(Map<String, Object> map) {
        ApiImplService.Companion.getApiImplService().getPostCommentList(map).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxFragment) this)).subscribe(new ApiDisposableObserver<ArrayList<CommentList>>() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailCommentFragment$requestCommentList$1
            public void onResult(ArrayList<CommentList> arrayList) {
                CinemaDetailCommentFragment.this.updateData(arrayList);
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
                r3 = r2.this$0.getAdapter();
             */
            /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
                r3 = r2.this$0.getRefreshLayout();
             */
            /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
                r3 = r2.this$0.getAdapter();
             */
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onResultError(ResponseThrowable responseThrowable) {
                int state;
                int get_list_refresh;
                int state2;
                int get_list_load;
                PostDetailCommentAdapter adapter;
                List<CommentList> data;
                PostDetailCommentAdapter adapter2;
                SmartRefreshLayout refreshLayout;
                PostDetailCommentAdapter adapter3;
                SmartRefreshLayout refreshLayout2;
                state = CinemaDetailCommentFragment.this.getState();
                get_list_refresh = CinemaDetailCommentFragment.this.getGET_LIST_REFRESH();
                if (state == get_list_refresh && refreshLayout2 != null) {
                    refreshLayout2.finishRefresh();
                }
                state2 = CinemaDetailCommentFragment.this.getState();
                get_list_load = CinemaDetailCommentFragment.this.getGET_LIST_LOAD();
                if (state2 == get_list_load && adapter3 != null) {
                    adapter3.loadMoreFail();
                }
                adapter = CinemaDetailCommentFragment.this.getAdapter();
                if (adapter != null && (data = adapter.getData()) != null && data.size() == 0 && adapter2 != null) {
                    refreshLayout = CinemaDetailCommentFragment.this.getRefreshLayout();
                    adapter2.setEmptyViewState(1, refreshLayout);
                }
            }
        });
    }
}
