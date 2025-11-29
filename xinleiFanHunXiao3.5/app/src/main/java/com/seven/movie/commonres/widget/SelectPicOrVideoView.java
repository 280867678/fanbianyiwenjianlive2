package com.seven.movie.commonres.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.adapter.PostFileItemAdapter;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonres.recyclerview.decoration.GridDecoration;
import com.seven.movie.commonres.utils.data.UploadFeedBackInfoUtils;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.OnSelect;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.SelectPicService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.uploadfile.service.CallbackSelectMedia;
import com.seven.movie.commonservice.user.bean.UploadTokenFeedBackResponse;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0014\u0010>\u001a\u00020?2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020'0&J\u000e\u0010A\u001a\u00020?2\u0006\u0010B\u001a\u00020'J\u0010\u0010C\u001a\u00020?2\b\u0010D\u001a\u0004\u0018\u00010EJ\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&J\b\u0010G\u001a\u00020?H\u0002J\b\u0010H\u001a\u00020?H\u0002J\u0006\u0010I\u001a\u00020?J\u0006\u0010J\u001a\u00020?J\u0006\u0010K\u001a\u00020?J\u0006\u0010L\u001a\u00020?J\u0006\u0010M\u001a\u00020?J\u0016\u0010N\u001a\u00020?2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020\u0015R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0013\u001a\u0004\b\"\u0010#R\"\u0010%\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001b\u0010,\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u0013\u001a\u0004\b.\u0010/R\u001b\u00101\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\u0013\u001a\u0004\b3\u00104R\u001b\u00106\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u0013\u001a\u0004\b8\u00109R\u001a\u0010;\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0017\"\u0004\b=\u0010\u0019¨\u0006O"}, m104d2 = {"Lcom/seven/movie/commonres/widget/SelectPicOrVideoView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "isExample", "", "()Z", "setExample", "(Z)V", "mAdapter", "Lcom/seven/movie/commonres/adapter/PostFileItemAdapter;", "mLoadingDialog", "Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "getMLoadingDialog", "()Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "mLoadingDialog$delegate", "Lkotlin/Lazy;", "maxSelectNum", "", "getMaxSelectNum", "()I", "setMaxSelectNum", "(I)V", "phoneMedia", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "getPhoneMedia", "()Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "setPhoneMedia", "(Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;)V", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "popupWindowService$delegate", "postFiles", "", "Lcom/seven/movie/commonres/entity/PostFile;", "getPostFiles", "()Ljava/util/List;", "setPostFiles", "(Ljava/util/List;)V", "selectPicService", "Lcom/seven/movie/commonservice/lvideo/service/SelectPicService;", "getSelectPicService", "()Lcom/seven/movie/commonservice/lvideo/service/SelectPicService;", "selectPicService$delegate", "uploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "getUploadService", "()Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "uploadService$delegate", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "userModelService$delegate", "viewType", "getViewType", "setViewType", "addImgPostFile", "", "cPostFiles", "addVideoPostFile", "videoPostFile", "changeVideoCover", "videoCoverPath", "", "getPostFile", "initInputFileView", "initPostFile", "initView", "requestFeedBackToken", "selectPicture", "setExampleHeaderView", "showPostFileType", "showPostFileView", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class SelectPicOrVideoView extends LinearLayout {
    private HashMap _$_findViewCache;
    private boolean isExample;
    private PostFileItemAdapter mAdapter;
    private final Lazy mLoadingDialog$delegate;
    private int maxSelectNum;
    @NotNull
    private PhoneMedia phoneMedia;
    private final Lazy popupWindowService$delegate;
    @Nullable
    private List<PostFile> postFiles;
    private final Lazy selectPicService$delegate;
    private final Lazy uploadService$delegate;
    private final Lazy userModelService$delegate;
    private int viewType;

    /* JADX INFO: Access modifiers changed from: private */
    public final LoadingDialog getMLoadingDialog() {
        return (LoadingDialog) this.mLoadingDialog$delegate.getValue();
    }

    private final PopupWindowService getPopupWindowService() {
        return (PopupWindowService) this.popupWindowService$delegate.getValue();
    }

    private final SelectPicService getSelectPicService() {
        return (SelectPicService) this.selectPicService$delegate.getValue();
    }

    private final UploadService getUploadService() {
        return (UploadService) this.uploadService$delegate.getValue();
    }

    private final UserModelService getUserModelService() {
        return (UserModelService) this.userModelService$delegate.getValue();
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectPicOrVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Lazy lazy;
        Lazy lazy2;
        Lazy lazy3;
        Lazy lazy4;
        Lazy lazy5;
        Intrinsics.checkNotNullParameter(context, "context");
        this.phoneMedia = new PhoneMedia();
        this.maxSelectNum = 9;
        lazy = LazyKt__LazyJVMKt.lazy(SelectPicOrVideoView$popupWindowService$2.INSTANCE);
        this.popupWindowService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(SelectPicOrVideoView$selectPicService$2.INSTANCE);
        this.selectPicService$delegate = lazy2;
        lazy3 = LazyKt__LazyJVMKt.lazy(SelectPicOrVideoView$uploadService$2.INSTANCE);
        this.uploadService$delegate = lazy3;
        lazy4 = LazyKt__LazyJVMKt.lazy(SelectPicOrVideoView$userModelService$2.INSTANCE);
        this.userModelService$delegate = lazy4;
        lazy5 = LazyKt__LazyJVMKt.lazy(SelectPicOrVideoView$mLoadingDialog$2.INSTANCE);
        this.mLoadingDialog$delegate = lazy5;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.selectPicView);
            this.isExample = obtainStyledAttributes.getBoolean(C4053R.styleable.selectPicView_is_example, false);
            obtainStyledAttributes.recycle();
        }
        initView();
    }

    public /* synthetic */ SelectPicOrVideoView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Nullable
    public final List<PostFile> getPostFiles() {
        return this.postFiles;
    }

    public final void setPostFiles(@Nullable List<PostFile> list) {
        this.postFiles = list;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public final void setViewType(int i) {
        this.viewType = i;
    }

    @NotNull
    public final PhoneMedia getPhoneMedia() {
        return this.phoneMedia;
    }

    public final void setPhoneMedia(@NotNull PhoneMedia phoneMedia) {
        Intrinsics.checkNotNullParameter(phoneMedia, "<set-?>");
        this.phoneMedia = phoneMedia;
    }

    public final int getMaxSelectNum() {
        return this.maxSelectNum;
    }

    public final void setMaxSelectNum(int i) {
        this.maxSelectNum = i;
    }

    public final boolean isExample() {
        return this.isExample;
    }

    public final void setExample(boolean z) {
        this.isExample = z;
    }

    public final void initView() {
        View view = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.widget_pic_video_view, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        addView(view);
        initPostFile();
        initInputFileView();
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [T, android.widget.ImageView] */
    public final void setExampleHeaderView() {
        View headerview = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.item_post_file_example, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) DeviceUtils.dpToPixel(getContext(), 108.0f), (int) DeviceUtils.dpToPixel(getContext(), 116.0f));
        Intrinsics.checkNotNullExpressionValue(headerview, "headerview");
        headerview.setLayoutParams(layoutParams);
        PostFileItemAdapter postFileItemAdapter = this.mAdapter;
        if (postFileItemAdapter != null) {
            postFileItemAdapter.addHeaderView(headerview);
        }
        PostFileItemAdapter postFileItemAdapter2 = this.mAdapter;
        if (postFileItemAdapter2 != null) {
            postFileItemAdapter2.setHeaderViewAsFlow(true);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = (ImageView) headerview.findViewById(C4053R.C4058id.iv_post_file_example);
        headerview.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.SelectPicOrVideoView$setExampleHeaderView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                ((PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE)).imageViewerPopupView(appManager.getTopActivity(), (ImageView) Ref.ObjectRef.this.element, "file:///android_asset/fb_rchg_example.png");
            }
        });
    }

    private final void initInputFileView() {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(C4053R.C4058id.rv_list);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        }
        int dip2px = ArmsUtils.dip2px(getContext(), 8.0f);
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(C4053R.C4058id.rv_list);
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new GridDecoration(3, dip2px, dip2px, 0, 0));
        }
        RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(C4053R.C4058id.rv_list);
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.mAdapter);
        }
    }

    private final void initPostFile() {
        this.postFiles = new ArrayList();
        PostFile postFile = new PostFile();
        postFile.setViewType(0);
        List<PostFile> list = this.postFiles;
        if (list != null) {
            list.add(postFile);
        }
        List list2 = this.postFiles;
        if (list2 == null) {
            list2 = new ArrayList();
        }
        this.mAdapter = new PostFileItemAdapter(list2);
        PostFileItemAdapter postFileItemAdapter = this.mAdapter;
        if (postFileItemAdapter != null) {
            postFileItemAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.commonres.widget.SelectPicOrVideoView$initPostFile$1
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    PostFileItemAdapter postFileItemAdapter2;
                    PostFileItemAdapter postFileItemAdapter3;
                    String str = null;
                    PostFile postFile2 = null;
                    Integer valueOf = view != null ? Integer.valueOf(view.getId()) : null;
                    int i2 = C4053R.C4058id.iv_post_file_add;
                    if (valueOf != null && valueOf.intValue() == i2) {
                        SelectPicOrVideoView.this.selectPicture();
                        return;
                    }
                    int i3 = C4053R.C4058id.iv_post_file_del;
                    if (valueOf != null && valueOf.intValue() == i3) {
                        List<PostFile> postFiles = SelectPicOrVideoView.this.getPostFiles();
                        if (postFiles != null) {
                            postFiles.remove(i);
                        }
                        List<PostFile> postFiles2 = SelectPicOrVideoView.this.getPostFiles();
                        if (postFiles2 != null) {
                            List<PostFile> postFiles3 = SelectPicOrVideoView.this.getPostFiles();
                            postFile2 = postFiles2.get(postFiles3 != null ? CollectionsKt__CollectionsKt.getLastIndex(postFiles3) : 0);
                        }
                        if (postFile2 == null || postFile2.getViewType() != 0) {
                            PostFile postFile3 = new PostFile();
                            postFile3.setViewType(0);
                            List<PostFile> postFiles4 = SelectPicOrVideoView.this.getPostFiles();
                            if (postFiles4 != null) {
                                postFiles4.add(postFile3);
                            }
                        }
                        postFileItemAdapter3 = SelectPicOrVideoView.this.mAdapter;
                        if (postFileItemAdapter3 != null) {
                            postFileItemAdapter3.notifyDataSetChanged();
                            return;
                        }
                        return;
                    }
                    int i4 = C4053R.C4058id.iv_post_file_video_del;
                    if (valueOf != null && valueOf.intValue() == i4) {
                        List<PostFile> postFiles5 = SelectPicOrVideoView.this.getPostFiles();
                        if (postFiles5 != null) {
                            postFiles5.clear();
                        }
                        PostFile postFile4 = new PostFile();
                        postFile4.setViewType(0);
                        List<PostFile> postFiles6 = SelectPicOrVideoView.this.getPostFiles();
                        if (postFiles6 != null) {
                            postFiles6.add(postFile4);
                        }
                        postFileItemAdapter2 = SelectPicOrVideoView.this.mAdapter;
                        if (postFileItemAdapter2 != null) {
                            postFileItemAdapter2.notifyDataSetChanged();
                            return;
                        }
                        return;
                    }
                    int i5 = C4053R.C4058id.iv_post_file_video_img;
                    if (valueOf != null && valueOf.intValue() == i5) {
                        List<PostFile> postFiles7 = SelectPicOrVideoView.this.getPostFiles();
                        PostFile postFile5 = postFiles7 != null ? postFiles7.get(0) : null;
                        if (postFile5 != null) {
                            str = postFile5.getFilePath();
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString(ApiConstant.DATA, str);
                        AppManager appManager = AppManager.getAppManager();
                        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                        Utils.navigation(appManager.getTopActivity(), RouterHub.LVideo.LVIDEO_SELECT_PIC_ACTIVITY, bundle, 100);
                        return;
                    }
                    int i6 = C4053R.C4058id.iv_post_file_example;
                    if (valueOf == null || valueOf.intValue() != i6) {
                        int i7 = C4053R.C4058id.tv_example;
                        if (valueOf != null) {
                            valueOf.intValue();
                        }
                    }
                }
            });
        }
    }

    public final void selectPicture() {
        if (this.phoneMedia.getFileMaxSize() == 0 && this.phoneMedia.getMaxDuration() == 0 && this.phoneMedia.getMinDuration() == 0) {
            requestFeedBackToken();
        } else if (this.phoneMedia.getFileMaxSize() == -1 && this.phoneMedia.getMaxDuration() == -1 && this.phoneMedia.getMinDuration() == -1) {
            ToastUtils.showShort("请求数据错误，请稍后尝试");
        } else if (!getUploadService().isUploadTask()) {
            ToastUtils.showShort("当前已有视频上传中，请稍后尝试");
        } else {
            List<PostFile> list = this.postFiles;
            if (list != null && list.size() == 1) {
                this.viewType = 0;
            }
            int i = this.viewType;
            if (i == 0) {
                showPostFileType();
            } else {
                showPostFileView(this.phoneMedia, i);
            }
        }
    }

    public final void showPostFileType() {
        PopupWindowService popupWindowService = getPopupWindowService();
        if (popupWindowService != null) {
            popupWindowService.choosePostFileType(getContext(), new OnSelect() { // from class: com.seven.movie.commonres.widget.SelectPicOrVideoView$showPostFileType$1
                @Override // com.seven.movie.commonservice.dialog.service.OnSelect
                public final void select(int i) {
                    int i2 = i == 0 ? 1 : 2;
                    SelectPicOrVideoView selectPicOrVideoView = SelectPicOrVideoView.this;
                    selectPicOrVideoView.showPostFileView(selectPicOrVideoView.getPhoneMedia(), i2);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.seven.movie.commonres.entity.PostFile] */
    public final void showPostFileView(@NotNull PhoneMedia phoneMedia, int i) {
        SelectPicService selectPicService;
        Intrinsics.checkNotNullParameter(phoneMedia, "phoneMedia");
        this.viewType = i;
        if (i == 1) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new PostFile();
            List<PostFile> list = this.postFiles;
            List<PhoneMedia> phoneMedias = list != null ? ((PostFile) objectRef.element).toPhoneMedias(list) : null;
            SelectPicService selectPicService2 = getSelectPicService();
            if (selectPicService2 != null) {
                selectPicService2.selectPicture(this.maxSelectNum, phoneMedias, new CallbackSelectMedia() { // from class: com.seven.movie.commonres.widget.SelectPicOrVideoView$showPostFileView$1
                    @Override // com.seven.movie.commonservice.uploadfile.service.CallbackSelectMedia
                    public void selectMedia(@NotNull List<PhoneMedia> result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        SelectPicOrVideoView.this.addImgPostFile(((PostFile) objectRef.element).toPostFiles(result));
                    }
                });
            }
        } else if (i == 2 && (selectPicService = getSelectPicService()) != null) {
            selectPicService.selectVideo(phoneMedia, new CallbackSelectMedia() { // from class: com.seven.movie.commonres.widget.SelectPicOrVideoView$showPostFileView$2
                @Override // com.seven.movie.commonservice.uploadfile.service.CallbackSelectMedia
                public void selectMedia(@NotNull List<PhoneMedia> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    SelectPicOrVideoView.this.addVideoPostFile(new PostFile().toPostFile(result.get(0)));
                }
            });
        }
    }

    public final void addImgPostFile(@NotNull List<PostFile> cPostFiles) {
        Intrinsics.checkNotNullParameter(cPostFiles, "cPostFiles");
        List<PostFile> list = this.postFiles;
        if (list != null) {
            list.clear();
        }
        List<PostFile> list2 = this.postFiles;
        if (list2 != null) {
            list2.addAll(cPostFiles);
        }
        List<PostFile> list3 = this.postFiles;
        if ((list3 != null ? list3.size() : 0) < this.maxSelectNum) {
            PostFile postFile = new PostFile();
            postFile.setViewType(0);
            List<PostFile> list4 = this.postFiles;
            if (list4 != null) {
                list4.add(postFile);
            }
        }
        PostFileItemAdapter postFileItemAdapter = this.mAdapter;
        if (postFileItemAdapter != null) {
            postFileItemAdapter.notifyDataSetChanged();
        }
    }

    public final void addVideoPostFile(@NotNull PostFile videoPostFile) {
        Intrinsics.checkNotNullParameter(videoPostFile, "videoPostFile");
        List<PostFile> list = this.postFiles;
        if (list != null) {
            list.clear();
        }
        List<PostFile> list2 = this.postFiles;
        if (list2 != null) {
            list2.add(videoPostFile);
        }
        PostFileItemAdapter postFileItemAdapter = this.mAdapter;
        if (postFileItemAdapter != null) {
            postFileItemAdapter.notifyDataSetChanged();
        }
    }

    public final void changeVideoCover(@Nullable String str) {
        List<PostFile> list = this.postFiles;
        PostFile postFile = list != null ? list.get(0) : null;
        if (postFile != null) {
            if (str == null) {
                str = "";
            }
            postFile.setCoverVideoPath(str);
        }
        PostFileItemAdapter postFileItemAdapter = this.mAdapter;
        if (postFileItemAdapter != null) {
            postFileItemAdapter.notifyDataSetChanged();
        }
    }

    @Nullable
    public final List<PostFile> getPostFile() {
        return this.postFiles;
    }

    public final void requestFeedBackToken() {
        getMLoadingDialog().showDialog();
        getUserModelService().getFeedbackUploadToken(SelectPicOrVideoView$requestFeedBackToken$1.INSTANCE, new NetModelCallback<UploadTokenFeedBackResponse>() { // from class: com.seven.movie.commonres.widget.SelectPicOrVideoView$requestFeedBackToken$2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@NotNull UploadTokenFeedBackResponse data) {
                LoadingDialog mLoadingDialog;
                Intrinsics.checkNotNullParameter(data, "data");
                mLoadingDialog = SelectPicOrVideoView.this.getMLoadingDialog();
                mLoadingDialog.hiddenDialog();
                UploadTokenFeedBackResponse uploadConfig = UploadFeedBackInfoUtils.INSTANCE.getUploadConfig();
                int i = -1;
                SelectPicOrVideoView.this.getPhoneMedia().setMaxDuration(uploadConfig != null ? uploadConfig.getUploadMaxDuration() : -1);
                SelectPicOrVideoView.this.getPhoneMedia().setMinDuration(uploadConfig != null ? uploadConfig.getUploadMinDuration() : -1);
                PhoneMedia phoneMedia = SelectPicOrVideoView.this.getPhoneMedia();
                if (uploadConfig != null) {
                    i = uploadConfig.getUploadMaxSize();
                }
                phoneMedia.setFileMaxSize(i);
                SelectPicOrVideoView.this.selectPicture();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@NotNull String code) {
                LoadingDialog mLoadingDialog;
                Intrinsics.checkNotNullParameter(code, "code");
                mLoadingDialog = SelectPicOrVideoView.this.getMLoadingDialog();
                mLoadingDialog.hiddenDialog();
            }
        });
    }
}
