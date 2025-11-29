package com.one.tomato.mvp.ui.cinema.view;

import android.content.Context;
import android.content.Intent;
import android.support.v4.app.Fragment;
import android.support.v4.content.ContextCompat;
import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.luck.picture.lib.widget.PreviewViewPager;
import com.one.tomato.R$id;
import com.one.tomato.entity.BaseResponse;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.PostList;
import com.one.tomato.entity.db.LoginInfo;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.cinema.controll.CinemaVideoManger;
import com.one.tomato.mvp.ui.login.view.LoginActivity;
import com.one.tomato.mvp.ui.papa.adapter.PaPaTabAdapter;
import com.one.tomato.thirdpart.emotion.EmotionEditText;
import com.one.tomato.thirdpart.emotion.EmotionUtil;
import com.one.tomato.thirdpart.emotion.PostKeyboard;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.DisplayMetricsUtils;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.PagerSlidingTabUtil;
import com.one.tomato.utils.PostUtils;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.UserInfoManager;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.one.tomato.widget.PagerSlidingTabStrip;
import com.sj.emoji.EmojiBean;
import com.slzhibo.library.utils.ConstantUtils;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sj.keyboard.data.EmoticonEntity;
import sj.keyboard.interfaces.EmoticonClickListener;

/* compiled from: CinemaDetailActivity.kt */
/* loaded from: classes3.dex */
public final class CinemaDetailActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private CinemaDetailCommentFragment cinemaDetailCommentFragment;
    private CinemaDetailInfoFragment cinemaDetailInfoFragment;
    private EmotionEditText et_input;
    private PaPaTabAdapter fragmentAdapter;
    private ImageView iv_choose_img;
    private ImageView iv_emotion;
    private int postId;
    private PostList postList;
    private List<Fragment> tabFragment = new ArrayList();
    private final List<String> tabString;
    private CinemaVideoManger videoManager;

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_cinema_detail;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    public CinemaDetailActivity() {
        List<String> mutableListOf;
        mutableListOf = CollectionsKt__CollectionsKt.mutableListOf(AppUtil.getString(R.string.cinema_detail_tab_info), AppUtil.getString(R.string.cinema_detail_tab_comment));
        this.tabString = mutableListOf;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final EmotionEditText getEt_input() {
        return this.et_input;
    }

    /* compiled from: CinemaDetailActivity.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startAct(Context context, int i) {
            Intent intent = new Intent(context, CinemaDetailActivity.class);
            intent.putExtra("postId", i);
            if (context != null) {
                context.startActivity(intent);
            }
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        initVideo();
        initKeyboard();
        addClick();
        Intent intent = getIntent();
        this.postId = intent != null ? intent.getIntExtra("postId", 0) : 0;
        this.cinemaDetailInfoFragment = CinemaDetailInfoFragment.Companion.getInstance(this.postId);
        this.cinemaDetailCommentFragment = CinemaDetailCommentFragment.Companion.getInstance(this.postId);
        List<Fragment> list = this.tabFragment;
        CinemaDetailInfoFragment cinemaDetailInfoFragment = this.cinemaDetailInfoFragment;
        if (cinemaDetailInfoFragment != null) {
            list.add(cinemaDetailInfoFragment);
            List<Fragment> list2 = this.tabFragment;
            CinemaDetailCommentFragment cinemaDetailCommentFragment = this.cinemaDetailCommentFragment;
            if (cinemaDetailCommentFragment != null) {
                list2.add(cinemaDetailCommentFragment);
                this.fragmentAdapter = new PaPaTabAdapter(getSupportFragmentManager(), this.tabFragment, this.tabString);
                PreviewViewPager viewpager = (PreviewViewPager) _$_findCachedViewById(R$id.viewpager);
                Intrinsics.checkExpressionValueIsNotNull(viewpager, "viewpager");
                viewpager.setAdapter(this.fragmentAdapter);
                PreviewViewPager viewpager2 = (PreviewViewPager) _$_findCachedViewById(R$id.viewpager);
                Intrinsics.checkExpressionValueIsNotNull(viewpager2, "viewpager");
                viewpager2.setOffscreenPageLimit(this.tabFragment.size());
                PreviewViewPager viewpager3 = (PreviewViewPager) _$_findCachedViewById(R$id.viewpager);
                Intrinsics.checkExpressionValueIsNotNull(viewpager3, "viewpager");
                viewpager3.setCurrentItem(0);
                ((PagerSlidingTabStrip) _$_findCachedViewById(R$id.tab_layout)).setViewPager((PreviewViewPager) _$_findCachedViewById(R$id.viewpager));
                PagerSlidingTabUtil.setAllTabsValue(getMContext(), (PagerSlidingTabStrip) _$_findCachedViewById(R$id.tab_layout), false, true);
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        requestData();
    }

    private final void initVideo() {
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_video_bg);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) (relativeLayout != null ? relativeLayout.getLayoutParams() : null);
        if (layoutParams != null) {
            layoutParams.width = -1;
        }
        if (layoutParams != null) {
            layoutParams.height = (int) DisplayMetricsUtils.get16To9Height();
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.relate_video_bg);
        if (relativeLayout2 != null) {
            relativeLayout2.setLayoutParams(layoutParams);
        }
        this.videoManager = new CinemaVideoManger();
        RelativeLayout relativeLayout3 = (RelativeLayout) _$_findCachedViewById(R$id.relate_video_bg);
        if (relativeLayout3 != null) {
            relativeLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$initVideo$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CinemaVideoManger cinemaVideoManger;
                    CinemaVideoManger cinemaVideoManger2;
                    PostList postList;
                    FrameLayout frameLayout = (FrameLayout) CinemaDetailActivity.this._$_findCachedViewById(R$id.fram_ijkplay_view);
                    if (frameLayout != null) {
                        postList = CinemaDetailActivity.this.postList;
                        frameLayout.setTag(R.id.video_list_item_id, postList);
                    }
                    cinemaVideoManger = CinemaDetailActivity.this.videoManager;
                    if (cinemaVideoManger != null) {
                        cinemaVideoManger.recoverInitPlay(CinemaDetailActivity.this);
                    }
                    cinemaVideoManger2 = CinemaDetailActivity.this.videoManager;
                    if (cinemaVideoManger2 != null) {
                        cinemaVideoManger2.pressPostVideoPlay((ImageView) CinemaDetailActivity.this._$_findCachedViewById(R$id.image_video_cove), (FrameLayout) CinemaDetailActivity.this._$_findCachedViewById(R$id.fram_ijkplay_view), (ImageView) CinemaDetailActivity.this._$_findCachedViewById(R$id.image_video_play), (TextView) CinemaDetailActivity.this._$_findCachedViewById(R$id.tv_video_time), "帖子詳情");
                    }
                }
            });
        }
    }

    private final void initKeyboard() {
        RelativeLayout rl_comment;
        PostKeyboard postKeyboard = (PostKeyboard) _$_findCachedViewById(R$id.post_keyboard);
        if (postKeyboard != null) {
            postKeyboard.setAdapter(EmotionUtil.getCommonAdapter(this, new EmoticonClickListener<Object>() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$initKeyboard$1
                @Override // sj.keyboard.interfaces.EmoticonClickListener
                public void onEmoticonClick(Object obj, int i, boolean z) {
                    String str;
                    Editable editable = null;
                    EmotionEditText emotionEditText = null;
                    if (z) {
                        PostKeyboard postKeyboard2 = (PostKeyboard) CinemaDetailActivity.this._$_findCachedViewById(R$id.post_keyboard);
                        if (postKeyboard2 != null) {
                            emotionEditText = postKeyboard2.getEtChat();
                        }
                        EmotionUtil.delClick(emotionEditText);
                    } else if (obj != null) {
                        if (obj instanceof EmojiBean) {
                            str = ((EmojiBean) obj).emoji;
                        } else if (obj instanceof EmoticonEntity) {
                            str = ((EmoticonEntity) obj).getContent();
                        } else {
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            EmotionEditText et_input = CinemaDetailActivity.this.getEt_input();
                            int selectionStart = et_input != null ? et_input.getSelectionStart() : 0;
                            EmotionEditText et_input2 = CinemaDetailActivity.this.getEt_input();
                            if (et_input2 != null) {
                                editable = et_input2.getText();
                            }
                            if (editable != null) {
                                editable.insert(selectionStart, str);
                            }
                        }
                    }
                }
            }));
        }
        PostKeyboard postKeyboard2 = (PostKeyboard) _$_findCachedViewById(R$id.post_keyboard);
        ImageView imageView = null;
        this.iv_emotion = postKeyboard2 != null ? postKeyboard2.getIv_emotion() : null;
        ImageView imageView2 = this.iv_emotion;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        PostKeyboard postKeyboard3 = (PostKeyboard) _$_findCachedViewById(R$id.post_keyboard);
        this.et_input = postKeyboard3 != null ? postKeyboard3.getEtChat() : null;
        PostKeyboard postKeyboard4 = (PostKeyboard) _$_findCachedViewById(R$id.post_keyboard);
        if (postKeyboard4 != null) {
            imageView = postKeyboard4.getIv_choose_img();
        }
        this.iv_choose_img = imageView;
        ImageView imageView3 = this.iv_choose_img;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        PostKeyboard postKeyboard5 = (PostKeyboard) _$_findCachedViewById(R$id.post_keyboard);
        if (!(postKeyboard5 == null || (rl_comment = postKeyboard5.getRl_comment()) == null)) {
            rl_comment.setVisibility(8);
        }
        PostKeyboard postKeyboard6 = (PostKeyboard) _$_findCachedViewById(R$id.post_keyboard);
        if (postKeyboard6 != null) {
            postKeyboard6.getIv_comment_tip();
        }
        PostKeyboard postKeyboard7 = (PostKeyboard) _$_findCachedViewById(R$id.post_keyboard);
        if (postKeyboard7 != null) {
            postKeyboard7.getTv_comment_bottom_num();
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.post_detail_bottom_bar);
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        EmotionEditText emotionEditText = this.et_input;
        if (emotionEditText != null) {
            emotionEditText.setHint(R.string.post_comment_hint_text);
        }
        EmotionEditText emotionEditText2 = this.et_input;
        if (emotionEditText2 != null) {
            emotionEditText2.setOnTouchListener(new View.OnTouchListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$initKeyboard$2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent event) {
                    Context mContext;
                    Intrinsics.checkExpressionValueIsNotNull(event, "event");
                    if (event.getAction() == 0) {
                        LoginInfo loginInfo = DBUtil.getLoginInfo();
                        Intrinsics.checkExpressionValueIsNotNull(loginInfo, "DBUtil.getLoginInfo()");
                        if (!loginInfo.isLogin()) {
                            LoginActivity.Companion companion = LoginActivity.Companion;
                            mContext = CinemaDetailActivity.this.getMContext();
                            if (mContext != null) {
                                companion.startActivity(mContext);
                                return true;
                            }
                            Intrinsics.throwNpe();
                            throw null;
                        }
                    }
                    EmotionEditText et_input = CinemaDetailActivity.this.getEt_input();
                    if (et_input != null) {
                        et_input.setFocusable(true);
                    }
                    EmotionEditText et_input2 = CinemaDetailActivity.this.getEt_input();
                    if (et_input2 == null) {
                        return false;
                    }
                    et_input2.setFocusableInTouchMode(true);
                    return false;
                }
            });
        }
        EmotionEditText emotionEditText3 = this.et_input;
        if (emotionEditText3 != null) {
            emotionEditText3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$initKeyboard$3
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    CinemaDetailCommentFragment cinemaDetailCommentFragment;
                    if (i != 4) {
                        return false;
                    }
                    cinemaDetailCommentFragment = CinemaDetailActivity.this.cinemaDetailCommentFragment;
                    if (cinemaDetailCommentFragment != null) {
                        cinemaDetailCommentFragment.sendComment(CinemaDetailActivity.this.getEt_input(), (PostKeyboard) CinemaDetailActivity.this._$_findCachedViewById(R$id.post_keyboard));
                    }
                    PreviewViewPager previewViewPager = (PreviewViewPager) CinemaDetailActivity.this._$_findCachedViewById(R$id.viewpager);
                    if (previewViewPager != null) {
                        previewViewPager.setCurrentItem(1);
                    }
                    return true;
                }
            });
        }
    }

    private final void addClick() {
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.image_back);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$addClick$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CinemaDetailActivity.this.onBackPressed();
                }
            });
        }
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_video_reward);
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$addClick$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PostList postList;
                    PostUtils postUtils = PostUtils.INSTANCE;
                    postList = CinemaDetailActivity.this.postList;
                    postUtils.copyShare(String.valueOf(postList != null ? Integer.valueOf(postList.getId()) : null), 1);
                }
            });
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.relate_video_collect);
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$addClick$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PostList postList;
                    PostList postList2;
                    PostList postList3;
                    postList = CinemaDetailActivity.this.postList;
                    if (postList != null) {
                        postList2 = CinemaDetailActivity.this.postList;
                        if (postList2 == null) {
                            Intrinsics.throwNpe();
                            throw null;
                        } else if (AppUtil.isFastClick(postList2.getId(), ConstantUtils.MAX_ITEM_NUM)) {
                            ToastUtil.showCenterToast((int) R.string.post_fast_click_tip);
                        } else {
                            CinemaDetailActivity cinemaDetailActivity = CinemaDetailActivity.this;
                            postList3 = cinemaDetailActivity.postList;
                            cinemaDetailActivity.collect(postList3);
                        }
                    }
                }
            });
        }
        RelativeLayout relativeLayout3 = (RelativeLayout) _$_findCachedViewById(R$id.relate_video_zan);
        if (relativeLayout3 != null) {
            relativeLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$addClick$4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PostList postList;
                    PostList postList2;
                    PostList postList3;
                    PostList postList4;
                    PostList postList5;
                    PostList postList6;
                    PostList postList7;
                    Context mContext;
                    PostList postList8;
                    PostList postList9;
                    PostList postList10;
                    PostList postList11;
                    PostList postList12;
                    PostList postList13;
                    PostList postList14;
                    PostList postList15;
                    PostList postList16;
                    PostList postList17;
                    postList = CinemaDetailActivity.this.postList;
                    if (postList != null) {
                        postList2 = CinemaDetailActivity.this.postList;
                        if (postList2 == null) {
                            Intrinsics.throwNpe();
                            throw null;
                        } else if (AppUtil.isFastClick(postList2.getId(), ConstantUtils.MAX_ITEM_NUM)) {
                            ToastUtil.showCenterToast((int) R.string.post_fast_click_tip);
                        } else {
                            CinemaDetailActivity cinemaDetailActivity = CinemaDetailActivity.this;
                            postList3 = cinemaDetailActivity.postList;
                            cinemaDetailActivity.thumbUp(postList3);
                            postList4 = CinemaDetailActivity.this.postList;
                            if (postList4 == null || postList4.getIsThumbUp() != 0) {
                                postList5 = CinemaDetailActivity.this.postList;
                                if (postList5 != null) {
                                    if (postList5.getGoodNum() > 0) {
                                        postList10 = CinemaDetailActivity.this.postList;
                                        if (postList10 != null) {
                                            postList11 = CinemaDetailActivity.this.postList;
                                            if (postList11 != null) {
                                                postList10.setGoodNum(postList11.getGoodNum() - 1);
                                            } else {
                                                Intrinsics.throwNpe();
                                                throw null;
                                            }
                                        } else {
                                            Intrinsics.throwNpe();
                                            throw null;
                                        }
                                    }
                                    postList6 = CinemaDetailActivity.this.postList;
                                    if (postList6 != null) {
                                        if (postList6.getGoodNum() >= 10000) {
                                            TextView textView = (TextView) CinemaDetailActivity.this._$_findCachedViewById(R$id.text_video_zan);
                                            if (textView != null) {
                                                StringBuilder sb = new StringBuilder();
                                                postList9 = CinemaDetailActivity.this.postList;
                                                if (postList9 != null) {
                                                    sb.append(FormatUtil.formatOne(Double.valueOf(postList9.getGoodNum() / ConstantUtils.MAX_ITEM_NUM)));
                                                    sb.append((char) 19975);
                                                    textView.setText(sb.toString());
                                                } else {
                                                    Intrinsics.throwNpe();
                                                    throw null;
                                                }
                                            }
                                        } else {
                                            TextView textView2 = (TextView) CinemaDetailActivity.this._$_findCachedViewById(R$id.text_video_zan);
                                            if (textView2 != null) {
                                                postList8 = CinemaDetailActivity.this.postList;
                                                if (postList8 != null) {
                                                    textView2.setText(String.valueOf(postList8.getGoodNum()));
                                                } else {
                                                    Intrinsics.throwNpe();
                                                    throw null;
                                                }
                                            }
                                        }
                                        postList7 = CinemaDetailActivity.this.postList;
                                        if (postList7 != null) {
                                            postList7.setIsThumbUp(0);
                                            ImageView imageView2 = (ImageView) CinemaDetailActivity.this._$_findCachedViewById(R$id.image_video_zan);
                                            if (imageView2 != null) {
                                                mContext = CinemaDetailActivity.this.getMContext();
                                                if (mContext != null) {
                                                    imageView2.setImageDrawable(ContextCompat.getDrawable(mContext, R.drawable.icon_new_post_zan));
                                                } else {
                                                    Intrinsics.throwNpe();
                                                    throw null;
                                                }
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
                                postList12 = CinemaDetailActivity.this.postList;
                                if (postList12 != null) {
                                    postList12.setIsThumbUp(1);
                                    postList13 = CinemaDetailActivity.this.postList;
                                    if (postList13 != null) {
                                        postList14 = CinemaDetailActivity.this.postList;
                                        if (postList14 != null) {
                                            postList13.setGoodNum(postList14.getGoodNum() + 1);
                                            postList15 = CinemaDetailActivity.this.postList;
                                            if (postList15 != null) {
                                                if (postList15.getGoodNum() >= 10000) {
                                                    TextView textView3 = (TextView) CinemaDetailActivity.this._$_findCachedViewById(R$id.text_video_zan);
                                                    if (textView3 != null) {
                                                        StringBuilder sb2 = new StringBuilder();
                                                        postList17 = CinemaDetailActivity.this.postList;
                                                        if (postList17 != null) {
                                                            sb2.append(FormatUtil.formatOne(Double.valueOf(postList17.getGoodNum() / ConstantUtils.MAX_ITEM_NUM)));
                                                            sb2.append((char) 19975);
                                                            textView3.setText(sb2.toString());
                                                        } else {
                                                            Intrinsics.throwNpe();
                                                            throw null;
                                                        }
                                                    }
                                                } else {
                                                    TextView textView4 = (TextView) CinemaDetailActivity.this._$_findCachedViewById(R$id.text_video_zan);
                                                    if (textView4 != null) {
                                                        postList16 = CinemaDetailActivity.this.postList;
                                                        if (postList16 != null) {
                                                            textView4.setText(String.valueOf(postList16.getGoodNum()));
                                                        } else {
                                                            Intrinsics.throwNpe();
                                                            throw null;
                                                        }
                                                    }
                                                }
                                                ImageView imageView3 = (ImageView) CinemaDetailActivity.this._$_findCachedViewById(R$id.image_video_zan);
                                                if (imageView3 != null) {
                                                    imageView3.setImageResource(R.drawable.icon_new_post_zan_ok);
                                                    return;
                                                }
                                                return;
                                            }
                                            Intrinsics.throwNpe();
                                            throw null;
                                        }
                                        Intrinsics.throwNpe();
                                        throw null;
                                    }
                                    Intrinsics.throwNpe();
                                    throw null;
                                }
                                Intrinsics.throwNpe();
                                throw null;
                            }
                        }
                    }
                }
            });
        }
        RelativeLayout relativeLayout4 = (RelativeLayout) _$_findCachedViewById(R$id.relate_video_conmment);
        if (relativeLayout4 != null) {
            relativeLayout4.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$addClick$5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PreviewViewPager previewViewPager = (PreviewViewPager) CinemaDetailActivity.this._$_findCachedViewById(R$id.viewpager);
                    if (previewViewPager != null) {
                        previewViewPager.setCurrentItem(1);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setViewData() {
        String str;
        ImageView imageView;
        String str2;
        Context mContext = getMContext();
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.image_video_cove);
        PostList postList = this.postList;
        ImageLoaderUtil.loadRecyclerThumbImageNoCrop(mContext, imageView2, new ImageBean(postList != null ? postList.getSecVideoCover() : null));
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_video_time);
        if (textView != null) {
            PostList postList2 = this.postList;
            if (postList2 == null || (str2 = postList2.getVideoTime()) == null) {
                str2 = "";
            }
            textView.setText(str2);
        }
        PostList postList3 = this.postList;
        Integer valueOf = postList3 != null ? Integer.valueOf(postList3.getIsThumbUp()) : null;
        if (valueOf == null || valueOf.intValue() == 0) {
            ImageView imageView3 = (ImageView) _$_findCachedViewById(R$id.image_video_zan);
            if (imageView3 != null) {
                Context mContext2 = getMContext();
                if (mContext2 != null) {
                    imageView3.setImageDrawable(ContextCompat.getDrawable(mContext2, R.drawable.icon_new_post_zan));
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        } else if (valueOf.intValue() == 1 && (imageView = (ImageView) _$_findCachedViewById(R$id.image_video_zan)) != null) {
            imageView.setImageResource(R.drawable.icon_new_post_zan_ok);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.text_video_zan);
        int i = 0;
        if (textView2 != null) {
            PostList postList4 = this.postList;
            textView2.setText(String.valueOf(postList4 != null ? postList4.getGoodNum() : 0));
        }
        PostList postList5 = this.postList;
        if (postList5 == null || postList5.getIsFavor() != 1) {
            TextView textView3 = (TextView) _$_findCachedViewById(R$id.text_video_collect);
            if (textView3 != null) {
                textView3.setText(AppUtil.getString(R.string.post_collect));
            }
            ImageView imageView4 = (ImageView) _$_findCachedViewById(R$id.image_video_collect);
            if (imageView4 != null) {
                Context mContext3 = getMContext();
                if (mContext3 != null) {
                    imageView4.setImageDrawable(ContextCompat.getDrawable(mContext3, R.drawable.icon_new_post_video_collect));
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        } else {
            ImageView imageView5 = (ImageView) _$_findCachedViewById(R$id.image_video_collect);
            if (imageView5 != null) {
                imageView5.setImageResource(R.drawable.icon_post_collected);
            }
            TextView textView4 = (TextView) _$_findCachedViewById(R$id.text_video_collect);
            if (textView4 != null) {
                textView4.setText(AppUtil.getString(R.string.post_collect_s));
            }
        }
        TextView textView5 = (TextView) _$_findCachedViewById(R$id.text_video_reward);
        if (textView5 != null) {
            PostList postList6 = this.postList;
            if (postList6 == null || (str = postList6.getShareTimes()) == null) {
                str = "0";
            }
            textView5.setText(str);
        }
        TextView textView6 = (TextView) _$_findCachedViewById(R$id.text_video_conmment_num);
        if (textView6 != null) {
            PostList postList7 = this.postList;
            if (postList7 != null) {
                i = postList7.getCommentTimes();
            }
            textView6.setText(String.valueOf(i));
        }
        CinemaDetailInfoFragment cinemaDetailInfoFragment = this.cinemaDetailInfoFragment;
        if (cinemaDetailInfoFragment != null) {
            cinemaDetailInfoFragment.setPostData(this.postList);
        }
        CinemaDetailCommentFragment cinemaDetailCommentFragment = this.cinemaDetailCommentFragment;
        if (cinemaDetailCommentFragment != null) {
            cinemaDetailCommentFragment.setPostData(this.postList);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        CinemaVideoManger cinemaVideoManger = this.videoManager;
        if (cinemaVideoManger != null) {
            cinemaVideoManger.activityOnStop();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        CinemaVideoManger cinemaVideoManger = this.videoManager;
        if (cinemaVideoManger != null) {
            cinemaVideoManger.activityOnResume();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CinemaVideoManger cinemaVideoManger = this.videoManager;
        if (cinemaVideoManger != null) {
            cinemaVideoManger.onReleaseVideoManger();
        }
    }

    private final void requestData() {
        ApiImplService.Companion.getApiImplService().requestCinemaInfo(this.postId, DBUtil.getMemberId()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new Consumer<Disposable>() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$requestData$1
            public final void accept(Disposable disposable) {
                CinemaDetailActivity.this.showDialog();
            }
        }).subscribe(new ApiDisposableObserver<PostList>() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$requestData$2
            public void onResult(PostList postList) {
                CinemaDetailActivity.this.dismissDialog();
                CinemaDetailActivity.this.postList = postList;
                CinemaDetailActivity.this.setViewData();
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                CinemaDetailActivity.this.dismissDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void thumbUp(PostList postList) {
        if (postList != null) {
            ApiImplService.Companion.getApiImplService().faverPost(DBUtil.getMemberId(), postList.getId()).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<Object>() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$thumbUp$1$1
                @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
                public void onResult(Object obj) {
                }

                @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
                public void onResultError(ResponseThrowable responseThrowable) {
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void collect(final PostList postList) {
        if (postList != null) {
            ApiImplService.Companion.getApiImplService().postCollect(DBUtil.getMemberId(), postList.getId()).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).doOnSubscribe(new Consumer<Disposable>(postList) { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$collect$$inlined$also$lambda$1
                public final void accept(Disposable disposable) {
                    CinemaDetailActivity.this.showWaitingDialog();
                }
            }).subscribe(new Consumer<BaseResponse<Object>>() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$collect$$inlined$also$lambda$2
                public final void accept(BaseResponse<Object> baseResponse) {
                    Context mContext;
                    CinemaDetailActivity.this.hideWaitingDialog();
                    if (baseResponse instanceof BaseResponse) {
                        if (postList.getIsFavor() == 1) {
                            postList.setIsFavor(0);
                            UserInfoManager.setFavorCount(false);
                            ToastUtil.showCenterToast((int) R.string.post_collect_cancel);
                        } else {
                            postList.setIsFavor(1);
                            UserInfoManager.setFavorCount(true);
                            ToastUtil.showCenterToast((int) R.string.post_collect_success);
                        }
                        if (postList.getIsFavor() == 1) {
                            ImageView imageView = (ImageView) CinemaDetailActivity.this._$_findCachedViewById(R$id.image_video_collect);
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.icon_post_collected);
                            }
                            TextView textView = (TextView) CinemaDetailActivity.this._$_findCachedViewById(R$id.text_video_collect);
                            if (textView != null) {
                                textView.setText(AppUtil.getString(R.string.post_collect_s));
                            }
                        } else {
                            TextView textView2 = (TextView) CinemaDetailActivity.this._$_findCachedViewById(R$id.text_video_collect);
                            if (textView2 != null) {
                                textView2.setText(AppUtil.getString(R.string.post_collect));
                            }
                            ImageView imageView2 = (ImageView) CinemaDetailActivity.this._$_findCachedViewById(R$id.image_video_collect);
                            if (imageView2 != null) {
                                mContext = CinemaDetailActivity.this.getMContext();
                                if (mContext != null) {
                                    imageView2.setImageDrawable(ContextCompat.getDrawable(mContext, R.drawable.icon_new_post_video_collect));
                                } else {
                                    Intrinsics.throwNpe();
                                    throw null;
                                }
                            }
                        }
                    }
                    if (baseResponse instanceof Throwable) {
                        ToastUtil.showCenterToast(((Throwable) baseResponse).getMessage());
                    }
                }
            });
        }
    }
}
