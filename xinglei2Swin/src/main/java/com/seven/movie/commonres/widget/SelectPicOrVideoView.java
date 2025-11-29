package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ToastUtils;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.adapter.PostFileItemAdapter;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonres.recyclerview.decoration.GridDecoration;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.SelectPicService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.user.service.UserModelService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0014\u0010>\u001a\u00020?2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020'0&J\u000e\u0010A\u001a\u00020?2\u0006\u0010B\u001a\u00020'J\u0010\u0010C\u001a\u00020?2\b\u0010D\u001a\u0004\u0018\u00010EJ\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&J\b\u0010G\u001a\u00020?H\u0002J\b\u0010H\u001a\u00020?H\u0002J\u0006\u0010I\u001a\u00020?J\u0006\u0010J\u001a\u00020?J\u0006\u0010K\u001a\u00020?J\u0006\u0010L\u001a\u00020?J\u0006\u0010M\u001a\u00020?J\u0016\u0010N\u001a\u00020?2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020\u0015R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010 \u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b$\u0010\u0013\u001a\u0004\b\"\u0010#R\"\u0010%\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001b\u0010,\u001a\u00020-8BX\u0002¢\u0006\f\n\u0004\b0\u0010\u0013\u001a\u0004\b.\u0010/R\u001b\u00101\u001a\u0002028BX\u0002¢\u0006\f\n\u0004\b5\u0010\u0013\u001a\u0004\b3\u00104R\u001b\u00106\u001a\u0002078BX\u0002¢\u0006\f\n\u0004\b:\u0010\u0013\u001a\u0004\b8\u00109R\u001a\u0010;\u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0017\"\u0004\b=\u0010\u0019¨\u0006O"}, d2 = {"Lcom/seven/movie/commonres/widget/SelectPicOrVideoView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "isExample", "", "()Z", "setExample", "(Z)V", "mAdapter", "Lcom/seven/movie/commonres/adapter/PostFileItemAdapter;", "mLoadingDialog", "Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "getMLoadingDialog", "()Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "mLoadingDialog$delegate", "Lkotlin/Lazy;", "maxSelectNum", "", "getMaxSelectNum", "()I", "setMaxSelectNum", "(I)V", "phoneMedia", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "getPhoneMedia", "()Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "setPhoneMedia", "(Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;)V", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "popupWindowService$delegate", "postFiles", "", "Lcom/seven/movie/commonres/entity/PostFile;", "getPostFiles", "()Ljava/util/List;", "setPostFiles", "(Ljava/util/List;)V", "selectPicService", "Lcom/seven/movie/commonservice/lvideo/service/SelectPicService;", "getSelectPicService", "()Lcom/seven/movie/commonservice/lvideo/service/SelectPicService;", "selectPicService$delegate", "uploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "getUploadService", "()Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "uploadService$delegate", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "userModelService$delegate", "viewType", "getViewType", "setViewType", "addImgPostFile", "", "cPostFiles", "addVideoPostFile", "videoPostFile", "changeVideoCover", "videoCoverPath", "", "getPostFile", "initInputFileView", "initPostFile", "initView", "requestFeedBackToken", "selectPicture", "setExampleHeaderView", "showPostFileType", "showPostFileView", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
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

    private final LoadingDialog getMLoadingDialog() {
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public SelectPicOrVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        this.phoneMedia = new PhoneMedia();
        this.maxSelectNum = 9;
        this.popupWindowService$delegate = LazyKt.lazy(SelectPicOrVideoView$popupWindowService$2.INSTANCE);
        this.selectPicService$delegate = LazyKt.lazy(SelectPicOrVideoView$selectPicService$2.INSTANCE);
        this.uploadService$delegate = LazyKt.lazy(SelectPicOrVideoView$uploadService$2.INSTANCE);
        this.userModelService$delegate = LazyKt.lazy(SelectPicOrVideoView$userModelService$2.INSTANCE);
        this.mLoadingDialog$delegate = LazyKt.lazy(SelectPicOrVideoView$mLoadingDialog$2.INSTANCE);
        if (attributeSet != null) {
            context = getContext().obtainStyledAttributes(attributeSet, R$styleable.selectPicView);
            this.isExample = context.getBoolean(R$styleable.selectPicView_is_example, false);
            context.recycle();
        }
        initView();
    }

    public /* synthetic */ SelectPicOrVideoView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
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
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.widget_pic_video_view, null, false);
        LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Intrinsics.checkNotNullExpressionValue(inflate, "view");
        inflate.setLayoutParams(layoutParams);
        addView(inflate);
        initPostFile();
        initInputFileView();
    }

    public final void setExampleHeaderView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.item_post_file_example, null, false);
        LayoutParams layoutParams = new LinearLayout.LayoutParams((int) DeviceUtils.dpToPixel(getContext(), 108.0f), (int) DeviceUtils.dpToPixel(getContext(), 116.0f));
        Intrinsics.checkNotNullExpressionValue(inflate, "headerview");
        inflate.setLayoutParams(layoutParams);
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.addHeaderView(inflate);
        }
        baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setHeaderViewAsFlow(true);
        }
        ObjectRef objectRef = new ObjectRef();
        objectRef.element = (ImageView) inflate.findViewById(R$id.iv_post_file_example);
        inflate.setOnClickListener(new SelectPicOrVideoView$setExampleHeaderView$1(objectRef));
    }

    private final void initInputFileView() {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.rv_list);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        }
        int dip2px = ArmsUtils.dip2px(getContext(), 8.0f);
        recyclerView = (RecyclerView) _$_findCachedViewById(R$id.rv_list);
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new GridDecoration(3, dip2px, dip2px, 0, 0));
        }
        recyclerView = (RecyclerView) _$_findCachedViewById(R$id.rv_list);
        if (recyclerView != null) {
            recyclerView.setAdapter(this.mAdapter);
        }
    }

    private final void initPostFile() {
        this.postFiles = new ArrayList();
        PostFile postFile = new PostFile();
        postFile.setViewType(0);
        List list = this.postFiles;
        if (list != null) {
            list.add(postFile);
        }
        list = this.postFiles;
        if (list == null) {
            list = new ArrayList();
        }
        this.mAdapter = new PostFileItemAdapter(list);
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setOnItemChildClickListener(new SelectPicOrVideoView$initPostFile$1(this));
        }
    }

    public final void selectPicture() {
        if (this.phoneMedia.getFileMaxSize() == 0 && this.phoneMedia.getMaxDuration() == 0 && this.phoneMedia.getMinDuration() == 0) {
            requestFeedBackToken();
        } else if (this.phoneMedia.getFileMaxSize() == -1 && this.phoneMedia.getMaxDuration() == -1 && this.phoneMedia.getMinDuration() == -1) {
            ToastUtils.showShort("请求数据错误，请稍后尝试");
        } else if (getUploadService().isUploadTask()) {
            List list = this.postFiles;
            if (list != null && list.size() == 1) {
                this.viewType = 0;
            }
            int i = this.viewType;
            if (i == 0) {
                showPostFileType();
            } else {
                showPostFileView(this.phoneMedia, i);
            }
        } else {
            ToastUtils.showShort("当前已有视频上传中，请稍后尝试");
        }
    }

    public final void showPostFileType() {
        PopupWindowService popupWindowService = getPopupWindowService();
        if (popupWindowService != null) {
            popupWindowService.choosePostFileType(getContext(), new SelectPicOrVideoView$showPostFileType$1(this));
        }
    }

    public final void showPostFileView(@NotNull PhoneMedia phoneMedia, int i) {
        Intrinsics.checkNotNullParameter(phoneMedia, "phoneMedia");
        this.viewType = i;
        if (i == 1) {
            phoneMedia = new ObjectRef();
            phoneMedia.element = new PostFile();
            i = this.postFiles;
            i = i != 0 ? ((PostFile) phoneMedia.element).toPhoneMedias(i) : 0;
            SelectPicService selectPicService = getSelectPicService();
            if (selectPicService != null) {
                selectPicService.selectPicture(this.maxSelectNum, i, new SelectPicOrVideoView$showPostFileView$1(this, phoneMedia));
            }
        } else if (i == 2) {
            i = getSelectPicService();
            if (i != 0) {
                i.selectVideo(phoneMedia, new SelectPicOrVideoView$showPostFileView$2(this));
            }
        }
    }

    public final void addImgPostFile(@NotNull List<PostFile> list) {
        Intrinsics.checkNotNullParameter(list, "cPostFiles");
        List list2 = this.postFiles;
        if (list2 != null) {
            list2.clear();
        }
        list2 = this.postFiles;
        if (list2 != null) {
            list2.addAll(list);
        }
        list = this.postFiles;
        if ((list != null ? list.size() : null) < this.maxSelectNum) {
            list = new PostFile();
            list.setViewType(0);
            list2 = this.postFiles;
            if (list2 != null) {
                list2.add(list);
            }
        }
        list = this.mAdapter;
        if (list != null) {
            list.notifyDataSetChanged();
        }
    }

    public final void addVideoPostFile(@NotNull PostFile postFile) {
        Intrinsics.checkNotNullParameter(postFile, "videoPostFile");
        List list = this.postFiles;
        if (list != null) {
            list.clear();
        }
        list = this.postFiles;
        if (list != null) {
            list.add(postFile);
        }
        postFile = this.mAdapter;
        if (postFile != null) {
            postFile.notifyDataSetChanged();
        }
    }

    public final void changeVideoCover(@Nullable String str) {
        List list = this.postFiles;
        PostFile postFile = list != null ? (PostFile) list.get(0) : null;
        if (postFile != null) {
            if (str == null) {
                str = "";
            }
            postFile.setCoverVideoPath(str);
        }
        str = this.mAdapter;
        if (str != null) {
            str.notifyDataSetChanged();
        }
    }

    @Nullable
    public final List<PostFile> getPostFile() {
        return this.postFiles;
    }

    public final void requestFeedBackToken() {
        getMLoadingDialog().showDialog();
        getUserModelService().getFeedbackUploadToken(SelectPicOrVideoView$requestFeedBackToken$1.INSTANCE, new SelectPicOrVideoView$requestFeedBackToken$2(this));
    }
}
