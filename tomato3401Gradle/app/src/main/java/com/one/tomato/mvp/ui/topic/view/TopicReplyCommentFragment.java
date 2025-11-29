package com.one.tomato.mvp.ui.topic.view;

import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.one.tomato.R$id;
import com.one.tomato.entity.Ad;
import com.one.tomato.entity.VideoCommentList;
import com.one.tomato.entity.db.LevelBean;
import com.one.tomato.entity.db.LoginInfo;
import com.one.tomato.entity.db.UserInfo;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.login.view.LoginActivity;
import com.one.tomato.mvp.ui.topic.ReplyCommentCallBack;
import com.one.tomato.mvp.ui.topic.adapter.TopicCommentReplyAdapter;
import com.one.tomato.thirdpart.emotion.EmotionEditText;
import com.one.tomato.thirdpart.emotion.EmotionUtil;
import com.one.tomato.thirdpart.recyclerview.BaseLinearLayoutManager;
import com.one.tomato.utils.AppSecretUtil;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.DisplayMetricsUtils;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.UserPermissionUtil;
import com.one.tomato.utils.ViewUtil;
import com.one.tomato.utils.post.CommentCheckUtil;
import com.one.tomato.widget.BaseFullBottomSheetFragment;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TopicReplyCommentFragment.kt */
/* loaded from: classes3.dex */
public final class TopicReplyCommentFragment extends BaseFullBottomSheetFragment {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private TopicCommentReplyAdapter adapter;
    private boolean replySending;
    private String replyTitle;
    private int tempCommentId;
    private int topicId;
    private TopicReplyHead topicReplyHead;
    private VideoCommentList videoCommentList;
    private final int GET_LIST_REFRESH = 1;
    private final int GET_LIST_LOAD = 2;
    private int pageNo = 1;
    private int pageSize = 10;
    private int state = this.GET_LIST_REFRESH;
    private final HashMap<String, Object> contentReplyMap = new HashMap<>();
    private int commentType = 1;
    private final BaseQuickAdapter.RequestLoadMoreListener onLodeMore = new BaseQuickAdapter.RequestLoadMoreListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicReplyCommentFragment$onLodeMore$1
        @Override // com.chad.library.adapter.base.BaseQuickAdapter.RequestLoadMoreListener
        public final void onLoadMoreRequested() {
            int i;
            TopicReplyCommentFragment topicReplyCommentFragment = TopicReplyCommentFragment.this;
            i = topicReplyCommentFragment.GET_LIST_LOAD;
            topicReplyCommentFragment.state = i;
            TopicReplyCommentFragment.this.loadMore();
        }
    };

    @Override // com.one.tomato.widget.BaseFullBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* compiled from: TopicReplyCommentFragment.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TopicReplyCommentFragment getInstance(int i, VideoCommentList videoCommentList) {
            Intrinsics.checkParameterIsNotNull(videoCommentList, "videoCommentList");
            TopicReplyCommentFragment topicReplyCommentFragment = new TopicReplyCommentFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("topicId", i);
            bundle.putSerializable("videoCommentList", videoCommentList);
            topicReplyCommentFragment.setArguments(bundle);
            return topicReplyCommentFragment;
        }
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTopOffset((int) DisplayMetricsUtils.dp2px(44.0f));
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(inflater, "inflater");
        return inflater.inflate(R.layout.topic_reply_comment_fragment, viewGroup, false);
    }

    @Override // com.one.tomato.widget.BaseFullBottomSheetFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        TopicReplyHead topicReplyHead = this.topicReplyHead;
        if (topicReplyHead != null) {
            topicReplyHead.onResume();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        TopicReplyHead topicReplyHead = this.topicReplyHead;
        if (topicReplyHead != null) {
            topicReplyHead.onPause();
        }
    }

    @Override // com.one.tomato.widget.BaseFullBottomSheetFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        TopicReplyHead topicReplyHead = this.topicReplyHead;
        if (topicReplyHead != null) {
            topicReplyHead.onDestroy();
        }
        _$_clearFindViewByIdCache();
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }

    private final void initView() {
        this.adapter = new TopicCommentReplyAdapter(getActivity(), (RecyclerView) _$_findCachedViewById(R$id.recyclerView));
        TopicCommentReplyAdapter topicCommentReplyAdapter = this.adapter;
        if (topicCommentReplyAdapter != null) {
            topicCommentReplyAdapter.setOnLoadMoreListener(this.onLodeMore, (RecyclerView) _$_findCachedViewById(R$id.recyclerView));
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recyclerView);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new BaseLinearLayoutManager(getActivity(), 1, false));
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.recyclerView);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.adapter);
        }
        ReplyCommentCallBack replyCommentCallBack = new ReplyCommentCallBack();
        replyCommentCallBack.addSendRetryCommentReply(new TopicReplyCommentFragment$initView$1(this));
        replyCommentCallBack.addOnItemContentClick(new TopicReplyCommentFragment$initView$2(this));
        replyCommentCallBack.addSetReply(new TopicReplyCommentFragment$initView$3(this));
        replyCommentCallBack.addThumb(TopicReplyCommentFragment$initView$4.INSTANCE);
        TopicCommentReplyAdapter topicCommentReplyAdapter2 = this.adapter;
        if (topicCommentReplyAdapter2 != null) {
            topicCommentReplyAdapter2.setCallBack(replyCommentCallBack);
        }
        if (isLogin()) {
            LevelBean levelBean = DBUtil.getLevelBean();
            UserInfo userInfo = DBUtil.getUserInfo();
            Intrinsics.checkExpressionValueIsNotNull(userInfo, "DBUtil.getUserInfo()");
            if (userInfo.getVipType() == 1) {
                ((EmotionEditText) _$_findCachedViewById(R$id.et_input)).setHint(R.string.post_comment_reply_hint);
            } else if (levelBean.getCurrentLevelIndex() < 2) {
                ((EmotionEditText) _$_findCachedViewById(R$id.et_input)).setHint(R.string.level_tip_dialog);
            } else if (levelBean.getReplyCount() == 0) {
                ((EmotionEditText) _$_findCachedViewById(R$id.et_input)).setHint(R.string.credit_edit_reply_deny);
            } else if (levelBean.getReplyCount_times() == levelBean.getReplyCount()) {
                ((EmotionEditText) _$_findCachedViewById(R$id.et_input)).setHint(R.string.credit_edit_reply_no_left);
            } else {
                ((EmotionEditText) _$_findCachedViewById(R$id.et_input)).setHint(R.string.post_comment_reply_hint);
            }
        } else {
            ((EmotionEditText) _$_findCachedViewById(R$id.et_input)).setHint(R.string.post_comment_reply_hint);
        }
        addOnClick();
        initData();
    }

    private final void initData() {
        TextView textView;
        Bundle arguments = getArguments();
        this.topicId = arguments != null ? arguments.getInt("topicId") : 0;
        Bundle arguments2 = getArguments();
        Integer num = null;
        this.videoCommentList = (VideoCommentList) (arguments2 != null ? arguments2.getSerializable("videoCommentList") : null);
        TopicCommentReplyAdapter topicCommentReplyAdapter = this.adapter;
        if (topicCommentReplyAdapter != null) {
            topicCommentReplyAdapter.setLouZhuVideoComment(this.videoCommentList);
        }
        if (!(this.videoCommentList == null || (textView = (TextView) _$_findCachedViewById(R$id.text_reply_num)) == null)) {
            StringBuilder sb = new StringBuilder();
            sb.append(AppUtil.getString(R.string.video_comment_reply));
            VideoCommentList videoCommentList = this.videoCommentList;
            if (videoCommentList != null) {
                num = Integer.valueOf(videoCommentList.getReplyNum());
            }
            sb.append(num);
            textView.setText(sb.toString());
        }
        this.topicReplyHead = new TopicReplyHead(getContext());
        TopicReplyHead topicReplyHead = this.topicReplyHead;
        if (topicReplyHead != null) {
            topicReplyHead.setVideoComment(this.videoCommentList);
        }
        TopicCommentReplyAdapter topicCommentReplyAdapter2 = this.adapter;
        if (topicCommentReplyAdapter2 != null) {
            topicCommentReplyAdapter2.addHeaderView(this.topicReplyHead);
        }
        refresh();
    }

    private final void addOnClick() {
        ((EmotionEditText) _$_findCachedViewById(R$id.et_input)).setOnTouchListener(new View.OnTouchListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicReplyCommentFragment$addOnClick$1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent event) {
                Intrinsics.checkExpressionValueIsNotNull(event, "event");
                if (event.getAction() == 0) {
                    LoginInfo loginInfo = DBUtil.getLoginInfo();
                    Intrinsics.checkExpressionValueIsNotNull(loginInfo, "DBUtil.getLoginInfo()");
                    if (!loginInfo.isLogin()) {
                        LoginActivity.Companion companion = LoginActivity.Companion;
                        FragmentActivity activity = TopicReplyCommentFragment.this.getActivity();
                        if (activity != null) {
                            Intrinsics.checkExpressionValueIsNotNull(activity, "activity!!");
                            companion.startActivity(activity);
                            return true;
                        }
                        Intrinsics.throwNpe();
                        throw null;
                    } else if (!UserPermissionUtil.getInstance().isPermissionEnable(3)) {
                        return true;
                    }
                }
                EmotionEditText et_input = (EmotionEditText) TopicReplyCommentFragment.this._$_findCachedViewById(R$id.et_input);
                Intrinsics.checkExpressionValueIsNotNull(et_input, "et_input");
                et_input.setFocusable(true);
                EmotionEditText et_input2 = (EmotionEditText) TopicReplyCommentFragment.this._$_findCachedViewById(R$id.et_input);
                Intrinsics.checkExpressionValueIsNotNull(et_input2, "et_input");
                et_input2.setFocusableInTouchMode(true);
                return false;
            }
        });
        ((EmotionEditText) _$_findCachedViewById(R$id.et_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicReplyCommentFragment$addOnClick$2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 4) {
                    return false;
                }
                TopicReplyCommentFragment.this.sendCommentReply();
                return true;
            }
        });
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.image_close);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicReplyCommentFragment$addOnClick$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TopicReplyCommentFragment.this.dismiss();
                }
            });
        }
    }

    private final void refresh() {
        this.state = this.GET_LIST_REFRESH;
        this.pageNo = 1;
        requestCommentReplyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadMore() {
        requestCommentReplyList();
    }

    private final boolean isLogin() {
        LoginInfo loginInfo = DBUtil.getLoginInfo();
        Intrinsics.checkExpressionValueIsNotNull(loginInfo, "DBUtil.getLoginInfo()");
        return loginInfo.isLogin();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setReply(VideoCommentList videoCommentList, TextView textView) {
        String str;
        String str2;
        if (videoCommentList != null && videoCommentList.getToMemberId() == 0) {
            VideoCommentList videoCommentList2 = this.videoCommentList;
            if (videoCommentList2 == null || (str2 = videoCommentList2.getName()) == null) {
                str2 = "";
            }
            videoCommentList.setToMemberName(str2);
        }
        if (textView != null) {
            textView.setTextSize(2, 14.0f);
        }
        CharSequence charSequence = null;
        Integer valueOf = videoCommentList != null ? Integer.valueOf(videoCommentList.getToMemberId()) : null;
        VideoCommentList videoCommentList3 = this.videoCommentList;
        if (Intrinsics.areEqual(valueOf, videoCommentList3 != null ? Integer.valueOf(videoCommentList3.getMemberId()) : null)) {
            if (textView != null) {
                textView.setTextColor(getResources().getColor(R.color.text_dark));
            }
            if (textView != null) {
                if (videoCommentList == null || (str = videoCommentList.getContent()) == null) {
                    str = "";
                }
                textView.setText(str);
            }
            if (textView != null) {
                charSequence = textView.getText();
            }
            EmotionUtil.spannableEmoticonFilter(textView, String.valueOf(charSequence));
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("：");
        sb.append(videoCommentList != null ? videoCommentList.getContent() : null);
        String sb2 = sb.toString();
        String[] strArr = new String[2];
        strArr[0] = AppUtil.getString(R.string.video_comment_reply) + ConstantUtils.PLACEHOLDER_STR_ONE;
        if (videoCommentList != null) {
            charSequence = videoCommentList.getToMemberName();
        }
        strArr[1] = charSequence;
        ViewUtil.initTextViewWithSpannableEmotionString(textView, sb2, strArr, new String[]{String.valueOf(getResources().getColor(R.color.text_dark)), String.valueOf(getResources().getColor(R.color.colorAccent))}, new String[]{"14", "14"});
    }

    public final void onItemContentClick(int i, VideoCommentList videoCommentList) {
        if (videoCommentList != null) {
            if (DBUtil.getMemberId() == videoCommentList.getMemberId()) {
                ToastUtil.showCenterToast((int) R.string.post_comment_reply_for_self_tip);
                return;
            }
            int memberId = videoCommentList.getMemberId();
            VideoCommentList videoCommentList2 = this.videoCommentList;
            Integer num = null;
            if (videoCommentList2 == null || memberId != videoCommentList2.getMemberId()) {
                this.replyTitle = AppUtil.getString(R.string.video_comment_reply) + ConstantUtils.PLACEHOLDER_STR_ONE + videoCommentList.getName() + "：";
                ((EmotionEditText) _$_findCachedViewById(R$id.et_input)).setText("");
                ((EmotionEditText) _$_findCachedViewById(R$id.et_input)).setHint(this.replyTitle);
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity!!");
                    showKeyBoard(activity);
                    this.commentType = 3;
                    this.contentReplyMap.clear();
                    HashMap<String, Object> hashMap = this.contentReplyMap;
                    VideoCommentList videoCommentList3 = this.videoCommentList;
                    hashMap.put("commentId", String.valueOf(videoCommentList3 != null ? Integer.valueOf(videoCommentList3.getId()) : null));
                    HashMap<String, Object> hashMap2 = this.contentReplyMap;
                    hashMap2.put("fromUserId", String.valueOf(DBUtil.getMemberId()) + "");
                    HashMap<String, Object> hashMap3 = this.contentReplyMap;
                    hashMap3.put("toUserId", String.valueOf(videoCommentList.getMemberId()) + "");
                    this.contentReplyMap.put("replyType", "2");
                    HashMap<String, Object> hashMap4 = this.contentReplyMap;
                    VideoCommentList videoCommentList4 = this.videoCommentList;
                    if (videoCommentList4 != null) {
                        num = Integer.valueOf(videoCommentList4.getArticleId());
                    }
                    hashMap4.put("articleId", String.valueOf(num));
                    this.contentReplyMap.put("memberId", String.valueOf(videoCommentList.getMemberId()));
                    this.contentReplyMap.put("toUserName", videoCommentList.getName());
                    this.contentReplyMap.put("fromContent", videoCommentList.getContent());
                    this.contentReplyMap.put("type", 2);
                    return;
                }
                Intrinsics.throwNpe();
                throw null;
            }
            this.replyTitle = AppUtil.getString(R.string.video_comment_reply) + ConstantUtils.PLACEHOLDER_STR_ONE + videoCommentList.getName() + "：";
            ((EmotionEditText) _$_findCachedViewById(R$id.et_input)).setText("");
            ((EmotionEditText) _$_findCachedViewById(R$id.et_input)).setHint(this.replyTitle);
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                Intrinsics.checkExpressionValueIsNotNull(activity2, "activity!!");
                showKeyBoard(activity2);
                this.commentType = 2;
                this.contentReplyMap.clear();
                HashMap<String, Object> hashMap5 = this.contentReplyMap;
                VideoCommentList videoCommentList5 = this.videoCommentList;
                hashMap5.put("commentId", String.valueOf(videoCommentList5 != null ? Integer.valueOf(videoCommentList5.getId()) : null));
                HashMap<String, Object> hashMap6 = this.contentReplyMap;
                hashMap6.put("fromUserId", String.valueOf(DBUtil.getMemberId()) + "");
                HashMap<String, Object> hashMap7 = this.contentReplyMap;
                hashMap7.put("toUserId", String.valueOf(videoCommentList.getMemberId()) + "");
                HashMap<String, Object> hashMap8 = this.contentReplyMap;
                VideoCommentList videoCommentList6 = this.videoCommentList;
                if (videoCommentList6 != null) {
                    num = Integer.valueOf(videoCommentList6.getArticleId());
                }
                hashMap8.put("articleId", String.valueOf(num));
                this.contentReplyMap.put("memberId", String.valueOf(videoCommentList.getMemberId()));
                this.contentReplyMap.put("toUserName", videoCommentList.getName());
                this.contentReplyMap.put("fromContent", videoCommentList.getContent());
                this.contentReplyMap.put("type", 3);
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        }
    }

    public final void sendRetryCommentReply(VideoCommentList videoCommentList, int i, String str) {
        if (videoCommentList != null && videoCommentList.getSendStatus() == 4) {
            sendFirstCommentReply();
            videoCommentList.setSendStatus(1);
            this.replySending = true;
            TopicCommentReplyAdapter topicCommentReplyAdapter = this.adapter;
            if (topicCommentReplyAdapter != null) {
                topicCommentReplyAdapter.notifyDataSetChanged();
            }
        }
    }

    public final void sendCommentReply() {
        LoginInfo loginInfo = DBUtil.getLoginInfo();
        Intrinsics.checkExpressionValueIsNotNull(loginInfo, "DBUtil.getLoginInfo()");
        if (!loginInfo.isLogin() || this.videoCommentList == null || !UserPermissionUtil.getInstance().isPermissionEnable(3)) {
            return;
        }
        if (this.replySending) {
            ToastUtil.showCenterToast((int) R.string.post_comment_send_ing_tip);
            return;
        }
        EmotionEditText et_input = (EmotionEditText) _$_findCachedViewById(R$id.et_input);
        Intrinsics.checkExpressionValueIsNotNull(et_input, "et_input");
        String obj = et_input.getText().toString();
        int length = obj.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = obj.charAt(!z ? i : length) <= ' ';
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
        if (CommentCheckUtil.isValid((EmotionEditText) _$_findCachedViewById(R$id.et_input), obj.subSequence(i, length + 1).toString())) {
            if (this.commentType == 1) {
                this.contentReplyMap.clear();
                HashMap<String, Object> hashMap = this.contentReplyMap;
                StringBuilder sb = new StringBuilder();
                VideoCommentList videoCommentList = this.videoCommentList;
                if (videoCommentList != null) {
                    sb.append(String.valueOf(videoCommentList.getId()));
                    sb.append("");
                    hashMap.put("commentId", sb.toString());
                    this.contentReplyMap.put("fromUserId", String.valueOf(DBUtil.getMemberId()) + "");
                    HashMap<String, Object> hashMap2 = this.contentReplyMap;
                    VideoCommentList videoCommentList2 = this.videoCommentList;
                    if (videoCommentList2 != null) {
                        hashMap2.put("toUserId", Integer.valueOf(videoCommentList2.getMemberId()));
                        this.contentReplyMap.put("replyType", 1);
                        HashMap<String, Object> hashMap3 = this.contentReplyMap;
                        StringBuilder sb2 = new StringBuilder();
                        VideoCommentList videoCommentList3 = this.videoCommentList;
                        if (videoCommentList3 != null) {
                            sb2.append(String.valueOf(videoCommentList3.getArticleId()));
                            sb2.append("");
                            hashMap3.put("articleId", sb2.toString());
                            HashMap<String, Object> hashMap4 = this.contentReplyMap;
                            VideoCommentList videoCommentList4 = this.videoCommentList;
                            if (videoCommentList4 != null) {
                                hashMap4.put("fromContent", videoCommentList4.getContent());
                                HashMap<String, Object> hashMap5 = this.contentReplyMap;
                                StringBuilder sb3 = new StringBuilder();
                                VideoCommentList videoCommentList5 = this.videoCommentList;
                                if (videoCommentList5 != null) {
                                    sb3.append(String.valueOf(videoCommentList5.getMemberId()));
                                    sb3.append("");
                                    hashMap5.put("memberId", sb3.toString());
                                    HashMap<String, Object> hashMap6 = this.contentReplyMap;
                                    VideoCommentList videoCommentList6 = this.videoCommentList;
                                    if (videoCommentList6 != null) {
                                        hashMap6.put("toUserName", videoCommentList6.getName());
                                        this.contentReplyMap.put("type", 3);
                                    } else {
                                        Intrinsics.throwNpe();
                                        throw null;
                                    }
                                } else {
                                    Intrinsics.throwNpe();
                                    throw null;
                                }
                            } else {
                                Intrinsics.throwNpe();
                                throw null;
                            }
                        } else {
                            Intrinsics.throwNpe();
                            throw null;
                        }
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
            buildTempComment(String.valueOf(this.contentReplyMap.get("toUserId")), String.valueOf(this.contentReplyMap.get("fromContent")), String.valueOf(this.contentReplyMap.get("toUserName")));
            sendFirstCommentReply();
        }
    }

    private final void buildTempComment(String str, String str2, String str3) {
        this.replySending = true;
        VideoCommentList videoCommentList = new VideoCommentList();
        videoCommentList.setSendStatus(1);
        this.tempCommentId--;
        videoCommentList.setId(this.tempCommentId);
        VideoCommentList videoCommentList2 = this.videoCommentList;
        videoCommentList.setCommentId(videoCommentList2 != null ? videoCommentList2.getId() : 0);
        videoCommentList.setMemberId(DBUtil.getMemberId());
        videoCommentList.setToMemberId(str != null ? Integer.parseInt(str) : 0);
        VideoCommentList videoCommentList3 = this.videoCommentList;
        videoCommentList.setArticleId(videoCommentList3 != null ? videoCommentList3.getArticleId() : 0);
        videoCommentList.setFromContent(str2);
        VideoCommentList videoCommentList4 = this.videoCommentList;
        videoCommentList.setMemberId(videoCommentList4 != null ? videoCommentList4.getMemberId() : 0);
        videoCommentList.setToMemberName(str3);
        EmotionEditText et_input = (EmotionEditText) _$_findCachedViewById(R$id.et_input);
        Intrinsics.checkExpressionValueIsNotNull(et_input, "et_input");
        String obj = et_input.getText().toString();
        int length = obj.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = obj.charAt(!z ? i : length) <= ' ';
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
        videoCommentList.setContent(obj.subSequence(i, length + 1).toString());
        videoCommentList.setSendStatus(0);
        videoCommentList.setCreateTime(AppUtil.getString(R.string.post_comment_recent));
        UserInfo userInfo = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo, "DBUtil.getUserInfo()");
        videoCommentList.setName(userInfo.getName());
        UserInfo userInfo2 = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "DBUtil.getUserInfo()");
        videoCommentList.setAvatar(userInfo2.getAvatar());
        TopicCommentReplyAdapter topicCommentReplyAdapter = this.adapter;
        if (topicCommentReplyAdapter != null) {
            topicCommentReplyAdapter.addData(0, (int) videoCommentList);
        }
        AppUtil.recyclerViewScroll((RecyclerView) _$_findCachedViewById(R$id.recyclerView), 0, 0, 100);
        TopicReplyHead topicReplyHead = this.topicReplyHead;
        if (topicReplyHead != null) {
            topicReplyHead.showNoData(false);
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recyclerView);
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        ((EmotionEditText) _$_findCachedViewById(R$id.et_input)).setText("");
    }

    private final void sendFirstCommentReply() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TopicCommentReplyAdapter topicCommentReplyAdapter = this.adapter;
        String str = null;
        VideoCommentList item = topicCommentReplyAdapter != null ? topicCommentReplyAdapter.getItem(0) : null;
        if (item != null) {
            Intrinsics.checkExpressionValueIsNotNull(item, "adapter?.getItem(0)!!");
            String decodeResponse = AppSecretUtil.decodeResponse(item.getContent());
            VideoCommentList videoCommentList = this.videoCommentList;
            linkedHashMap.put("articleId", videoCommentList != null ? Integer.valueOf(videoCommentList.getArticleId()) : null);
            linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
            linkedHashMap.put("content", decodeResponse);
            linkedHashMap.put("type", this.contentReplyMap.get("type"));
            linkedHashMap.put("commentType", 3);
            int i = this.commentType;
            if (i == 3 || i == 2) {
                linkedHashMap.put("commentId", this.contentReplyMap.get("commentId"));
                linkedHashMap.put("toMemberId", this.contentReplyMap.get("memberId"));
                linkedHashMap.put("fromContent", this.contentReplyMap.get("fromContent"));
            } else if (i == 1) {
                VideoCommentList videoCommentList2 = this.videoCommentList;
                linkedHashMap.put("commentId", videoCommentList2 != null ? Integer.valueOf(videoCommentList2.getId()) : null);
                VideoCommentList videoCommentList3 = this.videoCommentList;
                linkedHashMap.put("toMemberId", videoCommentList3 != null ? Integer.valueOf(videoCommentList3.getMemberId()) : null);
                VideoCommentList videoCommentList4 = this.videoCommentList;
                if (videoCommentList4 != null) {
                    str = videoCommentList4.getContent();
                }
                linkedHashMap.put("fromContent", str);
            }
            sendTopicComment(linkedHashMap);
            return;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    public final void showKeyBoard(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Object systemService = activity.getApplicationContext().getSystemService("input_method");
        if (systemService != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            View currentFocus = activity.getCurrentFocus();
            if (currentFocus != null) {
                inputMethodManager.showSoftInput(currentFocus, 1);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
    }

    private final void requestCommentReplyList() {
        TopicCommentReplyAdapter topicCommentReplyAdapter;
        List<VideoCommentList> data;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
        linkedHashMap.put("articleId", Integer.valueOf(this.topicId));
        VideoCommentList videoCommentList = this.videoCommentList;
        linkedHashMap.put("commentId", videoCommentList != null ? Integer.valueOf(videoCommentList.getId()) : null);
        linkedHashMap.put(Ad.TYPE_START, Integer.valueOf((this.state != this.GET_LIST_LOAD || (topicCommentReplyAdapter = this.adapter) == null || (data = topicCommentReplyAdapter.getData()) == null) ? 0 : data.size()));
        linkedHashMap.put(RequestParams.PAGE_SIZE, Integer.valueOf(this.pageSize));
        TopicReplyHead topicReplyHead = this.topicReplyHead;
        if (topicReplyHead != null) {
            topicReplyHead.showNoData(false);
        }
        ApiImplService.Companion.getApiImplService().requestTopicCommentReply(linkedHashMap).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<ArrayList<VideoCommentList>>() { // from class: com.one.tomato.mvp.ui.topic.view.TopicReplyCommentFragment$requestCommentReplyList$1
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
                r4 = r3.this$0.topicReplyHead;
             */
            /* JADX WARN: Code restructure failed: missing block: B:32:0x008e, code lost:
                r4 = r3.this$0.adapter;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onResult(ArrayList<VideoCommentList> arrayList) {
                int i;
                int i2;
                int i3;
                int i4;
                TopicCommentReplyAdapter topicCommentReplyAdapter2;
                TopicReplyHead topicReplyHead2;
                int i5;
                int i6;
                int i7;
                TopicCommentReplyAdapter topicCommentReplyAdapter3;
                TopicCommentReplyAdapter topicCommentReplyAdapter4;
                int i8;
                TopicCommentReplyAdapter topicCommentReplyAdapter5;
                TopicCommentReplyAdapter topicCommentReplyAdapter6;
                boolean z = true;
                if (arrayList == null || arrayList.isEmpty()) {
                    i = TopicReplyCommentFragment.this.state;
                    i2 = TopicReplyCommentFragment.this.GET_LIST_REFRESH;
                    if (i == i2 && topicReplyHead2 != null) {
                        topicReplyHead2.showNoData(true);
                    }
                    i3 = TopicReplyCommentFragment.this.state;
                    i4 = TopicReplyCommentFragment.this.GET_LIST_LOAD;
                    if (i3 == i4 && topicCommentReplyAdapter2 != null) {
                        topicCommentReplyAdapter2.loadMoreEnd();
                        return;
                    }
                    return;
                }
                i5 = TopicReplyCommentFragment.this.state;
                i6 = TopicReplyCommentFragment.this.GET_LIST_REFRESH;
                if (i5 == i6) {
                    TopicReplyCommentFragment.this.pageNo = 2;
                    topicCommentReplyAdapter6 = TopicReplyCommentFragment.this.adapter;
                    if (topicCommentReplyAdapter6 != null) {
                        topicCommentReplyAdapter6.setNewData(arrayList);
                    }
                } else {
                    TopicReplyCommentFragment topicReplyCommentFragment = TopicReplyCommentFragment.this;
                    i8 = topicReplyCommentFragment.pageNo;
                    topicReplyCommentFragment.pageNo = i8 + 1;
                    topicCommentReplyAdapter5 = TopicReplyCommentFragment.this.adapter;
                    if (topicCommentReplyAdapter5 != null) {
                        topicCommentReplyAdapter5.addData((Collection) arrayList);
                    }
                }
                int size = arrayList.size();
                i7 = TopicReplyCommentFragment.this.pageSize;
                if (size < i7) {
                    z = false;
                }
                if (z) {
                    topicCommentReplyAdapter4 = TopicReplyCommentFragment.this.adapter;
                    if (topicCommentReplyAdapter4 != null) {
                        topicCommentReplyAdapter4.loadMoreComplete();
                        return;
                    }
                    return;
                }
                topicCommentReplyAdapter3 = TopicReplyCommentFragment.this.adapter;
                if (topicCommentReplyAdapter3 != null) {
                    topicCommentReplyAdapter3.loadMoreEnd();
                }
            }
        });
    }

    private final void sendTopicComment(Map<String, Object> map) {
        ApiImplService.Companion.getApiImplService().saveTopicComment(map).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<Object>() { // from class: com.one.tomato.mvp.ui.topic.view.TopicReplyCommentFragment$sendTopicComment$1
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResult(Object obj) {
                TopicCommentReplyAdapter topicCommentReplyAdapter;
                TopicCommentReplyAdapter topicCommentReplyAdapter2;
                topicCommentReplyAdapter = TopicReplyCommentFragment.this.adapter;
                VideoCommentList item = topicCommentReplyAdapter != null ? topicCommentReplyAdapter.getItem(0) : null;
                if (item != null) {
                    item.setSendStatus(2);
                }
                topicCommentReplyAdapter2 = TopicReplyCommentFragment.this.adapter;
                if (topicCommentReplyAdapter2 != null) {
                    topicCommentReplyAdapter2.refreshNotifyItemChanged(0);
                }
                TopicReplyCommentFragment.this.replySending = false;
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                TopicCommentReplyAdapter topicCommentReplyAdapter;
                TopicCommentReplyAdapter topicCommentReplyAdapter2;
                topicCommentReplyAdapter = TopicReplyCommentFragment.this.adapter;
                VideoCommentList item = topicCommentReplyAdapter != null ? topicCommentReplyAdapter.getItem(0) : null;
                if (item != null) {
                    item.setSendStatus(4);
                }
                topicCommentReplyAdapter2 = TopicReplyCommentFragment.this.adapter;
                if (topicCommentReplyAdapter2 != null) {
                    topicCommentReplyAdapter2.refreshNotifyItemChanged(0);
                }
                TopicReplyCommentFragment.this.replySending = false;
            }
        });
    }
}
