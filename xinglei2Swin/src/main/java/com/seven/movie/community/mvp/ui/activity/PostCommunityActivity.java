package com.seven.movie.community.mvp.ui.activity;

import android.content.Intent;
import android.text.InputFilter;
import android.text.InputFilter.LengthFilter;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CheckedTextView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonres.widget.SelectPicOrVideoView;
import com.seven.movie.commonres.widget.flowlayout.TagFlowLayout;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.UploadComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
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
import com.seven.movie.community.R;
import com.seven.movie.community.di.component.DaggerPostCommunityComponent;
import com.seven.movie.community.di.module.PostCommunityModule;
import com.seven.movie.community.mvp.contract.PostCommunityContract$View;
import com.seven.movie.community.mvp.presenter.PostCommunityPresenter;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/community/PostCommunityActivity")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\b\u0007\u0018\u0000 B2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001BB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0017\u001a\u00020\bH\u0014J\u0010\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u0006\u0010\u001d\u001a\u00020\u001cJ\u0006\u0010\u001e\u001a\u00020\u001cJ\b\u0010\u001f\u001a\u00020\u001cH\u0002J\b\u0010 \u001a\u00020\u001cH\u0014J\u0006\u0010!\u001a\u00020\u001cJ\b\u0010\"\u001a\u00020\u001cH\u0014J\u0010\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020%H\u0002J\"\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\b\u0010+\u001a\u00020\u001cH\u0014J\b\u0010,\u001a\u00020\u001cH\u0016J\u000e\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\bJ\u0010\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\u0006H\u0016J\u0010\u00104\u001a\u00020\u001c2\u0006\u00105\u001a\u000206H\u0016J\u0006\u00107\u001a\u00020\u001cJ\u0006\u0010\u000e\u001a\u00020\u001cJ\u0018\u00108\u001a\u00020\u001c2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u0006H\u0016J \u0010<\u001a\u00020\u001c2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020?0>2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006C"}, d2 = {"Lcom/seven/movie/community/mvp/ui/activity/PostCommunityActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/community/mvp/presenter/PostCommunityPresenter;", "Lcom/seven/movie/community/mvp/contract/PostCommunityContract$View;", "()V", "isMoiveTime", "", "maxLength", "", "movieTimeStatus", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "selectPicService", "Lcom/seven/movie/commonservice/lvideo/service/SelectPicService;", "showNormal", "time", "", "uploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "getUploadService", "()Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "uploadService$delegate", "Lkotlin/Lazy;", "getLayoutId", "getPostfile", "", "Lcom/seven/movie/commonres/entity/PostFile;", "initInputContentView", "", "initInputMoneyHit", "initMovieTime", "initProtocolView", "initTitleBarView", "initTypeListener", "initWidget", "inputContentStatistics", "content", "", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onRightTitleClick", "setApplyMovieStatus", "setMovieTimeBtn", "day", "setPhoneMedia", "phoneMedia", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "setTypeBtn", "check", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showApplyMovie", "showSendPost", "postContent", "Lcom/seven/movie/commonservice/community/bean/PostContent;", "isPostContent", "showTag", "tags", "", "Lcom/seven/movie/commonservice/community/bean/TagRep;", "selectTagIds", "", "Companion", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PostCommunityActivity extends HLWBaseActivity<PostCommunityPresenter> implements PostCommunityContract$View {
    public static final int ACTIVITY_RESULT_PROTOCOL_CODE = 101;
    public static final PostCommunityActivity$Companion Companion = new PostCommunityActivity$Companion(null);
    public static final int DEFAULT_DAY = -1;
    public static final int ONE_DAY = 1;
    @NotNull
    public static final String RESULT_PROTOCOL_AGREE = "result_protocol_agree";
    public static final int SEVEN_DAY = 7;
    public static final int THREE_DAY = 3;
    private HashMap _$_findViewCache;
    private boolean isMoiveTime;
    private int maxLength = 1000;
    private int movieTimeStatus = -1;
    private PopupWindowService popupWindowService;
    private SelectPicService selectPicService;
    private boolean showNormal = true;
    private long time;
    private final Lazy uploadService$delegate = LazyKt.lazy(PostCommunityActivity$uploadService$2.INSTANCE);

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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerPostCommunityComponent.builder().appComponent(appComponent).postCommunityModule(new PostCommunityModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_post_community;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("发表帖子", "发布");
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void initWidget() {
        super.initWidget();
        this.mTitleBarView.updateRightTxtColor(R.color.color_theme1);
        this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        this.selectPicService = (SelectPicService) ARouterUtils.convertServiceForUri(UploadComponent.UPLOAD_SELECT_PIC_SERVICE);
        initInputContentView();
        initProtocolView();
        initTypeListener();
        initMovieTime();
        initInputMoneyHit();
    }

    public final void initInputMoneyHit() {
        ISessionBrand iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
        EditText editText = (EditText) _$_findCachedViewById(R.id.edit_money);
        Intrinsics.checkNotNullExpressionValue(editText, "edit_money");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("请输入");
        Object obj = null;
        stringBuilder.append(sessionBrand != null ? Integer.valueOf(sessionBrand.getAskVideoMinPrice()) : null);
        stringBuilder.append('-');
        if (sessionBrand != null) {
            obj = Integer.valueOf(sessionBrand.getAskVideoMaxPrice());
        }
        stringBuilder.append(obj);
        editText.setHint(stringBuilder.toString());
    }

    protected void onRightTitleClick() {
        if (System.currentTimeMillis() - this.time >= ((long) 3000)) {
            this.time = System.currentTimeMillis();
            EditText editText = (EditText) _$_findCachedViewById(R.id.et_post_community_input);
            Intrinsics.checkNotNullExpressionValue(editText, "et_post_community_input");
            String obj = editText.getText().toString();
            String str = "cb_post_community_protocol";
            if (this.showNormal) {
                TagFlowLayout tagFlowLayout = (TagFlowLayout) _$_findCachedViewById(R.id.tfl_post_community_tag);
                Intrinsics.checkNotNullExpressionValue(tagFlowLayout, "tfl_post_community_tag");
                Set selectedList = tagFlowLayout.getSelectedList();
                PostCommunityPresenter postCommunityPresenter = (PostCommunityPresenter) this.mPresenter;
                if (postCommunityPresenter != null) {
                    Intrinsics.checkNotNullExpressionValue(selectedList, "selectTags");
                    CheckBox checkBox = (CheckBox) _$_findCachedViewById(R.id.cb_post_community_protocol);
                    Intrinsics.checkNotNullExpressionValue(checkBox, str);
                    postCommunityPresenter.sendPost(obj, selectedList, checkBox.isChecked());
                }
            } else {
                editText = (EditText) _$_findCachedViewById(R.id.edit_money);
                Intrinsics.checkNotNullExpressionValue(editText, "edit_money");
                String obj2 = editText.getText().toString();
                int i = this.movieTimeStatus;
                PostCommunityPresenter postCommunityPresenter2 = (PostCommunityPresenter) this.mPresenter;
                if (postCommunityPresenter2 != null) {
                    CheckBox checkBox2 = (CheckBox) _$_findCachedViewById(R.id.cb_post_community_protocol);
                    Intrinsics.checkNotNullExpressionValue(checkBox2, str);
                    postCommunityPresenter2.sendApplyMovie(obj, obj2, i, checkBox2.isChecked(), getUploadService().isUploadTask());
                }
            }
        }
    }

    private final void initInputContentView() {
        ((EditText) _$_findCachedViewById(R.id.et_post_community_input)).addTextChangedListener(new PostCommunityActivity$initInputContentView$1(this));
    }

    private final void inputContentStatistics(String str) {
        str = (str != null ? Integer.valueOf(str.length()) : null).intValue();
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_post_community_input_total);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_post_community_input_total");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('（');
        stringBuilder.append(str);
        stringBuilder.append(IOUtils.DIR_SEPARATOR_UNIX);
        stringBuilder.append(this.maxLength);
        stringBuilder.append('）');
        textView.setText(stringBuilder.toString());
    }

    private final void initProtocolView() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_post_community_notice);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_post_community_notice");
        textView.setText("<发帖须知>");
        ((TextView) _$_findCachedViewById(R.id.tv_post_community_notice)).setOnClickListener(new PostCommunityActivity$initProtocolView$1(this));
    }

    public void showTag(@NotNull List<TagRep> list, @Nullable int[] iArr) {
        Intrinsics.checkNotNullParameter(list, "tags");
        ((TagFlowLayout) _$_findCachedViewById(R.id.tfl_post_community_tag)).setMaxSelectCount(3);
        TagFlowLayout tagFlowLayout = (TagFlowLayout) _$_findCachedViewById(R.id.tfl_post_community_tag);
        Intrinsics.checkNotNullExpressionValue(tagFlowLayout, "tfl_post_community_tag");
        tagFlowLayout.setAdapter(new PostCommunityActivity$showTag$1(this, iArr, list, list));
        if (!(iArr == null || iArr.length == null)) {
            list = iArr.length;
            TextView textView = (TextView) _$_findCachedViewById(R.id.et_post_community_tag_total);
            Intrinsics.checkNotNullExpressionValue(textView, "et_post_community_tag_total");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(list);
            stringBuilder.append("/3");
            textView.setText(stringBuilder.toString());
        }
        ((TagFlowLayout) _$_findCachedViewById(R.id.tfl_post_community_tag)).setOnTagClickListener(new PostCommunityActivity$showTag$2(this));
    }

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
        postContent = getUploadService();
        if (postContent != null) {
            postContent.setUploadTask(uploadTask);
        }
        postContent = getUploadService();
        if (postContent != null) {
            postContent.startUploadVideo(uploadTask);
        }
        if (z) {
            StartActivityUtils.uploadList(3, 100);
        } else {
            StartActivityUtils.startMyApplyMovie();
        }
        onBackPressed();
    }

    public void setPhoneMedia(@NotNull PhoneMedia phoneMedia) {
        Intrinsics.checkNotNullParameter(phoneMedia, "phoneMedia");
        ((SelectPicOrVideoView) _$_findCachedViewById(R.id.sv_select)).setPhoneMedia(phoneMedia);
    }

    @Nullable
    public List<PostFile> getPostfile() {
        return ((SelectPicOrVideoView) _$_findCachedViewById(R.id.sv_select)).getPostFile();
    }

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 100) {
            i = intent != null ? intent.getStringExtra(ApiConstant.IAMGE_PATH) : 0;
            if (i != 0) {
                ((SelectPicOrVideoView) _$_findCachedViewById(R.id.sv_select)).changeVideoCover(i);
            }
        } else if (i == 101) {
            i = 0;
            if (intent != null) {
                i = intent.getBooleanExtra(RESULT_PROTOCOL_AGREE, false);
            }
            if (i != 0) {
                CheckBox checkBox = (CheckBox) _$_findCachedViewById(R.id.cb_post_community_protocol);
                Intrinsics.checkNotNullExpressionValue(checkBox, "cb_post_community_protocol");
                checkBox.setChecked(1);
            }
        }
    }

    public final void initTypeListener() {
        setTypeBtn(true);
        ((CheckedTextView) _$_findCachedViewById(R.id.tv_normal)).setOnClickListener(new PostCommunityActivity$initTypeListener$1(this));
        ((CheckedTextView) _$_findCachedViewById(R.id.tv_apply_movie)).setOnClickListener(new PostCommunityActivity$initTypeListener$2(this));
    }

    public final void initMovieTime() {
        ((CheckedTextView) _$_findCachedViewById(R.id.tv_one_day)).setOnClickListener(new PostCommunityActivity$initMovieTime$1(this));
        ((CheckedTextView) _$_findCachedViewById(R.id.tv_three_day)).setOnClickListener(new PostCommunityActivity$initMovieTime$2(this));
        ((CheckedTextView) _$_findCachedViewById(R.id.tv_seven_day)).setOnClickListener(new PostCommunityActivity$initMovieTime$3(this));
    }

    public final void setMovieTimeBtn(int i) {
        this.isMoiveTime = true;
        this.movieTimeStatus = i;
        String str = "tv_seven_day";
        String str2 = "tv_three_day";
        String str3 = "tv_one_day";
        CheckedTextView checkedTextView;
        if (i == 1) {
            checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tv_one_day);
            Intrinsics.checkNotNullExpressionValue(checkedTextView, str3);
            checkedTextView.setChecked(true);
            checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tv_three_day);
            Intrinsics.checkNotNullExpressionValue(checkedTextView, str2);
            checkedTextView.setChecked(false);
            checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tv_seven_day);
            Intrinsics.checkNotNullExpressionValue(checkedTextView, str);
            checkedTextView.setChecked(false);
        } else if (i == 3) {
            checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tv_one_day);
            Intrinsics.checkNotNullExpressionValue(checkedTextView, str3);
            checkedTextView.setChecked(false);
            checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tv_three_day);
            Intrinsics.checkNotNullExpressionValue(checkedTextView, str2);
            checkedTextView.setChecked(true);
            checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tv_seven_day);
            Intrinsics.checkNotNullExpressionValue(checkedTextView, str);
            checkedTextView.setChecked(false);
        } else if (i == 7) {
            checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tv_one_day);
            Intrinsics.checkNotNullExpressionValue(checkedTextView, str3);
            checkedTextView.setChecked(false);
            checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tv_three_day);
            Intrinsics.checkNotNullExpressionValue(checkedTextView, str2);
            checkedTextView.setChecked(false);
            checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tv_seven_day);
            Intrinsics.checkNotNullExpressionValue(checkedTextView, str);
            checkedTextView.setChecked(true);
        }
    }

    public void setTypeBtn(boolean z) {
        this.showNormal = z;
        String str = "tv_apply_movie";
        String str2 = "tv_normal";
        if (z) {
            CheckedTextView checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tv_normal);
            Intrinsics.checkNotNullExpressionValue(checkedTextView, str2);
            checkedTextView.setChecked(true);
            checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tv_apply_movie);
            Intrinsics.checkNotNullExpressionValue(checkedTextView, str);
            checkedTextView.setChecked(false);
            showNormal();
            return;
        }
        checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tv_normal);
        Intrinsics.checkNotNullExpressionValue(checkedTextView, str2);
        checkedTextView.setChecked(false);
        checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tv_apply_movie);
        Intrinsics.checkNotNullExpressionValue(checkedTextView, str);
        checkedTextView.setChecked(true);
        showApplyMovie();
    }

    public void setApplyMovieStatus() {
        ((CheckedTextView) _$_findCachedViewById(R.id.tv_normal)).setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(this, R.drawable.tv_upload_check_enable_bg), null, null, null);
        CheckedTextView checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tv_normal);
        String str = "tv_normal";
        Intrinsics.checkNotNullExpressionValue(checkedTextView, str);
        checkedTextView.setCompoundDrawablePadding(4);
        checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tv_normal);
        Intrinsics.checkNotNullExpressionValue(checkedTextView, str);
        checkedTextView.setChecked(false);
        checkedTextView = (CheckedTextView) _$_findCachedViewById(R.id.tv_normal);
        Intrinsics.checkNotNullExpressionValue(checkedTextView, str);
        checkedTextView.setEnabled(false);
        this.maxLength = 200;
        EditText editText = (EditText) _$_findCachedViewById(R.id.et_post_community_input);
        Intrinsics.checkNotNullExpressionValue(editText, "et_post_community_input");
        editText.setFilters(new InputFilter[]{new LengthFilter(this.maxLength)});
        ((EditText) _$_findCachedViewById(R.id.et_post_community_input)).setText("");
    }

    public final void showNormal() {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_reward);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_reward");
        linearLayout.setVisibility(8);
        linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_movie_time);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_movie_time");
        linearLayout.setVisibility(8);
        linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_tags);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_tags");
        linearLayout.setVisibility(0);
        TagFlowLayout tagFlowLayout = (TagFlowLayout) _$_findCachedViewById(R.id.tfl_post_community_tag);
        Intrinsics.checkNotNullExpressionValue(tagFlowLayout, "tfl_post_community_tag");
        tagFlowLayout.setVisibility(0);
        this.maxLength = 1000;
        EditText editText = (EditText) _$_findCachedViewById(R.id.et_post_community_input);
        Intrinsics.checkNotNullExpressionValue(editText, "et_post_community_input");
        editText.setFilters(new InputFilter[]{new LengthFilter(this.maxLength)});
        ((EditText) _$_findCachedViewById(R.id.et_post_community_input)).setText("");
    }

    public final void showApplyMovie() {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_reward);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_reward");
        linearLayout.setVisibility(0);
        linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_movie_time);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_movie_time");
        linearLayout.setVisibility(0);
        linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_tags);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_tags");
        linearLayout.setVisibility(8);
        TagFlowLayout tagFlowLayout = (TagFlowLayout) _$_findCachedViewById(R.id.tfl_post_community_tag);
        Intrinsics.checkNotNullExpressionValue(tagFlowLayout, "tfl_post_community_tag");
        tagFlowLayout.setVisibility(8);
        this.maxLength = 200;
        EditText editText = (EditText) _$_findCachedViewById(R.id.et_post_community_input);
        Intrinsics.checkNotNullExpressionValue(editText, "et_post_community_input");
        editText.setFilters(new InputFilter[]{new LengthFilter(this.maxLength)});
        ((EditText) _$_findCachedViewById(R.id.et_post_community_input)).setText("");
    }
}
