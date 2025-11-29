package com.seven.movie.community.mvp.p073ui.activity;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CheckedTextView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.facebook.common.util.UriUtil;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonres.widget.SelectPicOrVideoView;
import com.seven.movie.commonres.widget.flowlayout.FlowLayout;
import com.seven.movie.commonres.widget.flowlayout.TagAdapter;
import com.seven.movie.commonres.widget.flowlayout.TagFlowLayout;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.PostContent;
import com.seven.movie.commonservice.community.bean.TagRep;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.SelectPicService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.PostCommunityContract;
import com.seven.movie.community.mvp.presenter.PostCommunityPresenter;
import com.seven.movie.community.p072di.component.DaggerPostCommunityComponent;
import com.seven.movie.community.p072di.module.PostCommunityModule;
import com.slzhibo.library.analytics.AopConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.CommunityComponent.COMMUNITY_POST_CONTENT_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\b\u0007\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001CB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0017\u001a\u00020\bH\u0014J\u0010\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u0006\u0010\u001d\u001a\u00020\u001cJ\u0006\u0010\u001e\u001a\u00020\u001cJ\b\u0010\u001f\u001a\u00020\u001cH\u0002J\b\u0010 \u001a\u00020\u001cH\u0014J\u0006\u0010!\u001a\u00020\u001cJ\b\u0010\"\u001a\u00020\u001cH\u0014J\u0010\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020%H\u0002J\"\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\b\u0010+\u001a\u00020\u001cH\u0014J\b\u0010,\u001a\u00020\bH\u0014J\b\u0010-\u001a\u00020\u001cH\u0016J\u000e\u0010.\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\bJ\u0010\u00100\u001a\u00020\u001c2\u0006\u00101\u001a\u000202H\u0016J\u0010\u00103\u001a\u00020\u001c2\u0006\u00104\u001a\u00020\u0006H\u0016J\u0010\u00105\u001a\u00020\u001c2\u0006\u00106\u001a\u000207H\u0016J\u0006\u00108\u001a\u00020\u001cJ\u0006\u0010\u000e\u001a\u00020\u001cJ\u0018\u00109\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u0006H\u0016J \u0010=\u001a\u00020\u001c2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020@0?2\b\u0010A\u001a\u0004\u0018\u00010BH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006D"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/activity/PostCommunityActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/community/mvp/presenter/PostCommunityPresenter;", "Lcom/seven/movie/community/mvp/contract/PostCommunityContract$View;", "()V", "isMoiveTime", "", "maxLength", "", "movieTimeStatus", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "selectPicService", "Lcom/seven/movie/commonservice/lvideo/service/SelectPicService;", "showNormal", AopConstants.TIME_KEY, "", "uploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "getUploadService", "()Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "uploadService$delegate", "Lkotlin/Lazy;", "getLayoutId", "getPostfile", "", "Lcom/seven/movie/commonres/entity/PostFile;", "initInputContentView", "", "initInputMoneyHit", "initMovieTime", "initProtocolView", "initTitleBarView", "initTypeListener", "initWidget", "inputContentStatistics", UriUtil.LOCAL_CONTENT_SCHEME, "", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onRightTitleClick", "providerPageId", "setApplyMovieStatus", "setMovieTimeBtn", "day", "setPhoneMedia", "phoneMedia", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "setTypeBtn", "check", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showApplyMovie", "showSendPost", "postContent", "Lcom/seven/movie/commonservice/community/bean/PostContent;", "isPostContent", "showTag", "tags", "", "Lcom/seven/movie/commonservice/community/bean/TagRep;", "selectTagIds", "", "Companion", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.activity.PostCommunityActivity */
/* loaded from: classes11.dex */
public final class PostCommunityActivity extends HLWBaseActivity<PostCommunityPresenter> implements PostCommunityContract.View {
    public static final int ACTIVITY_RESULT_PROTOCOL_CODE = 101;
    public static final Companion Companion = new Companion(null);
    public static final int DEFAULT_DAY = -1;
    public static final int ONE_DAY = 1;
    @NotNull
    public static final String RESULT_PROTOCOL_AGREE = "result_protocol_agree";
    public static final int SEVEN_DAY = 7;
    public static final int THREE_DAY = 3;
    private HashMap _$_findViewCache;
    private boolean isMoiveTime;
    private PopupWindowService popupWindowService;
    private SelectPicService selectPicService;
    private long time;
    private final Lazy uploadService$delegate;
    private boolean showNormal = true;
    private int movieTimeStatus = -1;
    private int maxLength = 1000;

    private final UploadService getUploadService() {
        return (UploadService) this.uploadService$delegate.getValue();
    }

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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int providerPageId() {
        return 28;
    }

    public PostCommunityActivity() {
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(PostCommunityActivity$uploadService$2.INSTANCE);
        this.uploadService$delegate = lazy;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/activity/PostCommunityActivity$Companion;", "", "()V", "ACTIVITY_RESULT_PROTOCOL_CODE", "", "DEFAULT_DAY", "ONE_DAY", "RESULT_PROTOCOL_AGREE", "", "SEVEN_DAY", "THREE_DAY", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.activity.PostCommunityActivity$Companion */
    /* loaded from: classes11.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerPostCommunityComponent.builder().appComponent(appComponent).postCommunityModule(new PostCommunityModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4334R.C4341layout.activity_post_community;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("发表帖子", "发布");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.mTitleBarView.updateRightTxtColor(C4334R.C4337color.color_theme1);
        this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        this.selectPicService = (SelectPicService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SELECT_PIC_SERVICE);
        initInputContentView();
        initProtocolView();
        initTypeListener();
        initMovieTime();
        initInputMoneyHit();
    }

    public final void initInputMoneyHit() {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        EditText edit_money = (EditText) _$_findCachedViewById(C4334R.C4339id.edit_money);
        Intrinsics.checkNotNullExpressionValue(edit_money, "edit_money");
        StringBuilder sb = new StringBuilder();
        sb.append("请输入");
        Integer num = null;
        sb.append(sessionBrand != null ? Integer.valueOf(sessionBrand.getAskVideoMinPrice()) : null);
        sb.append('-');
        if (sessionBrand != null) {
            num = Integer.valueOf(sessionBrand.getAskVideoMaxPrice());
        }
        sb.append(num);
        edit_money.setHint(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        if (System.currentTimeMillis() - this.time >= 3000) {
            this.time = System.currentTimeMillis();
            EditText et_post_community_input = (EditText) _$_findCachedViewById(C4334R.C4339id.et_post_community_input);
            Intrinsics.checkNotNullExpressionValue(et_post_community_input, "et_post_community_input");
            String obj = et_post_community_input.getText().toString();
            if (this.showNormal) {
                TagFlowLayout tfl_post_community_tag = (TagFlowLayout) _$_findCachedViewById(C4334R.C4339id.tfl_post_community_tag);
                Intrinsics.checkNotNullExpressionValue(tfl_post_community_tag, "tfl_post_community_tag");
                Set<Integer> selectTags = tfl_post_community_tag.getSelectedList();
                PostCommunityPresenter postCommunityPresenter = (PostCommunityPresenter) this.mPresenter;
                if (postCommunityPresenter != null) {
                    Intrinsics.checkNotNullExpressionValue(selectTags, "selectTags");
                    CheckBox cb_post_community_protocol = (CheckBox) _$_findCachedViewById(C4334R.C4339id.cb_post_community_protocol);
                    Intrinsics.checkNotNullExpressionValue(cb_post_community_protocol, "cb_post_community_protocol");
                    postCommunityPresenter.sendPost(obj, selectTags, cb_post_community_protocol.isChecked());
                    return;
                }
                return;
            }
            EditText edit_money = (EditText) _$_findCachedViewById(C4334R.C4339id.edit_money);
            Intrinsics.checkNotNullExpressionValue(edit_money, "edit_money");
            String obj2 = edit_money.getText().toString();
            int i = this.movieTimeStatus;
            PostCommunityPresenter postCommunityPresenter2 = (PostCommunityPresenter) this.mPresenter;
            if (postCommunityPresenter2 != null) {
                CheckBox cb_post_community_protocol2 = (CheckBox) _$_findCachedViewById(C4334R.C4339id.cb_post_community_protocol);
                Intrinsics.checkNotNullExpressionValue(cb_post_community_protocol2, "cb_post_community_protocol");
                postCommunityPresenter2.sendApplyMovie(obj, obj2, i, cb_post_community_protocol2.isChecked(), getUploadService().isUploadTask());
            }
        }
    }

    private final void initInputContentView() {
        ((EditText) _$_findCachedViewById(C4334R.C4339id.et_post_community_input)).addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.community.mvp.ui.activity.PostCommunityActivity$initInputContentView$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
                PostCommunityActivity.this.inputContentStatistics(String.valueOf(charSequence));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void inputContentStatistics(String str) {
        int intValue = (str != null ? Integer.valueOf(str.length()) : null).intValue();
        TextView tv_post_community_input_total = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_post_community_input_total);
        Intrinsics.checkNotNullExpressionValue(tv_post_community_input_total, "tv_post_community_input_total");
        StringBuilder sb = new StringBuilder();
        sb.append((char) 65288);
        sb.append(intValue);
        sb.append(IOUtils.DIR_SEPARATOR_UNIX);
        sb.append(this.maxLength);
        sb.append((char) 65289);
        tv_post_community_input_total.setText(sb.toString());
    }

    private final void initProtocolView() {
        TextView tv_post_community_notice = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_post_community_notice);
        Intrinsics.checkNotNullExpressionValue(tv_post_community_notice, "tv_post_community_notice");
        tv_post_community_notice.setText("<发帖须知>");
        ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_post_community_notice)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.PostCommunityActivity$initProtocolView$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                boolean z;
                z = PostCommunityActivity.this.showNormal;
                int i = z ? 3 : 6;
                Intent intent = new Intent(PostCommunityActivity.this.getHActivity(), SendPostProtocolActivity.class);
                intent.putExtra("type", i);
                PostCommunityActivity.this.startActivityForResult(intent, 101);
            }
        });
    }

    @Override // com.seven.movie.community.mvp.contract.PostCommunityContract.View
    public void showTag(@NotNull final List<TagRep> tags, @Nullable final int[] iArr) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        ((TagFlowLayout) _$_findCachedViewById(C4334R.C4339id.tfl_post_community_tag)).setMaxSelectCount(3);
        TagFlowLayout tfl_post_community_tag = (TagFlowLayout) _$_findCachedViewById(C4334R.C4339id.tfl_post_community_tag);
        Intrinsics.checkNotNullExpressionValue(tfl_post_community_tag, "tfl_post_community_tag");
        tfl_post_community_tag.setAdapter(new TagAdapter<TagRep>(tags) { // from class: com.seven.movie.community.mvp.ui.activity.PostCommunityActivity$showTag$1
            @NotNull
            public View getView(@Nullable FlowLayout flowLayout, int i, @Nullable TagRep tagRep) {
                View inflate = LayoutInflater.from(PostCommunityActivity.this.getBaseContext()).inflate(C4334R.C4341layout.item_tag, (ViewGroup) flowLayout, false);
                if (inflate != null) {
                    TextView textView = (TextView) inflate;
                    StringBuilder sb = new StringBuilder();
                    sb.append("# ");
                    sb.append(tagRep != null ? tagRep.getTagName() : null);
                    textView.setText(sb.toString());
                    return textView;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }

            public boolean setSelected(int i, @Nullable TagRep tagRep) {
                boolean contains;
                Boolean bool = null;
                Integer valueOf = tagRep != null ? Integer.valueOf(tagRep.getId()) : null;
                if (valueOf != null) {
                    int intValue = valueOf.intValue();
                    int[] iArr2 = iArr;
                    if (iArr2 != null) {
                        contains = ArraysKt___ArraysKt.contains(iArr2, intValue);
                        bool = Boolean.valueOf(contains);
                    }
                }
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            }
        });
        if (!(iArr == null || iArr.length == 0)) {
            int length = iArr.length;
            TextView et_post_community_tag_total = (TextView) _$_findCachedViewById(C4334R.C4339id.et_post_community_tag_total);
            Intrinsics.checkNotNullExpressionValue(et_post_community_tag_total, "et_post_community_tag_total");
            et_post_community_tag_total.setText(length + "/3");
        }
        ((TagFlowLayout) _$_findCachedViewById(C4334R.C4339id.tfl_post_community_tag)).setOnTagClickListener(new TagFlowLayout.OnTagClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.PostCommunityActivity$showTag$2
            @Override // com.seven.movie.commonres.widget.flowlayout.TagFlowLayout.OnTagClickListener
            public boolean onTagClick(@Nullable View view, int i, @Nullable FlowLayout flowLayout) {
                TagFlowLayout tfl_post_community_tag2 = (TagFlowLayout) PostCommunityActivity.this._$_findCachedViewById(C4334R.C4339id.tfl_post_community_tag);
                Intrinsics.checkNotNullExpressionValue(tfl_post_community_tag2, "tfl_post_community_tag");
                int size = tfl_post_community_tag2.getSelectedList().size();
                TextView et_post_community_tag_total2 = (TextView) PostCommunityActivity.this._$_findCachedViewById(C4334R.C4339id.et_post_community_tag_total);
                Intrinsics.checkNotNullExpressionValue(et_post_community_tag_total2, "et_post_community_tag_total");
                et_post_community_tag_total2.setText(size + "/3");
                return true;
            }
        });
    }

    @Override // com.seven.movie.community.mvp.contract.PostCommunityContract.View
    public void showSendPost(@NotNull PostContent postContent, boolean z) {
        Intrinsics.checkNotNullParameter(postContent, "postContent");
        UploadTask uploadTask = new UploadTask();
        uploadTask.setImgLocalUrl(postContent.getCoverImg());
        uploadTask.setDimension(postContent.getDimension());
        uploadTask.setDuration(postContent.getDuration());
        uploadTask.setTitle(z ? postContent.getPostsContent() : postContent.getAskContent());
        uploadTask.setRotate(postContent.getRotate());
        uploadTask.setTotalSize(postContent.getSize());
        uploadTask.setLocalImages(postContent.getImgs());
        uploadTask.setTagIds(postContent.getTagIds());
        uploadTask.setVideoLocalUrl(postContent.getVodPath());
        uploadTask.setFromType(102);
        if (z) {
            uploadTask.setSn(postContent.getSn());
        }
        uploadTask.setType(z ? 3 : 6);
        if (!z) {
            uploadTask.setBounty(postContent.getBounty());
            uploadTask.setEndDay(postContent.getEndDay());
        }
        UploadService uploadService = getUploadService();
        if (uploadService != null) {
            uploadService.setUploadTask(uploadTask);
        }
        UploadService uploadService2 = getUploadService();
        if (uploadService2 != null) {
            uploadService2.startUploadVideo(uploadTask);
        }
        if (z) {
            StartActivityUtils.uploadList(3, 100);
        } else {
            StartActivityUtils.startMyApplyMovie();
        }
        onBackPressed();
    }

    @Override // com.seven.movie.community.mvp.contract.PostCommunityContract.View
    public void setPhoneMedia(@NotNull PhoneMedia phoneMedia) {
        Intrinsics.checkNotNullParameter(phoneMedia, "phoneMedia");
        ((SelectPicOrVideoView) _$_findCachedViewById(C4334R.C4339id.sv_select)).setPhoneMedia(phoneMedia);
    }

    @Override // com.seven.movie.community.mvp.contract.PostCommunityContract.View
    @Nullable
    public List<PostFile> getPostfile() {
        return ((SelectPicOrVideoView) _$_findCachedViewById(C4334R.C4339id.sv_select)).getPostFile();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 100) {
            String stringExtra = intent != null ? intent.getStringExtra(ApiConstant.IAMGE_PATH) : null;
            if (stringExtra != null) {
                ((SelectPicOrVideoView) _$_findCachedViewById(C4334R.C4339id.sv_select)).changeVideoCover(stringExtra);
            }
        } else if (i == 101) {
            boolean z = false;
            if (intent != null) {
                z = intent.getBooleanExtra(RESULT_PROTOCOL_AGREE, false);
            }
            if (z) {
                CheckBox cb_post_community_protocol = (CheckBox) _$_findCachedViewById(C4334R.C4339id.cb_post_community_protocol);
                Intrinsics.checkNotNullExpressionValue(cb_post_community_protocol, "cb_post_community_protocol");
                cb_post_community_protocol.setChecked(true);
            }
        }
    }

    public final void initTypeListener() {
        setTypeBtn(true);
        ((CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_normal)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.PostCommunityActivity$initTypeListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PostCommunityActivity.this.setTypeBtn(true);
            }
        });
        ((CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_apply_movie)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.PostCommunityActivity$initTypeListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PostCommunityActivity.this.setTypeBtn(false);
            }
        });
    }

    public final void initMovieTime() {
        ((CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_one_day)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.PostCommunityActivity$initMovieTime$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PostCommunityActivity.this.setMovieTimeBtn(1);
            }
        });
        ((CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_three_day)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.PostCommunityActivity$initMovieTime$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PostCommunityActivity.this.setMovieTimeBtn(3);
            }
        });
        ((CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_seven_day)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.PostCommunityActivity$initMovieTime$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PostCommunityActivity.this.setMovieTimeBtn(7);
            }
        });
    }

    public final void setMovieTimeBtn(int i) {
        this.isMoiveTime = true;
        this.movieTimeStatus = i;
        if (i == 1) {
            CheckedTextView tv_one_day = (CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_one_day);
            Intrinsics.checkNotNullExpressionValue(tv_one_day, "tv_one_day");
            tv_one_day.setChecked(true);
            CheckedTextView tv_three_day = (CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_three_day);
            Intrinsics.checkNotNullExpressionValue(tv_three_day, "tv_three_day");
            tv_three_day.setChecked(false);
            CheckedTextView tv_seven_day = (CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_seven_day);
            Intrinsics.checkNotNullExpressionValue(tv_seven_day, "tv_seven_day");
            tv_seven_day.setChecked(false);
        } else if (i == 3) {
            CheckedTextView tv_one_day2 = (CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_one_day);
            Intrinsics.checkNotNullExpressionValue(tv_one_day2, "tv_one_day");
            tv_one_day2.setChecked(false);
            CheckedTextView tv_three_day2 = (CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_three_day);
            Intrinsics.checkNotNullExpressionValue(tv_three_day2, "tv_three_day");
            tv_three_day2.setChecked(true);
            CheckedTextView tv_seven_day2 = (CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_seven_day);
            Intrinsics.checkNotNullExpressionValue(tv_seven_day2, "tv_seven_day");
            tv_seven_day2.setChecked(false);
        } else if (i == 7) {
            CheckedTextView tv_one_day3 = (CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_one_day);
            Intrinsics.checkNotNullExpressionValue(tv_one_day3, "tv_one_day");
            tv_one_day3.setChecked(false);
            CheckedTextView tv_three_day3 = (CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_three_day);
            Intrinsics.checkNotNullExpressionValue(tv_three_day3, "tv_three_day");
            tv_three_day3.setChecked(false);
            CheckedTextView tv_seven_day3 = (CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_seven_day);
            Intrinsics.checkNotNullExpressionValue(tv_seven_day3, "tv_seven_day");
            tv_seven_day3.setChecked(true);
        }
    }

    @Override // com.seven.movie.community.mvp.contract.PostCommunityContract.View
    public void setTypeBtn(boolean z) {
        this.showNormal = z;
        if (z) {
            CheckedTextView tv_normal = (CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_normal);
            Intrinsics.checkNotNullExpressionValue(tv_normal, "tv_normal");
            tv_normal.setChecked(true);
            CheckedTextView tv_apply_movie = (CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_apply_movie);
            Intrinsics.checkNotNullExpressionValue(tv_apply_movie, "tv_apply_movie");
            tv_apply_movie.setChecked(false);
            showNormal();
            return;
        }
        CheckedTextView tv_normal2 = (CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_normal);
        Intrinsics.checkNotNullExpressionValue(tv_normal2, "tv_normal");
        tv_normal2.setChecked(false);
        CheckedTextView tv_apply_movie2 = (CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_apply_movie);
        Intrinsics.checkNotNullExpressionValue(tv_apply_movie2, "tv_apply_movie");
        tv_apply_movie2.setChecked(true);
        showApplyMovie();
    }

    @Override // com.seven.movie.community.mvp.contract.PostCommunityContract.View
    public void setApplyMovieStatus() {
        ((CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_normal)).setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(this, C4334R.C4338drawable.tv_upload_check_enable_bg), (Drawable) null, (Drawable) null, (Drawable) null);
        CheckedTextView tv_normal = (CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_normal);
        Intrinsics.checkNotNullExpressionValue(tv_normal, "tv_normal");
        tv_normal.setCompoundDrawablePadding(4);
        CheckedTextView tv_normal2 = (CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_normal);
        Intrinsics.checkNotNullExpressionValue(tv_normal2, "tv_normal");
        tv_normal2.setChecked(false);
        CheckedTextView tv_normal3 = (CheckedTextView) _$_findCachedViewById(C4334R.C4339id.tv_normal);
        Intrinsics.checkNotNullExpressionValue(tv_normal3, "tv_normal");
        tv_normal3.setEnabled(false);
        this.maxLength = 200;
        EditText et_post_community_input = (EditText) _$_findCachedViewById(C4334R.C4339id.et_post_community_input);
        Intrinsics.checkNotNullExpressionValue(et_post_community_input, "et_post_community_input");
        et_post_community_input.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.maxLength)});
        ((EditText) _$_findCachedViewById(C4334R.C4339id.et_post_community_input)).setText("");
    }

    public final void showNormal() {
        LinearLayout ll_reward = (LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_reward);
        Intrinsics.checkNotNullExpressionValue(ll_reward, "ll_reward");
        ll_reward.setVisibility(8);
        LinearLayout ll_movie_time = (LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_movie_time);
        Intrinsics.checkNotNullExpressionValue(ll_movie_time, "ll_movie_time");
        ll_movie_time.setVisibility(8);
        LinearLayout ll_tags = (LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_tags);
        Intrinsics.checkNotNullExpressionValue(ll_tags, "ll_tags");
        ll_tags.setVisibility(0);
        TagFlowLayout tfl_post_community_tag = (TagFlowLayout) _$_findCachedViewById(C4334R.C4339id.tfl_post_community_tag);
        Intrinsics.checkNotNullExpressionValue(tfl_post_community_tag, "tfl_post_community_tag");
        tfl_post_community_tag.setVisibility(0);
        this.maxLength = 1000;
        EditText et_post_community_input = (EditText) _$_findCachedViewById(C4334R.C4339id.et_post_community_input);
        Intrinsics.checkNotNullExpressionValue(et_post_community_input, "et_post_community_input");
        et_post_community_input.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.maxLength)});
        ((EditText) _$_findCachedViewById(C4334R.C4339id.et_post_community_input)).setText("");
    }

    public final void showApplyMovie() {
        LinearLayout ll_reward = (LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_reward);
        Intrinsics.checkNotNullExpressionValue(ll_reward, "ll_reward");
        ll_reward.setVisibility(0);
        LinearLayout ll_movie_time = (LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_movie_time);
        Intrinsics.checkNotNullExpressionValue(ll_movie_time, "ll_movie_time");
        ll_movie_time.setVisibility(0);
        LinearLayout ll_tags = (LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_tags);
        Intrinsics.checkNotNullExpressionValue(ll_tags, "ll_tags");
        ll_tags.setVisibility(8);
        TagFlowLayout tfl_post_community_tag = (TagFlowLayout) _$_findCachedViewById(C4334R.C4339id.tfl_post_community_tag);
        Intrinsics.checkNotNullExpressionValue(tfl_post_community_tag, "tfl_post_community_tag");
        tfl_post_community_tag.setVisibility(8);
        this.maxLength = 200;
        EditText et_post_community_input = (EditText) _$_findCachedViewById(C4334R.C4339id.et_post_community_input);
        Intrinsics.checkNotNullExpressionValue(et_post_community_input, "et_post_community_input");
        et_post_community_input.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.maxLength)});
        ((EditText) _$_findCachedViewById(C4334R.C4339id.et_post_community_input)).setText("");
    }
}
